package com.codec.studentmanagement.service;

import com.codec.studentmanagement.model.Mark;
import com.codec.studentmanagement.model.Student;
import com.codec.studentmanagement.repository.MarkRepository;
import com.codec.studentmanagement.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.DoubleSummaryStatistics;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class StudentService {
    private final StudentRepository studentRepository;
    private final MarkRepository markRepository;

    public StudentService(StudentRepository studentRepository, MarkRepository markRepository) {
        this.studentRepository = studentRepository;
        this.markRepository = markRepository;
    }

    public List<Student> findAllStudents() { return studentRepository.findAll(); }
    public Optional<Student> findStudent(Long id) { return studentRepository.findById(id); }
    public Student saveStudent(Student s) { return studentRepository.save(s); }
    public void deleteStudent(Long id) { studentRepository.deleteById(id); }

    public List<Mark> getMarksForStudent(Long studentId) { return markRepository.findByStudentId(studentId); }

    public Mark addMark(Long studentId, String subject, Double score) {
        Student student = studentRepository.findById(studentId).orElseThrow();
        Mark mark = new Mark(subject, score, student);
        return markRepository.save(mark);
    }

    public void deleteMark(Long markId) { markRepository.deleteById(markId); }

    public String generateCsvReport() {
        StringWriter sw = new StringWriter();
        PrintWriter pw = new PrintWriter(sw);
        pw.println("Student ID,First Name,Last Name,Subject,Score,Average");
        for (Student s : studentRepository.findAll()) {
            List<Mark> marks = markRepository.findByStudentId(s.getId());
            DoubleSummaryStatistics stats = marks.stream().mapToDouble(m -> m.getScore() == null ? 0.0 : m.getScore()).summaryStatistics();
            double avg = marks.isEmpty() ? 0.0 : stats.getAverage();
            if (marks.isEmpty()) {
                    pw.printf("%d,%s,%s,,,%s%n", s.getId(), csv(s.getFirstName()), csv(s.getLastName()), fmt(avg));
            } else {
                for (Mark m : marks) {
                        pw.printf("%d,%s,%s,%s,%s,%s%n", s.getId(), csv(s.getFirstName()), csv(s.getLastName()), csv(m.getSubject()), fmt(m.getScore()), fmt(avg));
                }
            }
        }
        pw.flush();
        return sw.toString();
    }

    private static String csv(Object v) {
        if (v == null) return "";
        String s = String.valueOf(v);
        boolean quote = s.contains(",") || s.contains("\"") || s.contains("\n") || s.contains("\r");
        if (s.contains("\"")) s = s.replace("\"", "\"\"");
        return quote ? '"' + s + '"' : s;
    }

    private static String fmt(Double d) {
        if (d == null) return "";
        return String.format(java.util.Locale.US, "%.2f", d);
    }

    // Metrics & helpers
    public long countStudents() { return studentRepository.count(); }

    public double averageScoreAll() {
        List<Mark> all = markRepository.findAll();
        return all.isEmpty() ? 0.0 : all.stream().mapToDouble(m -> m.getScore() == null ? 0.0 : m.getScore()).average().orElse(0.0);
    }

    public List<Student> recentStudents(int limit) {
        // Fallback: simple order by ID desc using stream if repo method not present
        return studentRepository.findAll().stream()
                .sorted((a,b) -> Long.compare(b.getId() == null ? 0L : b.getId(), a.getId() == null ? 0L : a.getId()))
                .limit(limit)
                .collect(Collectors.toList());
    }

    public double averageForStudent(Long studentId) {
        List<Mark> marks = markRepository.findByStudentId(studentId);
        return marks.isEmpty() ? 0.0 : marks.stream().mapToDouble(m -> m.getScore() == null ? 0.0 : m.getScore()).average().orElse(0.0);
    }

    public Map<String, DoubleSummaryStatistics> performanceByCourse() {
        // Group marks by student's course
        List<Mark> all = markRepository.findAll();
        return all.stream()
                .collect(Collectors.groupingBy(m -> {
                    Student s = m.getStudent();
                    return s != null && s.getCourse() != null ? s.getCourse() : "Unknown";
                }, Collectors.summarizingDouble(m -> m.getScore() == null ? 0.0 : m.getScore())));
    }
}

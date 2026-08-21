package ra.demo.initial_data;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import ra.demo.entity.Student;
import ra.demo.entity.Subject;
import ra.demo.repository.ExamMarkRepository;
import ra.demo.repository.StudentRepository;
import ra.demo.repository.SubjectRepository;

import java.time.LocalDate;
import java.util.List;

@Component
@RequiredArgsConstructor
public class InitDataForProject implements CommandLineRunner {
    private final StudentRepository studentRepository;
    private final SubjectRepository subjectRepository;
    private final ExamMarkRepository examMarkRepository;

    @Override
    public void run(String... args) throws Exception {
        if (!subjectRepository.findAll().isEmpty()) {
            System.out.println("---- Dữ liệu table students đã được khởi tạo ------>");
        } else {
            //Khởi tạo
            List<Student> students = List.of(
                    new Student(null, "Nguyễn Văn Cường", true, LocalDate.of(2002, 12, 21), "Ứng Hòa - Hà Nội", "CNTT4"),
                    new Student(null, "Trần Thị Huyền", false, LocalDate.of(2002, 10, 11), "Sơn Tây - Hà Nội", "CNTT4"),
                    new Student(null, "Phạm Văn Mạnh", true, LocalDate.of(2002, 2, 7), "Tiên Lãng - Hải Phòng", "CNTT4"),
                    new Student(null, "Nguyễn Thanh Hà", false, LocalDate.of(2002, 5, 11), "Hải Hâu - Ninh Bình", "CNTT4")
            );
            List<Student> listSaved = studentRepository.saveAll(students);
            if (!listSaved.isEmpty()) {
                System.out.println("----- Đã khởi tạo dữ liệu table students ----->");
            }
        }

        if (!subjectRepository.findAll().isEmpty()) {
            System.out.println("------ Dữ liệu table subjects đã được khởi tạo ------>");
        } else {
            List<Subject> subjects = List.of(
                    new Subject("MH01", "Lập trình Java", 2),
                    new Subject("MH02", "Lập trình Python", 3),
                    new Subject("MH03", "Lập trình Android", 3)
            );
            List<Subject> savedSubjects = subjectRepository.saveAll(subjects);
            if(!savedSubjects.isEmpty()) {
                System.out.println("------ Đã khởi tạo dữ liệu table subjects ------->");
            }
        }
    }
}

package ra.demo.service;

import lombok.RequiredArgsConstructor;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Service;
import ra.demo.entity.Student;
import ra.demo.repository.StudentRepository;

@Service
@RequiredArgsConstructor
public class StudentService {
    private final StudentRepository studentRepository;

    @Tool(description = """
            Hàm tìm kiếm thông tin sinh viên theo mã sinh viên
            
            Nếu dữ liệu trả về là null thì thông báo không tìm thấy sinh viên theo mã nhập vào
            """)
    public Student findStudentById(
            @ToolParam(description = "Mã sinh viên cần tìm")
            Long stuId){
        return studentRepository.findById(stuId).orElse(null);
    }
}

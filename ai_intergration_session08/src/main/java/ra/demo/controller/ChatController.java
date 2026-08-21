package ra.demo.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.core.io.Resource;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import ra.demo.service.IngestionService;
import ra.demo.service.StudentService;

@RestController
@RequestMapping("/api/v1/chat")
@RequiredArgsConstructor
public class ChatController {
    private final IngestionService  ingestionService;
    private final ChatClient chatClient;
    private final StudentService studentService;

    @PostMapping("/ingest")
    public ResponseEntity<String> ingestDocument(@RequestParam("file") MultipartFile file){
        Resource resource = file.getResource();
        return ResponseEntity.ok().body(ingestionService.ingestDocument(resource)+"\nFile tài liệu: "+file.getOriginalFilename());
    }

    @PostMapping
    public String chat(@RequestParam String userMessage,
                       @RequestParam String conversationId){
        return chatClient.prompt()
                .system("""
                        Bạn là trợ lý AI, hãy sử dụng các tool được đăng ký để trả lời câu hỏi của người dùng
                        
                        Yêu cầu nghiêm ngặt:
                        1. Chỉ sử dụng các tool được đăng ký để tìm câu trả lời
                        2. Nếu không tìm được tool nào để gọi và trả lời, hãy lịch sự trả lời chính xác như sau: "Xin lỗi,
                        tôi không có đủ thông tin để trả lời câu hỏi của bạn, bạn có thể hỏi câu hỏi khác"
                        3. Tuyệt đối không tự bịa thông tin để trả lời câu hỏi.
                        
                        Để tìm kiếm thông tin sinh viên theo mã, sử dụng tool findStudentById. Nếu có kết quả tìm thấy
                        hãy trả về kết quả theo mẫu sau:
                        Mã sinh viên: ...
                        Họ tên: ...
                        Giới tính:  ...
                        Ngày sinh: ...
                        Quê quán: ....
                        Lớp học: ....
                        """)
                .user(userMessage)
                .advisors(advisorSpec -> advisorSpec.param("chat_memory_conversation_id",conversationId))
                .tools(studentService)
                .call()
                .content();
    }
}

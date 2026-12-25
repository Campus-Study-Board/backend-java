package board.Controller;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;


@RestController
public class QuestionController {
    

    public static class Question {
        private final long id;
        private final String title;

        // Constructor 생성자
        public Question(long id, String title) {
            this.id = id;
            this.title = title;
        }

        public long getId() {
            return id;
        }

        public String getTitle() {
            return title;
        }

        // public record Question(long id, String title) {} 로 줄여서 선언가능

        
    }

    // 질문 조회 API
    @GetMapping("/questions/{id}")
        public Question read(@PathVariable("id") long id) {
            // Question question = new Question(id, "첫 질문");
            // return question;
            // 그러나 아래처럼 함축 한다.
            return new Question(id, "첫 질문");
        }


    // CH2 - 여기서부터 작성한다.
    // 1. Draft DTO 선언
    public static class Draft {
        @NotBlank // 순수 공백이거나 null 제외 
        @Size(max = 80)  // 제목 글자수 제한
        private String title;

        // 기본 생성자
        public Draft() {

        }

        // Constructor 생성자
        public Draft(String title) {
            this.title = title;
        }

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }
    }

    // 2. 요청 처리 메서드 작성
    @PostMapping("/preview")
    public Draft preview(@Valid @RequestBody Draft input) {
        return new Draft(input.getTitle().strip());  // strip() 사용해 제목의 앞뒤 공백 제거
    }

    // AI는 여기까지의 코드를 이렇게 줄인다.
    // public record Draft(
    //     @jakarta.validation.constraints.NotBlank
    //     @jakarta.validation.constraints.Size(max=80)
    //     String title
    // ) {}
    // @PostMapping("/preview")
    // public Draft preview(
    //     @jakarta.validation.Valid @RequestBody Draft input) {
    //     return new Draft(input.title().strip());
    // }
    
    




    
}

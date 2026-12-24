package board.Controller;
import org.springframework.web.bind.annotation.*;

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

    @GetMapping("/questions/{id}")
        public Question read(@PathVariable("id") long id) {
            // Question question = new Question(id, "첫 질문");
            // return question;
            // 그러나 아래처럼 함축 한다.
            return new Question(id, "첫 질문");
        }




    
}

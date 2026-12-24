package board.Controller;
import org.springframework.web.bind.annotation.*;

@RestController
public class QuestionController {
    

    public static class Question {
        private final long id;
        private final String title;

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
    }




    
}

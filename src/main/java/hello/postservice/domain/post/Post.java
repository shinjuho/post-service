package hello.postservice.domain.post;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class Post {
    private Long id;
    private String title;
    private String writer;
    private String content;
    private LocalDateTime createdAt;

    public Post(){
    }

    public Post(String title, String writer,LocalDateTime createdAt) {
        this.title = title;
        this.writer = writer;
        this.createdAt = createdAt;
    }
}

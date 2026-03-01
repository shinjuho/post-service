package hello.postservice.web;

import hello.postservice.domain.post.Post;
import hello.postservice.domain.post.PostRepository;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@Slf4j
@Controller
@RequestMapping("/basic/posts")
@RequiredArgsConstructor
public class BasicPostController {
    private final PostRepository postRepository;

    @GetMapping
    public String posts(Model model){
        List<Post> posts = postRepository.findAll();
        model.addAttribute("posts", posts);
        return "basic/posts";
    }

    @GetMapping("/{postId}")
    public String post(@PathVariable("postId") Long postId, Model model){
        Post post = postRepository.findById(postId);
        model.addAttribute(post);
        return "/basic/post";
    }

    @GetMapping("/add")
    public String addForm(){
        return "/basic/addForm";
    }

    @PostMapping("/add")
    public String addPost(@ModelAttribute Post post){
        postRepository.save(post);
        return "redirect:/basic/posts";
    }

    @GetMapping("/{postId}/edit")
    public String editForm(@PathVariable("postId") Long postId, Model model){
        Post findPost = postRepository.findById(postId);
        model.addAttribute(findPost);
        return "/basic/editForm";
    }

    @PostMapping("/{postId}/edit")
    public String editPost(@PathVariable("postId") Long postId,
                           @ModelAttribute Post post){
        postRepository.update(postId, post);
        return "redirect:/basic/posts/" + postId;
    }

    @PostMapping("/{postId}/delete")
    public String deletePost(@PathVariable("postId") Long postId){
        postRepository.delete(postId);
        return "redirect:/basic/posts";
    }

//    @PostConstruct
//    public void init(){
//        postRepository.save(new Post("프로젝트 주제", "신주호", LocalDateTime.of(2026,02,7,17,32)));
//        postRepository.save(new Post("프로젝트 진행방향", "신주호", LocalDateTime.of(2026,02,7,17,32)));
//    }
}

package hello.postservice.domain.post;

import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Repository
public class PostRepository {
    private static final Map<Long, Post> store = new HashMap<>();
    private static Long sequence = 0L;

    public Post save(Post post){

        post.setId(++sequence);
        post.setCreatedAt(LocalDateTime.now());
        store.put(post.getId(), post);

        return post;
    }

    public Post findById(Long id){
         return store.get(id);
    }

    public List<Post> findAll(){
        return new ArrayList<>(store.values());
    }

    public void update(Long id, Post updateParam){
        Post findPost = findById(id);
        findPost.setTitle(updateParam.getTitle());
        findPost.setWriter(updateParam.getWriter());
        findPost.setContent(updateParam.getContent());
//        findPost.setCreatedAt(updateParam.getCreatedAt());
    }

    public Post delete(Long id){
       return store.remove(id);
    }


}

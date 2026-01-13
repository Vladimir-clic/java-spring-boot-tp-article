package tp.example.tpArticle;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;


import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import java.util.List;

@RestController
@RequestMapping("/articles")
public class ArticleRestController {


    private final ArticleService articleService;

    public ArticleRestController(ArticleService articleService) {
        this.articleService = articleService;
    }

    @GetMapping
    public ApiResponse<List<Article>> getallArticle(){
        return articleService.getallArticle();
    }


    @GetMapping("/{id}")
    public ApiResponse<Article> getArticle(@PathVariable Long id) {
        return articleService.getArticle(id);
    }

    @PostMapping
    public ApiResponse<Article> save(@RequestBody Article article) {
        return articleService.saveArticle(article);
        //return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Article> deleteById(@PathVariable Long id){
        return articleService.deleteArticle(id);
        //return ResponseEntity.noContent().build();
    }



}

package tp.example.tpArticle;

import java.util.Optional;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.*;
import java.util.function.*;

@Service
public class ArticleService {

    private ArticleRepository articleRepository;

    public ArticleService(ArticleRepository articleRepository){
        this.articleRepository = articleRepository;
    }


    public ApiResponse<List<Article>> getallArticle() {
        // select all dans la person (car personRepository est sur l'objet Person

        List<Article> articles = articleRepository.findAll();

        return new ApiResponse<>(202, articles);
    }

    public ApiResponse<Article> getArticle(Long id){
        Article article = articleRepository.findById(id).orElse(null);

        if (article != null) {
            return new ApiResponse<>(202, article);
        }else{
            return new ApiResponse<>(703, null);
        }
    }

    public ApiResponse<Article> saveArticle(Article article){

        if (article.getId() != null &&
                !articleRepository.existsById(article.getId())) {

            article.setId(null); // force INSERT
        }
        articleRepository.save(article);
        return new ApiResponse<>(202, null);

    }


    public ApiResponse<Article> deleteArticle(Long id){
        if (id !=null ) {
            articleRepository.deleteById(id);
            return new ApiResponse<>(202, null);
        } else{
            return new ApiResponse<>(703, null);

        }
    }
}

package com.example.lab3.news;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/news")
public class NewsController {

    @Autowired
    NewsRepository newsRepository;

    @PostMapping
    public News createNews(@RequestBody News news){
        return newsRepository.save(news);
    }

    @GetMapping
    public List<News> getAllNews(){
        return  newsRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<News> getNewsById(@PathVariable Long id){
        return newsRepository.findById(id).map(news -> ResponseEntity.ok().body(news)).orElse(ResponseEntity.notFound().build());
    }


    @PutMapping("/{id}")
    public ResponseEntity<News> updateNewsById(@PathVariable Long id, @RequestBody News newsDetails){
        return newsRepository.findById(id).map(existingNews ->{
            existingNews.setTitle(newsDetails.getTitle());
            existingNews.setContent(newsDetails.getContent());
            existingNews.setPublished(newsDetails.getPublished());
            return ResponseEntity.ok().body(newsRepository.save(existingNews));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteNewsById(@PathVariable Long id){
        if(newsRepository.existsById(id)){
            newsRepository.deleteById(id);
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();

    }

    @GetMapping("/published")
    public List<News> getPublishedNew(){
        return newsRepository.findByPublished(true);
    }
}

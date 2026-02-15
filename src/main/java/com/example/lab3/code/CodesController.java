package com.example.lab3.code;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/codes")
public class CodesController {

    @Autowired
    private CodesRepository codesRepository;

    @PostMapping
    public ResponseEntity<Codes> createCode(@RequestBody Codes codes){
        Codes savedCode = codesRepository.save(codes);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedCode);
    }

    @GetMapping
    public List<Codes> getAllItems() {
        return codesRepository.findAll();
    }

    @GetMapping("/{id}")
    public  ResponseEntity<Codes> getCodesById(@PathVariable Long id){
        return codesRepository.findById(id)
                .map(code -> ResponseEntity.ok().body(code))
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCodesById(@PathVariable Long id){
        if(codesRepository.existsById(id)){
            codesRepository.deleteById(id);
            return ResponseEntity.ok().build();
        }

        return ResponseEntity.notFound().build();
    }
}

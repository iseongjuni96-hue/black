package com.example.demo;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/boards")
@RequiredArgsConstructor
public class BoardApiController { // Note: Fixed filename typo 'Controilor' -> 'Controller'

    private final BoardRepository boardRepository;

    @GetMapping
    public List<Board> list() {
        return boardRepository.findAll();
    }

    @PostMapping
    public Board save(@RequestBody Board board) {
        return boardRepository.save(board);
    }
    @GetMapping("/{id}")
    public Board detail(@PathVariable Long id) {
        return boardRepository.findById (id).orElseThrow();
    }
    @PutMapping("/{id}")
    public Board update(@PathVariable Long id, @RequestBody Board data) {
        Board board= boardRepository.findById(id).orElseThrow();
        board.setTitle(data.getTitle());
        board.setWriter(data.getWriter());
        board.setContent(data.getContent());

        return boardRepository.save(board);
    }
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        boardRepository.deleteById(id);
    }
}
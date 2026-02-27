package com.example.springv1.board;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class BoardService {

    private final BoardRepository boardRepository;

    public List<BoardResponse.DTO> 게시글목록() {

        List<Board> boards = boardRepository.findAll();
        List<BoardResponse.DTO> dtoList = boards.stream()
                .map(board -> new BoardResponse.DTO(board))
                .collect(Collectors.toList());
        return dtoList;
    }
}

package com.example.springv1.board;

import java.util.List;

import org.springframework.stereotype.Controller; // 컴포넌트 스캔
import org.springframework.web.bind.annotation.*; // URL 매핑

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Controller
public class BoardController {

    private final BoardService boardService;

    @GetMapping("/") // 전체보기
    public String index(HttpServletRequest request) {
        List<BoardResponse.DTO> boards = boardService.게시글목록();
        request.setAttribute("models", boards);
        return "index";
    }

    @GetMapping("/boards/save-form") // 저장하기
    public String saveForm() {
        return "board/save-form";
    }

    @GetMapping("/boards/1") // 상세보기
    public String detail() {
        return "board/detail";
    }

    @GetMapping("/boards/1/update-form") // 수정하기
    public String updateForm() {
        return "board/update-form";
    }

}
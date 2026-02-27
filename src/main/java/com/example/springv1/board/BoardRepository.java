package com.example.springv1.board;

import java.util.List;

import org.springframework.stereotype.Repository;

import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Repository
public class BoardRepository {
    private final EntityManager em;

    // 상세 조회
    public Board findById(int id) {
        Board board = em.find(Board.class, id);
        return board;
    }

    // 전체 조회
    public List<Board> findAll() {
        List<Board> boards = em.createQuery("select b from Board b", Board.class).getResultList();
        return boards;
    }

    // 저장하기
    public void save(Board board) {
        em.persist(board);
    }

    // 삭제하기
    public void delete(Board board) {
        em.persist(board);
    }
}

package com.study.board.service;

import com.study.board.entity.Board;
import com.study.board.repository.BoardRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.UUID;

@Service
public class BoardService {

    @Autowired
    private BoardRepository boardRepository;

    //글 작성
    public void write(Board board, MultipartFile file) throws IOException {
        //경로 설정
        String projectPath = System.getProperty("user.dir") + "\\src\\main\\resources\\static\\files";

        //파일명 설정
        //UUID 랜덤 문자열 생성
        UUID uuid = UUID.randomUUID();
        String fileName = uuid + "_" + file.getOriginalFilename();

        //임시 파일 생성 후 변환
        File saveFile = new File(projectPath, fileName);
        file.transferTo(saveFile);

        //DB에 insert
        board.setFilename(fileName);
        board.setFilepath("/files/" + fileName);

        boardRepository.save(board);
    }

    //글 목록
    public Page<Board> boardList(Pageable pageable) {
        return boardRepository.findAll(pageable);
    }

    //글 검색
    public Page<Board> boardSearchList(String keyword, Pageable pageable) {
        return boardRepository.findByTitleContaining(keyword, pageable);
    }

    //글 상세
    public Board boardView(int id) {
        return boardRepository.findById(id).get();
    }

    //글 삭제
    public void boardDelete(int id) {
        boardRepository.deleteById(id);
    }
}

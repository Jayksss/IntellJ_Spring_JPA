package com.study.post.service;

import com.study.post.entity.Post;
import com.study.post.repository.PostRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.UUID;

@Service
public class PostService {

    private final PostRepository postRepository;

    public PostService(PostRepository postRepository) {
        this.postRepository = postRepository;
    }

    //글 작성
    public void write(Post post, MultipartFile file) throws IOException {

        // 첨부파일 있을 경우 처리
        // TODO: FileService로 처리하기
        if(file != null && !file.isEmpty()) {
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
            post.setPsAttcFlNm(fileName);
            post.setPsAttcFlPt("/files/" + fileName);
        }

        postRepository.save(post);
    }

    //글 목록
    public Page<Post> postList(Pageable pageable) {
        return postRepository.findAll(pageable);
    }

    //글 검색
    public Page<Post> postSearchList(String keyword, Pageable pageable) {
        return postRepository.findByPsTtlContaining(keyword, pageable);
    }

    //글 상세
    public Post postView(int psId) {
        return postRepository.findById(psId).get();
    }

    //글 삭제
    public void postDelete(int psId) {
        postRepository.deleteById(psId);
    }
}

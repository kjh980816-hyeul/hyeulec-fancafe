package com.fancafe.domain.file;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.UUID;

@Service
public class FileService {

    @Value("${file.upload-dir}")
    private String uploadDir;

    public String upload(MultipartFile file) throws IOException {
        // 업로드 폴더 없으면 생성
        File dir = new File(uploadDir);
        if (!dir.exists()) dir.mkdirs();

        // 파일명 중복 방지 (UUID)
        String originalFilename = file.getOriginalFilename();
        String ext = originalFilename.substring(originalFilename.lastIndexOf("."));
        String savedFilename = UUID.randomUUID() + ext;

        // 파일 저장
        File dest = new File(uploadDir + "/" + savedFilename);
        file.transferTo(dest);

        // 접근 가능한 URL 반환
        return "/uploads/" + savedFilename;
    }
}
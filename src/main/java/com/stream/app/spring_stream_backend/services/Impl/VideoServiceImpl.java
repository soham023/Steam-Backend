package com.stream.app.spring_stream_backend.services.Impl;

import com.stream.app.spring_stream_backend.entities.Video;
import com.stream.app.spring_stream_backend.repositories.VideoRepository;
import com.stream.app.spring_stream_backend.services.VideoService;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;

@Service
public class VideoServiceImpl implements VideoService {

    @Value("${files.video}")
    String DIR;


    private VideoRepository videoRepository;

    public VideoServiceImpl(VideoRepository videoRepository){
        this.videoRepository = videoRepository;
    }

    @PostConstruct
    public void init(){
        File file = new File(DIR);

        if(!file.exists()){
            file.mkdir();
            System.out.println("Folder created");
        }else{
            System.out.println("Folder already created");
        }
    }
    @Override
    public Video save(Video video, MultipartFile file) {
        try{
            // folder path : create
            // original file name
            String fileName = file.getOriginalFilename();
            String contentType = file.getContentType();
            System.out.println(contentType);

            InputStream inputStream = file.getInputStream(); // for reading the data

            // folder path with filename // create

            String cleanFileName = StringUtils.cleanPath(fileName);
            String cleanFolder = StringUtils.cleanPath(DIR);

        //  folder path with filename
            Path path = Paths.get(cleanFolder, cleanFileName);

            System.out.println(path);
        // copy file to the folder
            Files.copy(inputStream, path, StandardCopyOption.REPLACE_EXISTING);

            // video meta data
            video.setContentType(contentType);
            video.setFilePath(path.toString());
            // metadata save

            return videoRepository.save(video);
        }catch (IOException e){
            e.printStackTrace();
            return null;
        }
    }

    @Override
    public Video get(String videoId) {
        return null;
    }

    @Override
    public Video getByTitle(String title) {
        return null;
    }

    @Override
    public List<Video> getAll() {
        return List.of();
    }
}

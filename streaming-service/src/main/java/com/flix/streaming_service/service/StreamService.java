package com.flix.streaming_service.service;

import com.flix.streaming_service.dto.VideoResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;

@Service
public class StreamService {

    @Value("${video.url}")
    private String VIDEO_URL;
    @Value("${video.directory}")
    private String DIRECTORY;

    @Autowired
    private RestTemplate restTemplate;

    public String getVideoPath(String videoName) {
        var response = restTemplate.getForEntity(VIDEO_URL + "/video/{name}", String.class, videoName);

        return response.getBody();
    }

    public VideoResponse getVideo(String videoPath, HttpHeaders httpHeaders) throws IOException {
        File video = new File(DIRECTORY+videoPath);

        if(!video.exists()) {
            throw new RuntimeException("Video not found");
        }
        long start = 0;
        long end = video.length()-1;

        if(!httpHeaders.getRange().isEmpty()) {
            HttpRange range = httpHeaders.getRange().getFirst();
            start = range.getRangeStart(video.length());
            end = range.getRangeEnd(video.length());
        }

        String size = start+"-"+end+"/"+video.length();
        long vidLength = end - start + 1;

        Path path = video.toPath();
        InputStream inputStream = Files.newInputStream(path);
        inputStream.skip(start);
        InputStreamResource inputStreamResource = new InputStreamResource(inputStream);


        return new VideoResponse(inputStreamResource, size, vidLength);

    }
}

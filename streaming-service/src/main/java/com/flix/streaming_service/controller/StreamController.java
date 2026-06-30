package com.flix.streaming_service.controller;

import com.flix.streaming_service.dto.VideoResponse;
import com.flix.streaming_service.service.StreamService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;

@RestController
@RequestMapping("/stream")
public class StreamController {

    @Autowired
    private StreamService streamService;

    @GetMapping("/video/{videoPath}")
    public ResponseEntity<InputStreamResource> playVideo(@PathVariable String videoPath,
                                                         @RequestHeader HttpHeaders httpHeaders) throws IOException {

        VideoResponse video = streamService.getVideo(videoPath, httpHeaders);

        return ResponseEntity.status(HttpStatus.PARTIAL_CONTENT)
                .header(HttpHeaders.CONTENT_RANGE, "bytes "+ video.size())
                .header(HttpHeaders.ACCEPT_RANGES, "bytes")
                .contentLength(video.length())
                .contentType(MediaType.parseMediaType("video/mp4"))
                .body(video.resource());

    }

    @GetMapping("/{videoName}")
    public ResponseEntity<InputStreamResource> play(@PathVariable String videoName,
                                                    @RequestHeader HttpHeaders httpHeaders) throws IOException {
        String videoPath = streamService.getVideoPath(videoName);

        return playVideo(videoPath, httpHeaders);
    }
}

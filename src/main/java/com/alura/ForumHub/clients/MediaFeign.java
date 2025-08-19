package com.alura.ForumHub.clients;


import com.alura.ForumHub.clients.models.Data;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "ms-media", url = "${media.api.url}")
public interface MediaFeign {
    @PostMapping("/upload")
    String uploadFile(@RequestBody Data file);
}

package com.orlando.springcloud.msvc_clients.client;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.orlando.springcloud.msvc_clients.model.User;

@FeignClient(url = "http://localhost:8001/api/users", name = "msvc-users")
public interface UserFeignClient {

    @GetMapping
    public ResponseEntity<List<User>> list();

    @GetMapping("/{id}")
    public ResponseEntity<User> detail(@PathVariable Long id);
}
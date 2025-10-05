package com.orlando.springcloud.msvc_clients.service.impl;

import java.util.List;
import java.util.Optional;
import java.util.Random;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.orlando.springcloud.msvc_clients.client.UserFeignClient;
import com.orlando.springcloud.msvc_clients.model.Client;
import com.orlando.springcloud.msvc_clients.service.ClientService;

@Service
public class ClientServiceImpl implements ClientService {

    @Autowired
    private UserFeignClient userFeignClient;

    @Override
    public List<Client> findAll() {
       return userFeignClient.list().getBody().stream().map(user ->{
        return new Client(user, new Random().nextInt(10));
       }).collect(Collectors.toList());
    }

    @Override
    public Optional<Client> findById(Long id) {
       return  Optional.of(new Client(userFeignClient.detail(id).getBody(), new Random().nextInt(10)));
    }

}

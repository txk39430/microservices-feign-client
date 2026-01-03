package com.user.external.services;

import com.user.entity.Contact;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name="CONTACT-SERVICE",url="${contact.service.url}")
public interface ContactService {

    @GetMapping("/contact/user/{userId}")
    List<Contact> getContacts(@PathVariable("userId") Long userId);
}

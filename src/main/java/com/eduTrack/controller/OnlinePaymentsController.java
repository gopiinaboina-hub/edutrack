package com.eduTrack.controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;

@RestController
@CrossOrigin(origins = "*")
@SecurityRequirement(name = "bearer-key")
@RequestMapping("/onlinePayments")
public class OnlinePaymentsController {

}

package com.chieffu.pocker.controller;

import com.chieffu.pocker.Pocker;
import com.chieffu.pocker.baccarat.Baccarat;
import com.chieffu.pocker.baccarat.BaccaratBetType;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
public class HelpController {

    @GetMapping("/")
    public String home() {
        return "baccarat-api-doc";
    }

    @GetMapping("/help")
    public String cardExplanation() {
        return "card-explanation";
    }

    @GetMapping("/baccarat/api-doc")
    public String baccaratApiDoc() {
        return "baccarat-api-doc";
    }

}
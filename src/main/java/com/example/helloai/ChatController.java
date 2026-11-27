package com.example.helloai;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.RestController;

@RestController 

public class ChatController {

    // 웹클라이언트가 스프링 웹서버에 요청하면 
    // 스프링 스프링웹서버 ===> 스프링 AI 서버에 요청
    // 스프링AI클라이언트 ===> LmStudio 추론서버
    // chatClient는 멤버변수
    private final ChatClient chatClient;

    // chatClient를 초기화 하는 생성자 필요
    // 표준 규약이 있음
    // Spring AI가 준비한 ChatClient.builder() 를 이용
    public ChatController(ChatClient.Builder chatBuilder) {
        this.chatClient = chatClientBuilder.build();
    }
}

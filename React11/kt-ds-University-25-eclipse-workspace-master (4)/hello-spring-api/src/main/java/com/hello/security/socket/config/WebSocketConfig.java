package com.hello.security.socket.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.simp.config.MessageBrokerRegistry;
import org.springframework.web.socket.config.annotation.EnableWebSocketMessageBroker;
import org.springframework.web.socket.config.annotation.StompEndpointRegistry;
import org.springframework.web.socket.config.annotation.WebSocketMessageBrokerConfigurer;

/**
 * WebSocket Endpoint 설정
 */
@Configuration
@EnableWebSocketMessageBroker
public class WebSocketConfig implements WebSocketMessageBrokerConfigurer{

   /**
    * STOMP End Point
    * Simple Text Oriented Messaging Protocol
    * 간단한 텍스트 메세지 전송을 위한 프로토콜
    */
   @Override
   public void registerStompEndpoints(StompEndpointRegistry registry) {
      registry
         .addEndpoint("/ws") // websocket 접속 URL (ws: //localhost:8080/ws)
         .setAllowedOrigins("*"); // websocket에 접근 가능한 Origin
   }
   
   /**
    * STOMP는 메세지 구독/ 발행하며 데이터를 주고 받는다
    */
   @Override
   public void configureMessageBroker(MessageBrokerRegistry registry) {
      // 다른 사용자가 보내는 메세지를 구독하는 엔드포인트
      registry.enableSimpleBroker("/sub"); // subscript
      // 다른 사용자에게 메세지를 보내는 엔드포인트
      registry.setApplicationDestinationPrefixes("/pub"); // publish
   
   }
}

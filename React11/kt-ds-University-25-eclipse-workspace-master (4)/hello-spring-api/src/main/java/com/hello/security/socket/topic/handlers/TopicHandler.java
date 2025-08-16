package com.hello.security.socket.topic.handlers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.hello.common.util.AuthUtil;
import com.hello.member.vo.MembersVO;
import com.hello.security.socket.topic.Message;
import com.hello.security.socket.topic.Topic;
import com.hello.security.socket.topic.TopicList;

@RestController
public class TopicHandler {
   
   private TopicList topicList;
   
   
   // 클라리언트에게 데이터를 전송하는 객체
   @Autowired
   private SimpMessagingTemplate messagingTemplate;
   
   public TopicHandler() {
      this.topicList = new TopicList();
   }
   
   
   @PreAuthorize("isAuthenticated()")
   @GetMapping("/topics")
   public TopicList getTopics() {
      return this.topicList;
   }
   
   @PreAuthorize("isAuthenticated()")
   @GetMapping("/topics/{topicId}")
   public Topic getTopic(@PathVariable int topicId ) {
      return this.topicList.getTopic(topicId);
   }
   
   
   @PreAuthorize("isAuthenticated()")
   @PostMapping("/topic")
   public Topic makeTopic(@RequestBody Topic topic) {
      MembersVO membersVO = AuthUtil.getMember();
      topic.addUser(membersVO);
      this.topicList.addTopic(topic);
      messagingTemplate.convertAndSend("/sub/topics", this.topicList);
      return topic;
   }
   
   
   @PreAuthorize("isAuthenticated()")
   @PutMapping("/topic/{topicId}")
   public Topic joinTopic(@PathVariable int topicId) {
      MembersVO membersVO = AuthUtil.getMember();
      Topic topic = this.topicList.getTopic(topicId);
      topic.addUser(membersVO);
      return topic;
   }
   
   @PreAuthorize("isAuthenticated()")
   @DeleteMapping("/topic/{topicId}")
   public Topic removeTopic(@PathVariable int topicId) {
      Topic topic = this.topicList.getTopic(topicId);
      this.topicList.removeTopic(topicId);
      messagingTemplate.convertAndSend("/sub/topics", this.topicList);
      return topic;
   }
   
   @MessageMapping("/message")
   public Message exchangeMessage(@RequestBody Message message) {
      Topic topic = this.topicList.getTopic(message.getTopicId());
      if (topic != null) {
         // React가 Message를 구분지을 수 있는 유일한 값 할당
         message.setMessageId(System.currentTimeMillis());
         
         // 다른 열결된 클라이언트에게 메세지를 송신한다.
         // sub/topic/{topicId}
         
         messagingTemplate.convertAndSend("/sub/topic/" + message.getTopicId(), message);
         
         // 서버로 메세지를 보낸 사용자에게 응답 정보를 송신한다.
         return message;
      }
      return null;
   }
}


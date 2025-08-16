package com.hello.security.socket.topic;


/**
 * Step 3. WebSocket Message 객체 생성. 이 메세지로 데이터를 방행하고 구독한다.
 */
public class Message {
   
   private long messageId;
   private int topicId;
   
   // 메시지를 보낸 사용자의 이메일 (인증정보)
   private String email;
   
   // 메세지를 보낸 사용자의 이름 (인증정보)
   private String name;
   
   // 메세지 내용
   private String message;

   
   
   
   public long getMessageId() {
      return messageId;
   }

   public void setMessageId(long messageId) {
      this.messageId = messageId;
   }

   public int getTopicId() {
      return topicId;
   }

   public void setTopicId(int topicId) {
      this.topicId = topicId;
   }

   public String getEmail() {
      return email;
   }

   public void setEmail(String email) {
      this.email = email;
   }

   public String getName() {
      return name;
   }

   public void setName(String name) {
      this.name = name;
   }

   public String getMessage() {
      return message;
   }

   public void setMessage(String message) {
      this.message = message;
   }
   

}

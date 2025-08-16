package com.hello.security.socket.topic;


import java.util.ArrayList;
import java.util.List;

import com.hello.member.vo.MembersVO;

public class Topic {
   
   private int topicId;
   private String topicName;
   private List<MembersVO> users;
   private List<Message> latestMessages;
   
   public Topic(String topicName, MembersVO membersVO) {
	   this.topicName = topicName;
	   this.users = new ArrayList<>();
	   this.addUser(membersVO);
	   this.latestMessages=new ArrayList<>();
   }
      
   public void addUser(MembersVO member) {
      if(member != null) {
         this.users.removeIf(mem-> mem.getEmail().equals(member.getEmail()));
         this.users.add(member);
      }
   }
   public void removeUser(String email) {
	   this.users.removeIf(member-> member.getEmail().equals(email));
   }
   public void addMessage(Message message) {
	   this.latestMessages.add(message);
	   while(this.latestMessages.size()>100) {
		   this.latestMessages.remove(0);
	   }
   }

public int getTopicId() {
	return topicId;
}

public void setTopicId(int topicId) {
	this.topicId = topicId;
}

public String getTopicName() {
	return topicName;
}

public void setTopicName(String topicName) {
	this.topicName = topicName;
}

public List<MembersVO> getUsers() {
	return users;
}

public void setUsers(List<MembersVO> users) {
	this.users = users;
}

public List<Message> getLatestMessages() {
	return latestMessages;
}

public void setLatestMessages(List<Message> latestMessages) {
	this.latestMessages = latestMessages;
}
   

}

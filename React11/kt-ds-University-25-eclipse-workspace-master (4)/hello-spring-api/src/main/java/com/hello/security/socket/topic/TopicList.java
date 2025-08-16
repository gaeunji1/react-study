package com.hello.security.socket.topic;

import java.util.ArrayList;
import java.util.List;

public class TopicList {
	private List<Topic> topics;
	
	public TopicList() {
		this.topics = new ArrayList<>();
	}

	public void addTopic(Topic topic) {
		topic.setTopicId(this.topics.size()+1);
		this.topics.add(topic);
	}
	
	public void removeTopic(int topicId) {
		this.topics.removeIf(topic->topic.equals(topicId));
	}
	
	public Topic getTopic(int topicId) {
		return this.topics.stream().filter(t -> t.getTopicId() == topicId).findFirst().orElse(null);
	}

	public List<Topic> getTopics() {
		return topics;
	}

	public void setTopics(List<Topic> topics) {
		this.topics = topics;
	}
	
}

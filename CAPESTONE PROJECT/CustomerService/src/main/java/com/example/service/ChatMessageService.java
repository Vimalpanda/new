package com.example.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.entity.ChatMessage;
import com.example.repository.ChatMessageRepository;

@Service
public class ChatMessageService {
	
	@Autowired
	private ChatMessageRepository chatRepo;
	
	public ChatMessage saveMessage(Long customerId, String sender, String content) {
	    ChatMessage chat = new ChatMessage();
	    chat.setCustomerId(customerId);
	    chat.setSender(sender);
	    chat.setMessage(content);
	    chat.setTimestamp(java.time.LocalDateTime.now());
	    return chatRepo.save(chat);
	}

	// 2. Get Conversation
	public List<ChatMessage> getMessages(Long customerId) {
	    return chatRepo.findByCustomerIdOrderByTimestampAsc(customerId);
	}

}

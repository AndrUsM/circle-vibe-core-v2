package com.circle_vibe_core.app.message.service;

import org.springframework.stereotype.Service;

import com.circle_vibe_core.app.message.dto.CreateMessageInputDto;
import com.circle_vibe_core.app.message.dto.MessageReferenceMetaInputDto;
import com.circle_vibe_core.app.message.dto.UpdateMessageInputDto;
import com.circle_vibe_core.app.message.entity.Message;
import com.circle_vibe_core.app.message.enums.MessageStatus;
import com.circle_vibe_core.app.message.repository.MessageBaseRepository;

@Service
public class MessageBaseService {
	private final MessageBaseRepository messageBaseRepository;
	private final MessageCreateService messageCreateService;
	private final MessageUpdateService messageUpdateService;

	public MessageBaseService(MessageBaseRepository messageBaseRepository, MessageCreateService messageCreateService,
			MessageUpdateService messageUpdateService) {
		this.messageBaseRepository = messageBaseRepository;
		this.messageCreateService = messageCreateService;
		this.messageUpdateService = messageUpdateService;
	}

	public Message getById(Long id) {
		return this.getById(id);
	}

	public Message create(CreateMessageInputDto inputDto) {
		Message createdUser = this.messageCreateService.getCreatedMessage(inputDto);
		return this.messageBaseRepository.create(createdUser);
	}

	public int deleteById(Long messageId) {
		return this.messageBaseRepository.deleteById(messageId);
	}

	public Message update(UpdateMessageInputDto inputDto) {
		Message updatedMessage = this.messageUpdateService.getUpdatedMessage(inputDto);
		return this.messageBaseRepository.update(updatedMessage);
	}

	public Message updateStatus(Long messageId, MessageStatus status) {
		this.messageBaseRepository.updateStatus(messageId, status);
		return this.getById(messageId);
	}

	public Message updateMeta(Long messageId, MessageReferenceMetaInputDto inputDto) {
		this.messageBaseRepository.updateMeta(messageId, inputDto);
		return this.getById(messageId);
	}
}

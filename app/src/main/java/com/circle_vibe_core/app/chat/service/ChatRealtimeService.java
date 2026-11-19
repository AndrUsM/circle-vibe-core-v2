package com.circle_vibe_core.app.chat.service;

import org.springframework.stereotype.Service;

import com.circle_vibe_core.app.message.dto.CreateMessageInputDto;
import com.circle_vibe_core.app.message.entity.Message;
import com.circle_vibe_core.app.message.service.MessageBaseService;
import com.circle_vibe_core.app.realtime.dto.RealtimeEvent;
import com.circle_vibe_core.app.realtime.enums.RealtimeEventType;
import com.circle_vibe_core.app.realtime.service.EventPublisherService;

@Service
public class ChatRealtimeService {
	private final MessageBaseService messageBaseService;
	private final EventPublisherService eventPublisher;

	public ChatRealtimeService(MessageBaseService messageBaseService,
			EventPublisherService eventPublisher) {
		this.messageBaseService = messageBaseService;
		this.eventPublisher = eventPublisher;
	}

	public Message sendMessage(
			CreateMessageInputDto inputDto,
			Long userId) {

		Long conversatioId = inputDto.referenceMeta.chatId;
		Message response = this.messageBaseService.create(inputDto);

		eventPublisher.publishToTopic(
				"/topic/conversations/" + conversatioId,
				RealtimeEvent.of(
						RealtimeEventType.MESSAGE_CREATED,
						response));

		return response;
	}
}

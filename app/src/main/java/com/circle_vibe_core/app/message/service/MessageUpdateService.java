package com.circle_vibe_core.app.message.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.circle_vibe_core.app.message.dto.UpdateMessageInputDto;
import com.circle_vibe_core.app.message.dto.MessageReferenceMetaInputDto;
import com.circle_vibe_core.app.message.dto.MessageVisibilityRulesInputDto;
import com.circle_vibe_core.app.message.entity.Message;
import com.circle_vibe_core.app.message.entity.MessageReferenceMeta;
import com.circle_vibe_core.app.message.entity.MessageVisibilityRules;

@Service
public class MessageUpdateService {
	public Message getUpdatedMessage(UpdateMessageInputDto messageDto) {
		Message message = new Message();
		MessageReferenceMeta messageReferenceMeta = this.toMessageReferenceMeta(messageDto.referenceMeta);

		message.setContent(messageDto.content);
		message.setStatus(messageDto.status);
		message.setUploadingProgress(Optional.ofNullable(messageDto.uploadingProgress).orElse(null));
		message.setReferenceMeta(messageReferenceMeta);
		message.setUserId(messageDto.userId);
		message.setFileIds(
				messageDto.fileIds != null
						? new ArrayList<Long>(messageDto.fileIds)
						: new ArrayList<Long>());
		message.setRemoved(false);
		message.setUpdatedAt(LocalDateTime.now());

		return message;
	}

	public MessageReferenceMeta toMessageReferenceMeta(MessageReferenceMetaInputDto inputDto) {
		MessageReferenceMeta messageReferenceMeta = new MessageReferenceMeta();
		messageReferenceMeta.setThreadId(inputDto.threadId);
		messageReferenceMeta.setChildThreadId(inputDto.childThreadId);
		messageReferenceMeta.setChatId(inputDto.chatId);

		return messageReferenceMeta;
	}

	public MessageVisibilityRules toMessageVisibilityRules(MessageVisibilityRulesInputDto inputDto) {
		MessageVisibilityRules messageVisibilityRules = new MessageVisibilityRules();
		messageVisibilityRules
				.setAllowedUserIds(inputDto.allowedUserIds != null ? inputDto.allowedUserIds : new ArrayList<Long>());
		messageVisibilityRules
				.setRestrictedUserIds(
						inputDto.restrictedUserIds != null ? inputDto.restrictedUserIds : new ArrayList<Long>());
		messageVisibilityRules.setEnabled(Optional.ofNullable(inputDto.enabled).orElse(false));
		messageVisibilityRules.setHidden(Optional.ofNullable(inputDto.hidden).orElse(true));

		return messageVisibilityRules;
	}
}

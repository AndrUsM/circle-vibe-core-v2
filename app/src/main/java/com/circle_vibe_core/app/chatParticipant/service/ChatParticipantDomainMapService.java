package com.circle_vibe_core.app.chatParticipant.service;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.circle_vibe_core.app.chatParticipant.dto.ChatParticipantOutputDto;
import com.circle_vibe_core.app.chatParticipant.entity.ChatParticipant;
import com.circle_vibe_core.app.user.dto.UserShortOutputDto;

@Service
public class ChatParticipantDomainMapService {
	public ChatParticipantOutputDto toChatParticipant(ChatParticipant chatParticipant, UserShortOutputDto user) {
		ChatParticipantOutputDto outputDto = new ChatParticipantOutputDto();

		outputDto.setId(chatParticipant.getId());
		outputDto.setRole(chatParticipant.getRole());
		outputDto.setIsMuted(Optional.ofNullable(chatParticipant.getIsMuted()).orElse(false));
		outputDto.setUser(user);

		return outputDto;
	}
}

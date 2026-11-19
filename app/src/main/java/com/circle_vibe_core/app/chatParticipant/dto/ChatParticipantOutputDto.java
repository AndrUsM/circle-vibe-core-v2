package com.circle_vibe_core.app.chatParticipant.dto;

import com.circle_vibe_core.app.chatParticipant.enums.ChatParticipantRole;
import com.circle_vibe_core.app.user.dto.UserShortOutputDto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ChatParticipantOutputDto {
	private long id;
	private ChatParticipantRole role;
	private Boolean isMuted;
	private UserShortOutputDto user;
}

package com.circle_vibe_core.app.chatParticipant.controller;

import org.springframework.web.bind.annotation.RestController;

import com.circle_vibe_core.app.chatParticipant.dto.ChatParticipantFilterParams;
import com.circle_vibe_core.app.chatParticipant.dto.ChatParticipantOutputDto;
import com.circle_vibe_core.app.chatParticipant.service.ChatParticipantQueryService;
import com.circle_vibe_core.app.shared.dtos.PaginationParamsDto;

import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@RestController
@RequestMapping("/chat-participant")
public class ChatParticipantController {
	private final ChatParticipantQueryService chatParticipantQueryService;

	public ChatParticipantController(ChatParticipantQueryService chatParticipantQueryService) {
		this.chatParticipantQueryService = chatParticipantQueryService;
	}

	@GetMapping("/list-paginated")
	public Page<ChatParticipantOutputDto> getPaginated(@RequestParam PaginationParamsDto paginationDto,
			@RequestParam ChatParticipantFilterParams params) {
		return this.chatParticipantQueryService.getAllPaginated(paginationDto, params);
	}
}
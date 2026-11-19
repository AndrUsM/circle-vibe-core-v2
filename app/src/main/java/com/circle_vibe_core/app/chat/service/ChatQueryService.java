package com.circle_vibe_core.app.chat.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import com.circle_vibe_core.app.chat.dto.ChatOutputDto;
import com.circle_vibe_core.app.chat.entity.Chat;
import com.circle_vibe_core.app.chat.params.ChatFilterParams;
import com.circle_vibe_core.app.chat.repository.ChatQueryRepository;
import com.circle_vibe_core.app.shared.dtos.PaginationParamsDto;

@Service
public class ChatQueryService {
	private final ChatDomainMapService chatDomainMapService;
	private final ChatQueryRepository chatQueryRepository;

	public ChatQueryService(ChatQueryRepository chatQueryRepository, ChatDomainMapService chatDomainMapService) {
		this.chatQueryRepository = chatQueryRepository;
		this.chatDomainMapService = chatDomainMapService;
	}

	public Chat getById(Long id) {
		return this.chatQueryRepository.getById(id);
	}

	public List<ChatOutputDto> getAll(ChatFilterParams params) {
		List<Chat> list = this.chatQueryRepository.getAll(params);
		return list.stream().map(this::toChatOutput).toList();
	}

	public Page<ChatOutputDto> getAllPaginated(PaginationParamsDto paginationDto, ChatFilterParams params) {
		Page<Chat> paginated = this.chatQueryRepository.getAllPaginated(paginationDto, params);
		return paginated.map(this::toChatOutput);
	}

	private ChatOutputDto toChatOutput(Chat chat) {
		return this.chatDomainMapService.toChat(chat);
	}
}

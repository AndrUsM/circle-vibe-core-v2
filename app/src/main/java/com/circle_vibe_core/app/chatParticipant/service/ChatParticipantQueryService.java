package com.circle_vibe_core.app.chatParticipant.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import com.circle_vibe_core.app.chatParticipant.dto.ChatParticipantFilterParams;
import com.circle_vibe_core.app.chatParticipant.dto.ChatParticipantOutputDto;
import com.circle_vibe_core.app.chatParticipant.entity.ChatParticipant;
import com.circle_vibe_core.app.chatParticipant.repository.ChatParticipantQueryRepository;
import com.circle_vibe_core.app.chatParticipant.repository.ChatParticipantRepository;
import com.circle_vibe_core.app.shared.dtos.PaginationParamsDto;
import com.circle_vibe_core.app.user.dto.UserShortOutputDto;
import com.circle_vibe_core.app.user.service.UserDomainMapService;

import jakarta.transaction.Transactional;

@Service
public class ChatParticipantQueryService {
	private ChatParticipantQueryRepository chatParticipantQueryRepository;
	private ChatParticipantRepository chatParticipantRepository;
	private ChatParticipantDomainMapService chatParticipantDomainMapService;
	private UserDomainMapService userDomainMapService;

	public ChatParticipantQueryService(ChatParticipantQueryRepository chatParticipantQueryRepository,
			ChatParticipantRepository chatParticipantRepository,
			ChatParticipantDomainMapService chatParticipantDomainMapService,
			UserDomainMapService userDomainMapService) {
		this.chatParticipantQueryRepository = chatParticipantQueryRepository;
		this.chatParticipantRepository = chatParticipantRepository;
		this.chatParticipantDomainMapService = chatParticipantDomainMapService;
		this.userDomainMapService = userDomainMapService;
	}

	@Transactional
	public List<ChatParticipantOutputDto> getAll(ChatParticipantFilterParams params) {
		return this.chatParticipantQueryRepository.getAll(params).stream().map(this::toChatParticipantOutput).toList();
	}

	@Transactional
	public Page<ChatParticipantOutputDto> getAllPaginated(PaginationParamsDto paginationDto,
			ChatParticipantFilterParams params) {
		Page<ChatParticipant> paginatedParticipants = this.chatParticipantQueryRepository.getAllPaginated(paginationDto,
				params);

		return paginatedParticipants.map(this::toChatParticipantOutput);
	}

	@Transactional
	public ChatParticipant get(Long id) {
		return this.chatParticipantRepository.getReferenceById(id);
	}

	private ChatParticipantOutputDto toChatParticipantOutput(
			ChatParticipant participant) {
		UserShortOutputDto userShortOutputDto = this.userDomainMapService.toShortUser(participant.getUser());

		return this.chatParticipantDomainMapService.toChatParticipant(
				participant,
				userShortOutputDto);
	}
}

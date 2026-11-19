package com.circle_vibe_core.app.user.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserShortOutputDto {
    private long id;
    private String name;
    private UserLocationOutputDto location;
    private UserAvatarOutputDto avatar;
	private UserContactsOutputDto userContacts;
    private UserStatusesOutputDto userStatuses;
	private UserRolesOutputDto userRole;
}
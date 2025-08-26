package com.pawlanet.api.users.eventlistner;

import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import lombok.extern.slf4j.Slf4j;

@Component
@Slf4j
public class NewUseEventListener {

	@EventListener
	public void handleNewUserEvent(NewUserEvent id) {
		log.info("Welcome user {}!", id.getId());
	}

}

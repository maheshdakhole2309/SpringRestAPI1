package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.Actor;
import com.example.demo.repo.IActorRepo;

@Service("serviceactor")
public class ActorServiceImpl  implements IActorService{

	@Autowired
	private IActorRepo actorRepo;
	
	@Override
	public String registerActor(Actor actor) {
		Actor actor2=actorRepo.save(actor);
		return "actor is registred woth id :"+actor2.getActorid();
	}

}

package service;

import java.util.List;

import entity.entityDetails;

public interface serviceDetails 
{
	public String save(entityDetails ed);
	public List<entityDetails> getDetails();
	
}


package com.nt.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.ExampleMatcher;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.stereotype.Service;

import com.nt.Entity.Dictionary;
import com.nt.dto.DictionaryDto;
import com.nt.repo.DictionaryRepo;

@Service
public class DictionaryServiceImpl implements IDictionaryService
{
	@Autowired
private DictionaryRepo dictionaryRepo;
	
	@Override
	public String insertWord(DictionaryDto dto)
	{
		  Dictionary entity = new Dictionary();
		  String word = dto.getWord();
		  String meaning = dto.getMeaning();
		    entity.setWord(word);
		    entity.setMeaning(meaning);
		    Long id = dictionaryRepo.save(entity).getId();
		
		return "Word is saved with id value::"+id;
	}

	@Override
	public List<Dictionary> findbyword(String word) {
	    return dictionaryRepo.findByword(word);
	}

	@Override
	public List<Dictionary> showProductByExampleObj(DictionaryDto dictionaryDto,
	        boolean ascOrder, String prop) {
	    Sort sort = Sort.by(ascOrder ? Sort.Direction.ASC : Sort.Direction.DESC, prop);

	    
	    ExampleMatcher matcher = ExampleMatcher.matching()
	            .withIgnoreCase()
	            .withIgnoreNullValues()
	            .withStringMatcher(ExampleMatcher.StringMatcher.CONTAINING);

	  
	    Dictionary dictionary = convertToEntity(dictionaryDto);
	    Example<Dictionary> example = Example.of(dictionary, matcher);

	    return dictionaryRepo.findAll(example, sort);
	}

	
	private Dictionary convertToEntity(DictionaryDto dto) {
	    Dictionary entity = new Dictionary();	   
	    entity.setWord(dto.getWord());
	    entity.setMeaning(dto.getMeaning());
	    return entity;
	}
}


	



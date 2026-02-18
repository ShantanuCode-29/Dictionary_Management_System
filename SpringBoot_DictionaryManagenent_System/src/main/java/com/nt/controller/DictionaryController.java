package com.nt.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.nt.Entity.Dictionary;
import com.nt.dto.DictionaryDto;
import com.nt.service.IDictionaryService;

@RestController
@RequestMapping("/dictionary")
public class DictionaryController 
{
	@Autowired
	private IDictionaryService service;

	  @PostMapping("/add")
	    public ResponseEntity<String> insertWord(@RequestBody DictionaryDto dto) {
	        String insertWord = service.insertWord(dto);
	        return ResponseEntity.ok(insertWord);
	    }
	
	    @GetMapping("/word")
	    public ResponseEntity<List<Dictionary>> fetchByWord(@RequestParam String word) {
	        List<Dictionary> findbyword = service.findbyword(word);
	        return ResponseEntity.ok(findbyword);
	    }
	    

	    @GetMapping("/search")
	    public ResponseEntity<List<Dictionary>> searchDictionary(
	            @RequestParam(required = false) String word,
	            @RequestParam(required = false) String meaning,
	            @RequestParam(defaultValue = "true") boolean ascOrder,
	            @RequestParam(defaultValue = "id") String prop) {
	        DictionaryDto dictionaryDto = new DictionaryDto();
	        dictionaryDto.setWord(word);
	        dictionaryDto.setMeaning(meaning);

	        List<Dictionary> list = service.showProductByExampleObj(dictionaryDto, ascOrder, prop);
	        return ResponseEntity.ok(list);
	    }

	    }



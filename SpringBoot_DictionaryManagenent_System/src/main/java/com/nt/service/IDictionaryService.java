package com.nt.service;

import java.util.List;

import com.nt.Entity.Dictionary;
import com.nt.dto.DictionaryDto;

public interface IDictionaryService 
{
public String insertWord(DictionaryDto dto);
public List<Dictionary>findbyword(String word);
public List<Dictionary> showProductByExampleObj(DictionaryDto dictionary,
        boolean ascOrder, String prop);
}

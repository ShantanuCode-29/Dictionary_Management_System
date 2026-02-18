package com.nt.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nt.Entity.Dictionary;
import com.nt.dto.DictionaryDto;
import java.util.List;


public interface DictionaryRepo extends JpaRepository<Dictionary, Long>
{
public  List<Dictionary> findByword(String word);
}

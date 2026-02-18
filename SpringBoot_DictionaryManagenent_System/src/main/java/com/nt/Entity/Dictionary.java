package com.nt.Entity;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.Setter;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
public class Dictionary
{
	@Id
	@SequenceGenerator(name="dic_gen", sequenceName = "dic_seq",initialValue = 100,allocationSize = 2)
	@GeneratedValue(generator = "dic_gen",strategy = GenerationType.SEQUENCE)
private Long id;
	@Column(length = 30)
private String word;
	@Column(length = 30)
private String meaning;
		
}

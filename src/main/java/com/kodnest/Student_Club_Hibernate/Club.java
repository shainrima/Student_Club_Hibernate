package com.kodnest.Student_Club_Hibernate;

import java.util.Set;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;

@Entity
@Table(name="club")
public class Club {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int id;
	
	@Column
	private String club_name;
	
	@ManyToMany(mappedBy ="clubs")
	private Set<Student> students;
	
	public Club() {
		// TODO Auto-generated constructor stub
	}

	public Club(String club_name) {
		super();
		this.club_name = club_name;
	}

	public Club(String club_name, Set<Student> students) {
		super();
		this.club_name = club_name;
		this.students = students;
	}

	public Club(int id, String club_name, Set<Student> students) {
		super();
		this.id = id;
		this.club_name = club_name;
		this.students = students;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getClub_name() {
		return club_name;
	}

	public void setClub_name(String club_name) {
		this.club_name = club_name;
	}

	public Set<Student> getStudents() {
		return students;
	}

	public void setStudents(Set<Student> students) {
		this.students = students;
	}
}

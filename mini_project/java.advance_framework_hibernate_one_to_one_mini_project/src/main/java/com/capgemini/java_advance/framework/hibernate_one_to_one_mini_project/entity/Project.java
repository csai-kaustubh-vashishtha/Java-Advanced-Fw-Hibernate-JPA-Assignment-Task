package com.capgemini.java_advance.framework.hibernate_one_to_one_mini_project.entity;



import jakarta.persistence.*;

@Entity
public class Project {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String title;

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

	public void setId(int id) {
		this.id = id;
	}
}

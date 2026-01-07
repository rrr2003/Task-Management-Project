package com.TaskManageMentProject.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.TaskManageMentProject.Entity.Epic;

public interface EpicRepository extends JpaRepository<Epic,Long> {

}

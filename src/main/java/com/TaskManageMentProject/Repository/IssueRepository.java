package com.TaskManageMentProject.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.TaskManageMentProject.Entity.Issue;
import com.TaskManageMentProject.Enum.IssueStatus;

@Repository
public interface IssueRepository extends JpaRepository<Issue,Long> {
	//IssueKey
	//SprintId
	//AsigneeEmail
	//Status of the issue   //By using these, We are gonna made our IssueRepository
	
	Optional<Issue>findByIssueKey(String issueKey);
	List<Issue>findByAsigneeEmail(String asigneeEmail);
	List<Issue>findBySprintId(Long sprintId);
	List<Issue>findByIssueStatus(IssueStatus issueStatus);

}

package com.TaskManageMentProject.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.TaskManageMentProject.Entity.IssueComment;

public interface IssueCommentRepository extends JpaRepository<IssueComment,Long>{
	List<IssueComment>findByIssueIdOrderByCreatedAt(Long issueId);

}

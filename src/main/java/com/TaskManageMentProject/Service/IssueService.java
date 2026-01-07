package com.TaskManageMentProject.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.TaskManageMentProject.DTO.IssueDTO;
import com.TaskManageMentProject.Entity.Issue;
import com.TaskManageMentProject.Enum.IssuePriority;
import com.TaskManageMentProject.Enum.IssueStatus;
import com.TaskManageMentProject.Repository.EpicRepository;
import com.TaskManageMentProject.Repository.IssueCommentRepository;
import com.TaskManageMentProject.Repository.IssueRepository;
import com.TaskManageMentProject.Repository.SprintRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class IssueService {
	@Autowired
	private IssueRepository issueRepo;
	
	@Autowired
	private IssueCommentRepository issuecommentRepo;
	
	@Autowired
	private SprintRepository sprintRepo;
	
	@Autowired
	private EpicRepository epicRepo;
	
	private String generatedKey(Long id) {
		return "PROJECT-"+id;
	}
	
	@Transactional
	public IssueDTO createIssue(IssueDTO dto) {
		
		Issue issue=new Issue();
		
		issue.setIssueTitle(dto.getIssueTitle());
		issue.setIssueType(dto.getIssueType());
		//issue.setIssueKey(dto.getIssueKey());
		issue.setIssueKey("PROJECT"+issue.getId());
		issue.setAsigneeEmail(dto.getAsigneeEmail());
		issue.setReporterEmail(dto.getReporterEmail());
		issue.setCreatedAt(dto.getCreatedAt());
		issue.setDescription(dto.getDescription());
		//issue.setPriority(dto.getIssuePriority());
		issue.setPriority(IssuePriority.LOW);
		//issue.setStatus(dto.getIssueStatus());
		issue.setStatus(IssueStatus.OPEN);
		issue.setSprintId(dto.getSprintId());
		issue.setEpicId(dto.getEpicId());
		issue.setUpdateAt(dto.getUpdateAt());
		issue.setDueDate(dto.getDueDate());
		
		if(dto.getEpicId()!=null) {
			epicRepo.findById(dto.getEpicId().orElseThrow(()-> new RuntimeException("Epic not found")));
			issue.setEpicId(dto.getEpicId());
		}
		if(dto.getSprintId()!=null){
				epicRepo.findById(dto.getSprintId().orElseThrow(()-> new RuntimeException("Sprint not found")));
				issue.setSprintId(dto.getSprintId());
			}
		issueRepo.save(issue);
		
		return toDTO(issue);
		
		
	}
	private IssueDTO toDTO(Issue issue) {
		IssueDTO dto=new IssueDTO();
		dto.setIssueTitle(issue.getIssueTitle());
		dto.setDescription(issue.getDescription());
		dto.setCreatedAt(issue.getCreatedAt());
		dto.setIssueKey(issue.getIssueKey());
		dto.setIssuePriority(issue.getPriority());
		dto.setIssueStatus(issue.getStatus());
		dto.setIssueType(issue.getIssueType());
		dto.setAsigneeEmail(issue.getAsigneeEmail());
		dto.setReporterEmail(issue.getReporterEmail());
		dto.setUpdateAt(issue.getUpdateAt());
		dto.setEpicId(issue.getEpicId());
		dto.setSprintId(issue.getSprintId());
		
		return dto;
	}
	

}

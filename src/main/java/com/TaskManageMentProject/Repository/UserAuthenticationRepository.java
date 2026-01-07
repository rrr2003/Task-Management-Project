package com.TaskManageMentProject.Repository;


import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.TaskManageMentProject.Entity.UserAuthentication;

@Repository
public interface UserAuthenticationRepository extends JpaRepository<UserAuthentication,Long> {

	// Optional keyword is required for eliminating Null-exception,i.e, if user does not exist then to avoid Null exception, this Optional is used
	Optional<UserAuthentication>FindByUserOfficialEmail(String userOfficialEmail);
}

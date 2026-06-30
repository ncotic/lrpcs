package dev.ncotic.lrpcs.repository;

import dev.ncotic.lrpcs.entity.User;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends CrudRepository<User, Long> {

    User getByUsername(String username);

    User findByUserId(Long userId);

}

package com.demo.usermanagement.user;

import org.springframework.data.repository.CrudRepository;

public interface UserRepository extends CrudRepository<User, Integer> {
    // Integer because the ID field is of type Integer
    // CTRL + click on "CrudRepository" above to see the inherited methods

    // Added for delete method
    public Long countById(Integer id);
}

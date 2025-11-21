package com.beeknowledge.core.user.search.filter.repository;

import com.beeknowledge.entity.Post;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import org.springframework.stereotype.Repository;


@Repository
public interface SearchPostRepository extends JpaRepository<Post, String>, JpaSpecificationExecutor<Post> {

}

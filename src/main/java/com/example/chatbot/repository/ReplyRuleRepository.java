package com.example.chatbot.repository;

import com.example.chatbot.entity.ReplyRule;
import org.jspecify.annotations.NullMarked;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@NullMarked
@Repository
public interface ReplyRuleRepository extends JpaRepository<ReplyRule, Long> {

    Optional<ReplyRule> findByKeyword(String keyword);
}

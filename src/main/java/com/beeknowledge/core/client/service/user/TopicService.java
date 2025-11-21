package com.beeknowledge.core.client.service.user;

import com.beeknowledge.exception.ResourceNotFoundException;
import com.beeknowledge.entity.Tag;
import com.beeknowledge.entity.User;
import com.beeknowledge.entity.UserTag;
import com.beeknowledge.repository.TagRepository;
import com.beeknowledge.repository.UserRepository;
import com.beeknowledge.repository.UserTagRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class TopicService {

    private final UserRepository userRepository;
    private final TagRepository tagRepository;
    private final UserTagRepository userTagRepository;

    @Transactional
    public void saveUserTopics(UUID userId, List<Integer> tagIds) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User", "id", userId));

        userTagRepository.deleteByUserId(userId);

        List<UserTag> userTags = new ArrayList<>();
        for (Integer tagId : tagIds) {
            Tag tag = tagRepository.findById(tagId)
                    .orElseThrow(() -> new ResourceNotFoundException("Tag", "id", tagId));
            UserTag userTag = UserTag.builder()
                    .user(user)
                    .tag(tag)
                    .build();
            userTags.add(userTag);
        }

        userTagRepository.saveAll(userTags);
    }

    @Transactional(readOnly = true)
    public List<Tag> getUserTopics(UUID userId) {
        List<UserTag> userTags = userTagRepository.findByUserId(userId);
        return userTags.stream()
                .map(UserTag::getTag)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<Tag> getAllAvailableTags() {
        return tagRepository.findAll();
    }

    @Transactional
    public void addTopicToUser(UUID userId, Integer tagId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User", "id", userId));

        Tag tag = tagRepository.findById(tagId)
                .orElseThrow(() -> new ResourceNotFoundException("Tag", "id", tagId));

        if (userTagRepository.existsByUserIdAndTagId(userId, tagId)) return;

        UserTag userTag = UserTag.builder()
                .user(user)
                .tag(tag)
                .build();

        userTagRepository.save(userTag);
    }

    @Transactional
    public void removeTopicFromUser(UUID userId, Integer tagId) {
        userTagRepository.deleteByUserIdAndTagId(userId, tagId);
    }
}

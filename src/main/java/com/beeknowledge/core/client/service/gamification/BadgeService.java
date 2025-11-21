package com.beeknowledge.core.client.service.gamification;

import com.beeknowledge.repository.BadgeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service

public class BadgeService {
    @Autowired private BadgeRepository badgeRepository;
}

package com.springbank.persistence.mapper;

import com.springbank.domain.entity.User;
import com.springbank.domain.vo.Money;
import com.springbank.persistence.entity.UserJpaEntity;
import org.springframework.stereotype.Component;


@Component
public class UserPersistenceMapper {
    public UserJpaEntity toEntity(User user) {
        if(user == null) {
            return null;
        }

        UserJpaEntity entity = new UserJpaEntity();
        entity.setId(user.getId());
        entity.setUsername(user.getUsername());
        entity.setEmail(user.getEmail());
        entity.setPasswordHash(user.getPasswordHash());

        var balance = user.getBalance();
        entity.setBalanceInCents(balance.cents());

        entity.setCreatedAt(user.getCreatedAt());
        entity.setUpdatedAt(user.getUpdatedAt());

        return entity;
    }

    public User toDomain(UserJpaEntity entity) {
        if (entity == null) {
            return null;
        }

        var balance = Money.ofCents(entity.getBalanceInCents());

        return new User(
            entity.getId(),
            entity.getUsername(),
            entity.getEmail(),
            entity.getPasswordHash(),
            balance,
            entity.getCreatedAt(),
            entity.getUpdatedAt()
        );
    }
}

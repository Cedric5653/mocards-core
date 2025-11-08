package org.burkina.carnet.sante.repository;

import org.burkina.carnet.sante.entity.OrderSetMember;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface OrderSetMemberRepository extends JpaRepository<OrderSetMember, Integer> {
    Optional<OrderSetMember> findByUuid(String uuid);
    List<OrderSetMember> findByOrderSet_OrderSetId(Integer orderSetId);
    List<OrderSetMember> findByRetiredFalse();
}


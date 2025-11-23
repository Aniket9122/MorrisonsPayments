package com.morrisons.payments.repository;

import com.morrisons.payments.entity.Storeitems;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StoritemsRepository extends JpaRepository<Storeitems,Integer> {
}

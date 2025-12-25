package com.nareshit.repo;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.nareshit.entity.Orders;

public interface OrderModuleRepo extends JpaRepository<Orders, Long> {

    @Query("""
           SELECT o
           FROM Orders o
           WHERE o.custId = :customerId
             AND o.createdDate > :since
           """)
    List<Orders> findAnyLastWeekOrder(@Param("customerId") Long customerId,
                                      @Param("since") LocalDateTime since);
}

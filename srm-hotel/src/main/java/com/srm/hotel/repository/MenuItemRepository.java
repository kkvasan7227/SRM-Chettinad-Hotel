package com.srm.hotel.repository;

import com.srm.hotel.model.MenuItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface MenuItemRepository extends JpaRepository<MenuItem, Long> {

    // Get all available items for today's menu
    List<MenuItem> findByAvailableTrue();

    // Get by category (e.g. "Biriyani")
    List<MenuItem> findByAvailableTrueAndCategory(String category);

    // Get by type (veg/nonveg)
    List<MenuItem> findByAvailableTrueAndType(String type);
}

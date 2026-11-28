package lk.ijse.cloudrelationaldatabasesimplementation.repository;

import lk.ijse.cloudrelationaldatabasesimplementation.entity.Item;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * ========================================================
 * Author  : Shamodha Sahan
 * GitHub  : https://github.com/shamodhas
 * Website : https://shamodha.com
 * ========================================================
 * Date    : 11/28/2026 4:40 PM
 * Project : cloud-relational-databases-implementation
 * ========================================================
 */

public interface ItemRepository extends JpaRepository<Item, Long> {
}

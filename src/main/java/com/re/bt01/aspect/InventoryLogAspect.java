package com.re.bt01.aspect;

import com.re.bt01.entity.InventoryLog;
import com.re.bt01.repository.InventoryLogRepository;
import lombok.RequiredArgsConstructor;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Aspect
@Component
@RequiredArgsConstructor
public class InventoryLogAspect {

    private final InventoryLogRepository inventoryLogRepository;

    @AfterReturning("""
        execution(* com.re.bt01.service.ProductService.stockIn(..))
        && args(sku, quantity, username, role)
    """)
    public void logStockIn(String sku, Integer quantity, String username, String role) {
        saveLog(username, "STOCK_IN", sku, quantity);
    }

    @AfterReturning("""
        execution(* com.re.bt01.service.ProductService.stockOut(..))
        && args(sku, quantity, username, role)
    """)
    public void logStockOut(String sku, Integer quantity, String username, String role) {
        saveLog(username, "STOCK_OUT", sku, quantity);
    }

    private void saveLog(String username, String action, String sku, Integer quantity) {
        InventoryLog log = new InventoryLog();
        log.setTimestamp(LocalDateTime.now());
        log.setUsername(username);
        log.setAction(action);
        log.setDetail(
                "User: " + username +
                        " performed " + action +
                        " successfully. SKU: " + sku +
                        ". Quantity changed: " + quantity
        );

        inventoryLogRepository.save(log);
    }
}

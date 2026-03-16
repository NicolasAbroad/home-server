package com.nicolas_abroad.HomeServer.stock;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
@RequestMapping("/stock")
public class StockController {

    private StockService stockService;

    @PostMapping()
    public StockDTO createStock(@RequestBody StockDTO stockDTO) {
        return stockService.createStock(stockDTO);
    }

    @GetMapping("/{stockName}")
    public StockDTO getStock(@PathVariable String stockName) {
        return stockService.getStock(stockName);
    }

    @PutMapping()
    public StockDTO updateStock(@RequestBody StockDTO stockDTO) {
        return stockService.updateStock(stockDTO);
    }

}

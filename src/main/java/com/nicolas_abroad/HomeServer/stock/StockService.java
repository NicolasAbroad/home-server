package com.nicolas_abroad.HomeServer.stock;

import com.nicolas_abroad.HomeServer.common.HomeException;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Objects;

@Service
@AllArgsConstructor
public class StockService {

    private StockDAO stockDAO;

    public StockDTO createStock(StockDTO stockDTO) {
        if (stockExists(stockDTO.getName())) {
            throw new HomeException("already_existing_stock");
        }

        Stock stock = map(stockDTO);
        LocalDateTime now = LocalDateTime.now();
        stock.setCreationTimestamp(now);
        stock.setModificationTimestamp(now);
        stock = stockDAO.save(stock);

        return map(stock);
    }

    public StockDTO getStock(String stockName) {
        if (!stockExists(stockName)) {
            throw new HomeException("non existent_stock");
        }

        Stock stock = stockDAO.findByName(stockName);
        return map(stock);
    }

    public StockDTO updateStock(StockDTO stockDTO) {
        if (!stockExists(stockDTO.getName())) {
            throw new HomeException("non existent_stock");
        }

        Stock stock = stockDAO.findByName(stockDTO.getName());
        if (!Objects.equals(stock.getAvailable(), stockDTO.getAvailable())) {
            stock.setAvailable(stockDTO.getAvailable());
            stock.setModificationTimestamp(LocalDateTime.now());
            stock = stockDAO.save(stock);
        }

        return map(stock);
    }

    private Stock map(StockDTO stockDTO) {
        Stock stock = new Stock();
        stock.setId(stockDTO.getId());
        stock.setName(stockDTO.getName());
        stock.setAvailable(stockDTO.getAvailable());
        stock.setCreationTimestamp(stockDTO.getCreationTimestamp());
        stock.setModificationTimestamp(stockDTO.getModificationTimestamp());
        return stock;
    }

    private StockDTO map(Stock stock) {
        StockDTO stockDTO = new StockDTO();
        stockDTO.setId(stock.getId());
        stockDTO.setName(stock.getName());
        stockDTO.setAvailable(stock.getAvailable());
        stockDTO.setCreationTimestamp(stock.getCreationTimestamp());
        stockDTO.setModificationTimestamp(stock.getModificationTimestamp());
        return stockDTO;
    }

    private boolean stockExists(String stockName) {
        return stockDAO.countByName(stockName) > 0;
    }

}

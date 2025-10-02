package com.chieffu.pocker.controller;

import com.chieffu.pocker.Pocker;
import com.chieffu.pocker.baccarat.Baccarat;
import com.chieffu.pocker.baccarat.BaccaratBetType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/baccarat")
public class BaccaratController {
    
    @GetMapping("/bet-types")
    public Map<String, Object> getAllBetTypes() {
        Map<String, Object> result = new LinkedHashMap<>();
        for (BaccaratBetType betType : BaccaratBetType.values()) {
            Map<String, Object> betInfo = new HashMap<>();
            betInfo.put("cnName", betType.cnName);
            betInfo.put("rates", betType.rate);
            result.put(betType.name(), betInfo);
        }
        return result;
    }
    
    @PostMapping("/exp")
    public Map<String, Double> getExpectations(@RequestBody Map<String, Object> request) {
        // 解析已出现的牌
        Map<String, Integer> openCardsCount = (Map<String, Integer>) request.get("openCards");
        
        // 解析自定义赔率
        List<String> types = (List<String>) request.get("types");
        
        // 初始化百家乐游戏
        Baccarat baccarat = new Baccarat();
        
        // 移除已出现的牌
        if (openCardsCount != null) {
            for (Map.Entry<String, Integer> entry : openCardsCount.entrySet()) {
                Integer cardValue = Integer.valueOf(entry.getKey());
                Pocker pocker = Pocker.fromCard(cardValue);
                for (int i = 0; i < entry.getValue(); i++) {
                    baccarat.removePocker(pocker);
                }
            }
        }
        
        // 计算各投注类型的期望值
        Map<String, Double> results = new LinkedHashMap<>();
        
        for (String betTypeName : types) {
            BaccaratBetType betType = BaccaratBetType.from(betTypeName);
            if(betType == null) {
                continue;
            }
            // 使用默认赔率
            double expectation = calculateExpectation(baccarat, betType);
            results.put(betType.name(), expectation);
        }
        
        return results;
    }
    
    private double calculateExpectation(Baccarat baccarat, BaccaratBetType betType) {
        switch (betType) {
            case SuperLucky7:
                return baccarat.expSuperLucky7();
            case Big:
                return baccarat.expBig();
            case Small:
                return baccarat.expSmall();
            case BankerNatural:
                return baccarat.expBankerNature();
            case PlayerNatural:
                return baccarat.expPlayerNature();

            case Natural:
                return baccarat.expNatural();
            case PlayerPair:
                return baccarat.expPlayerPair();
            case BankerPair:
                return baccarat.expBankerPair();
            case PerfectPair:
                return baccarat.expPerfectPair();

            case BigTiger:
                return baccarat.expBigTiger();
            case SmallTiger:
                return baccarat.expSmallTiger();
            case TigerTie:
                return baccarat.expTigerTie();
            case TigerPair:
                return baccarat.expTigerPair();
            case Player:
                return baccarat.expPlayer();
            case Banker:
                return baccarat.expBanker();
            case Tie:
                return baccarat.expTie();

            case BankerDragonBonus:
                return baccarat.expBankerDragonBonus();
            case PlayerDragonBonus:
                return baccarat.expPlayerDragonBonus();

            case Lucky6:
                return baccarat.expLucky6();
            case Lucky7:
                return baccarat.expLucky7();
            case Dragon7:
                return baccarat.expDragon7();
            case Pandas8:
                return baccarat.expPandas8();
            case DragonTigerFight:
                return baccarat.expDragonTigerFight();
            default:
                return 0.0;
        }
    }

}
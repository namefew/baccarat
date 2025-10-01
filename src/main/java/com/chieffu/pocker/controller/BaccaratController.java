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
            betInfo.put("name", betType.name());
            betInfo.put("cnName", betType.cnName);
            betInfo.put("rates", betType.rate);
            result.put(betType.name(), betInfo);
        }
        return result;
    }
    
    @PostMapping("/custom-exp")
    public Map<String, Double> getCustomExpectations(@RequestBody Map<String, Object> request) {
        // 解析已出现的牌
        Map<String, Integer> openCardsCount = (Map<String, Integer>) request.get("openCards");
        
        // 解析自定义赔率
        List<Map<String, Object>> customBets = (List<Map<String, Object>>) request.get("bets");
        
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
        
        for (Map<String, Object> bet : customBets) {
            String betTypeName = (String) bet.get("type");
            List<Double> customRates = (List<Double>) bet.get("rates");
            String displayName = (String) bet.get("name");
            
            BaccaratBetType betType = BaccaratBetType.valueOf(betTypeName);
            
            // 临时修改赔率
            if (customRates != null && !customRates.isEmpty()) {
                // 注意：这里我们不直接修改rate数组，而是根据赔率计算期望值
                double expectation = calculateExpectationWithCustomRate(baccarat, betType, customRates);
                results.put(displayName != null ? displayName : betTypeName, expectation);
            } else {
                // 使用默认赔率
                double expectation = calculateExpectation(baccarat, betType);
                results.put(displayName != null ? displayName : betTypeName, expectation);
            }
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
            case PlayerPair:
            case BankerPair:
                return baccarat.expPlayerPair();
            default:
                return 0.0;
        }
    }
    
    private double calculateExpectationWithCustomRate(Baccarat baccarat, BaccaratBetType betType, List<Double> customRates) {
        // 获取原始期望值
        double originalExp = calculateExpectation(baccarat, betType);
        
        // 获取原始赔率（简化处理，取第一个赔率）
        double originalRate = betType.rate.length > 0 ? betType.rate[0] : 1.0;
        
        // 获取自定义赔率（简化处理，取第一个赔率）
        double customRate = customRates.size() > 0 ? customRates.get(0) : originalRate;
        
        // 根据赔率调整期望值
        // 期望值 = 赢的概率 * 赔率
        // 赢的概率 = 原始期望值 / 原始赔率
        // 新期望值 = 赢的概率 * 自定义赔率
        double winProbability = originalExp / (originalRate + 1);
        return winProbability * (customRate + 1);
    }

    @PostMapping("/wm/exp-by-list")
    public Map<String, Double> getBaccaratExpectations(@RequestBody List<Integer> openCards){
        Baccarat baccarat = new Baccarat();
        for(Integer card: openCards){
            baccarat.removePocker(Pocker.fromCard( card));
        }
        Map<String,Double> results = new LinkedHashMap<>();

        results.put(BaccaratBetType.SuperLucky7.cnName, baccarat.expSuperLucky7());

        results.put(BaccaratBetType.Big.cnName, baccarat.expBig());
        results.put(BaccaratBetType.Small.cnName, baccarat.expSmall());

        double expBankerNature = baccarat.expBankerNature();
        results.put(BaccaratBetType.BankerNatural.cnName, expBankerNature);
        results.put(BaccaratBetType.PlayerNatural.cnName, expBankerNature);

        double expPlayerPair = baccarat.expPlayerPair();
        results.put(BaccaratBetType.PlayerPair.cnName, expPlayerPair);
        results.put(BaccaratBetType.BankerPair.cnName, expPlayerPair);

        return results;
    }
    
    @PostMapping("/wm/exp-by-count")
    public Map<String, Double> getBaccaratExpectations1(@RequestBody Map<Integer,Integer> openCardsCount){
        Baccarat baccarat = new Baccarat();
        for(Map.Entry<Integer,Integer> entry: openCardsCount.entrySet()){
            Pocker pocker = Pocker.fromCard(entry.getKey());
            for(int i=0;i<entry.getValue();i++) {
                baccarat.removePocker(pocker);
            }
        }
        Map<String,Double> results = new LinkedHashMap<>();

        results.put(BaccaratBetType.SuperLucky7.cnName, baccarat.expSuperLucky7());

        results.put(BaccaratBetType.Big.cnName, baccarat.expBig());
        results.put(BaccaratBetType.Small.cnName, baccarat.expSmall());

        double expBankerNature = baccarat.expBankerNature();
        results.put(BaccaratBetType.BankerNatural.cnName, expBankerNature);
        results.put(BaccaratBetType.PlayerNatural.cnName, expBankerNature);

        double expPlayerPair = baccarat.expPlayerPair();
        results.put(BaccaratBetType.PlayerPair.cnName, expPlayerPair);
        results.put(BaccaratBetType.BankerPair.cnName, expPlayerPair);

        return results;
    }
}
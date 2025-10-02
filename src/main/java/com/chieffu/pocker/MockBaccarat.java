package com.chieffu.pocker;

import com.chieffu.pocker.baccarat.Baccarat;
import com.chieffu.pocker.baccarat.BaccaratBetType;
import com.chieffu.pocker.baccarat.MockContext;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.*;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import static com.chieffu.pocker.Ma.p;

public class MockBaccarat {

    private static final Logger log = LoggerFactory.getLogger(MockBaccarat.class);

    public static MockContext mock(int shift, double gate) {
        Baccarat baccarat = new Baccarat();
        List<Pocker> pks = Pocker.randomPocker(8);
        int round = 0;
        List<Pocker> pz = new ArrayList<>();
        List<Pocker> px = new ArrayList<>();
        MockContext total = new MockContext("总");
        MockContext longBaoContext = new MockContext("闲龙宝");
        MockContext smallContext = new MockContext("小");
        MockContext tieContext = new MockContext("和");
        MockContext superTieContext = new MockContext("超和");
        MockContext bankerContext = new MockContext("庄");
        MockContext playerContext = new MockContext("闲");
        MockContext big6 = new MockContext("大老虎");
        MockContext small6 = new MockContext("小老虎");
        MockContext bigDragon7 = new MockContext("大龙");
        MockContext smallDragon7 = new MockContext("小龙");
        MockContext dragon7 = new MockContext("龙7");
        MockContext pandas8 = new MockContext("熊8");
        MockContext lucky6Context = new MockContext("幸运6");
        MockContext lucky7Context = new MockContext("幸运7");
        MockContext superLucky7Context = new MockContext("超级幸运7");
        MockContext lipaiContext = new MockContext("例牌");
        MockContext anyPairContext = new MockContext("超级对");
        MockContext pairContext = new MockContext("对子");
        MockContext tigerPairContext = new MockContext("老虎对");
        MockContext purePairContext = new MockContext("完美对子");
        int cut =  (int)(Math.random()*(150-80)+80);
        while (pks.size()>cut&&round<65) {
            round++;

            px.add(pks.remove(pks.size() - 1));
            px.add(pks.remove(pks.size() - 1));
            pz.add(pks.remove(pks.size() - 1));
            pz.add(pks.remove(pks.size() - 1));

            int x2 = (px.get(0).getBaccaratDot() + px.get(1).getBaccaratDot()) % 10;
            int z2 = (pz.get(0).getBaccaratDot() + pz.get(1).getBaccaratDot()) % 10;
            if (x2 == 8 || x2 == 9 || z2 == 8 || z2 == 9 || ((x2 == 6 || x2 == 7) && (z2 == 6 || z2 == 7))) {

            } else if (x2 <= 5) {
                px.add(pks.remove(pks.size() - 1));
                int i3 = px.get(2).getBaccaratDot();
                if (z2 <= 2 || (z2 == 3 && i3 != 8) || (z2 == 4 && i3 != 0 && i3 != 1 && i3 != 8 && i3 != 9) || (z2 == 5 && i3 != 0 && i3 != 1 && i3 != 2 && i3 != 3 && i3 != 8 && i3 != 9) || (z2 == 6 && (i3 == 6 || i3 == 7))) {
                    pz.add(pks.remove(pks.size() - 1));
                }
            } else {
                pz.add(pks.remove(pks.size() - 1));
            }
//            mockXlongBao(shift,baccarat,round,pz,px,longBaoContext,gate);
//            mockPlayer(shift,baccarat,round,pz,px,playerContext,gate);
//            mockBanker(shift,baccarat,round,pz,px,bankerContext,gate);
//            mockSuperHe(shift, baccarat, round, pz, px, superTieContext, gate);
//            mockSmall(shift, baccarat, round, pz, px, smallContext, 1.01,10);
//            mockHe(shift, baccarat, round, pz, px, tieContext, gate);
            mockSmallTiger(shift, baccarat, round, pz, px, small6,gate);
//            mockBigTiger(shift, baccarat, round, pz, px, big6,gate);
//            mockBigDragon7(shift, baccarat, round, pz, px, bigDragon7,gate);
//            mockSmallDragon7(shift, baccarat, round, pz, px, smallDragon7,gate);
//            mockDragon7(shift, baccarat, round, pz, px, dragon7,gate);
//            mockPandas8(shift, baccarat, round, pz, px, pandas8,gate);
//            mockLucky7(shift, baccarat, round, pz, px, lucky7Context,gate);
//            mockSuperLucky7(shift, baccarat, round, pz, px, superLucky7Context,gate);
//            mockLucky6(shift, baccarat, round, pz, px, lucky6Context,gate);
//            mockZXLipai(shift, baccarat, round, pz, px, lipaiContext,1.01,10);
//            mockLipai(shift, baccarat, round, pz, px, lipaiContext,gate);
//            mockSuperPair(shift, baccarat, round, pz, px, anyPairContext,1);
//            mockZXPair(shift, baccarat, round, pz, px, pairContext,gate);
//            mockTigerPair(shift, baccarat, round, pz, px, tigerPairContext,gate);
//            mockpurePair0(shift, baccarat, round, pz, px, purePairContext,gate);
//            if(round>60) {
//                double rRB = baccarat.rBlankEqualsRed();
//                log.info("{} 轮红黑相同概率 {}  {}", round, rRB, rRB * 3.99);
//            }
            baccarat.removePocker(px);
            baccarat.removePocker(pz);
            px.clear();
            pz.clear();
        }
        total.merge(longBaoContext);
        total.merge(bankerContext);
        total.merge(playerContext);
        total.merge(smallContext);
        total.merge(tieContext);
        total.merge(superTieContext);
        total.merge(dragon7);
        total.merge(bigDragon7);
        total.merge(smallDragon7);
        total.merge(pandas8);
        total.merge(small6);
        total.merge(big6);
        total.merge(lucky6Context);
        total.merge(lucky7Context);
        total.merge(superLucky7Context);
        total.merge(lipaiContext);
        total.merge(purePairContext);
        total.merge(anyPairContext);
        total.merge(pairContext);
        total.merge(tigerPairContext);
        return total;
    }

    private static boolean  mockXlongBao(int shift, Baccarat baccarat, int round, List<Pocker> pz, List<Pocker> px, MockContext longbaoContext, double gate) {
        if(round>60)return false;
        double exp = baccarat.expPlayerDragonBonus();
        if (exp >= gate) {
            int px3 = px.stream().mapToInt(Pocker::getBaccaratDot).reduce((a, b) -> (a + b)%10).getAsInt();
            int pz3 = pz.stream().mapToInt(Pocker::getBaccaratDot).reduce((a, b) -> (a + b)%10).getAsInt();
            double result = 0;
            if (px.size() == 2 && pz.size() == 2) {
                if (px3 == 9 || px3 == 8) {
                    if (px3 > pz3) {
                        result = 1.0D;
                    }else if(px3<pz3){
                        result = -1.0D;
                    }
                }else {
                    result = -1.0;
                }
            } else {
                int k = px3 - pz3;
                if (k <= 3) {
                   result = -1;
                } else {
                    result  += BaccaratBetType.PlayerDragonBonus.rate[9 - k] ;
                }
            }
            longbaoContext.addCount();
            longbaoContext.addResult(result);
            log.info("第{}靴第{}局压{}:{} ---- cnt: {} min: {} max: {}  result: {}   结果 {}  {} - {} "
                    , shift, round,longbaoContext.getName(),String.format("%.4f",exp), longbaoContext.getCount()
                    , String.format("%.2f",longbaoContext.getMinWin()), String.format("%.2f",longbaoContext.getMaxWin()), String.format("%.2f",longbaoContext.getResult()),String.format("%.2f",result), px.toString(),  pz.toString());

            return true;
        }
        return false;
    }
    private static boolean  mockPlayer(int shift, Baccarat baccarat, int round, List<Pocker> pz, List<Pocker> px, MockContext xContext, double gate) {
//        if(round>60)return false;
        double exp = baccarat.rXWin()*2+baccarat.rTie();
        if(exp>=gate) {
            double result = 0;
            int x3 = px.stream().map(Pocker::getBaccaratDot).reduce((a, b) -> (a + b)%10).get();
            int z3 = pz.stream().map(Pocker::getBaccaratDot).reduce((a, b) -> (a + b)%10).get();
            if(x3>z3){
                result +=BaccaratBetType.Player.rate[0];
            }else if(x3<z3){
                result -=1;
            }
            xContext.addCount();
            xContext.addResult(result);
            log.info("第{}靴第{}局压{}:{} ---- cnt: {} min: {} max: {}  result: {}   结果 {}  {} - {} "
                    , shift, round,xContext.getName(),String.format("%.4f",exp), xContext.getCount()
                    , String.format("%.2f",xContext.getMinWin()), String.format("%.2f",xContext.getMaxWin()), String.format("%.2f",xContext.getResult()),String.format("%.2f",result), px.toString(),  pz.toString());
            return true;
        }
        return false;
    }
    private static boolean  mockBanker(int shift, Baccarat baccarat, int round, List<Pocker> pz, List<Pocker> px, MockContext xContext, double gate) {
//        if(round>60)return false;
//        double rSmall6 = baccarat.rZSmall6();
//        double rBig6 = baccarat.rZBig6();
//        double rzWin = baccarat.rZWin();
//        double exp = 2*rzWin - 0.5*(rSmall6 + rBig6) + baccarat.rHe();
        double exp = baccarat.rZWin()*(1+BaccaratBetType.Banker.rate[0])+baccarat.rTie();
        if(exp>=gate) {
            double result = 0;
            int x3 = px.stream().map(Pocker::getBaccaratDot).reduce((a, b) -> (a + b)%10).get();
            int z3 = pz.stream().map(Pocker::getBaccaratDot).reduce((a, b) -> (a + b)%10).get();
            if(z3>x3){
                if(z3==6){
                    result +=0.5;
                }else{
                    result +=1;
                }
            }else if(z3<x3){
                result -=1;
            }
            xContext.addCount();
            xContext.addResult(result);
            log.info("第{}靴第{}局压{}:{} ---- cnt: {} min: {} max: {}  result: {}   结果 {}  {} - {} "
                    , shift, round,xContext.getName(),String.format("%.4f",exp), xContext.getCount()
                    , String.format("%.2f",xContext.getMinWin()), String.format("%.2f",xContext.getMaxWin()), String.format("%.2f",xContext.getResult()),String.format("%.2f",result), px.toString(),  pz.toString());
            return true;
        }
        return false;
    }

    public static MockContext mockLongHu(int shift,double gate) {
        Baccarat baccarat = new Baccarat();
        List<Pocker> pks = Pocker.randomPocker(8);
        int round = 0;
        MockContext total = new MockContext("总");
        MockContext redContext = new MockContext("红");
        MockContext blackContext = new MockContext("黑");
        MockContext oddsContext = new MockContext("单");
        MockContext evenContext = new MockContext("双");
        while (round<60) {
            round++;
            Pocker px = pks.remove(pks.size() - 1);
            Pocker pz = pks.remove(pks.size()-1);

            if(baccarat.rOdds()*1.75>gate){
                oddsContext.addCount(2);
                double r = 0;
                if(px.getNum()%2==1){
                    r+=0.75;
                }else{
                    r-=1;
                }
                if(pz.getNum()%2==1){
                    r+=0.75;
                }else{
                    r-=1;
                }
                oddsContext.addResult(r);
            }else if(baccarat.rEven()*2.05>gate){
                evenContext.addCount(2);
                double r = 0;
                if(px.getNum()%2==0){
                    r+=1.05;
                }else{
                    r-=1;
                }
                if(pz.getNum()%2==0){
                    r+=1.05;
                }else{
                    r-=1;
                }
                evenContext.addResult(r);
            }
            if(baccarat.rRed()*1.9>gate){
                redContext.addCount(2);
                double r = 0;
                if(px.getSuit()== SuitEnum.HEART||px.getSuit()==SuitEnum.DIAMOND){
                    r+=0.9;
                }else{
                    r-=1;
                }
                if(pz.getSuit()==SuitEnum.HEART||pz.getSuit()==SuitEnum.DIAMOND){
                    r+=0.9;
                }else {
                    r-=1;
                }
                redContext.addResult(r);
            }else if(baccarat.rBlack()*1.9>gate){
                blackContext.addCount(2);
                double r = 0;
                if(px.getSuit()== SuitEnum.SPADE||px.getSuit()==SuitEnum.CLUB){
                    r+=0.9;
                }else{
                    r-=1;
                }
                if(pz.getSuit()== SuitEnum.SPADE||pz.getSuit()==SuitEnum.CLUB){
                    r+=0.9;
                }else {
                    r-=1;
                }
                blackContext.addResult(r);
            }

            baccarat.removePocker(px);
            baccarat.removePocker(pz);

        }
        total.merge(redContext);
        total.merge(blackContext);
        total.merge(oddsContext);
        total.merge(evenContext);
        return total;
    }
    private static boolean mockSmall(int shift, Baccarat bj, int round, List<Pocker> pz, List<Pocker> px, MockContext xContext,double gate,double times) {
        if(round>30)return false;
        double expXWin = bj.rSmall()*2.5;
        if(expXWin>=gate) {
            double result = -1;
            if(px.size()==2&&pz.size()==2){
                result +=2.5;
            }
            xContext.addCount(times);
            xContext.addResult(result*times);
            log.info("第{}靴第{}局压{}:{} ---- cnt: {} min: {} max: {}  result: {}   结果 {}  {} - {} "
                    , shift, round,xContext.getName(),String.format("%.4f",expXWin), xContext.getCount()
                    , String.format("%.2f",xContext.getMinWin()), String.format("%.2f",xContext.getMaxWin()), String.format("%.2f",xContext.getResult()),String.format("%.2f",result), px.toString(),  pz.toString());
            return true;
        }else if((expXWin=(1-bj.rSmall())*1.5)>=gate){
            double result = -1;
            if(px.size()==3||pz.size()==3){
                result +=1.5;
            }
            xContext.addCount();
            xContext.addResult(result);
            log.info("第{}靴第{}局压{}:{} ---- cnt: {} min: {} max: {}  result: {}   结果 {}  {} - {} "
                    , shift, round,'大',String.format("%.4f",expXWin), xContext.getCount()
                    , String.format("%.2f",xContext.getMinWin()), String.format("%.2f",xContext.getMaxWin()), String.format("%.2f",xContext.getResult()),String.format("%.2f",result), px.toString(),  pz.toString());
            return true;
        }
        return false;
    }
    private static boolean mockHe(int shift, Baccarat bj, int round, List<Pocker> pz, List<Pocker> px, MockContext xContext,double gate) {
        double expXWin = bj.rTie()*9;
        if(expXWin>=gate) {
            int x = px.stream().mapToInt(Pocker::getBaccaratDot).reduce((a,b)->(a+b)%10).getAsInt();
            int z = pz.stream().mapToInt(Pocker::getBaccaratDot).reduce((a,b)->(a+b)%10).getAsInt();
            double result = -1;
            if(x==z){
                result = 8;
            }
            xContext.addCount();
            xContext.addResult(result);
            log.info("第{}靴第{}局压{}:{} ---- cnt: {} min: {} max: {}  result: {}   结果 {}  {} - {} "
                    , shift, round,xContext.getName(),String.format("%.4f",expXWin), xContext.getCount()
                    , String.format("%.2f",xContext.getMinWin()), String.format("%.2f",xContext.getMaxWin()), String.format("%.2f",xContext.getResult()),String.format("%.2f",result), px.toString(),  pz.toString());
            return true;
        }
        return false;
    }
    private static boolean mockSuperHe(int shift, Baccarat bj, int round, List<Pocker> pz, List<Pocker> px, MockContext xContext,double gate) {
        if(round>30)return false;
        double[] superHe = new double[]{150, 215, 220, 200, 120, 110, 45, 45, 80, 80};//Playtech赔率
        double[] rHe = new double[10];
        double[] exps = new double[10];
        for(int i=0;i<10;i++){
            rHe[i] = bj.rSuperTie(i);
            exps[i] = rHe[i]*superHe[i]+rHe[i];
        }
        if(Arrays.stream(exps).filter(exp-> exp>=gate).anyMatch(exp->exp>=gate)){
            for(int i=0;i<10;i++) {
                if(exps[i]<gate)continue;
                double exp=exps[i];
                int x = px.stream().mapToInt(Pocker::getBaccaratDot).reduce((a, b) -> (a + b) % 10).getAsInt();
                int z = pz.stream().mapToInt(Pocker::getBaccaratDot).reduce((a, b) -> (a + b) % 10).getAsInt();
                double result = -1;
                if (x == z && i==x) {
                    result = superHe[i];
                }
                xContext.addCount();
                xContext.addResult(result);
                log.info("第{}靴第{}局压{}{}:{} ---- cnt: {} min: {} max: {}  result: {}   结果 {}  {} - {} "
                        , shift, round, xContext.getName(),i, String.format("%.4f", exp), xContext.getCount()
                        , String.format("%.2f", xContext.getMinWin()), String.format("%.2f", xContext.getMaxWin()), String.format("%.2f", xContext.getResult()), String.format("%.2f", result), px.toString(), pz.toString());
            }
            return true;
        }
        return false;
    }
    private static boolean mockBigTiger(int shift, Baccarat bj, int round, List<Pocker> pz, List<Pocker> px, MockContext xContext,double gate) {
        if(round>50)return false;
        double exp = bj.rZBig6()*51;
        if(exp>=gate) {
            double result = -1;
            int px2 = px.stream().map(Pocker::getBaccaratDot).reduce((a,b)->(a+b)%10).get();
            int pz2 = pz.stream().map(Pocker::getBaccaratDot).reduce((a,b)->(a+b)%10).get();
            if(pz2==6&&px2<6){
                if(pz.size()==3){
                    result =50;
                }
            }
            xContext.addCount();
            xContext.addResult(result);
            log.info("第{}靴第{}局压{}:{} ---- cnt: {} min: {} max: {}  result: {}   结果 {}  {} - {} "
                    , shift, round,xContext.getName(),String.format("%.4f",exp), xContext.getCount()
                    , String.format("%.2f",xContext.getMinWin()), String.format("%.2f",xContext.getMaxWin()), String.format("%.2f",xContext.getResult()),String.format("%.2f",result), px.toString(),  pz.toString());
            return true;
        }
        return false;
    }
    private static boolean mockDragon7(int shift, Baccarat bj, int round, List<Pocker> pz, List<Pocker> px, MockContext xContext,double gate) {
        if(round>30)return false;
        double exp = bj.rDragon7()*41;
        if(exp>=gate) {
            double result = -1;
            int px2 = px.stream().map(Pocker::getBaccaratDot).reduce((a,b)->(a+b)%10).get();
            int pz2 = pz.stream().map(Pocker::getBaccaratDot).reduce((a,b)->(a+b)%10).get();
            if(pz2==7&&px2<pz2){
                if(pz.size()==3){
                    result +=40;
                }
            }
            xContext.addCount();
            xContext.addResult(result);
            log.info("第{}靴第{}局压{}:{} ---- cnt: {} min: {} max: {}  result: {}   结果 {}  {} - {} "
                    , shift, round,xContext.getName(),String.format("%.4f",exp), xContext.getCount()
                    , String.format("%.2f",xContext.getMinWin()), String.format("%.2f",xContext.getMaxWin()), String.format("%.2f",xContext.getResult()),String.format("%.2f",result), px.toString(),  pz.toString());
            return true;
        }
        return false;
    }
    private static boolean mockBigDragon7(int shift, Baccarat bj, int round, List<Pocker> pz, List<Pocker> px, MockContext bigDragonContext,double gate) {
        if(round>50)return false;
        double exp = bj.expBigDragon();
        if(exp>=gate) {
            double result = -1;
            int px2 = px.stream().map(Pocker::getBaccaratDot).reduce((a,b)->(a+b)%10).get();
            int pz2 = pz.stream().map(Pocker::getBaccaratDot).reduce((a,b)->(a+b)%10).get();
            if(px2==7&&px2>pz2){
                if(px.size()==3){
                    result =30;
                }
            }
            bigDragonContext.addCount();
            bigDragonContext.addResult(result);
            log.info("第{}靴第{}局压{}:{} ---- cnt: {} min: {} max: {}  result: {}   结果 {}  {} - {} "
                    , shift, round,bigDragonContext.getName(),String.format("%.4f",exp), bigDragonContext.getCount()
                    , String.format("%.2f",bigDragonContext.getMinWin()), String.format("%.2f",bigDragonContext.getMaxWin()), String.format("%.2f",bigDragonContext.getResult()),String.format("%.2f",result), px.toString(),  pz.toString());
            return true;
        }
        return false;
    }
    private static boolean mockSmallDragon7(int shift, Baccarat bj, int round, List<Pocker> pz, List<Pocker> px, MockContext smallDragonContext,double gate) {
        if(round>50)return false;
        double exp = bj.expSmallDragon();
        if(exp>=gate) {
            double result = -1;
            int px2 = px.stream().map(Pocker::getBaccaratDot).reduce((a,b)->(a+b)%10).get();
            int pz2 = pz.stream().map(Pocker::getBaccaratDot).reduce((a,b)->(a+b)%10).get();
            if(px2==7&&px2>pz2){
                if(pz.size()==2){
                    result =14;
                }
            }
            smallDragonContext.addCount();
            smallDragonContext.addResult(result);
            log.info("第{}靴第{}局压{}:{} ---- cnt: {} min: {} max: {}  result: {}   结果 {}  {} - {} "
                    , shift, round,smallDragonContext.getName(),String.format("%.4f",exp), smallDragonContext.getCount()
                    , String.format("%.2f",smallDragonContext.getMinWin()), String.format("%.2f",smallDragonContext.getMaxWin()), String.format("%.2f",smallDragonContext.getResult()),String.format("%.2f",result), px.toString(),  pz.toString());
            return true;
        }
        return false;
    }
    private static boolean mockPandas8(int shift, Baccarat bj, int round, List<Pocker> pz, List<Pocker> px, MockContext xContext,double gate) {
        if(round>30)return false;
        double exp = bj.rPandas8()*26;
        if(exp>=gate) {
            double result = -1;
            int x = px.stream().map(Pocker::getBaccaratDot).reduce((a,b)->(a+b)%10).get();
            int z = pz.stream().map(Pocker::getBaccaratDot).reduce((a,b)->(a+b)%10).get();
            if(x==8&&x>z){
                if(px.size()==3){
                    result +=25;
                }
            }
            xContext.addCount();
            xContext.addResult(result);
            log.info("第{}靴第{}局压{}:{} ---- cnt: {} min: {} max: {}  result: {}   结果 {}  {} - {} "
                    , shift, round,xContext.getName(),String.format("%.4f",exp), xContext.getCount()
                    , String.format("%.2f",xContext.getMinWin()), String.format("%.2f",xContext.getMaxWin()), String.format("%.2f",xContext.getResult()),String.format("%.2f",result), px.toString(),  pz.toString());
            return true;
        }
        return false;
    }
    private static boolean mockSmallTiger(int shift, Baccarat bj, int round, List<Pocker> pz, List<Pocker> px, MockContext xContext,double gate) {
        if(round>50)return false;
        double exp = bj.rZSmall6()*23;
        if(exp>=gate) {
            double result = -1;
            int px2 = px.stream().map(Pocker::getBaccaratDot).reduce((a,b)->(a+b)%10).get();
            int pz2 = pz.stream().map(Pocker::getBaccaratDot).reduce((a,b)->(a+b)%10).get();
            if(pz2==6&&px2<6){
                if(pz.size()==2){
                    result =22;
                }
            }
            xContext.addCount();
            xContext.addResult(result);
            log.info("第{}靴第{}局压{}:{} ---- cnt: {} min: {} max: {}  result: {}   结果 {}  {} - {} "
                    , shift, round,xContext.getName(),String.format("%.4f",exp), xContext.getCount()
                    , String.format("%.2f",xContext.getMinWin()), String.format("%.2f",xContext.getMaxWin()), String.format("%.2f",xContext.getResult()),String.format("%.2f",result), px.toString(),  pz.toString());
            return true;
        }
        return false;
    }
    private static boolean mockLucky7(int shift, Baccarat bj, int round, List<Pocker> pz, List<Pocker> px, MockContext xContext, double gate) {
        if(round>50)return false;
        double exp = bj.expLucky7();
        if(exp>=gate) {
            double result = 0;
            int px2 = px.stream().map(Pocker::getBaccaratDot).reduce((a,b)->(a+b)%10).get();
            int pz2 = pz.stream().map(Pocker::getBaccaratDot).reduce((a,b)->(a+b)%10).get();
            if(px2==7&&pz2<6){
                if(px.size()==2){
                    result +=BaccaratBetType.Lucky7.rate[1];
                }else{
                    result +=BaccaratBetType.Lucky7.rate[0];
                }
            }else{
                result-=1;
            }
            xContext.addCount();
            xContext.addResult(result);
            log.info("第{}靴第{}局压{}:{} ---- cnt: {} min: {} max: {}  result: {}   结果 {}  {} - {} "
                    , shift, round,xContext.getName(),String.format("%.4f",exp), xContext.getCount()
                    , String.format("%.2f",xContext.getMinWin()), String.format("%.2f",xContext.getMaxWin()), String.format("%.2f",xContext.getResult()),String.format("%.2f",result), px.toString(),  pz.toString());
            return true;
        }
        return false;
    }
    private static boolean mockSuperLucky7(int shift, Baccarat bj, int round, List<Pocker> pz, List<Pocker> px, MockContext xContext, double gate) {
        if(round>50)return false;
        double exp = bj.expSuperLucky7();
        if(exp>=gate) {
            double result = 0;
            int px2 = px.stream().map(Pocker::getBaccaratDot).reduce((a,b)->(a+b)%10).get();
            int pz2 = pz.stream().map(Pocker::getBaccaratDot).reduce((a,b)->(a+b)%10).get();
            if(px2==7&&pz2==6){
                if(px.size()==2&&pz.size()==2){
                    result += BaccaratBetType.SuperLucky7.rate[2];
                }else if(px.size()==2&&pz.size()==3||px.size()==3&&pz.size()==2){
                    result +=BaccaratBetType.SuperLucky7.rate[1];
                }else if(px.size()==3&&pz.size()==3){
                    result +=BaccaratBetType.SuperLucky7.rate[0];
                }
            }else{
                result-=1;
            }
            xContext.addCount();
            xContext.addResult(result);
            log.info("第{}靴第{}局压{}:{} ---- cnt: {} min: {} max: {}  result: {}   结果 {}  {} - {} "
                    , shift, round,xContext.getName(),String.format("%.4f",exp), xContext.getCount()
                    , String.format("%.2f",xContext.getMinWin()), String.format("%.2f",xContext.getMaxWin()), String.format("%.2f",xContext.getResult()),String.format("%.2f",result), px.toString(),  pz.toString());
            return true;
        }
        return false;
    }
    private static boolean mockLucky6(int shift, Baccarat bj, int round, List<Pocker> pz, List<Pocker> px, MockContext xContext, double gate) {
        if(round>50)return false;
        double exp = bj.expLucky6();
        if(exp>=gate) {
            double result = 0;
            int px2 = px.stream().map(Pocker::getBaccaratDot).reduce((a,b)->(a+b)%10).get();
            int pz2 = pz.stream().map(Pocker::getBaccaratDot).reduce((a,b)->(a+b)%10).get();
            if(pz2==6&&px2<6){
                if(pz.size()==2){
                    result +=12;
                }else{
                    result +=20;
                }
            }else{
                result-=1;
            }
            xContext.addCount();
            xContext.addResult(result);
            log.info("第{}靴第{}局压{}:{} ---- cnt: {} min: {} max: {}  result: {}   结果 {}  {} - {} "
                    , shift, round,xContext.getName(),String.format("%.4f",exp), xContext.getCount()
                    , String.format("%.2f",xContext.getMinWin()), String.format("%.2f",xContext.getMaxWin()), String.format("%.2f",xContext.getResult()),String.format("%.2f",result), px.toString(),  pz.toString());
            return true;
        }
        return false;
    }
    private static boolean mockZXLipai(int shift, Baccarat bj, int round, List<Pocker> pz, List<Pocker> px, MockContext xContext,double gate,double times) {
//        if(round>64)return false;
        double rate = bj.rBankerNature();
        double exp = rate*5+(bj.countXZ22(8,8)+bj.countXZ22(9,9))*1.0/ p(bj.countPai(),4);
        if(exp>=gate) {
            double result = 0;
            int px2 = px.stream().map(Pocker::getBaccaratDot).reduce((a,b)->(a+b)%10).get();
            int pz2 = pz.stream().map(Pocker::getBaccaratDot).reduce((a,b)->(a+b)%10).get();
            if(px.size()==2&& (px2==8||px2==9) ){
                 if(px2>pz2) {
                     result += 4;
                 }else if(px2<pz2){
                     result -=1;
                 }
            }else{
                result-=1;
            }
            if(pz.size()==2 && (pz2==8||pz2==9) ){
                if(pz2>px2){
                    result +=4;
                }else if(pz2<px2){
                    result -=1;
                }
            }else{
                result-=1;
            }
            xContext.addCount(2*times);
            xContext.addResult(result*times);
            log.info("第{}靴第{}局压{}:{} ---- cnt: {} min: {} max: {}  result: {}   结果 {}  {} - {} "
                    , shift, round,xContext.getName(),String.format("%.4f",exp), xContext.getCount()
                    , String.format("%.2f",xContext.getMinWin()), String.format("%.2f",xContext.getMaxWin()), String.format("%.2f",xContext.getResult()),String.format("%.2f",result), px.toString(),  pz.toString());
            return true;
        }
        return false;
    }
    private static boolean mockLipai(int shift, Baccarat bj, int round, List<Pocker> pz, List<Pocker> px, MockContext xContext,double gate) {
        if(round>30)return false;
        double expLp = bj.expLp();;
        if(expLp>=gate) {
            double result = -1;
            int px2 = px.stream().map(Pocker::getBaccaratDot).reduce((a,b)->a+b).get();
            int pz2 = pz.stream().map(Pocker::getBaccaratDot).reduce((a,b)->a+b).get();
            if(px.size()==2&& (px2==8||px2==9||px2==18)||pz.size()==2 && (pz2==8||pz2==9||pz2==18)){
                result +=2.6;
            }
            xContext.addCount();
            xContext.addResult(result);
            log.info("第{}靴第{}局压{}:{} ---- cnt: {} min: {} max: {}  result: {}   结果 {}  {} - {} "
                    , shift, round,xContext.getName(),String.format("%.4f",expLp), xContext.getCount()
                    , String.format("%.2f",xContext.getMinWin()), String.format("%.2f",xContext.getMaxWin()), String.format("%.2f",xContext.getResult()),String.format("%.2f",result), px.toString(),  pz.toString());
            return true;
        }
        return false;
    }
    private static boolean mockSuperPair(int shift, Baccarat bj, int round, List<Pocker> pz, List<Pocker> px, MockContext xContext, double gate) {
        double anyPair = bj.rSuperPair()*2.2;
        if(anyPair>=gate) {
            double result = -1;
            Set<Integer> cards = new HashSet<>();
            cards.add(pz.get(0).getNum());
            cards.add(pz.get(1).getNum());
            cards.add(px.get(0).getNum());
            cards.add(px.get(1).getNum());
            if(cards.size()<4){
                result +=2.2;
            }
            xContext.addCount();
            xContext.addResult(result);
            log.info("第{}靴第{}局压{}:{} ---- cnt: {} min: {} max: {}  result: {}   结果 {}  {} - {} "
                    , shift, round,xContext.getName(),String.format("%.4f",anyPair), xContext.getCount()
                    , String.format("%.2f",xContext.getMinWin()), String.format("%.2f",xContext.getMaxWin()), String.format("%.2f",xContext.getResult()),String.format("%.2f",result), px.toString(),  pz.toString());
            return true;
        }
        return false;
    }

    private static boolean mockZXPair(int shift, Baccarat bj, int round, List<Pocker> pz, List<Pocker> px, MockContext xContext, double gate) {
        if(round>60)return false;
        double anyPair = bj.rBankerPair()*12;
        if(anyPair>=gate) {
            double result = 0;
            if(px.size()>=2 && px.get(0).getNum()==px.get(1).getNum()){
                result+=11;
            }else{
                result-=1;
            }
            if(pz.size()>=2 && pz.get(0).getNum()==pz.get(1).getNum()){
                result+=11;
            }else{
                result-=1;
            }

            xContext.addCount(2);
            xContext.addResult(result);
            log.info("第{}靴第{}局压{}:{} ---- cnt: {} min: {} max: {}  result: {}   结果 {}  {} - {} "
                    , shift, round,xContext.getName(),String.format("%.4f",anyPair), xContext.getCount()
                    , String.format("%.2f",xContext.getMinWin()), String.format("%.2f",xContext.getMaxWin()), String.format("%.2f",xContext.getResult()),String.format("%.2f",result), px.toString(),  pz.toString());
            return true;
        }
        return false;
    }
    private static boolean mockTigerPair(int shift, Baccarat bj, int round, List<Pocker> pz, List<Pocker> px, MockContext xContext,double gate) {
        double exp =bj.expTigerPair();
        if(exp>=gate) {
            double result = 0;
            if (px.size() >= 2 && px.get(0).getNum()==(px.get(1).getNum()) && pz.size() >= 2 && pz.get(0).getNum()==(pz.get(1).getNum())) {
                if(px.get(0).getNum()==pz.get(0).getNum()){
                    result += 100;  //4张牌牌面相同
                }else{
                    result += 20;   //两对
                }
            } else if (px.size() >= 2 && px.get(0).getNum()==(px.get(1).getNum()) || pz.size() >= 2 && pz.get(0).getNum()==(pz.get(1).getNum())) {
                result += 4;
            } else {
                result -= 1;
            }

            xContext.addCount();
            xContext.addResult(result);
            log.info("第{}靴第{}局压{}:{} ---- cnt: {} min: {} max: {}  result: {}   结果 {}  {} - {} "
                    , shift, round, xContext.getName(), String.format("%.4f", exp), xContext.getCount()
                    , String.format("%.2f", xContext.getMinWin()), String.format("%.2f", xContext.getMaxWin()), String.format("%.2f", xContext.getResult()), String.format("%.2f", result), px.toString(), pz.toString());
            return true;
        }
        return false;
    }

    private static boolean mockpurePair0(int shift, Baccarat bj, int round, List<Pocker> pz, List<Pocker> px, MockContext xContext,double gate) {
        if(round>50)return false;
        double exp =bj.expPurePair0();
        if(exp>=gate) {
            double result = 0;
            if (px.size() >= 2 && px.get(0).equals(px.get(1)) || pz.size() >= 2 && pz.get(0).equals(pz.get(1))) {
                result += 25;
            } else {
                result -= 1;
            }
            if(round>35){
                int x3=px.stream().map(Pocker::getBaccaratDot).reduce((a,b)->(a+b)%10).get();
                int z3=pz.stream().map(Pocker::getBaccaratDot).reduce((a,b)->(a+b)%10).get();
                if(x3<z3){
                    result-=2;
                }else if(x3>z3){
                    result+=2;
                }
                xContext.addCount(2);
            }
            xContext.addCount();

            xContext.addResult(result);
            log.info("第{}靴第{}局压{}:{} ---- cnt: {} min: {} max: {}  result: {}   结果 {}  {} - {} "
                    , shift, round, xContext.getName(), String.format("%.4f", exp), xContext.getCount()
                    , String.format("%.2f", xContext.getMinWin()), String.format("%.2f", xContext.getMaxWin()), String.format("%.2f", xContext.getResult()), String.format("%.2f", result), px.toString(), pz.toString());
            return true;
        }
        return false;
    }
    private static boolean mockpurePair(int shift, Baccarat bj, int round, List<Pocker> pz, List<Pocker> px, MockContext xContext,double gate) {
        if(round>50)return false;
        double exp =bj.expPerfectPair();
        if(exp>=gate) {
            double result = 0;
            if (px.size() >= 2 && px.get(0).equals(px.get(1)) && pz.size() >= 2 && pz.get(0).equals(pz.get(1))) {
                result += 200;
            } else if (px.size() >= 2 && px.get(0).equals(px.get(1)) || pz.size() >= 2 && pz.get(0).equals(pz.get(1))) {
                result += 25;
            } else {
                result -= 1;
            }
            if(round>35){
                int x3=px.stream().map(Pocker::getBaccaratDot).reduce((a,b)->(a+b)%10).get();
                int z3=pz.stream().map(Pocker::getBaccaratDot).reduce((a,b)->(a+b)%10).get();
                if(x3<z3){
                    result-=2;
                }else if(x3>z3){
                    result+=2;
                }
                xContext.addCount(2);
            }
            xContext.addCount();

            xContext.addResult(result);
            log.info("第{}靴第{}局压{}:{} ---- cnt: {} min: {} max: {}  result: {}   结果 {}  {} - {} "
                    , shift, round, xContext.getName(), String.format("%.4f", exp), xContext.getCount()
                    , String.format("%.2f", xContext.getMinWin()), String.format("%.2f", xContext.getMaxWin()), String.format("%.2f", xContext.getResult()), String.format("%.2f", result), px.toString(), pz.toString());
            return true;
        }
        return false;
    }
    public static void main0(String[] arg) throws Exception {
        Baccarat.main(arg);

        MockContext c0 = new MockContext("total");
        for (int i = 1; i <= 30000; i++) {
            MockContext c = mock(i,1.04);
            if(c.getCount()>0) {
                log.info("第{}靴---次数 = {} -----max={} ----- min={}----结果 = {}", i, c.getCount(), String.format("%.2f", c.getMaxWin()), String.format("%.2f", c.getMinWin()), String.format("%.2f", c.getResult()));
                c0.merge(c);
                log.info("total---次数 = {} -----max={} ----- min={}----结果 = {}", c0.getCount(), String.format("%.2f", c0.getMaxWin()), String.format("%.2f", c0.getMinWin()), String.format("%.2f", c0.getResult()));
            }
        }

    }
    public static void main(String[] arg) throws Exception {
        Baccarat.main(arg);

        MockContext c0 = new MockContext("total");
        // 创建固定大小的线程池，可以根据CPU核心数调整
        int threadCount = Runtime.getRuntime().availableProcessors();
        ExecutorService executor = Executors.newFixedThreadPool(threadCount);

        // 使用CountDownLatch等待所有任务完成
        int totalTasks = 1000;
        CountDownLatch latch = new CountDownLatch(totalTasks);

        // 线程安全的结果收集
        List<MockContext> results = Collections.synchronizedList(new ArrayList<>());

        for (int i = 1; i <= totalTasks; i++) {
            final int taskId = i;
            executor.submit(() -> {
                try {
                    MockContext c = mock(taskId, 1.0);
                    if (c.getCount() > 0) {
                        synchronized (c0) {
                            log.info("第{}靴---次数 = {} -----max={} ----- min={}----结果 = {}",
                                    taskId, c.getCount(),
                                    String.format("%.2f", c.getMaxWin()),
                                    String.format("%.2f", c.getMinWin()),
                                    String.format("%.2f", c.getResult()));
                            c0.merge(c);
                            log.info("total---次数 = {} -----max={} ----- min={}----结果 = {}",
                                    c0.getCount(),
                                    String.format("%.2f", c0.getMaxWin()),
                                    String.format("%.2f", c0.getMinWin()),
                                    String.format("%.2f", c0.getResult()));
                        }
                        results.add(c);
                    }
                } finally {
                    latch.countDown(); // 确保计数器减少
                }
            });
        }

        // 等待所有任务完成
        latch.await();

        // 关闭线程池
        executor.shutdown();

        log.info("所有任务执行完成，总结果：次数 = {} -----max={} ----- min={}----结果 = {}",
                c0.getCount(),
                String.format("%.2f", c0.getMaxWin()),
                String.format("%.2f", c0.getMinWin()),
                String.format("%.2f", c0.getResult()));
    }

}

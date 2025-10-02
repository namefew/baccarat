package com.chieffu.pocker.baccarat;

import com.chieffu.pocker.Ma;
import com.chieffu.pocker.Pocker;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Baccarat extends Ma {
    private static final Logger log = LoggerFactory.getLogger(Baccarat.class);

    static Logger logger = LoggerFactory.getLogger(Baccarat.class);

    int[] pai;

    int[][] pk;

    private double[] longBaoPeiLv = new double[]{31.0D, 11.0D, 6.0D, 4.0D, 3.0D, 2.0D, 2.0D, 1.0D};

    public double[] getLongBaoPeiLv() {
        return this.longBaoPeiLv;
    }

    public Baccarat() {
        init(8);
    }


    public void removeCards(Integer... cards) {
        for (Integer card : cards) {
            Pocker p = Pocker.getPocker(card.intValue());
            removePocker(p);
        }
    }

    private void init(int k) {
        this.pai = new int[10];
        Arrays.fill(this.pai, k * 4);
        this.pai[0] = 4 * k * 4;
        this.pk = new int[13][4];
        for (int i = 0; i < 13; i++)
            Arrays.fill(this.pk[i], k);
    }

    public int countPai() {
        int sum = 0;
        for (int i = 0; i < this.pai.length; i++)
            sum += this.pai[i];
        return sum;
    }

    public int countPai(int num){
        if(num<0||num>10)return 0;
        return pai[num];
    }

    public int countPai1() {
        int sum = 0;
        for (int i = 0; i < this.pk.length; i++) {
            for (int j = 0; j < (this.pk[i]).length; j++)
                sum += this.pk[i][j];
        }
        return sum;
    }

    public double xLongBao0() {
        long total = 0L;
        for (int i = 0; i <= 9; i++) {
            for (int j = 0; j <= 9; j++) {
                long c = countXZ33(i, j);
                total += c;
            }
        }
        double[] pl = getLongBaoPeiLv();
        return (1.0D - rSmall()) * (countXZ33(9, 0) * pl[0] +
                countXZ33(8, 0) * pl[1] + countXZ33(9, 1) * pl[1] +
                countXZ33(7, 0) * pl[2] + countXZ33(8, 1) * pl[2] + countXZ33(9, 2) * pl[2] +
                countXZ33(6, 0) * pl[3] + countXZ33(7, 1) * pl[3] + countXZ33(8, 2) * pl[3] + countXZ33(9, 3) * pl[3] +
                countXZ33(5, 0) * pl[4] + countXZ33(6, 1) * pl[4] + countXZ33(7, 2) * pl[4] + countXZ33(8, 3) * pl[4] + countXZ33(9, 4) * pl[4] +
                countXZ33(4, 0) * pl[5] + countXZ33(5, 1) * pl[5] + countXZ33(6, 2) * pl[5] + countXZ33(7, 3) * pl[5] + countXZ33(8, 4) * pl[5] + countXZ33(9, 5) * pl[5]) * 1.0D / total +
                rPlayerNature() * pl[6] + rXZLpHe() * pl[7];
    }
    public double expPlayerDragonBonus() {
        long[] winCounts = new long[10];
        // 直接遍历所有可能的闲家和庄家点数组合
        for (int x = 0; x <= 9; x++) {
            for (int z = 0; z <= 9; z++) {
                int pointDiff = x - z;
                if(pointDiff<4)continue;
                long count = countXZ33(x, z);
                winCounts[pointDiff] += count;
            }
        }

        double[] pl = BaccaratBetType.PlayerDragonBonus.rate.clone();
        for(int i = 0; i < pl.length; i++){
            pl[i]+=1;
        }
        double result = 0.0;
        result += winCounts[9] * pl[0]; // 9点优势
        result += winCounts[8] * pl[1]; // 8点优势
        result += winCounts[7] * pl[2]; // 7点优势
        result += winCounts[6] * pl[3]; // 6点优势
        result += winCounts[5] * pl[4]; // 5点优势
        result += winCounts[4] * pl[5]; // 4点优势

        return  result / p(countPai(),6) + rPlayerNature() * pl[6] + rXZLpHe() * pl[7];
    }




    public double zLongBao0() {
        double[] pl = getLongBaoPeiLv();
        long total = 0L;
        for (int i = 0; i <= 9; i++) {
            for (int j = 0; j <= 9; j++) {
                long c = countXZ33(i, j);
                total += c;
            }
        }
        return (1.0D - rSmall()) * (countXZ33(0, 9) * pl[0] +
                countXZ33(0, 8) * pl[1] + countXZ33(1, 9) * pl[1] +
                countXZ33(0, 7) * pl[2] + countXZ33(1, 8) * pl[2] + countXZ33(2, 9) * pl[2] +
                countXZ33(0, 6) * pl[3] + countXZ33(1, 7) * pl[3] + countXZ33(2, 8) * pl[3] + countXZ33(3, 9) * pl[3] +
                countXZ33(0, 5) * pl[4] + countXZ33(1, 6) * pl[4] + countXZ33(2, 7) * pl[4] + countXZ33(3, 8) * pl[4] + countXZ33(4, 9) * pl[4] +
                countXZ33(0, 4) * pl[5] + countXZ33(1, 5) * pl[5] + countXZ33(2, 6) * pl[5] + countXZ33(3, 7) * pl[5] + countXZ33(4, 8) * pl[5] + countXZ33(5, 9) * pl[5]) / total +
                rPlayerNature() * pl[6] + rXZLpHe() * pl[7];
    }
    public double expBankerDragonBonus() {
        long[] winCounts = new long[10];
        // 直接遍历所有可能的闲家和庄家点数组合
        for (int x = 0; x <= 9; x++) {
            for (int z = 0; z <= 9; z++) {
                int pointDiff = z - x;
                if(pointDiff<4)continue;
                long count = countXZ33(x, z);
                winCounts[pointDiff] += count;
            }
        }

        double[] pl = BaccaratBetType.BankerDragonBonus.rate.clone();
        for(int i = 0; i < pl.length; i++){
            pl[i]+=1;
        }
        double result = 0.0;
        result += winCounts[9] * pl[0]; // 9点优势
        result += winCounts[8] * pl[1]; // 8点优势
        result += winCounts[7] * pl[2]; // 7点优势
        result += winCounts[6] * pl[3]; // 6点优势
        result += winCounts[5] * pl[4]; // 5点优势
        result += winCounts[4] * pl[5]; // 4点优势

        return  result / p(countPai(),6) + rBankerNature() * pl[6] + rXZLpHe() * pl[7];
    }


    public double rLp() {
        return totalLipai() * 1.0D / p(countPai(), 4);
    }

    private double rNlp() {
        return 1.0D - totalLipai() * 1.0D / p(countPai(), 4);
    }

    private long totalLipai() {
        long sum = 0L;
        int i;
        for (i = 0; i <= 9; i++) {
            sum += countXZ22(8, i);
            sum += countXZ22(9, i);
            if(i!=8&&i!=9) {
                sum += countXZ22(i, 8);
                sum += countXZ22(i, 9);
            }
        }
        return sum;
    }

    public double rNature(){
        double r = 0.0;
        double total  = c(countPai(),2);
        for(int i=0;i<=9/2;i++){
           r += c(countPai(i),1)*c(countPai(9-i),1);
           if(i==4){
               r+=c(countPai(i),2);
           }else{
               r+=c(countPai(i),1)*c(countPai(8-i),1);
           }
        }
        r+=c(countPai(9),2);
        return r/total;
    }
    public double expNatural(){
        return rNature()*2 * (1+BaccaratBetType.Natural.rate[0]);
    }

    public double rSmall() {
        return 1.0D * (totalLipai() + countXZ22(7, 6) + countXZ22(6, 6) + countXZ22(7, 7) + countXZ22(6, 7))/ p(countPai(), 4);
    }
    public double expSmall(){
        return rSmall() * (1 + BaccaratBetType.Small.rate[0]) ;
    }
    public double expPlayer() {
        return rXWin() * (1 + BaccaratBetType.Player.rate[0]) + rTie();
    }
    public double rBig(){
        return 1 - rSmall();
    }
    public double expBig() {
        return (1.0D - rSmall()) * (1 + BaccaratBetType.Big.rate[0]);
    }

    public long countXZ33(int playerFinalDot, int bankerFinalDot) {
        long sum = 0L;
        for (int i1 = 0; i1 <= 9; i1++) {
            int k1 = this.pai[i1];
            if (k1 > 0) {
                this.pai[i1]--;
                for (int i2 = 0; i2 <= 9; i2++) {
                    int playerFirst2Dot = (i1 + i2)%10;
                    if (playerFirst2Dot <= 5) {
                        int k2 = this.pai[i2];
                        if (k2 > 0) {
                            this.pai[i2] --;
                            int i3 = playerFinalDot - playerFirst2Dot;
                            if (i3 < 0)
                                i3 += 10;
                            int k3 = this.pai[i3];
                            if (k3 > 0) {
                                this.pai[i3] --;
                                for (int j1 = 0; j1 <= 9; j1++) {
                                    int d1 = this.pai[j1];
                                    if (d1 > 0) {
                                        this.pai[j1] --;
                                        for (int j2 = 0; j2 <= 9; j2++) {
                                            int d2 = this.pai[j2];
                                            if (d2 > 0) {
                                                this.pai[j2] --;
                                                int bankerFirst2Dot = (j1 + j2)%10;
                                                int j3 = bankerFinalDot>=bankerFirst2Dot? bankerFinalDot-bankerFirst2Dot:bankerFinalDot-bankerFirst2Dot+10;
                                                if (bankerFirst2Dot <= 2) {
                                                    sum += multiply(k1, k2, k3, d1, d2) * pai[j3];
                                                } else if (bankerFirst2Dot == 3) {
                                                    if (bankerFirst2Dot == bankerFinalDot && i3 == 8) {
                                                        sum += multiply(k1, k2, k3, d1, d2) * countPai();
                                                    } else if (i3 != 8) {
                                                        sum += multiply(k1, k2, k3, d1, d2) * pai[j3];
                                                    }
                                                } else if (bankerFirst2Dot == 4) {
                                                    if (bankerFirst2Dot == bankerFinalDot && (i3 == 0 || i3 == 1 || i3 == 8 || i3 == 9)) {
                                                        sum += multiply(k1, k2, k3, d1, d2) * countPai();
                                                    } else if (i3 != 0 && i3 != 1 && i3 != 8 && i3 != 9) {
                                                        sum += multiply(k1, k2, k3, d1, d2) * pai[j3];
                                                    }
                                                } else if (bankerFirst2Dot == 5) {
                                                    if (bankerFirst2Dot == bankerFinalDot && (i3 == 0 || i3 == 1 || i3 == 2 || i3 == 3 || i3 == 8 || i3 == 9)) {
                                                        sum += multiply(k1, k2, k3, d1, d2) * countPai();
                                                    } else if (i3 != 0 && i3 != 1 && i3 != 2 && i3 != 3 && i3 != 8 && i3 != 9) {
                                                        sum += multiply(k1, k2, k3, d1, d2) * pai[j3];
                                                    }
                                                } else if (bankerFirst2Dot == 6) {
                                                    if ((i3 == 6 || i3 == 7)  ) {
                                                        sum += multiply(k1, k2, k3, d1, d2) * pai[j3];
                                                    } else if (bankerFirst2Dot == bankerFinalDot ) {
                                                        sum += multiply(k1, k2, k3, d1, d2) * countPai();
                                                    }
                                                } else if (bankerFirst2Dot == 7 && bankerFinalDot == 7) {
                                                    sum += multiply(k1, k2, k3, d1, d2) * countPai();
                                                }
                                            }
                                            this.pai[j2] = d2;
                                        }
                                        this.pai[j1] = d1;
                                    }
                                }
                                this.pai[i3] = k3;
                            }
                            this.pai[i2] = k2;
                        }
                    } else if ((playerFirst2Dot == 6 && playerFinalDot == 6) || (playerFirst2Dot == 7 && playerFinalDot == 7)) {
                        int k2 = this.pai[i2];
                        if (k2 > 0) {
                            this.pai[i2] = k2 - 1;
                            for (int j1 = 0; j1 <= 9; j1++) {
                                int d1 = this.pai[j1];
                                if (d1 > 0) {
                                    this.pai[j1] = d1 - 1;
                                    for (int j2 = 0; j2 <= 9; j2++) {
                                        int d2 = this.pai[j2];
                                        if (d2 > 0) {
                                            this.pai[j2] = d2 - 1;
                                            int bankerFirst2Dot = (j1 + j2)%10;
                                            if (bankerFirst2Dot <= 5) {
                                                int j3 = bankerFinalDot - bankerFirst2Dot;
                                                if (j3 < 0)
                                                    j3 += 10;
                                                int d3 = this.pai[j3];
                                                if (d3 > 0) {
                                                    sum += multiply(k1, k2, d1, d2, d3) * countPai();
                                                }
                                            }
                                            this.pai[j2] = d2;
                                        }
                                    }
                                    this.pai[j1] = d1;
                                }
                            }
                            this.pai[i2] = k2;
                        }
                    }
                }
                this.pai[i1] = k1;
            }
        }
        return sum;
    }

    /**
     * 庄家补牌以6点胜出的概率  大老虎 1:50
     * @return
     */
    public double rZBig6(){
        long sum = 0L;
        for (int i1 = 0; i1 <= 9; i1++) {
            int k1 = this.pai[i1];
            if (k1 > 0) {
                this.pai[i1]--;
                for (int i2 = 0; i2 <= 9; i2++) {
                    int q2 = i1 + i2;
                    if (q2 >= 10)
                        q2 -= 10;
                    if (q2 <= 5) {
                        int k2 = this.pai[i2];
                        if (k2 > 0) {
                            this.pai[i2] --;
                            for(int i3=0;i3<=9;i3++){
                                int x = q2+i3;
                                if(x>=10)x=x-10;
                                if(x<=5){
                                    int k3 = this.pai[i3];
                                    if (k3 > 0) {
                                        this.pai[i3] --;
                                        for (int j1 = 0; j1 <= 9; j1++) {
                                            int d1 = this.pai[j1];
                                            if (d1 > 0) {
                                                this.pai[j1] --;
                                                for (int j2 = 0; j2 <= 9; j2++) {
                                                    int d2 = this.pai[j2];
                                                    if (d2 > 0) {
                                                        this.pai[j2] --;
                                                        int q22 = j1 + j2;
                                                        if (q22 >= 10)
                                                            q22 -= 10;
                                                        long pre5 = multiply(k1, k2, k3, d1, d2);
                                                        if (q22 <= 2) {

                                                            sum += pre5 * this.pai[6 - q22];
                                                        } else if (q22 == 3) {
                                                            if (i3 != 8) {

                                                                sum += pre5 * this.pai[6 - q22];
                                                            }
                                                        } else if (q22 == 4) {
                                                            if (i3 != 0 && i3 != 1 && i3 != 8 && i3 != 9) {

                                                                sum += pre5 * this.pai[6 - q22];
                                                            }
                                                        } else if (q22 == 5) {
                                                            if (i3 != 0 && i3 != 1 && i3 != 2 && i3 != 3 && i3 != 8 && i3 != 9) {

                                                                sum += pre5 * this.pai[6 - q22];
                                                            }
                                                        } else if (q22 == 6) {
                                                            if (i3 == 6 || i3 == 7) {
                                                                sum += pre5 * this.pai[6 - q22];
                                                            }
                                                        }
                                                    }
                                                    this.pai[j2] = d2;
                                                }
                                                this.pai[j1] = d1;
                                            }
                                        }
                                        this.pai[i3] = k3;
                                    }
                                }
                            }
                            this.pai[i2] = k2;
                        }
                    }
                }
                this.pai[i1] = k1;
            }
        }
        return sum/(double)p(countPai(),6);
    }

    public double expBigTiger(){
        return rZBig6()*(BaccaratBetType.BigTiger.rate[0]+1);
    }
    /**
     * 闲家以7点 不补牌 胜出的期望
     * 闲以2张牌，7点胜出，赔率为1:14
     * @return
     */
    public double expSmallDragon() {
        return rXSmall7() * 15;
    }
    /**
     * 大龙 闲以3张牌，7点胜出，赔率为1:30
     * @return
     */
    public double expBigDragon() {
        return rXBig7() * (BaccaratBetType.BigDragon.rate[0]+1);
    }
    /**
     * 闲家以7点不补牌胜出的概率
     * @return
     */
    public double rXSmall7(){
        long sum = 0L;
        for (int i1 = 0; i1 <= 9; i1++) {
            int k1 = this.pai[i1];
            if (k1 > 0) {
                this.pai[i1]--;
                int i2=7-i1;
                if(i2<0) i2=i2+10;
                int k2 = this.pai[i2];
                if (k2 > 0) {
                    this.pai[i2] --;
                    for(int j1=0;j1<=9;j1++) {
                        int d1 = this.pai[j1];
                        if (d1 > 0) {
                            this.pai[j1]--;
                            for (int j2 = 0; j2 <= 9; j2++) {
                                int d2 = this.pai[j2];
                                if (d2 > 0) {
                                    this.pai[j2]--;
                                    int z2 = (j1 + j2)%10;
                                    if(z2==6){
                                        sum += multiply(k1, k2, d1, d2)*countPai();
                                    }else if(z2<6){
                                        for(int j3=0;j3<=9;j3++){
                                            int d3 = this.pai[j3];
                                            int z3 = (z2+d3)%10;
                                            if(z3<=6){
                                                sum += multiply(k1, k2, d1, d2,d3);
                                            }
                                        }
                                    }
                                    this.pai[j2] = d2;
                                }
                            }
                            this.pai[j1] = d1;
                        }
                    }
                    this.pai[i2] = k2;
                }
                this.pai[i1] = k1;
            }
        }
        return sum/(double)p(countPai(),5);
    }

    /**
     * 闲家以7点补牌胜出的概率
     * @return
     */
    public double rXBig7(){
        long sum = 0L;
        for (int i1 = 0; i1 <= 9; i1++) {
            int k1 = this.pai[i1];
            if (k1 > 0) {
                this.pai[i1]--;
                for(int i2=0;i2<=9;i2++) {
                    int x2 = (i1+i2)%10;
                    if(x2>=6)continue;
                    int k2 = this.pai[i2];
                    if (k2 > 0) {
                        this.pai[i2]--;
                        int i3=7-x2;
                        if(i3<0)i3=i3+10;
                        int k3 = this.pai[i3];
                        if (k3 > 0) {
                            this.pai[i3]--;
                            for (int j1 = 0; j1 <= 9; j1++) {
                                int d1 = this.pai[j1];
                                if (d1 > 0) {
                                    this.pai[j1]--;
                                    for (int j2 = 0; j2 <= 9; j2++) {
                                        int d2 = this.pai[j2];
                                        if (d2 > 0) {
                                            this.pai[j2]--;
                                            int z2 = (j1 + j2) % 10;
                                            if (z2 == 6) {
                                                sum += multiply(k1, k2, k3,d1, d2) * countPai();
                                            } else if (z2 < 6) {
                                                for (int j3 = 0; j3 <= 9; j3++) {
                                                    int d3 = this.pai[j3];
                                                    int z3 = (z2 + d3) % 10;
                                                    if (z3 <= 6) {
                                                        sum += multiply(k1, k2,k3, d1, d2, d3);
                                                    }
                                                }
                                            }
                                            this.pai[j2] = d2;
                                        }
                                    }
                                    this.pai[j1] = d1;
                                }
                            }
                            this.pai[i3] = k3;
                        }
                        this.pai[i2] = k2;
                    }
                    this.pai[i1] = k1;
                }
            }
        }
        return sum/(double)p(countPai(),6);
    }
    /**
     * 庄家不补牌以6点胜出的概率  小老虎
     * @return
     */
    public double rZSmall6(){
        long sum = 0L;
        for (int i1 = 0; i1 <= 9; i1++) {
            int k1 = this.pai[i1];
            if (k1 > 0) {
                this.pai[i1]--;
                for (int i2 = 0; i2 <= 9; i2++) {
                    int q2 = i1 + i2;
                    if (q2 >= 10)
                        q2 -= 10;
                    if (q2 <= 5) {
                        int k2 = this.pai[i2];
                        if (k2 > 0) {
                            this.pai[i2] --;
                            for(int i3=0;i3<=9;i3++){
                                int x = q2+i3;
                                if(x>=10)x=x-10;
                                if(x<=5) {
                                    int k3 = this.pai[i3];
                                    if (k3 > 0) {
                                        this.pai[i3]--;
                                        for (int j1 = 0; j1 <= 9; j1++) {
                                            int d1 = this.pai[j1];
                                            if (d1 > 0) {
                                                this.pai[j1]--;
                                                int j2=6-j1;
                                                if(j2<0)j2+=10;
                                                int d2 = this.pai[j2];
                                                if (d2 > 0) {
                                                    this.pai[j2]--;
                                                    if ( i3 != 6 && i3 != 7) {
                                                        sum += multiply(k1, k2, k3, d1, d2) * countPai();
                                                    }
                                                }
                                                this.pai[j2] = d2;
                                            }
                                            this.pai[j1] = d1;
                                        }
                                        this.pai[i3] = k3;
                                    }
                                }
                            }
                            this.pai[i2] = k2;
                        }
                    }
                }
                this.pai[i1] = k1;
            }
        }
        return sum/(double)p(countPai(),6);
    }

    public double expSmallTiger() {
        return rZSmall6() * (BaccaratBetType.SmallTiger.rate[0] + 1);
    }
    /**
     * 超级6 或者幸运6
     * ※当庄家以6点2张牌（不需博牌）胜出 1:12
     * ※当庄家以6点3张牌（需博牌）胜出  1:20
     * @return
     */
    public double expSuper6(){
        return rZSmall6()*(BaccaratBetType.Lucky6.rate[1]+1)+rZBig6()*(BaccaratBetType.Lucky6.rate[0]+1);
    }
    public double expLucky6(){
        return expSuper6();
    }

    private long multiply(int... k) {
        long result = 1L;
        for (int ki : k)
            result *= ki;
        return result;
    }

    public long countXZ22(int x, int z) {
        long sum = 0L;
        for (int i1 = 0; i1 <= 9; i1++) {
            int k1 = this.pai[i1];
            if (k1 > 0) {
                this.pai[i1] = k1 - 1;
                int i2 = x - i1;
                if (i2 < 0)
                    i2 += 10;
                int k2 = this.pai[i2];
                if (k2 > 0) {
                    this.pai[i2] = k2 - 1;
                    for (int j1 = 0; j1 <= 9; j1++) {
                        int d1 = this.pai[j1];
                        if (d1 > 0) {
                            this.pai[j1] = d1 - 1;
                            int j2 = z - j1;
                            if (j2 < 0)
                                j2 += 10;
                            int d2 = this.pai[j2];
                            sum += multiply(k1, k2, d1, d2);
                            this.pai[j1] = d1;
                        }
                    }
                    this.pai[i2] = k2;
                }
                this.pai[i1] = k1;
            }
        }
        return sum;
    }

    public double rXZLpHe() {
        return 1.0D * (countXZ22(8, 8) + countXZ22(9, 9)) / p(countPai(), 4);
    }

    public double expLp() {
        return (rBankerNature()+ rPlayerNature())*2.6;
    }

    public double rBankerNature() {
        long zlp = 0L;
        for (int i = 0; i <= 9; i++) {
            if (i < 8)
                zlp += countXZ22(8, i);
            if (i < 9)
                zlp += countXZ22(9, i);
        }
        return zlp * 1.0D / p(countPai(), 4);
    }
    public double expBankerNature(){
        return rBankerNature()*(1+BaccaratBetType.BankerNatural.rate[0])+rXZLpHe();
    }
    public double expPlayerNature(){
        return rPlayerNature()*(1+BaccaratBetType.PlayerNatural.rate[0])+rXZLpHe();
    }

    public void removePocker(Pocker p) {
        if (p != null)
            removePai(p.getNum(), p.getSuit().getHuaSe());
    }
    public void removePocker(List<Pocker> pockers) {
        for(Pocker p:pockers){
            removePocker(p);
        }
    }
    public void removePai(int num){
        this.pai[num]--;
    }

    public void removePai(int num, int huaSe) {
        int k = this.pk[num - 1][huaSe-1];
        if (k == 0) {
            throw new RuntimeException(String.format("扑克牌数不对：%s 多了",  new Pocker(huaSe, num)));
        }
        this.pk[num - 1][huaSe-1] = k - 1;
        if (num >= 10) {
            this.pai[0] = this.pai[0] - 1;
        } else {
            this.pai[num] = this.pai[num] - 1;
        }
    }

    private int getSum(int[] pk) {
        int sum = 0;
        for (int i = 0; i < pk.length; i++)
            sum += pk[i];
        return sum;
    }

    public double rBankerPair() {
        long sum = 0L;
        for (int i1 = 0; i1 < this.pk.length; i1++) {
            int k1 = getSum(this.pk[i1]);
            sum += c(k1, 2);
        }
        return sum /(double) c(countPai1(), 2);
    }
    public double expBankerPair(){
        return rBankerPair() * (1+BaccaratBetType.BankerPair.rate[0]);
    }
    public double expPlayerPair(){
        return expBankerPair();
    }
    public double rPlayerPair(){
        return rBankerPair();
    }
    public double rPerfectPair() {
        long purePair = 0;
        for (int i = 0; i < 52; i++) {
            int p1 = i % 13;
            int hs1 = i % 4;
            purePair += p(pk[p1][hs1], 2) *p(2,2) * p(countPai() - 2, 2);
        }
        return purePair * 1.0D / p(countPai(), 4);
    }
    public double expPurePair0(){
        long purePair = 0;
        for (int i = 0; i < 52; i++) {
            int p1 = i % 13;
            int hs1 = i % 4;
            purePair += p(pk[p1][hs1], 2) * c(2, 1) * p(countPai() - 2, 2);

        }
        double rPurePair = purePair * 1.0 / p(countPai(), 4);
        return (rPurePair )*26 ; //1:25 赔率 1:200赔率
    }

    public double expPerfectPair(){
        long purePair = 0;
        long purePairPair = 0;

        for (int i = 0; i < 52; i++) {
             int p1 = i%13;
             int hs1 = i%4;
             purePair += p(pk[p1][hs1], 2) * c(2, 1) * p(countPai() - 2, 2);

            for(int j=0;j<52;j++){
                 int p2 = j%13;
                 int hs2 = j%4;
                 if(i==j){
                     purePairPair +=p(pk[p1][hs1],4);
                 }else {
                     purePairPair += p(pk[p1][hs1], 2) * p(pk[p2][hs2], 2);
                 }
             }
        }
        double rPurePair = purePair * 1.0 / p(countPai(), 4);
        double rPairPair = purePairPair * 1.0 / p(countPai(), 4) ;
        return (rPurePair - rPairPair)*(1+BaccaratBetType.PerfectPair.rate[1]) + rPairPair * (1+BaccaratBetType.PerfectPair.rate[0]); //1:25 赔率 1:200赔率
    }


    public double rSuperPair() {
        long total = c(countPai(), 4);
        long atLeastOnePair = 0L;

        // 计算至少有一对的组合数
        for (int i = 0; i < pk.length; i++) {
            int count = getSum(pk[i]);
            if (count >= 2) {
                // 从第i点数的牌中选2张，从其他牌中选2张
                atLeastOnePair += c(count, 2) * c(countPai() - count, 2);

                // 从第i点数的牌中选3张，从其他牌中选1张
                if (count >= 3) {
                    atLeastOnePair += c(count, 3) * c(countPai() - count, 1);
                }

                // 从第i点数的牌中选4张
                if (count >= 4) {
                    atLeastOnePair += c(count, 4);
                }
            }
        }

        // 减去重复计算的部分（多对的情况）
        // 这部分计算会比较复杂，建议使用补集的方法

        return atLeastOnePair * 1.0 / total;
    }

    public double expSuperPair(){
        return rSuperPair()*(1+BaccaratBetType.SuperPair.rate[0]);
    }

    /**
     * 幸运7 闲家未补牌并以7点获胜 1:6
     * 闲家补牌，闲家补牌后以7点获胜 1:15
     * @return
     */
    public double expLucky7(){
        double result = rXSmall7() * (BaccaratBetType.Lucky7.rate[1]+1);
        result += rXBig7() * (BaccaratBetType.Lucky7.rate[0]+1);
        return result;
    }

    /**
     * 1 赔 30	闲7点，庄6点，且庄闲合计4张牌
     * 1 赔 40	闲7点，庄6点，且庄闲合计5张牌
     * 1 赔 100	闲7点，庄6点，且庄闲合计6张牌
     * @return
     */
    public double expSuperLucky7(){
        double result = (BaccaratBetType.SuperLucky7.rate[2]+1)*rXZ4_76();
        double xz5_76= rXZ5_76();
        double xz6_76 = rXZ6_76();
        result += xz5_76*(BaccaratBetType.SuperLucky7.rate[1]+1)+xz6_76*(BaccaratBetType.SuperLucky7.rate[0]+1);
        return result;
    }
    public double expDragonTigerFight(){
        double result = (BaccaratBetType.DragonTigerFight.rate[2]+1)*rXZ4_76();
        double xz5_76= rXZ5_76();
        double xz6_76 = rXZ6_76();
        result += xz5_76*(BaccaratBetType.DragonTigerFight.rate[1]+1)+xz6_76*(BaccaratBetType.DragonTigerFight.rate[0]+1);
        return result;
    }
    private double rXZ4_76(){
        return countXZ22(7,6)/(double)p(countPai(),4);
    }
    /**5
     * 闲家以5张牌7点赢庄家6点的概率
     * @return
     */
    private double rXZ5_76(){
        long sum23_76 = 0L;
        long sum32_76 = 0L;
        for (int i1 = 0; i1 <= 9; i1++) {
            int k1 = this.pai[i1];
            if (k1 > 0) {
                this.pai[i1]--;
                int i2=7-i1;
                if(i2<0) i2=i2+10;
                int k2 = this.pai[i2];
                if (k2 > 0) {
                    this.pai[i2] --;
                    for(int j1=0;j1<=9;j1++) {
                        int d1 = this.pai[j1];
                        if (d1 > 0) {
                            this.pai[j1]--;
                            for (int j2 = 0; j2 <= 9; j2++) {
                                int d2 = this.pai[j2];
                                if (d2 > 0) {
                                    this.pai[j2]--;
                                    int z2 = (j1 + j2)%10;
                                    if(z2<6){
                                        int j3 = 6-z2;
                                        sum23_76 += multiply(k1, k2, d1, d2,pai[j3]);
                                    }
                                    this.pai[j2] = d2;
                                }
                            }
                            this.pai[j1] = d1;
                        }
                    }
                    this.pai[i2] = k2;
                }
                this.pai[i1] = k1;
            }
        }

        for (int i1 = 0; i1 <= 9; i1++) {
            int k1 = this.pai[i1];
            if (k1 > 0) {
                this.pai[i1]--;
                for (int i2 = 0; i2 <= 9; i2++) {
                    int q2 = i1 + i2;
                    if (q2 >= 10)
                        q2 -= 10;
                    if (q2 <= 5) {
                        int k2 = this.pai[i2];
                        if (k2 > 0) {
                            this.pai[i2] --;
                            int i3 = 7 - q2;
                            int k3 = this.pai[i3];
                            if (k3 > 0) {
                                this.pai[i3] --;
                                for (int j1 = 0; j1 <= 9; j1++) {
                                    int d1 = this.pai[j1];
                                    if (d1 > 0) {
                                        this.pai[j1] --;
                                        for (int j2 = 0; j2 <= 9; j2++) {
                                            int d2 = this.pai[j2];
                                            if (d2 > 0) {
                                                this.pai[j2] --;
                                                int q22 = (j1 + j2)%10;
                                                 if (q22 == 6) {
                                                    if (i3 != 6 && i3 != 7) {
                                                        sum32_76 += multiply(k1, k2, k3, d1, d2);
                                                    }
                                                }
                                            }
                                            this.pai[j2] = d2;
                                        }
                                        this.pai[j1] = d1;
                                    }
                                }
                                this.pai[i3] = k3;
                            }
                            this.pai[i2] = k2;
                        }
                    }
                }
                this.pai[i1] = k1;
            }
        }
        return (sum23_76+sum32_76)/(double)p(countPai(),5);
    }
    /**
     * 闲家以5张牌7点赢庄家6点的概率
     * @return
     */
    private double rXZ6_76(){
        long sum = 0L;
        int z = 6;
        int x = 7;
        for (int i1 = 0; i1 <= 9; i1++) {
            int k1 = this.pai[i1];
            if (k1 > 0) {
                this.pai[i1]--;
                for (int i2 = 0; i2 <= 9; i2++) {
                    int q2 = i1 + i2;
                    if (q2 >= 10)
                        q2 -= 10;
                    if (q2 <= 5) {
                        int k2 = this.pai[i2];
                        if (k2 > 0) {
                            this.pai[i2] --;
                            int i3 = x - q2;
                            int k3 = this.pai[i3];
                            if (k3 > 0) {
                                this.pai[i3] --;
                                for (int j1 = 0; j1 <= 9; j1++) {
                                    int d1 = this.pai[j1];
                                    if (d1 > 0) {
                                        this.pai[j1] --;
                                        for (int j2 = 0; j2 <= 9; j2++) {
                                            int d2 = this.pai[j2];
                                            if (d2 > 0) {
                                                this.pai[j2] --;
                                                int q22 = j1 + j2;
                                                if (q22 >= 10)
                                                    q22 -= 10;
                                                long pre5 = multiply(k1, k2, k3, d1, d2);
                                                if (q22 <= 2) {
                                                    sum += pre5 * this.pai[z - q22];
                                                } else if (q22 == 3) {
                                                    if (i3 != 8) {
                                                        sum += pre5 * this.pai[z - q22];
                                                    }
                                                } else if (q22 == 4) {
                                                    if (i3 != 0 && i3 != 1 && i3 != 8 && i3 != 9) {
                                                        sum += pre5 * this.pai[z - q22];
                                                    }
                                                } else if (q22 == 5) {
                                                    if (i3 != 0 && i3 != 1 && i3 != 2 && i3 != 3 && i3 != 8 && i3 != 9) {
                                                        sum += pre5 * this.pai[z - q22];
                                                    }
                                                } else if (q22 == 6) {
                                                    if (i3 == 6 || i3 == 7) {
                                                        sum += pre5 * this.pai[z - q22];
                                                    }
                                                }
                                            }
                                            this.pai[j2] = d2;
                                        }
                                        this.pai[j1] = d1;
                                    }
                                }
                                this.pai[i3] = k3;
                            }
                            this.pai[i2] = k2;
                        }
                    }
                }
                this.pai[i1] = k1;
            }
        }
        return sum/(double)p(countPai(),6);
    }
    public double expTigerPair() {
        int countPai = countPai();
        long totalCombinations = c(countPai, 4);

        long onePairCombinations = 0;    // 仅一对
        long twoPairCombinations = 0;    // 两对
        long fourSameCombinations = 0;   // 四张相同
        long threeSameCombinations = 0;

        int[] nums = new int[pk.length];
        for (int i = 0; i < this.pk.length; i++) {
            nums[i] = getSum(this.pk[i]);
        }

        // 计算四张相同
        for (int i = 0; i < nums.length; i++) {
            fourSameCombinations += c(nums[i], 4);
            for(int j=0;j<nums.length;j++) {
                if(i!=j)
                    threeSameCombinations += c(nums[i], 3)*nums[j];
            }
        }

        // 计算两对
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if(i==j)continue;
                twoPairCombinations += c(nums[i], 2) * c(nums[j], 2);
            }
        }

        // 计算仅一对(一对但不是两对或四张相同的情况)
        for (int i = 0; i < nums.length; i++) {
            for(int j=0;j<nums.length;j++) {
                if(i==j)continue;
                for(int k=j+1;k<nums.length;k++){
                    if(i==k)continue;
                    onePairCombinations += c(nums[i], 2)*nums[j]*nums[k];
                }
            }
        }

        // 从一对中减去两对和四张相同的情况
        // 这部分计算比较复杂，需要仔细处理重复计算

        // 计算期望
        double pOnePair = (onePairCombinations/3.0+threeSameCombinations) / totalCombinations;
        double pTwoPair = twoPairCombinations/3.0 / totalCombinations;
        double pFourSame = (double) fourSameCombinations / totalCombinations;

        return pOnePair * (BaccaratBetType.TigerPair.rate[2]+1) + pTwoPair * (BaccaratBetType.TigerPair.rate[1]+1) + pFourSame * (BaccaratBetType.TigerPair.rate[0]+1);
    }

    public double rPlayerNature() {
        return rBankerNature();
    }

    public double rZWin() {
        long z2 = 0L;
        for (int i = 0; i <= 9; i++) {
            if (i < 8)
                z2 += countXZ22(i, 8);
            if (i < 9)
                z2 += countXZ22(i, 9);
        }
        z2 += countXZ22(6, 7);
        long z3 = 0L;
        long total = 0L;
        for (int j = 0; j <= 9; j++) {
            for (int k = 0; k <= 9; k++) {
                long c = countXZ33(j, k);
                total += c;
                if (j < k)
                    z3 += c;
            }
        }
        return z2 * 1.0D / p(countPai(), 4) + (1.0D - rSmall()) * z3 / total;
    }
    public double expBanker(){
        return rZWin() * (1+BaccaratBetType.Banker.rate[0])+ rTie();
    }
    public double rXWin() {
        long x2 = 0L;
        for (int i = 0; i <= 9; i++) {
            if (i < 8)
                x2 += countXZ22(8, i);
            if (i < 9)
                x2 += countXZ22(9, i);
        }
        x2 += countXZ22(7, 6);
        long x3 = 0L;
        long total = 0L;
        for (int j = 0; j <= 9; j++) {
            for (int k = 0; k <= 9; k++) {
                long c = countXZ33(j, k);
                total += c;
                if (j > k)
                    x3 += c;
            }
        }
        return x2 * 1.0D / p(countPai(), 4) + (1.0D - rSmall()) * x3 / total;
    }
    public double rSuperTie(int n){
        if(n<0||n>9)return 0;
       double result = countXZ33(n,n)/(double)p(countPai(), 6);
       if(n>=6){
           result+=countXZ22(n,n)/(double)p(countPai(), 4);
       }
       return result;
    }
    public double rTie() {
        long x2 = 0L;
        for (int i = 6; i <= 9; i++)
            x2 += countXZ22(i, i);
        long x3 = 0L;
        long total = 0L;
        for (int j = 0; j <= 9; j++) {
            for (int k = 0; k <= 9; k++) {
                long c = countXZ33(j, k);
                total += c;
                if (j == k)
                    x3 += c;
            }
        }
        return 1.0D * x2 / p(countPai(), 4) + (1.0D - rSmall()) * x3 / total;
    }
    public double expTie(){
        return rTie() * (1+BaccaratBetType.Tie.rate[0]);
    }


    public double rOdds(){
        int total = countPai();
        double odds = 0;
        for(int i=1;i<=13;i+=2){
            odds+= Arrays.stream(pk[i-1]).sum();
        }
        return odds/total;
    }
    public double rEven(){
        int total = countPai();
        double even = 0;
        for(int i=2;i<=13;i+=2){
            even+= Arrays.stream(pk[i-1]).sum();
        }
        return even/total;
    }
    public double rRed(){
        int total = countPai();
        double red  = 0;
        for(int i=1;i<=13;i++){
            red+=pk[i-1][1];
            red+=pk[i-1][3];
        }
        return red/total;
    }

    /**
     * 老虎和
     * @return
     */
    public double rTigerTie() {
        return countXZ22(6,6)/(double)p(countPai(),4)+countXZ33(6,6)/(double)p(countPai(),6);
    }
    public double expTigerTie(){
        return rTigerTie()*(1+BaccaratBetType.TigerTie.rate[0]);
    }
    public double rBlack(){
        int total = countPai();
        double black  = 0;
        for(int i=1;i<=13;i++){
            black+=pk[i-1][0];
            black+=pk[i-1][2];
        }
        return black/total;
    }
    public Baccarat clone(){
        Baccarat baccarat = new Baccarat();
        // 深度复制 pai 数组
        if (this.pai != null) {
            baccarat.pai = new int[this.pai.length];
            System.arraycopy(this.pai, 0, baccarat.pai, 0, this.pai.length);
        }

        // 深度复制 pk 二维数组
        if (this.pk != null) {
            baccarat.pk = new int[this.pk.length][];
            for (int i = 0; i < this.pk.length; i++) {
                if (this.pk[i] != null) {
                    baccarat.pk[i] = new int[this.pk[i].length];
                    System.arraycopy(this.pk[i], 0, baccarat.pk[i], 0, this.pk[i].length);
                }
            }
        }
        return baccarat;
    }
    private int[][] countRedBlack(List<Integer> dots){
        int[][] redBlacks = new int[dots.size()][2];
        for (int i=0;i<dots.size();i++) {
            int dot = dots.get(i);
            int red = 0;
            int black = 0;
            if(dot==0){
                red =   pk[9][1]+pk[9][3]+pk[10][1]+pk[10][3]+pk[11][1]+pk[11][3]+pk[12][1]+pk[12][3];
                black = pk[9][0]+pk[9][2]+pk[10][0]+pk[10][2]+pk[11][0]+pk[11][2]+pk[12][0]+pk[12][2];
            }else{
                red = pk[dot - 1][1]+pk[dot - 1][3];
                black = pk[dot - 1][0]+pk[dot - 1][2];
            }
            redBlacks[i][0] = red;
            redBlacks[i][1] = black;
        }
        return redBlacks;
    }

    public double rBlankEqualsRed(){
        double sum = 0L;
        for(int i=0;i<=9;i++){
            for(int j=0;j<=9;j++){
                sum+=rBlackEqualsRed33(i,j);
            }
        }
        for(int i=0;i<=9;i++){
            sum+=rBlackEqualsRed22(i,8);
            sum+=rBlackEqualsRed22(i,9);
            if(i!=8)
                sum+=rBlackEqualsRed22(8,i);
            if(i!=9)
                sum+=rBlackEqualsRed22(9,i);
        }
        sum+=rBlackEqualsRed22(7,6);
        sum+=rBlackEqualsRed22(6,7);
        return sum;
    }
    private double rBlackEqualsRed22(int x,int z){
        double sum = 0L;
        double total = p(countPai(),4);
        for (int i1 = 0; i1 <= 9; i1++) {
            int k1 = this.pai[i1];
            if (k1 > 0) {
                this.pai[i1] = k1 - 1;
                int i2 = x - i1;
                if (i2 < 0)
                    i2 += 10;
                int k2 = this.pai[i2];
                if (k2 > 0) {
                    this.pai[i2] = k2 - 1;
                    for (int j1 = 0; j1 <= 9; j1++) {
                        int d1 = this.pai[j1];
                        if (d1 > 0) {
                            this.pai[j1] = d1 - 1;
                            int j2 = z - j1;
                            if (j2 < 0)
                                j2 += 10;
                            int d2 = this.pai[j2];
                            Map<Integer, List<Integer>> map = Stream.of(i1, i2, j1, j2).collect(Collectors.groupingBy(a -> a));
                            List<Integer> keys = new ArrayList<>(map.keySet());
                            int[][] redBlacks = countRedBlack(keys);
                            int[] drawCount = new int[keys.size()];
                            for(int i=0;i<keys.size();i++){
                                drawCount[i] = map.get(keys.get(i)).size();
                            }
                            sum += multiply(k1, k2, d1, d2)/total * Ma.calculateEqualProbability(redBlacks,drawCount);
                            this.pai[j1] = d1;
                        }
                    }
                    this.pai[i2] = k2;
                }
                this.pai[i1] = k1;
            }
        }
        return sum;
    }
    private double rBlackEqualsRed33(int x,int z){
        double sum = 0L;
        double total = p(countPai(),6);
        for (int i1 = 0; i1 <= 9; i1++) {
            int k1 = this.pai[i1];
            if (k1 > 0) {
                this.pai[i1]--;
                for (int i2 = 0; i2 <= 9; i2++) {
                    int q2 = i1 + i2;
                    if (q2 >= 10)
                        q2 -= 10;
                    if (q2 <= 5) {
                        int k2 = this.pai[i2];
                        if (k2 > 0) {
                            this.pai[i2] --;
                            int i3 = x - q2;
                            if (i3 < 0)
                                i3 += 10;
                            int k3 = this.pai[i3];
                            if (k3 > 0) {
                                this.pai[i3] --;
                                for (int j1 = 0; j1 <= 9; j1++) {
                                    int d1 = this.pai[j1];
                                    if (d1 > 0) {
                                        this.pai[j1] --;
                                        for (int j2 = 0; j2 <= 9; j2++) {
                                            int d2 = this.pai[j2];
                                            if (d2 > 0) {
                                                this.pai[j2] --;
                                                int q22 = (j1 + j2)%10;
                                                int j3 = z >= q22? z-q22:z+10-q22;
                                                Map<Integer, List<Integer>> map = Stream.of(i1, i2, i3,j1, j2,j3).collect(Collectors.groupingBy(a -> a));
                                                List<Integer> keys = new ArrayList<>(map.keySet());
                                                int[][] redBlacks = countRedBlack(keys);
                                                int[] drawCount = new int[keys.size()];
                                                for(int i=0;i<keys.size();i++){
                                                    drawCount[i] = map.get(keys.get(i)).size();
                                                }
                                                long pre5 = multiply(k1, k2, k3, d1, d2);
                                                double rate = Ma.calculateEqualProbability(redBlacks,drawCount)* pre5 * pai[j3]/total ;
                                                if (q22 <= 2) {
                                                    sum +=  rate;
                                                } else if (q22 == 3) {
                                                    if (i3 != 8) {
                                                        sum += rate;
                                                    }
                                                } else if (q22 == 4) {
                                                    if (i3 != 0 && i3 != 1 && i3 != 8 && i3 != 9) {
                                                        sum += rate;
                                                    }
                                                } else if (q22 == 5) {
                                                    if (i3 != 0 && i3 != 1 && i3 != 2 && i3 != 3 && i3 != 8 && i3 != 9) {
                                                        sum += rate;
                                                    }
                                                } else if (q22 == 6) {
                                                    if (i3 == 6 || i3 == 7) {
                                                        sum += rate;
                                                    }
                                                }
                                            }
                                            this.pai[j2] = d2;
                                        }
                                        this.pai[j1] = d1;
                                    }
                                }
                                this.pai[i3] = k3;
                            }
                            this.pai[i2] = k2;
                        }
                    }
                }
                this.pai[i1] = k1;
            }
        }
        return sum;
    }
    /**
     * 龙7  庄家以3张牌7点胜出
     * @return
     */
    public double rDragon7(){
        long sum = 0L;
        for (int i1 = 0; i1 <= 9; i1++) {
            int k1 = this.pai[i1];
            if (k1 > 0) {
                this.pai[i1]--;
                for (int i2 = 0; i2 <= 9; i2++) {
                    int k2 = this.pai[i2];
                    if (k2 > 0) {
                        this.pai[i2] --;
                        int q2 = (i1 + i2)%10;
                        if (q2 <= 5) {
                            for(int i3=0;i3<=9;i3++){
                                int k3 = this.pai[i3];
                                if (k3 > 0) {
                                    this.pai[i3] --;
                                    int x = (q2+i3)%10;
                                    if(x<7){
                                        for (int j1 = 0; j1 <= 9; j1++) {
                                            int d1 = this.pai[j1];
                                            if (d1 > 0) {
                                                this.pai[j1] --;
                                                for (int j2 = 0; j2 <= 9; j2++) {
                                                    int d2 = this.pai[j2];
                                                    if (d2 > 0) {
                                                        this.pai[j2] --;
                                                        int q22 = (j1 + j2)%10;
                                                        long pre5 = multiply(k1, k2, k3, d1, d2);
                                                        if (q22 <= 2) {

                                                            sum += pre5 * (7 > q22 ? this.pai[7 - q22] : this.pai[10 + 7 - q22]);
                                                        } else if (q22 == 3) {
                                                            if (i3 != 8) {

                                                                sum += pre5 * (7 > q22 ? this.pai[7 - q22] : this.pai[10 + 7 - q22]);
                                                            }
                                                        } else if (q22 == 4) {
                                                            if (i3 != 0 && i3 != 1 && i3 != 8 && i3 != 9) {

                                                                sum += pre5 * (7 > q22 ? this.pai[7 - q22] : this.pai[10 + 7 - q22]);
                                                            }
                                                        } else if (q22 == 5) {
                                                            if (i3 != 0 && i3 != 1 && i3 != 2 && i3 != 3 && i3 != 8 && i3 != 9) {

                                                                sum += pre5 * (7 > q22 ? this.pai[7 - q22] : this.pai[10 + 7 - q22]);
                                                            }
                                                        } else if (q22 == 6) {
                                                            if (i3 == 6 || i3 == 7) {

                                                                sum += pre5 * (7 > q22 ? this.pai[7 - q22] : this.pai[10 + 7 - q22]);
                                                            }
                                                        }
                                                    }
                                                    this.pai[j2] = d2;
                                                }
                                                this.pai[j1] = d1;
                                            }
                                        }
                                    }
                                    this.pai[i3] = k3;
                                }
                            }
                        }else if(q2==6) {
                            for (int j1 = 0; j1 <= 9; j1++) {
                                int d1 = this.pai[j1];
                                if (d1 > 0) {
                                    this.pai[j1]--;
                                    for (int j2 = 0; j2 <= 9; j2++) {
                                        int d2 = this.pai[j2];
                                        if (d2 > 0) {
                                            this.pai[j2]--;
                                            int q22 = (j1 + j2)%10;
                                            if (q22 < 6) {
                                                sum += multiply(k1,k2,j1,j2,pai[7-q22])*countPai();
                                            }
                                        }
                                        this.pai[j2] = d2;
                                    }
                                    this.pai[j1] = d1;
                                }
                            }
                        }
                        this.pai[i2] = k2;
                    }
                }
                this.pai[i1] = k1;
            }
        }
        return sum/(double)p(countPai(),6);
    }
    public double expDragon7(){
        return rDragon7()*(1+BaccaratBetType.Dragon7.rate[0]);
    }/**
     * 熊8  闲家以3张牌8点胜出
     * @return
     */
    public double rPandas8(){
        long sum = 0L;
        for(int i=0;i<8;i++){
            sum += countXZ33(8,i);
        }
        return sum/(double)p(countPai(),6);
    }
    public double expPandas8() {
        return rPandas8() * (1 + BaccaratBetType.Pandas8.rate[0]);
    }

    public static void main(String[] arg) throws Exception {
        Baccarat pock = new Baccarat();
        log.info("{} {} {}", BaccaratBetType.Banker.cnName, pock.rZWin(), pock.rZWin() * (1+BaccaratBetType.Banker.rate[0])+ pock.rTie());
        log.info("{} {} {}",BaccaratBetType.Player.cnName, pock.rXWin(), pock.expPlayer());
        log.info("{} {} {}", BaccaratBetType.Tie.cnName, pock.rTie(), pock.expTie());
        log.info("庄 闲 平 {}",pock.rZWin()+pock.rXWin()+pock.rTie());
        log.info("{} {} {}", BaccaratBetType.Small.cnName, pock.rSmall(), pock.expSmall());
        log.info("{} {} {}", BaccaratBetType.Big.cnName, pock.rBig(), pock.expBig());
        log.info("{} {} {}", BaccaratBetType.BankerPair.cnName,pock.rBankerPair(), pock.expBankerPair());
        log.info("{} {} {}", BaccaratBetType.PlayerPair.cnName, pock.rPlayerPair(), pock.expPlayerPair());
        log.info("{} {} {}", BaccaratBetType.PerfectPair.cnName, pock.rPerfectPair(),pock.expPerfectPair());
        log.info("{} {}", BaccaratBetType.TigerPair.cnName,pock.expTigerPair());
        log.info("{} {}  {}", BaccaratBetType.SuperPair.cnName, pock.rSuperPair(), pock.expSuperPair());
        log.info("{} {} {}", BaccaratBetType.Natural.cnName, pock.rNature(), pock.expNatural());
        log.info("{} {} {}", BaccaratBetType.PlayerNatural.cnName, pock.rPlayerNature(), pock.expBankerNature());
        log.info("{} {}  {}", BaccaratBetType.BankerNatural.cnName, pock.rBankerNature(),pock.expPlayerNature());

        log.info("{} {}",BaccaratBetType.PlayerDragonBonus.cnName, pock.expPlayerDragonBonus());
        log.info("{}0 {}", BaccaratBetType.PlayerDragonBonus.cnName, pock.xLongBao0());
        log.info("{} {}", BaccaratBetType.BankerDragonBonus.cnName, pock.expBankerDragonBonus());
        log.info("{}0 {}", BaccaratBetType.BankerDragonBonus.cnName, pock.zLongBao0());
         double[] superTie = new double[]{140, 200, 210, 190, 110, 100, 40, 40, 70, 70};//WL赔率
        superTie = new double[]{150, 215, 220, 200, 120, 110, 45, 45, 80, 80};//Playtech赔率
        for(int i=0;i<=9;i++){
            double r = pock.rSuperTie(i);
            log.info("超和({}) {}  {}",i,r,superTie[i]*r+r);
        }
        log.info("{} {} {}",BaccaratBetType.SuperPair.cnName,pock.rBankerPair(),pock.rBankerPair()*(1+BaccaratBetType.SuperPair.rate[0]));
        log.info("{} {} {}",BaccaratBetType.PerfectPair.cnName,pock.rPerfectPair(),pock.expPerfectPair());
        log.info("{} {} {}",BaccaratBetType.SuperLucky7.cnName,pock.rXZ4_76() +pock.rXZ5_76()+pock.rXZ6_76(),pock.expSuperLucky7());
        log.info("{} {} {}",BaccaratBetType.Lucky6.cnName,pock.rZBig6()+ pock.rZSmall6(),pock.expLucky6());
        log.info("{} {} {}",BaccaratBetType.Lucky7.cnName,pock.rXSmall7()+pock.rXSmall7(),pock.expLucky7());
        log.info("{} {} {}",BaccaratBetType.BigTiger.cnName,pock.rZBig6(),pock.expBigTiger());
        log.info("{} {} {}",BaccaratBetType.SmallTiger.cnName, pock.rZSmall6(),pock.expSmallTiger());
        log.info("{} {} {}",BaccaratBetType.TigerTie.cnName, pock.rTigerTie(),pock.expTigerTie());

        log.info("{} {} {}",BaccaratBetType.Dragon7.cnName,pock.rDragon7(),pock.expDragon7());
        log.info("{} {} {}",BaccaratBetType.Pandas8.cnName,pock.rPandas8(), pock.expPandas8());
        log.info("{} {} {}",BaccaratBetType.SmallDragon.cnName,pock.rXSmall7(),pock.expSmallDragon());
        log.info("{} {} {}",BaccaratBetType.BigDragon.cnName,pock.rXBig7(),pock.expBigDragon());
        log.info("{} {} {}",BaccaratBetType.DragonTigerFight.cnName,pock.rXZ4_76() +pock.rXZ5_76()+pock.rXZ6_76(),pock.expDragonTigerFight());
        long total = 0;
        int pai = pock.countPai();
        for(int i=0;i<=9;i++){
            for(int j=0;j<=9;j++){
                total+= pock.countXZ33(i,j);
            }
        }
        log.info("大大 {} {}",total*1.0/p(pock.countPai(), 6),1-pock.rSmall());
        log.info("牌数 {} {}",pai,pai==pock.countPai());
//        double rRB = pock.rBlankEqualsRed();
//        log.info("红牌和黑牌数量一致的概率 {} {}",rRB ,rRB*3.99);
        // 验证所有情况的总和
        double total4Card = 0L;
        double total6Card = 0L;

// 计算4张牌情况（使用rSmall的逻辑）
        total4Card = pock.totalLipai() + pock.countXZ22(7, 6) + pock.countXZ22(6, 6) + pock.countXZ22(7, 7) + pock.countXZ22(6, 7);

// 计算6张牌情况
        for(int i=0;i<=9;i++){
            for(int j=0;j<=9;j++){
                total6Card += pock.countXZ33(i,j);
            }
        }

        double prob4Card = total4Card * p(pock.countPai()-4, 2) / p(pock.countPai(), 6);
        double prob6Card = total6Card / p(pock.countPai(), 6);

        log.info("4张牌概率: {}, 6张牌概率: {}, 总概率: {}", prob4Card, prob6Card, prob4Card + prob6Card);
    }




}


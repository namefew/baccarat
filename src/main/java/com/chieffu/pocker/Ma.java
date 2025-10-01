package com.chieffu.pocker;

import java.util.*;
import java.util.stream.Collectors;

public class Ma {
    /**
     * 计算n的m阶排列数。
     *
     * @param n 总数，表示排列中的元素个数。
     * @param m 选取数，表示需要排列的元素个数。
     * @return 返回n的m阶排列数。如果m大于n或m小于0，则返回0。
     */
    public static long p(int n, int m) {
        if (m > n || m < 0) return 0;
        long r = 1;
        for (int i = 0; i < m; i++) {
            r *= (n - i);
        }
        return r;
    }

    /**
     * 计算组合数C(n, m)
     *
     * @param n 总数，表示从n个元素中选择
     * @param m 选择的元素个数
     * @return 返回组合数C(n, m)的值。如果m大于n或m小于0，返回0。
     */
    public static long c(int n, int m) {
        if (m > n || m < 0||n<0) return 0;
        int k = Math.min((n - m), m);
        double r = 1.0;
        while(k>0){
            r*=n--/(double)k--;
        }
        return Math.round(r);

//        if (m > n || m < 0||n<=0) return 0;
//        int k = Math.min((n - m), m);
//        double r = 1.0;
//        for(int i=0;i<k;i++){
//            r*=(n-i)/(double)(i+1);
//        }
//        return Math.round(r);
    }

    /**
     * 计算从一个口袋中抽取指定数量红球和黑球的概率
     * @param redBalls 口袋中红球数量
     * @param blackBalls 口袋中黑球数量
     * @param drawRed 抽取的红球数
     * @param drawBlack 抽取的黑球数
     * @return 抽取指定数量红球和黑球的概率
     */
    public static double hypergeometricProbability(int redBalls, int blackBalls,
                                                   int drawRed, int drawBlack) {
        int totalBalls = redBalls + blackBalls;
        int drawBalls = drawRed + drawBlack;

        if (drawRed > redBalls || drawBlack > blackBalls) {
            return 0.0;
        }

        // 使用组合数计算超几何概率
        // P(X=drawRed) = C(redBalls, drawRed) * C(blackBalls, drawBlack) / C(totalBalls, drawBalls)
        return c(redBalls, drawRed) * c(blackBalls, drawBlack) /(double)
                c(totalBalls, drawBalls);
    }


    /**
     * 计算从N个口袋中抽取球，使得红球数等于黑球数的总概率
     * @param pockets 口袋信息数组，每个元素为{红球数, 黑球数}
     * @param draws 从每个口袋抽取的球数数组
     * @return 红球数等于黑球数的概率
     */
    public static double calculateEqualProbability(int[][] pockets, int[] draws) {
        // 这是一个复杂的组合问题，需要考虑所有可能的抽取组合
        // 简化版本：计算所有可能的红球和黑球数量组合，找出相等的情况
        return calculateRecursively(pockets, draws, 0, 0, 0);
    }

    /**
     * 递归计算概率
     */
    private static double calculateRecursively(int[][] pockets, int[] draws,
                                               int pocketIndex, int totalRed, int totalBlack) {
        // 基础情况：已处理完所有口袋
        if (pocketIndex == pockets.length) {
            // 如果红球数等于黑球数，返回该情况的概率
            return (totalRed == totalBlack) ? 1.0 : 0.0;
        }

        double probability = 0.0;
        int redBalls = pockets[pocketIndex][0];  // 修改索引为0
        int blackBalls = pockets[pocketIndex][1]; // 修改索引为1
        int drawBalls = draws[pocketIndex];

        // 遍历当前口袋所有可能的红球和黑球抽取组合
        for (int drawRed = 0; drawRed <= Math.min(redBalls, drawBalls); drawRed++) {
            int drawBlack = drawBalls - drawRed;
            if (drawBlack <= blackBalls) {
                double pocketProb = hypergeometricProbability(
                        redBalls, blackBalls, drawRed, drawBlack);

                if (pocketProb > 0) {
                    probability += pocketProb * calculateRecursively(
                            pockets, draws, pocketIndex + 1, totalRed + drawRed, totalBlack + drawBlack);
                }
            }
        }

        return probability;
    }


    public static boolean isStraight(List<Pocker> pockers) {
        pockers.sort(Comparator.comparing(Pocker::getNum));
        boolean straight = true;
        for (int i = 1; i < pockers.size(); i++) {
            if (i == 1 && pockers.get(0).getNum() == 1 && pockers.get(pockers.size() - 1).getNum() == 13) continue;
            if (pockers.get(i).getNum() != pockers.get(i - 1).getNum() + 1) {
                straight = false;
                break;
            }
        }
        return straight;
    }

    public static boolean isFlush(List<Pocker> pockers) {
        pockers.sort(Comparator.comparing(Pocker::getSuit));
        boolean flush = true;
        for (int i = 1; i < pockers.size(); i++) {
            if (pockers.get(i).getSuit() != pockers.get(i - 1).getSuit()) {
                flush = false;
                break;
            }
        }
        return flush;
    }

    public static boolean isOneOfKind(List<Pocker> pockers) {
        pockers.sort(Comparator.comparing(Pocker::getNum));
        boolean oneOfKind = true;
        for (int i = 1; i < pockers.size(); i++) {
            if (pockers.get(i).getNum() != pockers.get(i - 1).getNum()) {
                oneOfKind = false;
                break;
            }
        }
        return oneOfKind;
    }

    /**
     * 返回背包中各个元素出现的次数。
     *
     * @param bag 包含整数元素的列表。
     * @return 一个映射，其中键是列表中的唯一元素，值是该元素在列表中出现的次数。
     */
    public static Map<Integer, Integer> groups(List<Integer> bag) {
        Map<Integer, List<Integer>> map = bag.stream().collect(Collectors.groupingBy(Integer::new));
        Map<Integer, Integer> result = new LinkedHashMap<>();
        for (Integer key : map.keySet()) {
            result.put(key, map.get(key).size());
        }
        return result;
    }

    public static Map<Integer, Integer> groupOfPockerNum(List<Pocker> bag) {
        Map<Integer, List<Pocker>> map = bag.stream().collect(Collectors.groupingBy(Pocker::getNum));
        Map<Integer, Integer> result = new LinkedHashMap<>();
        for (Integer key : map.keySet()) {
            result.put(key, map.get(key).size());
        }
        return result;
    }

    public static Map<SuitEnum, Integer> groupOfSuit(List<Pocker> bag) {
        Map<SuitEnum, List<Pocker>> map = bag.stream().collect(Collectors.groupingBy(Pocker::getSuit));
        Map<SuitEnum, Integer> result = new LinkedHashMap<>();
        for (SuitEnum key : map.keySet()) {
            result.put(key, map.get(key).size());
        }
        return result;
    }

    public static void main(String[] args)throws Exception {
        for(int i=0;i<10;i++){
            System.out.println(String.format("c(10,%s) - %s",i,Ma.c(10,i)));
        }
    }

}

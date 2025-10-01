package com.chieffu.pocker.baccarat;

public enum BaccaratBetType {
    Banker("庄", 0.95 ),
    Player( "闲",1.0),
    Tie("和", 8.0 ),

    BankerPair("庄对", 11.0 ),
    PlayerPair( "闲对", 11.0 ),
    SuperPair( "超级对", 1.2 ),
    EitherPair("任意对子", 5.0 ),
    PerfectPair("完美对子", 200,25),

    Big("大", 0.5 ),
    Small(   "小", 1.5 ),

    BankerNatural("庄天牌", 4 ),
    PlayerNatural("闲天牌", 4 ),
    Natural("天牌", 1.6),

    BankerDragonBonus( "庄龙宝",30, 10,5,3, 2, 1, 1, 0),
    PlayerDragonBonus("闲龙宝", 30, 10,5,3, 2, 1, 1, 0),
    Lucky6("幸运6", 20,12 ),
    Lucky7("幸运7", 15,6 ),
    SuperLucky7("超级幸运7", 100,40,30),

    Dragon7("龙7", 40 ),
    Pandas8("熊猫8", 25 ),

    BigTiger("大老虎", 50),
    SmallTiger("小老虎", 22),
    TigerTie("老虎和", 40.0 ),
    TigerPair("老虎对", 100,20,4 ),

    BigDragon("大龙", 30),
    SmallDragon("小龙", 14),
    DragonTigerFight("龙虎斗", 100,40,30);

//     3001: "庄",
//     3002: "闲",
//     3003: "和",
//     3004: "庄对",
//     3005: "闲对",
//     3006: "大",
//     3007: "小",
//     3009: "完美对子",
//     3010: "庄龙宝",
//     3011: "闲龙宝",
//     3012: "幸运6",
//     3013: "庄免佣",
//     3014: "任意对子",
//     4100: "超和(0)",
//     4101: "超和(1)",
//     4102: "超和(2)",
//     4103: "超和(3)",
//     4104: "超和(4)",
//     4105: "超和(5)",
//     4106: "超和(6)",
//     4107: "超和(7)",
//     4108: "超和(8)",
//     4109: "超和(9)",
//     4110: "超级对",
//     4111: "龙7",
//     4112: "熊猫8",
//     4113: "大老虎",
//     4114: "小老虎",
//     4115: "庄天牌",
//     4116: "闲天牌",
//     4117: "天牌",
//     4118: "龙",
//     4119: "虎",
//     4120: "龙虎和",
//     4204: "老虎和",
//     4205: "老虎对",
//     4121: "庄保险(第一轮)",
//     4122: "庄保险(第二轮)",
//     4123: "闲保险(第一轮)",
//     4124: "闲保险(第二轮)"

    public final double[] rate;
    public final String cnName;


    BaccaratBetType(String name, double... rate) {
        this.rate = rate;
        this.cnName = name;
    }

    public static BaccaratBetType from(String name) {
        BaccaratBetType[] values = values();
        for (BaccaratBetType t : values) {
            if (t.cnName.equalsIgnoreCase(name.trim()) || t.toString().equalsIgnoreCase(name.trim())) {
                return t;
            }
        }
        return null;
    }
}


package AFOS.content;

import arc.graphics.Color;
import mindustry.type.Item;



public class FOSitems {
    public static Item
            //铁产物
            Iron_Pre,Iron,Iron_Sulfide,Iron_Oxide,Iron_Plate,HyperSense_Alloy;//铁//硫化铁//氧化铁//铁板//超感合金


    public static void load(){
        Iron_Pre = new Item("Iron_Pre", Color.lightGray){{//铁/铁原料
            hardness  = 1;//硬度
            cost  = 0.6f;//生产时间
            alwaysUnlocked  = true;//是否一开始就解锁
        }};

        Iron = new Item("Iron", Color.lightGray){{//铁
            hardness  = 1;//硬度
            cost  = 0.85f;//生产时间
            alwaysUnlocked  = false;//是否一开始就解锁
        }};

        Iron_Sulfide = new Item("Iron_Sulfide",Color.lightGray){{//硫化铁
            hardness  = 1;//硬度
            cost  = 7f;//生产时间
            alwaysUnlocked  = false;//是否一开始就解锁
        }};

        Iron_Oxide = new Item("Iron_Oxide",Color.lightGray){{//铁氧化物
            hardness  = 1;//硬度
            cost  = 4f;//生产时间
            alwaysUnlocked  = false;//是否一开始就解锁
        }};

        Iron_Plate = new Item("Iron_Plate",Color.lightGray){{//铁板
            hardness  = 1;//硬度
            cost  = 9f;//生产时间
            alwaysUnlocked  = false;//是否一开始就解锁
        }};

        Iron_Plate = new Item("HyperSense_Alloy",Color.rgb(255,40,25)){{//超感合金
            hardness  = 1;//硬度
            cost  = 1.5f;//生产时间
            alwaysUnlocked  = false;//是否一开始就解锁
        }};
    }
}

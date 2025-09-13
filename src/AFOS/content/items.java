package AFOS.content;

import arc.graphics.Color;
import mindustry.type.Item;



public class items {
    public static Item
            //铁产物
            Iron_Pre,Iron,Iron_Sulfide,Iron_Oxide,Iron_Plate;//铁//硫化铁//氧化铁//铁板


    public static void load(){
        Iron_Pre = new Item("Iron_Pre", Color.orange){{
            hardness  = 1;
            cost  = 0.6f;
            alwaysUnlocked  = true;
        }};
        Iron = new Item("Iron", Color.lightGray){{
            hardness  = 1;
            cost  = 0.85f;
            alwaysUnlocked  = false;
        }};
        Iron_Sulfide = new Item("Iron_Sulfide",Color.black){{
            hardness  = 1;
            cost  = 7f;
            alwaysUnlocked  = false;
        }};
        Iron_Oxide = new Item("Iron_Oxide",Color.red){{
            hardness  = 1;
            cost  = 4f;
            alwaysUnlocked  = false;
        }};
        Iron_Plate = new Item("Iron_Plate",Color.lightGray){{
            hardness  = 1;
            cost  = 1.5f;
            alwaysUnlocked  = false;
        }};
    }
}

package AFOS.content;


import arc.graphics.Color;
import mindustry.content.Fx;
import mindustry.content.Items;
import mindustry.content.Liquids;
import mindustry.gen.Sounds;
import mindustry.type.Category;
import mindustry.type.ItemStack;
import mindustry.world.Block;
import mindustry.world.blocks.production.GenericCrafter;
import mindustry.world.draw.DrawDefault;
import mindustry.world.draw.DrawFlame;
import mindustry.world.draw.DrawMulti;

import static mindustry.type.ItemStack.with;

public class FOSblocks {
    public static Block
    Iron_Refining_Furnace,Vulcanizing_Machine,Shallow_Mining_Drill;
    public static void load(){
        //-----------------------------------------------------------------------------------------------------------------------------------------------------------
        Iron_Refining_Furnace = new GenericCrafter("Iron_Refining_Furnace"){{
            requirements(Category.crafting, with(Items.copper,120, Items.lead,80,Items.silicon,40, FOSitems.Iron_Pre,120));
            consumeItems(with(FOSitems.Iron_Pre,2, Items.coal,1.5));//消耗
            outputItem = new ItemStack(FOSitems.Iron,1);//输出
            craftTime = 90f;//熔炼时间
            //精炼炉，消耗铁矿和硫=煤炭生产铁.
            size = 2;//大小
            hasItems = true;//有物品
            alwaysUnlocked = false;//解锁
            ambientSound = Sounds.smelter;//背景音
            ambientSoundVolume = 0.07f;//音量
            craftEffect = Fx.smeltsmoke;//熔炼效果
            drawer = new DrawMulti(new DrawDefault(), new DrawFlame(Color.valueOf("8AE0E3")));//效果
        }};
        //-----------------------------------------------------------------------------------------------------------------------------------------------------------
        Vulcanizing_Machine = new GenericCrafter("Vulcanizing_Machine"){{
            requirements(Category.crafting, with( Items.lead,80,Items.silicon,60, FOSitems.Iron,120));
            consumePower(0.6f);//消耗电
            consumeItems(with(FOSitems.Iron,1.2, Items.pyratite,1));//消耗
            outputItem = new ItemStack(FOSitems.Iron_Sulfide,1);//输出
            craftTime = 90f;//熔炼时间
            //硫化机，消耗铁和硫生产硫化铁.
            size = 2;//大小
            alwaysUnlocked = false;//解锁
            hasItems = true;//有物品
            ambientSound = Sounds.smelter;//背景音
            ambientSoundVolume = 0.07f;//音量
            craftEffect = Fx.smeltsmoke;//熔炼效果
            drawer = new DrawMulti(new DrawDefault(), new DrawFlame(Color.valueOf("ffef99")));//效果
        }};
        //-----------------------------------------------------------------------------------------------------------------------------------------------------------
        Shallow_Mining_Drill = new GenericCrafter("Shallow_Mining_Drill"){{
            requirements(Category.production, with(Items.copper, 150, Items.graphite, 175, Items.lead, 115));
            consumePower(0.7f);//消耗电
            consumeLiquid(Liquids.water, 0.11f);//消耗水
            outputItem = new ItemStack(FOSitems.Iron_Pre,2);//输出
            craftTime = 62f;//熔炼时间
            //浅层探矿钻，消耗水和电生产铁矿.
            size = 2;//大小
            alwaysUnlocked = true;//解锁
            liquidCapacity = 40f;//液体容量
            hasItems = true;//有物品
            updateEffect = Fx.pulverize;//熔炼效果
        }};
    }
}

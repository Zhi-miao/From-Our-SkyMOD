package AFOS;


import AFOS.content.FOSblocks;
import AFOS.content.FOSTechTree;
import arc.Events;
import arc.util.Time;
import mindustry.game.EventType;
import mindustry.mod.Mod;
import mindustry.ui.dialogs.BaseDialog;

import AFOS.content.FOSitems;

/**
 * From-Our-SkyMOD 主类
 * 继承自 Mindustry 的 Mod 基类，负责模组的初始化和内容加载
 */
public class FOSMod extends Mod {

    /**
     * 模组构造函数
     * 初始化模组并设置客户端加载事件监听
     */
    public FOSMod() {
        // 监听客户端加载完成事件
        Events.on(EventType.ClientLoadEvent.class, e -> {
            // 延迟10秒执行，确保游戏完全加载
            Time.run(10f, () -> {
                // 创建欢迎对话框
                BaseDialog dialog = new BaseDialog("欢迎游玩我的Mod");
                // 添加对话框内容
                dialog.cont.add("这是我们的天空！").row();
                // 一段时间后自动添加关闭按钮
                Time.run(100f, dialog::addCloseButton);
                // 显示对话框
                dialog.show();
            });
        });
    }

    /**
     * 加载模组内容
     * 重写父类方法，用于加载自定义游戏内容
     */
    @Override
    public void loadContent() {
        super.loadContent();  // 调用父类的内容加载方法
        FOSitems.load();  // 加载自定义游戏内容oad();
        FOSblocks.load();// 加载自定义游戏内容
        FOSTechTree.load();// 加载自定义游戏内容
    }
}

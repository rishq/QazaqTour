package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class zkj {
    public static final zkj PLAY_OPTION;
    public static final zkj SET_ANIMATION;
    public static final zkj SET_IMAGE_ASSETS;
    public static final zkj SET_PROGRESS;
    public static final zkj SET_REPEAT_COUNT;
    public static final zkj SET_REPEAT_MODE;
    public static final /* synthetic */ zkj[] b;

    static {
        zkj zkjVar = new zkj("SET_ANIMATION", 0);
        SET_ANIMATION = zkjVar;
        zkj zkjVar2 = new zkj("SET_PROGRESS", 1);
        SET_PROGRESS = zkjVar2;
        zkj zkjVar3 = new zkj("SET_REPEAT_MODE", 2);
        SET_REPEAT_MODE = zkjVar3;
        zkj zkjVar4 = new zkj("SET_REPEAT_COUNT", 3);
        SET_REPEAT_COUNT = zkjVar4;
        zkj zkjVar5 = new zkj("SET_IMAGE_ASSETS", 4);
        SET_IMAGE_ASSETS = zkjVar5;
        zkj zkjVar6 = new zkj("PLAY_OPTION", 5);
        PLAY_OPTION = zkjVar6;
        b = new zkj[]{zkjVar, zkjVar2, zkjVar3, zkjVar4, zkjVar5, zkjVar6};
    }

    public static zkj valueOf(String str) {
        return (zkj) Enum.valueOf(zkj.class, str);
    }

    public static zkj[] values() {
        return (zkj[]) b.clone();
    }
}

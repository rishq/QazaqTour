package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class xlj {
    public static final xlj NONE;
    public static final xlj PLAY;
    public static final xlj RESUME;
    public static final /* synthetic */ xlj[] b;

    static {
        xlj xljVar = new xlj("NONE", 0);
        NONE = xljVar;
        xlj xljVar2 = new xlj("PLAY", 1);
        PLAY = xljVar2;
        xlj xljVar3 = new xlj("RESUME", 2);
        RESUME = xljVar3;
        b = new xlj[]{xljVar, xljVar2, xljVar3};
    }

    public static xlj valueOf(String str) {
        return (xlj) Enum.valueOf(xlj.class, str);
    }

    public static xlj[] values() {
        return (xlj[]) b.clone();
    }
}

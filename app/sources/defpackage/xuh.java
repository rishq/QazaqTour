package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class xuh {
    public static final xuh Idle;
    public static final xuh LayingOut;
    public static final xuh LookaheadLayingOut;
    public static final xuh LookaheadMeasuring;
    public static final xuh Measuring;
    public static final /* synthetic */ xuh[] b;
    public static final /* synthetic */ yra c;

    static {
        xuh xuhVar = new xuh("Measuring", 0);
        Measuring = xuhVar;
        xuh xuhVar2 = new xuh("LookaheadMeasuring", 1);
        LookaheadMeasuring = xuhVar2;
        xuh xuhVar3 = new xuh("LayingOut", 2);
        LayingOut = xuhVar3;
        xuh xuhVar4 = new xuh("LookaheadLayingOut", 3);
        LookaheadLayingOut = xuhVar4;
        xuh xuhVar5 = new xuh("Idle", 4);
        Idle = xuhVar5;
        xuh[] xuhVarArr = {xuhVar, xuhVar2, xuhVar3, xuhVar4, xuhVar5};
        b = xuhVarArr;
        c = new yra(xuhVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static xuh valueOf(String str) {
        return (xuh) Enum.valueOf(xuh.class, str);
    }

    public static xuh[] values() {
        return (xuh[]) b.clone();
    }
}

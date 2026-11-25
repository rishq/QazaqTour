package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class xhy {
    public static final xhy BOTTOM;
    public static final xhy CENTER;
    public static final xhy DEFAULT;
    public static final xhy LEFT;
    public static final xhy RIGHT;
    public static final xhy TOP;
    public static final /* synthetic */ xhy[] b;
    public static final /* synthetic */ yra c;

    static {
        xhy xhyVar = new xhy("DEFAULT", 0);
        DEFAULT = xhyVar;
        xhy xhyVar2 = new xhy("TOP", 1);
        TOP = xhyVar2;
        xhy xhyVar3 = new xhy("BOTTOM", 2);
        BOTTOM = xhyVar3;
        xhy xhyVar4 = new xhy("CENTER", 3);
        CENTER = xhyVar4;
        xhy xhyVar5 = new xhy("LEFT", 4);
        LEFT = xhyVar5;
        xhy xhyVar6 = new xhy("RIGHT", 5);
        RIGHT = xhyVar6;
        xhy[] xhyVarArr = {xhyVar, xhyVar2, xhyVar3, xhyVar4, xhyVar5, xhyVar6};
        b = xhyVarArr;
        c = new yra(xhyVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static xhy valueOf(String str) {
        return (xhy) Enum.valueOf(xhy.class, str);
    }

    public static xhy[] values() {
        return (xhy[]) b.clone();
    }
}

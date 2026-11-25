package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class ltg {
    public static final ltg COUNTER;
    public static final ltg GAUGE;
    public static final ltg HISTOGRAM;
    public static final ltg OBSERVABLE_COUNTER;
    public static final ltg OBSERVABLE_GAUGE;
    public static final ltg OBSERVABLE_UP_DOWN_COUNTER;
    public static final ltg UP_DOWN_COUNTER;
    public static final /* synthetic */ ltg[] b;

    static {
        ltg ltgVar = new ltg("COUNTER", 0);
        COUNTER = ltgVar;
        ltg ltgVar2 = new ltg("UP_DOWN_COUNTER", 1);
        UP_DOWN_COUNTER = ltgVar2;
        ltg ltgVar3 = new ltg("HISTOGRAM", 2);
        HISTOGRAM = ltgVar3;
        ltg ltgVar4 = new ltg("OBSERVABLE_COUNTER", 3);
        OBSERVABLE_COUNTER = ltgVar4;
        ltg ltgVar5 = new ltg("OBSERVABLE_UP_DOWN_COUNTER", 4);
        OBSERVABLE_UP_DOWN_COUNTER = ltgVar5;
        ltg ltgVar6 = new ltg("OBSERVABLE_GAUGE", 5);
        OBSERVABLE_GAUGE = ltgVar6;
        ltg ltgVar7 = new ltg("GAUGE", 6);
        GAUGE = ltgVar7;
        b = new ltg[]{ltgVar, ltgVar2, ltgVar3, ltgVar4, ltgVar5, ltgVar6, ltgVar7};
    }

    public static ltg valueOf(String str) {
        return (ltg) Enum.valueOf(ltg.class, str);
    }

    public static ltg[] values() {
        return (ltg[]) b.clone();
    }
}

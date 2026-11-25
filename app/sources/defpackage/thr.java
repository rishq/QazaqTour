package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class thr {
    public static final thr FinalPlacement;
    public static final thr HeightMeasure;
    public static final thr WidthMeasure;
    public static final /* synthetic */ thr[] b;
    public static final /* synthetic */ yra c;

    static {
        thr thrVar = new thr("HeightMeasure", 0);
        HeightMeasure = thrVar;
        thr thrVar2 = new thr("WidthMeasure", 1);
        WidthMeasure = thrVar2;
        thr thrVar3 = new thr("FinalPlacement", 2);
        FinalPlacement = thrVar3;
        thr[] thrVarArr = {thrVar, thrVar2, thrVar3};
        b = thrVarArr;
        c = new yra(thrVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static thr valueOf(String str) {
        return (thr) Enum.valueOf(thr.class, str);
    }

    public static thr[] values() {
        return (thr[]) b.clone();
    }
}

package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class czg {
    public static final czg Max;
    public static final czg Min;
    public static final /* synthetic */ czg[] b;
    public static final /* synthetic */ yra c;

    static {
        czg czgVar = new czg("Min", 0);
        Min = czgVar;
        czg czgVar2 = new czg("Max", 1);
        Max = czgVar2;
        czg[] czgVarArr = {czgVar, czgVar2};
        b = czgVarArr;
        c = new yra(czgVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static czg valueOf(String str) {
        return (czg) Enum.valueOf(czg.class, str);
    }

    public static czg[] values() {
        return (czg[]) b.clone();
    }
}

package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class bzg {
    public static final bzg Max;
    public static final bzg Min;
    public static final /* synthetic */ bzg[] b;
    public static final /* synthetic */ yra c;

    static {
        bzg bzgVar = new bzg("Min", 0);
        Min = bzgVar;
        bzg bzgVar2 = new bzg("Max", 1);
        Max = bzgVar2;
        bzg[] bzgVarArr = {bzgVar, bzgVar2};
        b = bzgVarArr;
        c = new yra(bzgVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static bzg valueOf(String str) {
        return (bzg) Enum.valueOf(bzg.class, str);
    }

    public static bzg[] values() {
        return (bzg[]) b.clone();
    }
}

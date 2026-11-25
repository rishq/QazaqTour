package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class a5n {
    public static final a5n Max;
    public static final a5n Min;
    public static final /* synthetic */ a5n[] b;
    public static final /* synthetic */ yra c;

    static {
        a5n a5nVar = new a5n("Min", 0);
        Min = a5nVar;
        a5n a5nVar2 = new a5n("Max", 1);
        Max = a5nVar2;
        a5n[] a5nVarArr = {a5nVar, a5nVar2};
        b = a5nVarArr;
        c = new yra(a5nVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static a5n valueOf(String str) {
        return (a5n) Enum.valueOf(a5n.class, str);
    }

    public static a5n[] values() {
        return (a5n[]) b.clone();
    }
}

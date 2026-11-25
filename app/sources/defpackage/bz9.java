package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class bz9 {
    public static final bz9 REPORT;
    public static final /* synthetic */ bz9[] b;
    public static final /* synthetic */ yra c;

    static {
        bz9 bz9Var = new bz9("REPORT", 0);
        REPORT = bz9Var;
        bz9[] bz9VarArr = {bz9Var};
        b = bz9VarArr;
        c = new yra(bz9VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static bz9 valueOf(String str) {
        return (bz9) Enum.valueOf(bz9.class, str);
    }

    public static bz9[] values() {
        return (bz9[]) b.clone();
    }

    public final String getType() {
        return "report";
    }
}

package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class bi9 {
    public static final bi9 EndToStart;
    public static final bi9 StartToEnd;
    public static final /* synthetic */ bi9[] b;
    public static final /* synthetic */ yra c;

    static {
        bi9 bi9Var = new bi9("StartToEnd", 0);
        StartToEnd = bi9Var;
        bi9 bi9Var2 = new bi9("EndToStart", 1);
        EndToStart = bi9Var2;
        bi9[] bi9VarArr = {bi9Var, bi9Var2};
        b = bi9VarArr;
        c = new yra(bi9VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static bi9 valueOf(String str) {
        return (bi9) Enum.valueOf(bi9.class, str);
    }

    public static bi9[] values() {
        return (bi9[]) b.clone();
    }
}

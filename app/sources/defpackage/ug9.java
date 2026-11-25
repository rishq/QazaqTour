package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ug9 {
    public static final ug9 AFTER;
    public static final ug9 BEFORE;
    public static final ug9 ON;
    public static final /* synthetic */ ug9[] b;
    public static final /* synthetic */ yra c;

    static {
        ug9 ug9Var = new ug9("BEFORE", 0);
        BEFORE = ug9Var;
        ug9 ug9Var2 = new ug9("ON", 1);
        ON = ug9Var2;
        ug9 ug9Var3 = new ug9("AFTER", 2);
        AFTER = ug9Var3;
        ug9[] ug9VarArr = {ug9Var, ug9Var2, ug9Var3};
        b = ug9VarArr;
        c = new yra(ug9VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static ug9 valueOf(String str) {
        return (ug9) Enum.valueOf(ug9.class, str);
    }

    public static ug9[] values() {
        return (ug9[]) b.clone();
    }
}

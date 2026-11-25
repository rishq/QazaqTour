package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class lk9 {
    public static final kk9 Companion;
    public static final lk9 Line;
    public static final lk9 None;
    public static final lk9 Space;
    public static final lk9 b;
    public static final /* synthetic */ lk9[] c;
    public static final /* synthetic */ yra d;

    static {
        lk9 lk9Var = new lk9("None", 0);
        None = lk9Var;
        lk9 lk9Var2 = new lk9("Space", 1);
        Space = lk9Var2;
        lk9 lk9Var3 = new lk9("Line", 2);
        Line = lk9Var3;
        lk9[] lk9VarArr = {lk9Var, lk9Var2, lk9Var3};
        c = lk9VarArr;
        d = new yra(lk9VarArr);
        Companion = new kk9();
        b = lk9Var3;
    }

    public static wra getEntries() {
        return d;
    }

    public static lk9 valueOf(String str) {
        return (lk9) Enum.valueOf(lk9.class, str);
    }

    public static lk9[] values() {
        return (lk9[]) c.clone();
    }

    public final int getPriority() {
        return ordinal();
    }
}

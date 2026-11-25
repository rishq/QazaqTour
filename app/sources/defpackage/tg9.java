package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class tg9 {
    public static final tg9 Both;
    public static final tg9 Horizontal;
    public static final tg9 Vertical;
    public static final /* synthetic */ tg9[] b;
    public static final /* synthetic */ yra c;

    static {
        tg9 tg9Var = new tg9("Vertical", 0);
        Vertical = tg9Var;
        tg9 tg9Var2 = new tg9("Horizontal", 1);
        Horizontal = tg9Var2;
        tg9 tg9Var3 = new tg9("Both", 2);
        Both = tg9Var3;
        tg9[] tg9VarArr = {tg9Var, tg9Var2, tg9Var3};
        b = tg9VarArr;
        c = new yra(tg9VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static tg9 valueOf(String str) {
        return (tg9) Enum.valueOf(tg9.class, str);
    }

    public static tg9[] values() {
        return (tg9[]) b.clone();
    }
}

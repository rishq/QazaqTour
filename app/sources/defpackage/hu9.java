package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class hu9 {
    public static final hu9 Auto;
    public static final hu9 Fill;
    public static final /* synthetic */ hu9[] b;
    public static final /* synthetic */ yra c;

    static {
        hu9 hu9Var = new hu9("Auto", 0);
        Auto = hu9Var;
        hu9 hu9Var2 = new hu9("Fill", 1);
        Fill = hu9Var2;
        hu9[] hu9VarArr = {hu9Var, hu9Var2};
        b = hu9VarArr;
        c = new yra(hu9VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static hu9 valueOf(String str) {
        return (hu9) Enum.valueOf(hu9.class, str);
    }

    public static hu9[] values() {
        return (hu9[]) b.clone();
    }
}

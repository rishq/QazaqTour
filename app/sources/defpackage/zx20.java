package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class zx20 {
    public static final zx20 DAY_CLEAR;
    public static final zx20 DAY_RAINY;
    public static final zx20 NIGHT_CLEAR;
    public static final zx20 NIGHT_RAINY;
    public static final /* synthetic */ zx20[] b;
    public static final /* synthetic */ yra c;

    static {
        zx20 zx20Var = new zx20("DAY_CLEAR", 0);
        DAY_CLEAR = zx20Var;
        zx20 zx20Var2 = new zx20("DAY_RAINY", 1);
        DAY_RAINY = zx20Var2;
        zx20 zx20Var3 = new zx20("NIGHT_CLEAR", 2);
        NIGHT_CLEAR = zx20Var3;
        zx20 zx20Var4 = new zx20("NIGHT_RAINY", 3);
        NIGHT_RAINY = zx20Var4;
        zx20[] zx20VarArr = {zx20Var, zx20Var2, zx20Var3, zx20Var4};
        b = zx20VarArr;
        c = new yra(zx20VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static zx20 valueOf(String str) {
        return (zx20) Enum.valueOf(zx20.class, str);
    }

    public static zx20[] values() {
        return (zx20[]) b.clone();
    }

    public final boolean isNightTheme() {
        return this == NIGHT_CLEAR || this == NIGHT_RAINY;
    }
}

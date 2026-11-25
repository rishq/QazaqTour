package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class t14 {
    public static final t14 OFF;
    public static final t14 ON;
    public static final t14 ON_ALWAYS_FLASH;
    public static final t14 ON_AUTO_FLASH;
    public static final t14 ON_AUTO_FLASH_REDEYE;
    public static final t14 ON_EXTERNAL_FLASH;
    public static final t14 UNKNOWN;
    public static final /* synthetic */ t14[] b;

    static {
        t14 t14Var = new t14("UNKNOWN", 0);
        UNKNOWN = t14Var;
        t14 t14Var2 = new t14("OFF", 1);
        OFF = t14Var2;
        t14 t14Var3 = new t14("ON", 2);
        ON = t14Var3;
        t14 t14Var4 = new t14("ON_AUTO_FLASH", 3);
        ON_AUTO_FLASH = t14Var4;
        t14 t14Var5 = new t14("ON_ALWAYS_FLASH", 4);
        ON_ALWAYS_FLASH = t14Var5;
        t14 t14Var6 = new t14("ON_AUTO_FLASH_REDEYE", 5);
        ON_AUTO_FLASH_REDEYE = t14Var6;
        t14 t14Var7 = new t14("ON_EXTERNAL_FLASH", 6);
        ON_EXTERNAL_FLASH = t14Var7;
        b = new t14[]{t14Var, t14Var2, t14Var3, t14Var4, t14Var5, t14Var6, t14Var7};
    }

    public static t14 valueOf(String str) {
        return (t14) Enum.valueOf(t14.class, str);
    }

    public static t14[] values() {
        return (t14[]) b.clone();
    }
}

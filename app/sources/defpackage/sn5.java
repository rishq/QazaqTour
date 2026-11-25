package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'DAY_CLEAR' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class sn5 {
    public static final sn5 DAY_CLEAR;
    public static final sn5 DAY_RAINY;
    public static final sn5 NIGHT_CLEAR;
    public static final sn5 NIGHT_RAINY;
    public static final /* synthetic */ sn5[] d;
    public static final /* synthetic */ yra e;
    public final xfx b;
    public final zx20 c;

    static {
        mx8 mx8Var = zfx.a;
        b29 b29Var = b29.d;
        sn5 sn5Var = new sn5("DAY_CLEAR", 0, b29Var, zx20.DAY_CLEAR);
        DAY_CLEAR = sn5Var;
        f29 f29Var = f29.d;
        sn5 sn5Var2 = new sn5("NIGHT_CLEAR", 1, f29Var, zx20.NIGHT_CLEAR);
        NIGHT_CLEAR = sn5Var2;
        sn5 sn5Var3 = new sn5("DAY_RAINY", 2, b29Var, zx20.DAY_RAINY);
        DAY_RAINY = sn5Var3;
        sn5 sn5Var4 = new sn5("NIGHT_RAINY", 3, f29Var, zx20.NIGHT_RAINY);
        NIGHT_RAINY = sn5Var4;
        sn5[] sn5VarArr = {sn5Var, sn5Var2, sn5Var3, sn5Var4};
        d = sn5VarArr;
        e = new yra(sn5VarArr);
    }

    public sn5(String str, int i, xfx xfxVar, zx20 zx20Var) {
        super(str, i);
        this.b = xfxVar;
        this.c = zx20Var;
    }

    public static wra getEntries() {
        return e;
    }

    public static sn5 valueOf(String str) {
        return (sn5) Enum.valueOf(sn5.class, str);
    }

    public static sn5[] values() {
        return (sn5[]) d.clone();
    }

    public final xfx getTextColor() {
        return this.b;
    }

    public final zx20 getWeatherCardBackgroundTheme() {
        return this.c;
    }
}

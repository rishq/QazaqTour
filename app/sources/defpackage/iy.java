package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'Closure' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class iy {
    public static final iy Closure;
    public static final iy Danger;
    public static final iy Info;
    public static final /* synthetic */ iy[] e;
    public static final /* synthetic */ yra f;
    public final x8g b;
    public final ufx c;
    public final ufx d;

    static {
        zfx.a.getClass();
        mx8 mx8Var = mx8.a;
        bx8 bx8Var = bx8.E;
        d29 d29Var = d29.d;
        o29 o29Var = o29.d;
        iy iyVar = new iy("Closure", 0, bx8Var, d29Var, d29Var);
        Closure = iyVar;
        iy iyVar2 = new iy("Danger", 1, bx8.I, d29Var, d29Var);
        Danger = iyVar2;
        iy iyVar3 = new iy("Info", 2, bx8.r, z19.d, l29.d);
        Info = iyVar3;
        iy[] iyVarArr = {iyVar, iyVar2, iyVar3};
        e = iyVarArr;
        f = new yra(iyVarArr);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iy(String str, int i, x8g x8gVar, ufx ufxVar, ufx ufxVar2) {
        super(str, i);
        o29 o29Var = o29.d;
        this.b = x8gVar;
        this.c = ufxVar;
        this.d = ufxVar2;
    }

    public static wra getEntries() {
        return f;
    }

    public static iy valueOf(String str) {
        return (iy) Enum.valueOf(iy.class, str);
    }

    public static iy[] values() {
        return (iy[]) e.clone();
    }

    public final ufx getBodyTextColor() {
        return o29.d;
    }

    public final ufx getHeaderTextColor() {
        return this.d;
    }

    public final ufx getIconColor() {
        return this.c;
    }

    public final x8g getIconSource() {
        return this.b;
    }
}

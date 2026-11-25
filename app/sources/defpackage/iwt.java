package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'XYZ' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class iwt {
    public static final iwt XYZ;
    public static final iwt XZY;
    public static final iwt YXZ;
    public static final iwt YZX;
    public static final iwt ZXY;
    public static final iwt ZYX;
    public static final /* synthetic */ iwt[] e;
    public final md20 b;
    public final md20 c;
    public final md20 d;

    static {
        md20 md20Var = md20.X;
        md20 md20Var2 = md20.Y;
        md20 md20Var3 = md20.Z;
        iwt iwtVar = new iwt("XYZ", 0, md20Var, md20Var2, md20Var3);
        XYZ = iwtVar;
        iwt iwtVar2 = new iwt("XZY", 1, md20Var, md20Var3, md20Var2);
        XZY = iwtVar2;
        iwt iwtVar3 = new iwt("YXZ", 2, md20Var2, md20Var, md20Var3);
        YXZ = iwtVar3;
        iwt iwtVar4 = new iwt("YZX", 3, md20Var2, md20Var3, md20Var);
        YZX = iwtVar4;
        iwt iwtVar5 = new iwt("ZXY", 4, md20Var3, md20Var, md20Var2);
        ZXY = iwtVar5;
        iwt iwtVar6 = new iwt("ZYX", 5, md20Var3, md20Var2, md20Var);
        ZYX = iwtVar6;
        e = new iwt[]{iwtVar, iwtVar2, iwtVar3, iwtVar4, iwtVar5, iwtVar6};
    }

    public iwt(String str, int i, md20 md20Var, md20 md20Var2, md20 md20Var3) {
        super(str, i);
        this.b = md20Var;
        this.c = md20Var2;
        this.d = md20Var3;
    }

    public static iwt valueOf(String str) {
        return (iwt) Enum.valueOf(iwt.class, str);
    }

    public static iwt[] values() {
        return (iwt[]) e.clone();
    }

    public final md20 getPitch() {
        return this.c;
    }

    public final md20 getRoll() {
        return this.d;
    }

    public final md20 getYaw() {
        return this.b;
    }
}

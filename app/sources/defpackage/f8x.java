package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'Level1' uses external variables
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
public final class f8x {
    public static final f8x Level1;
    public static final f8x Level2;
    public static final f8x Level3;
    public static final f8x Level4;
    public static final f8x Level5;
    public static final /* synthetic */ f8x[] f;
    public static final /* synthetic */ yra g;
    public final riy b;
    public final viy c;
    public final boolean d;
    public final byte e;

    static {
        riy riyVar = riy.Size300;
        viy viyVar = viy.Size100;
        f8x f8xVar = new f8x("Level1", 0, riyVar, viyVar);
        Level1 = f8xVar;
        riy riyVar2 = riy.Size200;
        f8x f8xVar2 = new f8x("Level2", 1, riyVar2, viyVar);
        Level2 = f8xVar2;
        viy viyVar2 = viy.Size50;
        f8x f8xVar3 = new f8x("Level3", 2, riyVar2, viyVar2);
        Level3 = f8xVar3;
        riy riyVar3 = riy.Size100;
        f8x f8xVar4 = new f8x("Level4", 3, riyVar3, viyVar2);
        Level4 = f8xVar4;
        f8x f8xVar5 = new f8x("Level5", 4, riyVar3, viyVar2, true, 2);
        Level5 = f8xVar5;
        f8x[] f8xVarArr = {f8xVar, f8xVar2, f8xVar3, f8xVar4, f8xVar5};
        f = f8xVarArr;
        g = new yra(f8xVarArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public f8x(String str, int i, riy riyVar, viy viyVar, boolean z, int i2) {
        super(str, i);
        this.b = riyVar;
        this.c = viyVar;
        this.d = z;
        this.e = i2;
    }

    public static wra getEntries() {
        return g;
    }

    public static f8x valueOf(String str) {
        return (f8x) Enum.valueOf(f8x.class, str);
    }

    public static f8x[] values() {
        return (f8x[]) f.clone();
    }

    public final viy getLabelStyle() {
        return this.c;
    }

    /* JADX INFO: renamed from: getOverflow-gIe3tQ8, reason: not valid java name */
    public final int m408getOverflowgIe3tQ8() {
        return this.e;
    }

    public final riy getValueStyle() {
        return this.b;
    }

    public final boolean isStacked() {
        return this.d;
    }

    public f8x(String str, int i, riy riyVar, viy viyVar) {
        this(str, i, riyVar, viyVar, false, 1);
    }
}

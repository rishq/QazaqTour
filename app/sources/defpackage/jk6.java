package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'Disabled' uses external variables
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
public final class jk6 {
    public static final jk6 Destructive;
    public static final jk6 Disabled;
    public static final jk6 Enabled;
    public static final /* synthetic */ jk6[] d;
    public static final /* synthetic */ yra e;
    public final ufx b;
    public final ufx c;

    static {
        mx8 mx8Var = zfx.a;
        jk6 jk6Var = new jk6("Enabled", 0, l29.d, o29.d);
        Enabled = jk6Var;
        c29 c29Var = c29.d;
        jk6 jk6Var2 = new jk6("Disabled", 1, c29Var, c29Var);
        Disabled = jk6Var2;
        d29 d29Var = d29.d;
        jk6 jk6Var3 = new jk6("Destructive", 2, d29Var, d29Var);
        Destructive = jk6Var3;
        jk6[] jk6VarArr = {jk6Var, jk6Var2, jk6Var3};
        d = jk6VarArr;
        e = new yra(jk6VarArr);
    }

    public jk6(String str, int i, ufx ufxVar, ufx ufxVar2) {
        super(str, i);
        this.b = ufxVar;
        this.c = ufxVar2;
    }

    public static wra getEntries() {
        return e;
    }

    public static jk6 valueOf(String str) {
        return (jk6) Enum.valueOf(jk6.class, str);
    }

    public static jk6[] values() {
        return (jk6[]) d.clone();
    }

    public final ufx getLeadingTextColor() {
        return this.b;
    }

    public final ufx getTrailingTextColor() {
        return this.c;
    }
}

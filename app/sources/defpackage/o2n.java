package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'SplitRoute' uses external variables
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
public final class o2n {
    public static final o2n RouteSummary;
    public static final o2n SplitRoute;
    public static final /* synthetic */ o2n[] d;
    public static final /* synthetic */ yra e;
    public final long b;
    public final long c;

    static {
        vu9 vu9Var = wu9.c;
        cv9 cv9Var = cv9.MILLISECONDS;
        long jG0 = bb20.G0(250, cv9Var);
        cv9 cv9Var2 = cv9.MINUTES;
        o2n o2nVar = new o2n(0, jG0, bb20.G0(5, cv9Var2), "SplitRoute");
        SplitRoute = o2nVar;
        o2n o2nVar2 = new o2n(1, bb20.G0(500, cv9Var), bb20.G0(5, cv9Var2), "RouteSummary");
        RouteSummary = o2nVar2;
        o2n[] o2nVarArr = {o2nVar, o2nVar2};
        d = o2nVarArr;
        e = new yra(o2nVarArr);
    }

    public o2n(int i, long j, long j2, String str) {
        super(str, i);
        this.b = j;
        this.c = j2;
    }

    public static wra getEntries() {
        return e;
    }

    public static o2n valueOf(String str) {
        return (o2n) Enum.valueOf(o2n.class, str);
    }

    public static o2n[] values() {
        return (o2n[]) d.clone();
    }

    /* JADX INFO: renamed from: getInterval-UwyO8pc, reason: not valid java name */
    public final long m575getIntervalUwyO8pc() {
        return this.b;
    }

    /* JADX INFO: renamed from: getTimeout-UwyO8pc, reason: not valid java name */
    public final long m576getTimeoutUwyO8pc() {
        return this.c;
    }
}

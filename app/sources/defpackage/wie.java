package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 wie[], still in use, count: 1, list:
  (r0v1 wie[]) from 0x0097: CONSTRUCTOR (r0v1 wie[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:152) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class wie {
    OneHundredKilometers(0, "OneHundredKilometers"),
    TenKilometers(1, "TenKilometers"),
    OneKilometer(2, "OneKilometer"),
    OneHundredMeters(3, "OneHundredMeters"),
    TenMeters(4, "TenMeters"),
    OneMeter(5, "OneMeter"),
    TenCentimeters(6, "TenCentimeters"),
    OneCentimeter(7, "OneCentimeter"),
    OneMillimeter(8, "OneMillimeter");

    public static final /* synthetic */ yra e;
    public final byte b;
    public final double c;

    static {
        e = new yra(wieVarArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public wie(int i, String str) {
        super(str, i);
        this.b = i;
        this.c = d;
    }

    public static wra getEntries() {
        return e;
    }

    public static wie valueOf(String str) {
        return (wie) Enum.valueOf(wie.class, str);
    }

    public static wie[] values() {
        return (wie[]) d.clone();
    }

    public final int getDecimalPlaces() {
        return this.b;
    }

    public final double getPrecision() {
        return this.c;
    }
}

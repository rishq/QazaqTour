package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 aje[], still in use, count: 1, list:
  (r0v1 aje[]) from 0x0039: CONSTRUCTOR (r0v1 aje[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:58) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
/* JADX INFO: loaded from: classes4.dex */
public final class aje {
    NORTH(1, 'N'),
    SOUTH(-1, 'S'),
    EAST(1, 'E'),
    WEST(-1, 'W');

    public static final zie Companion = new zie();
    public static final /* synthetic */ yra e;
    public final char b;
    public final int c;

    static {
        e = new yra(new aje[]{r0, r1, r2, r3});
    }

    public aje(int i, char c) {
        super(str, i);
        this.b = c;
        this.c = i;
    }

    public static wra getEntries() {
        return e;
    }

    public static aje valueOf(String str) {
        return (aje) Enum.valueOf(aje.class, str);
    }

    public static aje[] values() {
        return (aje[]) d.clone();
    }

    public final char getChar() {
        return this.b;
    }

    public final int getSign() {
        return this.c;
    }

    public final boolean isLatitude() {
        return this == NORTH || this == SOUTH;
    }

    public final boolean isLongitude() {
        return this == EAST || this == WEST;
    }
}

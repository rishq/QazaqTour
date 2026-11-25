package defpackage;

import kotlin.ranges.IntRange;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 h5g[], still in use, count: 1, list:
  (r0v1 h5g[]) from 0x0060: CONSTRUCTOR (r0v1 h5g[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:97) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class h5g {
    SUCCESS(new IntRange(200, 299, 1)),
    BAD_REQUEST(400),
    TIMEOUT(408),
    PAYLOAD_TOO_LARGE(413),
    TOO_MANY_REQUESTS(429),
    FAILED(new IntRange(500, 599, 1));

    public static final /* synthetic */ yra d;
    public final IntRange b;

    static {
        d = new yra(h5gVarArr);
    }

    public h5g(int i) {
        this(new IntRange(i, i, 1));
    }

    public static wra getEntries() {
        return d;
    }

    public static h5g valueOf(String str) {
        return (h5g) Enum.valueOf(h5g.class, str);
    }

    public static h5g[] values() {
        return (h5g[]) c.clone();
    }

    public final IntRange getRange() {
        return this.b;
    }

    public final int getStatusCode() {
        return this.b.b;
    }

    public h5g(IntRange intRange) {
        super(str, i);
        this.b = intRange;
    }
}

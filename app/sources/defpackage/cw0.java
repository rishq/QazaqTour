package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 cw0[], still in use, count: 1, list:
  (r0v1 cw0[]) from 0x0075: CONSTRUCTOR (r0v1 cw0[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:118) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class cw0 {
    Unknown("unknown"),
    CurrentDay("current day"),
    DaysAfter1("days after 1"),
    DaysAfter2("days after 2"),
    DaysAfter3("days after 3"),
    DaysAfter4("days after 4"),
    DaysAfter5("days after 5"),
    DaysAfter6("days after 6"),
    DaysAfter7("days after 7");

    public static final bw0 Companion = new bw0();
    public static final /* synthetic */ yra d;
    public final String b;

    static {
        d = new yra(new cw0[]{r0, r1, r2, r3, r4, r5, r6, r7, r8});
    }

    public cw0(String str) {
        super(str, i);
        this.b = str;
    }

    public static wra getEntries() {
        return d;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0028  */
    /* JADX WARN: Code duplicated, block: B:19:? A[RETURN, SYNTHETIC] */
    public static final cw0 lookup(String str) {
        Companion.getClass();
        str.getClass();
        try {
            return valueOf(str);
        } catch (IllegalArgumentException unused) {
            for (cw0 cw0Var : values()) {
                if (Intrinsics.f(cw0Var.getAnalyticsValue(), str)) {
                    if (cw0Var == null) {
                        return Unknown;
                    }
                    return cw0Var;
                }
            }
            cw0Var = null;
            if (cw0Var == null) {
                return Unknown;
            }
            return cw0Var;
        }
    }

    public static cw0 valueOf(String str) {
        return (cw0) Enum.valueOf(cw0.class, str);
    }

    public static cw0[] values() {
        return (cw0[]) c.clone();
    }

    public final String getAnalyticsValue() {
        return this.b;
    }
}

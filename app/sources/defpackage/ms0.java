package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 ms0[], still in use, count: 1, list:
  (r0v1 ms0[]) from 0x0038: CONSTRUCTOR (r0v1 ms0[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:57) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class ms0 {
    Unknown("unknown"),
    Completed("completed"),
    NotCompleted("not_completed"),
    VerifiedCompleted("verified_completed");

    public static final ls0 Companion = new ls0();
    public static final /* synthetic */ yra d;
    public final String b;

    static {
        d = new yra(new ms0[]{r0, r1, r2, r3});
    }

    public ms0(String str) {
        super(str, i);
        this.b = str;
    }

    public static wra getEntries() {
        return d;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0028  */
    /* JADX WARN: Code duplicated, block: B:19:? A[RETURN, SYNTHETIC] */
    public static final ms0 lookup(String str) {
        Companion.getClass();
        str.getClass();
        try {
            return valueOf(str);
        } catch (IllegalArgumentException unused) {
            for (ms0 ms0Var : values()) {
                if (Intrinsics.f(ms0Var.getAnalyticsValue(), str)) {
                    if (ms0Var == null) {
                        return Unknown;
                    }
                    return ms0Var;
                }
            }
            ms0Var = null;
            if (ms0Var == null) {
                return Unknown;
            }
            return ms0Var;
        }
    }

    public static ms0 valueOf(String str) {
        return (ms0) Enum.valueOf(ms0.class, str);
    }

    public static ms0[] values() {
        return (ms0[]) c.clone();
    }

    public final String getAnalyticsValue() {
        return this.b;
    }
}

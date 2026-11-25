package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 ou0[], still in use, count: 1, list:
  (r0v1 ou0[]) from 0x002c: CONSTRUCTOR (r0v1 ou0[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:45) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class ou0 {
    Unknown("unknown"),
    ActivityDetailsPage("activity details page"),
    PostActivitySheet("post-activity sheet");

    public static final nu0 Companion = new nu0();
    public static final /* synthetic */ yra d;
    public final String b;

    static {
        d = new yra(new ou0[]{r0, r1, r2});
    }

    public ou0(String str) {
        super(str, i);
        this.b = str;
    }

    public static wra getEntries() {
        return d;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0028  */
    /* JADX WARN: Code duplicated, block: B:19:? A[RETURN, SYNTHETIC] */
    public static final ou0 lookup(String str) {
        Companion.getClass();
        str.getClass();
        try {
            return valueOf(str);
        } catch (IllegalArgumentException unused) {
            for (ou0 ou0Var : values()) {
                if (Intrinsics.f(ou0Var.getAnalyticsValue(), str)) {
                    if (ou0Var == null) {
                        return Unknown;
                    }
                    return ou0Var;
                }
            }
            ou0Var = null;
            if (ou0Var == null) {
                return Unknown;
            }
            return ou0Var;
        }
    }

    public static ou0 valueOf(String str) {
        return (ou0) Enum.valueOf(ou0.class, str);
    }

    public static ou0[] values() {
        return (ou0[]) c.clone();
    }

    public final String getAnalyticsValue() {
        return this.b;
    }
}

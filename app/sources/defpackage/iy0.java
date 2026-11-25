package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 iy0[], still in use, count: 1, list:
  (r0v1 iy0[]) from 0x005c: CONSTRUCTOR (r0v1 iy0[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:93) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class iy0 {
    Unknown("unknown"),
    Category("category"),
    Coordinate("coordinate"),
    Description("description"),
    Global("global"),
    Name("name"),
    Privacy("privacy");

    public static final hy0 Companion = new hy0();
    public static final /* synthetic */ yra d;
    public final String b;

    static {
        d = new yra(new iy0[]{r0, r1, r2, r3, r4, r5, r6});
    }

    public iy0(String str) {
        super(str, i);
        this.b = str;
    }

    public static wra getEntries() {
        return d;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0028  */
    /* JADX WARN: Code duplicated, block: B:19:? A[RETURN, SYNTHETIC] */
    public static final iy0 lookup(String str) {
        Companion.getClass();
        str.getClass();
        try {
            return valueOf(str);
        } catch (IllegalArgumentException unused) {
            for (iy0 iy0Var : values()) {
                if (Intrinsics.f(iy0Var.getAnalyticsValue(), str)) {
                    if (iy0Var == null) {
                        return Unknown;
                    }
                    return iy0Var;
                }
            }
            iy0Var = null;
            if (iy0Var == null) {
                return Unknown;
            }
            return iy0Var;
        }
    }

    public static iy0 valueOf(String str) {
        return (iy0) Enum.valueOf(iy0.class, str);
    }

    public static iy0[] values() {
        return (iy0[]) c.clone();
    }

    public final String getAnalyticsValue() {
        return this.b;
    }
}

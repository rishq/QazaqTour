package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v3 wx0[], still in use, count: 1, list:
  (r0v3 wx0[]) from 0x00ba: CONSTRUCTOR (r0v3 wx0[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:187) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class wx0 {
    Unknown("unknown"),
    Am10("am 10"),
    Am11("am 11"),
    Am6("am 6"),
    Am7("am 7"),
    Am8("am 8"),
    Am9("am 9"),
    Pm1("pm 1"),
    Pm12("pm 12"),
    Pm2("pm 2"),
    Pm3("pm 3"),
    Pm4("pm 4"),
    Pm5("pm 5"),
    Pm6("pm 6");

    public static final vx0 Companion = new vx0();
    public static final /* synthetic */ yra d;
    public final String b;

    static {
        d = new yra(new wx0[]{r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13});
    }

    public wx0(String str) {
        super(str, i);
        this.b = str;
    }

    public static wra getEntries() {
        return d;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0028  */
    /* JADX WARN: Code duplicated, block: B:19:? A[RETURN, SYNTHETIC] */
    public static final wx0 lookup(String str) {
        Companion.getClass();
        str.getClass();
        try {
            return valueOf(str);
        } catch (IllegalArgumentException unused) {
            for (wx0 wx0Var : values()) {
                if (Intrinsics.f(wx0Var.getAnalyticsValue(), str)) {
                    if (wx0Var == null) {
                        return Unknown;
                    }
                    return wx0Var;
                }
            }
            wx0Var = null;
            if (wx0Var == null) {
                return Unknown;
            }
            return wx0Var;
        }
    }

    public static wx0 valueOf(String str) {
        return (wx0) Enum.valueOf(wx0.class, str);
    }

    public static wx0[] values() {
        return (wx0[]) c.clone();
    }

    public final String getAnalyticsValue() {
        return this.b;
    }
}

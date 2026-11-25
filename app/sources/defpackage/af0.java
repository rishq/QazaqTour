package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 af0[], still in use, count: 1, list:
  (r0v1 af0[]) from 0x005c: CONSTRUCTOR (r0v1 af0[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:93) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class af0 {
    Unknown("unknown"),
    Feed("feed"),
    IndividualFirstPartyPost("individual first party post"),
    IndividualThirdPartyPost("individual third party post"),
    LocationFeed("location feed"),
    MyPosts("my posts"),
    ThirdPartyProfilePosts("third party profile posts");

    public static final ze0 Companion = new ze0();
    public static final /* synthetic */ yra d;
    public final String b;

    static {
        d = new yra(new af0[]{r0, r1, r2, r3, r4, r5, r6});
    }

    public af0(String str) {
        super(str, i);
        this.b = str;
    }

    public static wra getEntries() {
        return d;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0028  */
    /* JADX WARN: Code duplicated, block: B:19:? A[RETURN, SYNTHETIC] */
    public static final af0 lookup(String str) {
        Companion.getClass();
        str.getClass();
        try {
            return valueOf(str);
        } catch (IllegalArgumentException unused) {
            for (af0 af0Var : values()) {
                if (Intrinsics.f(af0Var.getAnalyticsValue(), str)) {
                    if (af0Var == null) {
                        return Unknown;
                    }
                    return af0Var;
                }
            }
            af0Var = null;
            if (af0Var == null) {
                return Unknown;
            }
            return af0Var;
        }
    }

    public static af0 valueOf(String str) {
        return (af0) Enum.valueOf(af0.class, str);
    }

    public static af0[] values() {
        return (af0[]) c.clone();
    }

    public final String getAnalyticsValue() {
        return this.b;
    }
}

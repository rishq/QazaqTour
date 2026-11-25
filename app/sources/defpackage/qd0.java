package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 qd0[], still in use, count: 1, list:
  (r0v1 qd0[]) from 0x005c: CONSTRUCTOR (r0v1 qd0[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:93) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class qd0 {
    Unknown("unknown"),
    CustomRouteSaved("custom route saved"),
    DeepLink("deep link"),
    NavigatorOverviewList("navigator overview list"),
    NavigatorTitle("navigator title"),
    SavedTab("saved tab"),
    ThirdPartyProfile("third party profile");

    public static final pd0 Companion = new pd0();
    public static final /* synthetic */ yra d;
    public final String b;

    static {
        d = new yra(new qd0[]{r0, r1, r2, r3, r4, r5, r6});
    }

    public qd0(String str) {
        super(str, i);
        this.b = str;
    }

    public static wra getEntries() {
        return d;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0028  */
    /* JADX WARN: Code duplicated, block: B:19:? A[RETURN, SYNTHETIC] */
    public static final qd0 lookup(String str) {
        Companion.getClass();
        str.getClass();
        try {
            return valueOf(str);
        } catch (IllegalArgumentException unused) {
            for (qd0 qd0Var : values()) {
                if (Intrinsics.f(qd0Var.getAnalyticsValue(), str)) {
                    if (qd0Var == null) {
                        return Unknown;
                    }
                    return qd0Var;
                }
            }
            qd0Var = null;
            if (qd0Var == null) {
                return Unknown;
            }
            return qd0Var;
        }
    }

    public static qd0 valueOf(String str) {
        return (qd0) Enum.valueOf(qd0.class, str);
    }

    public static qd0[] values() {
        return (qd0[]) c.clone();
    }

    public final String getAnalyticsValue() {
        return this.b;
    }
}

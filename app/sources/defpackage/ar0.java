package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 ar0[], still in use, count: 1, list:
  (r0v1 ar0[]) from 0x009c: CONSTRUCTOR (r0v1 ar0[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:157) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class ar0 {
    Unknown("unknown"),
    Activity(ggz.ACTIVITY),
    Comment("comment"),
    ConditionReport("condition report"),
    List("list"),
    Map(b40.PRESENTATION_TYPE_MAP),
    Photo(a8k.MAP_MARKER_TYPE),
    ProfilePhoto("profile photo"),
    Review("review"),
    Trail("trail"),
    User("user"),
    Waypoint(zq20.MAP_MARKER_TYPE);

    public static final zq0 Companion = new zq0();
    public static final /* synthetic */ yra d;
    public final String b;

    static {
        d = new yra(new ar0[]{r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11});
    }

    public ar0(String str) {
        super(str, i);
        this.b = str;
    }

    public static wra getEntries() {
        return d;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0028  */
    /* JADX WARN: Code duplicated, block: B:19:? A[RETURN, SYNTHETIC] */
    public static final ar0 lookup(String str) {
        Companion.getClass();
        str.getClass();
        try {
            return valueOf(str);
        } catch (IllegalArgumentException unused) {
            for (ar0 ar0Var : values()) {
                if (Intrinsics.f(ar0Var.getAnalyticsValue(), str)) {
                    if (ar0Var == null) {
                        return Unknown;
                    }
                    return ar0Var;
                }
            }
            ar0Var = null;
            if (ar0Var == null) {
                return Unknown;
            }
            return ar0Var;
        }
    }

    public static ar0 valueOf(String str) {
        return (ar0) Enum.valueOf(ar0.class, str);
    }

    public static ar0[] values() {
        return (ar0[]) c.clone();
    }

    public final String getAnalyticsValue() {
        return this.b;
    }
}

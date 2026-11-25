package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v21 gg0[], still in use, count: 1, list:
  (r0v21 gg0[]) from 0x0133: CONSTRUCTOR (r0v21 gg0[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:308) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class gg0 {
    Unknown("unknown"),
    Backpacking("backpacking"),
    BikingMtn("biking-mtn"),
    BikingRoad("biking-road"),
    BikingTouring("biking-touring"),
    Birding("birding"),
    Camping("camping"),
    Fishing("fishing"),
    Hiking("hiking"),
    Horseback("horseback"),
    Ohv("ohv"),
    PaddleSports("paddle-sports"),
    RockClimbing("rock-climbing"),
    Running("running"),
    RunningTrail("running-trail"),
    ScenicDriving("scenic-driving"),
    Skiing("skiing"),
    SkiingCross("skiing-cross"),
    Snowshoeing("snowshoeing"),
    ViaFerrata("via-ferrata"),
    Walking("walking");

    public static final fg0 Companion = new fg0();
    public static final /* synthetic */ yra d;
    public final String b;

    static {
        d = new yra(new gg0[]{r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r0, r1, r0, r1, r0, r1});
    }

    public gg0(String str) {
        super(str, i);
        this.b = str;
    }

    public static wra getEntries() {
        return d;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0028  */
    /* JADX WARN: Code duplicated, block: B:19:? A[RETURN, SYNTHETIC] */
    public static final gg0 lookup(String str) {
        Companion.getClass();
        str.getClass();
        try {
            return valueOf(str);
        } catch (IllegalArgumentException unused) {
            for (gg0 gg0Var : values()) {
                if (Intrinsics.f(gg0Var.getAnalyticsValue(), str)) {
                    if (gg0Var == null) {
                        return Unknown;
                    }
                    return gg0Var;
                }
            }
            gg0Var = null;
            if (gg0Var == null) {
                return Unknown;
            }
            return gg0Var;
        }
    }

    public static gg0 valueOf(String str) {
        return (gg0) Enum.valueOf(gg0.class, str);
    }

    public static gg0[] values() {
        return (gg0[]) c.clone();
    }

    public final String getAnalyticsValue() {
        return this.b;
    }
}

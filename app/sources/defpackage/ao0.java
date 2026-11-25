package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v17 ao0[], still in use, count: 1, list:
  (r0v17 ao0[]) from 0x00ef: CONSTRUCTOR (r0v17 ao0[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:240) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class ao0 {
    Unknown("unknown"),
    BackToNavMap("back to nav map"),
    FeedInitialConnectWithFriends("feed initial connect with friends"),
    GeneralError("general error"),
    ImageFailedToLoad("image failed to load"),
    ImageLoadingOrSlowNetwork("image loading or slow network"),
    LocationNotAuthorized("location not authorized"),
    MapDownloadFail("map download fail"),
    NoContent("no content"),
    NoGps("no gps"),
    NoService("no service"),
    PartialErrorNoKeyLoad("partial error no key load"),
    PartialErrorNoReviewsOrWeather("partial error no reviews or weather"),
    PartialErrorNoSurfaceType("partial error no surface type"),
    RetryTurn("retry turn"),
    RouteTooLong("route too long"),
    ServerError("server error");

    public static final zn0 Companion = new zn0();
    public static final /* synthetic */ yra d;
    public final String b;

    static {
        d = new yra(new ao0[]{r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r0, r1});
    }

    public ao0(String str) {
        super(str, i);
        this.b = str;
    }

    public static wra getEntries() {
        return d;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0028  */
    /* JADX WARN: Code duplicated, block: B:19:? A[RETURN, SYNTHETIC] */
    public static final ao0 lookup(String str) {
        Companion.getClass();
        str.getClass();
        try {
            return valueOf(str);
        } catch (IllegalArgumentException unused) {
            for (ao0 ao0Var : values()) {
                if (Intrinsics.f(ao0Var.getAnalyticsValue(), str)) {
                    if (ao0Var == null) {
                        return Unknown;
                    }
                    return ao0Var;
                }
            }
            ao0Var = null;
            if (ao0Var == null) {
                return Unknown;
            }
            return ao0Var;
        }
    }

    public static ao0 valueOf(String str) {
        return (ao0) Enum.valueOf(ao0.class, str);
    }

    public static ao0[] values() {
        return (ao0[]) c.clone();
    }

    public final String getAnalyticsValue() {
        return this.b;
    }
}

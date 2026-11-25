package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v4 gl0[], still in use, count: 1, list:
  (r0v4 gl0[]) from 0x00cb: CONSTRUCTOR (r0v4 gl0[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:204) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class gl0 {
    Unknown("unknown"),
    AppTerminated("app_terminated"),
    DiskFull("disk_full"),
    DownloadCancelledBySystem("download_cancelled_by_system"),
    DownloadCancelledByUser("download_cancelled_by_user"),
    MapboxError("mapbox_error"),
    NetworkConnectionFailed("network_connection_failed"),
    NetworkTimeout("network_timeout"),
    NetworkUnavailable("network_unavailable"),
    Other("other"),
    PreparationFailed("preparation_failed"),
    RegionCreationFailed("region_creation_failed"),
    ResourcesMissing("resources_missing"),
    StylePackLoadFailed("style_pack_load_failed"),
    TileLimitExceeded("tile_limit_exceeded");

    public static final fl0 Companion = new fl0();
    public static final /* synthetic */ yra d;
    public final String b;

    static {
        d = new yra(new gl0[]{r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14});
    }

    public gl0(String str) {
        super(str, i);
        this.b = str;
    }

    public static wra getEntries() {
        return d;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0028  */
    /* JADX WARN: Code duplicated, block: B:19:? A[RETURN, SYNTHETIC] */
    public static final gl0 lookup(String str) {
        Companion.getClass();
        str.getClass();
        try {
            return valueOf(str);
        } catch (IllegalArgumentException unused) {
            for (gl0 gl0Var : values()) {
                if (Intrinsics.f(gl0Var.getAnalyticsValue(), str)) {
                    if (gl0Var == null) {
                        return Unknown;
                    }
                    return gl0Var;
                }
            }
            gl0Var = null;
            if (gl0Var == null) {
                return Unknown;
            }
            return gl0Var;
        }
    }

    public static gl0 valueOf(String str) {
        return (gl0) Enum.valueOf(gl0.class, str);
    }

    public static gl0[] values() {
        return (gl0[]) c.clone();
    }

    public final String getAnalyticsValue() {
        return this.b;
    }
}

package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v28 sh0[], still in use, count: 1, list:
  (r0v28 sh0[]) from 0x01aa: CONSTRUCTOR (r0v28 sh0[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:427) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class sh0 {
    Unknown("unknown"),
    ActivityUpload("activity_upload"),
    AutoSendRouteToGarmin("auto_send_route_to_garmin"),
    DownloadListFailed("download list failed"),
    DownloadAreaChooseSmallerArea("download_area_choose_smaller_area"),
    DownloadAreaNoTrailsPresent("download_area_no_trails_present"),
    LiveShareDeactivation("live_share_deactivation"),
    LiveShareEndTime("live_share_end_time"),
    LiveShareLinkExpired("live_share_link_expired"),
    LiveShareOfflineAlert("live_share_offline_alert"),
    MapLoadTimeout("map_load_timeout"),
    NetworkConnection("network_connection"),
    NoTrailClusterFound("no_trail_cluster_found"),
    NoTrailFound("no_trail_found"),
    NoTrailId("no_trail_id"),
    NotEnoughSpace("not_enough_space"),
    ObservationIdNoResult("observation_id_no_result"),
    ObservationIdServerError("observation_id_server_error"),
    ObservationIdTimeoutError("observation_id_timeout_error"),
    PlusDowngrade("plus_downgrade"),
    PurchasePlatformRedirect("purchase_platform_redirect"),
    RestoreInstanceState("restore_instance_state"),
    RouteExport("route_export"),
    RouteUpload("route_upload"),
    SendRouteToCoros("send_route_to_coros"),
    SendRouteToGarmin("send_route_to_garmin"),
    TrailPinPlacement("trail_pin_placement"),
    UpsellError("upsell_error");

    public static final rh0 Companion = new rh0();
    public static final /* synthetic */ yra d;
    public final String b;

    static {
        d = new yra(new sh0[]{r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0});
    }

    public sh0(String str) {
        super(str, i);
        this.b = str;
    }

    public static wra getEntries() {
        return d;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0028  */
    /* JADX WARN: Code duplicated, block: B:19:? A[RETURN, SYNTHETIC] */
    public static final sh0 lookup(String str) {
        Companion.getClass();
        str.getClass();
        try {
            return valueOf(str);
        } catch (IllegalArgumentException unused) {
            for (sh0 sh0Var : values()) {
                if (Intrinsics.f(sh0Var.getAnalyticsValue(), str)) {
                    if (sh0Var == null) {
                        return Unknown;
                    }
                    return sh0Var;
                }
            }
            sh0Var = null;
            if (sh0Var == null) {
                return Unknown;
            }
            return sh0Var;
        }
    }

    public static sh0 valueOf(String str) {
        return (sh0) Enum.valueOf(sh0.class, str);
    }

    public static sh0[] values() {
        return (sh0[]) c.clone();
    }

    public final String getAnalyticsValue() {
        return this.b;
    }
}

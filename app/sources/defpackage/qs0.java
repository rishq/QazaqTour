package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v44 qs0[], still in use, count: 1, list:
  (r0v44 qs0[]) from 0x02c9: CONSTRUCTOR (r0v44 qs0[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:714) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class qs0 {
    Unknown("unknown"),
    About("about"),
    Advanced("advanced"),
    AppleHealth("apple_health"),
    Calories("calories"),
    Chatbot("chatbot"),
    Clear("clear"),
    ConnectADevice("connect_a_device"),
    ContactSettings("contact_settings"),
    CoordinateSystem("coordinate_system"),
    Coros("coros"),
    DeleteAccount("delete_account"),
    DownloadedMapTypes("downloaded_map_types"),
    Email("email"),
    EmailLanguage("email_language"),
    EmailPreferences("email_preferences"),
    Facebook("facebook"),
    GarminConnect("garmin_connect"),
    giftCards("giftCards"),
    GiftMemberships("gift_memberships"),
    GpsTracking("gps_tracking"),
    HealthConnect("health_connect"),
    Help("help"),
    Logout("logout"),
    ManageSubscription("manage_subscription"),
    MapDownload("map_download"),
    MapSource("map_source"),
    Maps3d("maps_3d"),
    MapsDownloadNetwork("maps_download_network"),
    OpenSourceAttribution("open_source_attribution"),
    ParkPassBundle("park_pass_bundle"),
    PaymentMethod("payment_method"),
    PrivacyPolicy("privacy_policy"),
    PrivacySettings("privacy_settings"),
    PushNotifications("push_notifications"),
    Rate("rate"),
    ReiMembership("rei_membership"),
    Restore("restore"),
    Share("share"),
    Shop("shop"),
    Speed("speed"),
    Terms("terms"),
    Tracking("tracking"),
    Units("units"),
    Upgrade("upgrade");

    public static final ps0 Companion = new ps0();
    public static final /* synthetic */ yra d;
    public final String b;

    static {
        d = new yra(new qs0[]{r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r0, r1, r0, r1, r2, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0});
    }

    public qs0(String str) {
        super(str, i);
        this.b = str;
    }

    public static wra getEntries() {
        return d;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0028  */
    /* JADX WARN: Code duplicated, block: B:19:? A[RETURN, SYNTHETIC] */
    public static final qs0 lookup(String str) {
        Companion.getClass();
        str.getClass();
        try {
            return valueOf(str);
        } catch (IllegalArgumentException unused) {
            for (qs0 qs0Var : values()) {
                if (Intrinsics.f(qs0Var.getAnalyticsValue(), str)) {
                    if (qs0Var == null) {
                        return Unknown;
                    }
                    return qs0Var;
                }
            }
            qs0Var = null;
            if (qs0Var == null) {
                return Unknown;
            }
            return qs0Var;
        }
    }

    public static qs0 valueOf(String str) {
        return (qs0) Enum.valueOf(qs0.class, str);
    }

    public static qs0[] values() {
        return (qs0[]) c.clone();
    }

    public final String getAnalyticsValue() {
        return this.b;
    }
}

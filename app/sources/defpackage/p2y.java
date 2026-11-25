package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v30 p2y[], still in use, count: 1, list:
  (r0v30 p2y[]) from 0x01cc: CONSTRUCTOR (r0v30 p2y[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:461) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class p2y {
    AppLaunch("app_launch"),
    PostLogin("post_login"),
    PostProfileRefresh("post_profile_refresh"),
    PostLogout("post_logout"),
    MapTileCacheReset("map_tile_cache_reset"),
    UserDatabaseReset("user_database_reset"),
    SettingsClosed("settings_closed"),
    PrivacyPreferenceChanged("privacy_preference_changed"),
    GdprPreferenceChanged("gdpr_preference_changed"),
    RecordingSaved("recording_saved"),
    RecordingDeleted("recording_deleted"),
    PhotoUploaded("photo_uploaded"),
    PhotoDeleted("photo_deleted"),
    ReviewUploaded("review_uploaded"),
    ReviewDeleted("review_deleted"),
    ListCreated("list_created"),
    ListUpdated("list_updated"),
    ListItemAdded("list_item_added"),
    ListItemRemoved("list_item_removed"),
    CompletedListItemRemoved("completed_list_item_removed"),
    TrailCompletionToggled("trail_completion_toggled"),
    ContentListRefreshed("content_list_refreshed"),
    ContentListScreenExited("content_list_screen_exited"),
    CollabListPollDetectedChange("collab_list_poll_detected_change"),
    ListLeft("list_left"),
    ListMembershipChanged("list_membership_changed"),
    DeviceIntegrationChanged("device_integration_changed"),
    CustomRouteSaved("custom_route_saved"),
    CustomRouteDeleted("custom_route_deleted"),
    DebugDrawerSyncToolbox("debug_drawer_sync_toolbox");

    public static final /* synthetic */ yra d;
    public final String b;

    static {
        d = new yra(p2yVarArr);
    }

    public p2y(String str) {
        super(str, i);
        this.b = str;
    }

    public static wra getEntries() {
        return d;
    }

    public static p2y valueOf(String str) {
        return (p2y) Enum.valueOf(p2y.class, str);
    }

    public static p2y[] values() {
        return (p2y[]) c.clone();
    }

    public final String getAnalyticsValue() {
        return this.b;
    }
}

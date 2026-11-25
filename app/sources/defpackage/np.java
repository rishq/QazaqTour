package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class np implements lzq {
    public static final np c = new np(0);
    public static final np d = new np(1);
    public static final np e = new np(2);
    public static final np f = new np(3);
    public static final np g = new np(4);
    public static final np h = new np(5);
    public final /* synthetic */ byte b;

    public /* synthetic */ np(byte b) {
        this.b = b;
    }

    @Override // defpackage.lzq
    public final String getName() {
        switch (this.b) {
            case 0:
                return "CLEAR_ADA_HISTORY";
            case 1:
                return "AF_WEB_DEVICE_ID";
            case 2:
                return "landmark_lens_is_first_time_user";
            case 3:
                return "last_ip_country_code";
            case 4:
                return "persistent_auth_can_backup_on_startup";
            case 5:
                return "TRACKER_CONTENT_SAVED_TIMESTAMP";
            case 6:
                return "crop_recording_tooltip_crop_activity_opened";
            case 7:
                return "crop_recording_tooltip_dismissal_count";
            case 8:
                return "crop_recording_tooltip_expiration_date";
            case 9:
                return "crop_recording_tooltip_sessions_since_dismissal";
            default:
                return "peak_tooltips_plus_cooldown_time";
        }
    }
}

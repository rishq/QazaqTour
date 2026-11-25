package defpackage;

import com.google.android.gms.common.Feature;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class ov60 {
    public static final Feature a;
    public static final Feature b;
    public static final Feature c;
    public static final Feature d;
    public static final Feature e;
    public static final Feature f;
    public static final Feature[] g;

    static {
        Feature feature = new Feature("name_ulr_private", -1, 1L, true);
        Feature feature2 = new Feature("name_sleep_segment_request", -1, 1L, true);
        a = feature2;
        Feature feature3 = new Feature("get_last_activity_feature_id", -1, 1L, true);
        Feature feature4 = new Feature("support_context_feature_id", -1, 1L, true);
        Feature feature5 = new Feature("get_current_location", -1, 2L, true);
        b = feature5;
        Feature feature6 = new Feature("get_last_location_with_request", -1, 1L, true);
        c = feature6;
        Feature feature7 = new Feature("set_mock_mode_with_callback", -1, 1L, true);
        d = feature7;
        Feature feature8 = new Feature("set_mock_location_with_callback", -1, 1L, true);
        e = feature8;
        Feature feature9 = new Feature("inject_location_with_callback", -1, 1L, true);
        Feature feature10 = new Feature("location_updates_with_callback", -1, 1L, true);
        f = feature10;
        g = new Feature[]{feature, feature2, feature3, feature4, feature5, feature6, feature7, feature8, feature9, feature10, new Feature("use_safe_parcelable_in_intents", -1, 1L, false), new Feature("flp_debug_updates", -1, 1L, true), new Feature("google_location_accuracy_enabled", -1, 1L, true), new Feature("geofences_with_callback", -1, 1L, true), new Feature("location_enabled", -1, 1L, true)};
    }
}

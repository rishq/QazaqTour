package defpackage;

import android.content.res.Resources;
import com.alltrails.alltrails.R;
import java.util.Map;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ezs {
    public final long a;
    public final Map b;

    public ezs(Resources resources) {
        resources.getClass();
        this.a = resources.getInteger(R.integer.firebase_remote_config_minimum_fetch_seconds);
        Boolean bool = Boolean.TRUE;
        Pair pair = new Pair("recorder_log_raw_points_android", bool);
        Pair pair2 = new Pair("lifeline_monitor_min_point_count_android", 5);
        Pair pair3 = new Pair("lifeline_monitor_min_seconds_android", 180);
        Boolean bool2 = Boolean.FALSE;
        Pair pair4 = new Pair("recorder_gps_health_feedback_android", bool2);
        Pair pair5 = new Pair("braze_event_blacklist_android", "");
        Pair pair6 = new Pair("promotion_ended_android", "");
        Pair pair7 = new Pair("share_destinations_android", dzs.a);
        Pair pair8 = new Pair("text_share_destinations_android", dzs.b);
        Pair pair9 = new Pair("flexible_privacy_enabled_20210923_android", bool2);
        String str = v7v.a;
        String strI = d3j.I();
        String str2 = w7v.a;
        this.b = sjk.e(pair, pair2, pair3, pair4, pair5, pair6, pair7, pair8, pair9, new Pair("garmin_connect_configuration_android", ndx.c("\n                {\n                    \"consumerKey\": \"" + strI + "\",\n                    \"consumerSecret\": \"" + l3j.H() + "\",\n                    \"usesTokenSecret\": false\n                }\n        ")), new Pair("pro_upsell_drawer_cool_down_period_in_days_android", Double.valueOf(30.0d)), new Pair("normal_pricing_sku_no_trial_android", "alltrails_pro_35_99_int"), new Pair("normal_pricing_sku_trial_android", "alltrails_pro_35_99_trial7_int"), new Pair("map_downloads_reconciliation", bool), new Pair("photos_scale_and_compress", bool), new Pair("distance_away", bool2), new Pair("3d_maps", bool2), new Pair("achievements_loading_bg_color_android", "#F1F0E0"));
    }
}

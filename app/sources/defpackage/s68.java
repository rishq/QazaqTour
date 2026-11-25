package defpackage;

import com.alltrails.alltrails.R;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class s68 {
    public static final HashMap a;

    static {
        HashMap map = new HashMap(5);
        a = map;
        rr4.z(R.layout.list_item_settings_spacer, map, "layout/list_item_settings_spacer_0", R.layout.notification_settings_header, "layout/notification_settings_header_0");
        rr4.z(R.layout.notification_settings_header_shimmer, map, "layout/notification_settings_header_shimmer_0", R.layout.notification_settings_row, "layout/notification_settings_row_0");
        map.put("layout/notification_settings_row_shimmer_0", Integer.valueOf(R.layout.notification_settings_row_shimmer));
    }
}

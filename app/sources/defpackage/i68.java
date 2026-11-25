package defpackage;

import com.alltrails.alltrails.R;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class i68 {
    public static final HashMap a;

    static {
        HashMap map = new HashMap(7);
        a = map;
        rr4.z(R.layout.activity_card_composable_layout, map, "layout/activity_card_composable_layout_0", R.layout.activity_card_shimmer, "layout/activity_card_shimmer_0");
        rr4.z(R.layout.content_card_header, map, "layout/content_card_header_0", R.layout.content_list_build_custom_route_item, "layout/content_list_build_custom_route_item_0");
        rr4.z(R.layout.content_list_description_field_container, map, "layout/content_list_description_field_container_0", R.layout.content_list_footer, "layout/content_list_footer_0");
        map.put("layout/trail_card_composable_layout_0", Integer.valueOf(R.layout.trail_card_composable_layout));
    }
}

package defpackage;

import com.alltrails.alltrails.R;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class r68 {
    public static final HashMap a;

    static {
        HashMap map = new HashMap(5);
        a = map;
        rr4.z(R.layout.list_item_facebook_account_linked, map, "layout/list_item_facebook_account_linked_0", R.layout.list_item_facebook_account_unlinked, "layout/list_item_facebook_account_unlinked_0");
        rr4.z(R.layout.list_item_facebook_friends_linked, map, "layout/list_item_facebook_friends_linked_0", R.layout.list_item_facebook_shimmer, "layout/list_item_facebook_shimmer_0");
        map.put("layout/list_item_facebook_sync_friends_0", Integer.valueOf(R.layout.list_item_facebook_sync_friends));
    }
}

package defpackage;

import android.os.Bundle;
import com.alltrails.alltrails.community.feed.community.CommunityFeedConfiguration;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class h3i extends v4e implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Bundle bundle = (Bundle) obj;
        bundle.getClass();
        ((w75) this.receiver).getClass();
        String string = bundle.getString("community_feed_tab_feed_location_id");
        if (string == null) {
            string = null;
        }
        return new CommunityFeedConfiguration.Local(string, bundle.getBoolean("community_feed_tab_show_search", false), 4);
    }
}

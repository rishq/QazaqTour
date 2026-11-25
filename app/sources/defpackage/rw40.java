package defpackage;

import android.text.TextUtils;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class rw40 implements dw40 {
    @Override // defpackage.dw40
    public final void a(HashMap map) {
        if (!((Boolean) qb40.d.c.a(xa40.aa)).booleanValue() || map.isEmpty()) {
            return;
        }
        String str = (String) map.get("is_topics_ad_personalization_allowed");
        if (TextUtils.isEmpty(str)) {
            return;
        }
        g470.A.g.d().d(Boolean.parseBoolean(str));
    }
}

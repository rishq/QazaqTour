package defpackage;

import android.content.Context;
import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class cij extends sfq {
    public final String l;
    public final String m;
    public final short n;

    public cij(Context context, String str, String str2, String str3) {
        super(context, 65546, 65547, 20170411, str, null);
        this.l = str2;
        this.m = str3;
        this.n = (short) 5000;
    }

    @Override // defpackage.sfq
    public final void b(Bundle bundle) {
        bundle.putString("com.facebook.platform.extra.LOGGER_REF", this.l);
        bundle.putString("com.facebook.platform.extra.GRAPH_API_VERSION", this.m);
        bundle.putLong("com.facebook.platform.extra.EXTRA_TOAST_DURATION_MS", this.n);
    }
}

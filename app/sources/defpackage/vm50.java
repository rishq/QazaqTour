package defpackage;

import android.os.Bundle;
import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class vm50 implements nm50 {
    public final String a;
    public final int b;
    public final int c;
    public final int d;
    public final boolean e;
    public final int f;

    public vm50(String str, int i, int i2, int i3, boolean z, int i4) {
        this.a = str;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = z;
        this.f = i4;
    }

    @Override // defpackage.nm50
    public final /* bridge */ /* synthetic */ void c(Object obj) {
        Bundle bundle = ((k050) obj).a;
        String str = this.a;
        iq50.f(bundle, "carrier", str, !TextUtils.isEmpty(str));
        int i = this.b;
        iq50.e(i, bundle, "cnt", i != -2);
        bundle.putInt("gnt", this.c);
        bundle.putInt("pt", this.d);
        Bundle bundleA = iq50.a(bundle, "device");
        bundle.putBundle("device", bundleA);
        Bundle bundleA2 = iq50.a(bundleA, "network");
        bundleA.putBundle("network", bundleA2);
        bundleA2.putInt("active_network_state", this.f);
        bundleA2.putBoolean("active_network_metered", this.e);
    }

    @Override // defpackage.nm50
    public final /* synthetic */ void a(Object obj) {
    }
}

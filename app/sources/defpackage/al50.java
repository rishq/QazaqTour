package defpackage;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class al50 implements nm50 {
    public final double a;
    public final boolean b;

    public al50(double d, boolean z) {
        this.a = d;
        this.b = z;
    }

    @Override // defpackage.nm50
    public final /* bridge */ /* synthetic */ void c(Object obj) {
        Bundle bundle = ((k050) obj).a;
        Bundle bundleA = iq50.a(bundle, "device");
        bundle.putBundle("device", bundleA);
        Bundle bundleA2 = iq50.a(bundleA, "battery");
        bundleA.putBundle("battery", bundleA2);
        bundleA2.putBoolean("is_charging", this.b);
        bundleA2.putDouble("battery_level", this.a);
    }

    @Override // defpackage.nm50
    public final /* synthetic */ void a(Object obj) {
    }
}

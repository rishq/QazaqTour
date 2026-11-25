package defpackage;

import com.google.android.gms.ads.internal.client.zzm;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class lr50 extends kj40 {
    public final /* synthetic */ bs50 b;

    public /* synthetic */ lr50(bs50 bs50Var) {
        this.b = bs50Var;
    }

    @Override // defpackage.ak40
    public final String c() {
        return null;
    }

    @Override // defpackage.ak40
    public final String d() {
        return null;
    }

    @Override // defpackage.ak40
    public final boolean e() {
        return false;
    }

    @Override // defpackage.ak40
    public final void n2(zzm zzmVar, int i) {
        zvz.T("This app is using a lightweight version of the Google Mobile Ads SDK that requires the latest Google Play services to be installed, but Google Play services is either missing or out of date.");
        sp50.b.post(new kd50((Object) this, (byte) 11));
    }

    @Override // defpackage.ak40
    public final void q2(zzm zzmVar) {
        n2(zzmVar, 1);
    }
}

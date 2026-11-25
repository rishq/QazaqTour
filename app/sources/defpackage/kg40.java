package defpackage;

import com.google.android.gms.common.ConnectionResult;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class kg40 implements j33, up40 {
    public final /* synthetic */ sp40 b;

    @Override // defpackage.up40, defpackage.a350
    /* JADX INFO: renamed from: a */
    public void mo404a(Object obj) {
        this.b.a((xh40) obj);
    }

    @Override // defpackage.j33
    public void l0(ConnectionResult connectionResult) {
        this.b.b(new RuntimeException("Connection failed."));
    }
}

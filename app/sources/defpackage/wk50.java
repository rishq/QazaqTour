package defpackage;

import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class wk50 implements sl60 {
    public final wl60 a;

    public wk50(su40 su40Var) {
        this.a = su40Var;
    }

    @Override // defpackage.wl60
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final ck50 g() {
        VersionInfoParcel versionInfoParcelA = ((su40) this.a).a();
        pp40 pp40Var = qp40.a;
        av50.b(pp40Var);
        return new ck50(versionInfoParcelA, pp40Var);
    }
}

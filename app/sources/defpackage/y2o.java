package defpackage;

import okhttp3.OkHttpClient;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class y2o implements m4g {
    public final n4g a = new n4g((byte) 0);
    public final OkHttpClient b;

    public y2o(OkHttpClient okHttpClient) {
        this.b = okHttpClient;
    }

    @Override // defpackage.a98
    public final d98 a() {
        return new b3o(this.b, this.a);
    }
}

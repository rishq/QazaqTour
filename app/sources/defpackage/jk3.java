package defpackage;

import com.braze.IBrazeEndpointProvider;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class jk3 implements IBrazeEndpointProvider, ygc {
    public final /* synthetic */ String b;

    public /* synthetic */ jk3(String str) {
        this.b = str;
    }

    @Override // defpackage.ygc
    public void e(boolean z) {
        String str = this.b;
        if (z) {
            try {
                keh.n0(str);
            } catch (Exception unused) {
            }
        }
    }
}

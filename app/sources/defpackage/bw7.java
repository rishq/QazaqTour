package defpackage;

import android.net.Uri;
import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class bw7 implements Runnable {
    public final /* synthetic */ int b;
    public final /* synthetic */ Uri c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Bundle e;
    public final /* synthetic */ dw7 f;

    public bw7(dw7 dw7Var, int i, Uri uri, boolean z, Bundle bundle) {
        this.f = dw7Var;
        this.b = i;
        this.c = uri;
        this.d = z;
        this.e = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f.c.g(this.b, this.c, this.d, this.e);
    }
}

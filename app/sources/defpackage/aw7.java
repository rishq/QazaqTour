package defpackage;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class aw7 implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ String c;
    public final /* synthetic */ Bundle d;
    public final /* synthetic */ dw7 e;

    public /* synthetic */ aw7(dw7 dw7Var, String str, Bundle bundle, byte b) {
        this.b = b;
        this.e = dw7Var;
        this.c = str;
        this.d = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        Bundle bundle = this.d;
        String str = this.c;
        dw7 dw7Var = this.e;
        switch (b) {
            case 0:
                dw7Var.c.a(bundle, str);
                break;
            default:
                dw7Var.c.f(bundle, str);
                break;
        }
    }
}

package defpackage;

import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class xw40 implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ it50 c;
    public final /* synthetic */ String d;
    public final /* synthetic */ sk40 e;

    public /* synthetic */ xw40(it50 it50Var, String str, sk40 sk40Var, byte b) {
        this.b = b;
        this.c = it50Var;
        this.d = str;
        this.e = sk40Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        sk40 sk40Var = this.e;
        String str = this.d;
        it50 it50Var = this.c;
        switch (b) {
            case 0:
                it50Var.a(str, sk40Var, null);
                break;
            default:
                m660 m660Var = it50Var.c;
                if (sk40Var == null) {
                    m660Var.b(new y240(it50Var, str, (byte) 12));
                } else {
                    try {
                        new gi40((pv60) sk40Var.b, it50Var.d, m660Var, false, it50Var.e, (byte) 18).F(1, 0L, str);
                    } catch (NullPointerException | RejectedExecutionException unused) {
                        ha50.e(a270.zzb);
                        return;
                    }
                }
                break;
        }
    }
}

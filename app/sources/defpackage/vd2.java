package defpackage;

import android.os.Handler;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class vd2 {
    public final Handler a;
    public final g2b b;

    public vd2(Handler handler, g2b g2bVar, byte b) {
        switch (b) {
            case 1:
                if (g2bVar != null) {
                    handler.getClass();
                } else {
                    handler = null;
                }
                this.a = handler;
                this.b = g2bVar;
                break;
            default:
                this.a = handler;
                this.b = g2bVar;
                break;
        }
    }

    public void a(zh8 zh8Var) {
        synchronized (zh8Var) {
        }
        Handler handler = this.a;
        if (handler != null) {
            handler.post(new ud2(this, zh8Var, (byte) 1));
        }
    }

    public void b(pi20 pi20Var) {
        Handler handler = this.a;
        if (handler != null) {
            handler.post(new w0v(this, pi20Var, (byte) 15));
        }
    }
}

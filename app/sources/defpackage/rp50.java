package defpackage;

import android.content.Context;
import android.os.Message;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class rp50 extends ap30 {
    @Override // defpackage.ap30
    public final void a(Message message) {
        try {
            super.a(message);
        } catch (Throwable th) {
            g470 g470Var = g470.A;
            m170 m170Var = g470Var.c;
            Context context = g470Var.g.e;
            if (context != null) {
                try {
                    if (((Boolean) lc40.b.e()).booleanValue()) {
                        dl5.z(context, th);
                    }
                } catch (IllegalStateException unused) {
                }
            }
            throw th;
        }
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        try {
            super.handleMessage(message);
        } catch (Exception e) {
            g470.A.g.h("AdMobHandler.handleMessage", e);
        }
    }
}

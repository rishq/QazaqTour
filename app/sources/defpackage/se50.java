package defpackage;

import android.os.Bundle;
import com.google.android.gms.ads.internal.client.zze;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class se50 implements q150, a150 {
    public static final Object d = new Object();
    public static int e;
    public final mp60 b;
    public final ve50 c;

    public se50(ve50 ve50Var, mp60 mp60Var) {
        this.c = ve50Var;
        this.b = mp60Var;
    }

    @Override // defpackage.q150
    public final void D0() {
        a(true);
    }

    public final void a(boolean z) {
        int i;
        int iIntValue;
        qa40 qa40Var = xa40.Q5;
        qb40 qb40Var = qb40.d;
        if (((Boolean) qb40Var.c.a(qa40Var)).booleanValue() && !this.b.k()) {
            Object obj = d;
            synchronized (obj) {
                i = e;
                iIntValue = ((Integer) qb40Var.c.a(xa40.R5)).intValue();
            }
            if (i < iIntValue) {
                ve50 ve50Var = this.c;
                qr50 qr50VarQ = ve50Var.d.q(new Bundle());
                qr50VarQ.k(new d660(qr50VarQ, new gj(ve50Var, z), (byte) 0), qp40.g);
                synchronized (obj) {
                    e++;
                }
            }
        }
    }

    @Override // defpackage.a150
    public final void b1(zze zzeVar) {
        a(false);
    }
}

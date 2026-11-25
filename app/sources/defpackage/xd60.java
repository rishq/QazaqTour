package defpackage;

import android.net.Uri;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class xd60 implements uy50 {
    public final uy50 b;
    public Uri c = Uri.EMPTY;
    public Map d = Collections.EMPTY_MAP;

    public xd60(uy50 uy50Var) {
        this.b = uy50Var;
    }

    @Override // defpackage.uy50
    public final void b(qe60 qe60Var) {
        qe60Var.getClass();
        this.b.b(qe60Var);
    }

    @Override // defpackage.uy50
    public final Map c() {
        return this.b.c();
    }

    @Override // defpackage.uy50
    public final Uri i() {
        return this.b.i();
    }

    @Override // defpackage.uy50
    public final void k() {
        this.b.k();
    }

    @Override // defpackage.qt60
    public final int s(byte[] bArr, int i, int i2) {
        return this.b.s(bArr, i, i2);
    }

    @Override // defpackage.uy50
    public final long t(s160 s160Var) {
        uy50 uy50Var = this.b;
        this.c = s160Var.a;
        this.d = Collections.EMPTY_MAP;
        try {
            long jT = uy50Var.t(s160Var);
            if (uy50Var.i() != null) {
            }
            return jT;
        } finally {
            Uri uriI = uy50Var.i();
            if (uriI != null) {
                this.c = uriI;
            }
            this.d = uy50Var.c();
        }
    }
}

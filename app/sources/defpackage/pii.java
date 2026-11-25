package defpackage;

import android.view.View;
import android.widget.ImageView;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class pii extends ek20 {
    public static final /* synthetic */ int w = 0;
    public final ImageView s;
    public ari t;
    public rmc u;
    public long v;

    public pii(y68 y68Var, View view, ImageView imageView) {
        super(y68Var, view, 0);
        this.s = imageView;
    }

    @Override // defpackage.ek20
    public final void d() {
        long j;
        rmc rmcVar;
        synchronized (this) {
            j = this.v;
            this.v = 0L;
        }
        ari ariVar = this.t;
        long j2 = j & 3;
        if (j2 == 0 || ariVar == null) {
            rmcVar = null;
        } else {
            rmcVar = this.u;
            if (rmcVar == null) {
                rmcVar = new rmc((byte) 1);
                this.u = rmcVar;
            }
            rmcVar.c = ariVar;
        }
        if (j2 != 0) {
            this.s.setOnClickListener(rmcVar);
        }
    }

    @Override // defpackage.ek20
    public final boolean h() {
        synchronized (this) {
            try {
                return this.v != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.ek20
    public final void j() {
        synchronized (this) {
            this.v = 2L;
        }
        p();
    }

    @Override // defpackage.ek20
    public final boolean n(int i, int i2, Object obj) {
        return false;
    }
}

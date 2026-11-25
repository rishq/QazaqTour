package defpackage;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class dg20 extends ek20 {
    public static final /* synthetic */ int v = 0;
    public final View s;
    public Float t;
    public long u;

    public dg20(y68 y68Var, View view, View view2) {
        super(y68Var, view, 0);
        this.s = view2;
    }

    @Override // defpackage.ek20
    public final void d() {
        long j;
        synchronized (this) {
            j = this.u;
            this.u = 0L;
        }
        Float f = this.t;
        long j2 = j & 3;
        float fFloatValue = 0.0f;
        if (j2 != 0 && f != null) {
            fFloatValue = f.floatValue();
        }
        if (j2 != 0) {
            iym.Q(this.s, fFloatValue);
        }
    }

    @Override // defpackage.ek20
    public final boolean h() {
        synchronized (this) {
            try {
                return this.u != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.ek20
    public final void j() {
        synchronized (this) {
            this.u = 2L;
        }
        p();
    }

    @Override // defpackage.ek20
    public final boolean n(int i, int i2, Object obj) {
        return false;
    }
}

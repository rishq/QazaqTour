package defpackage;

import android.view.View;
import android.widget.FrameLayout;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ils extends ek20 {
    public static final /* synthetic */ int w = 0;
    public final FrameLayout s;
    public zqi t;
    public di3 u;
    public long v;

    public ils(y68 y68Var, View view, FrameLayout frameLayout) {
        super(y68Var, view, 0);
        this.s = frameLayout;
    }

    @Override // defpackage.ek20
    public final void d() {
        long j;
        di3 di3Var;
        synchronized (this) {
            j = this.v;
            this.v = 0L;
        }
        zqi zqiVar = this.t;
        long j2 = 5 & j;
        if (j2 == 0 || zqiVar == null) {
            di3Var = null;
        } else {
            di3Var = this.u;
            if (di3Var == null) {
                di3Var = new di3((byte) 24);
                this.u = di3Var;
            }
            di3Var.c = zqiVar;
        }
        long j3 = j & 6;
        if (j2 != 0) {
            this.s.setOnClickListener(di3Var);
        }
        if (j3 != 0) {
            this.s.setVisibility(0);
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
            this.v = 4L;
        }
        p();
    }

    @Override // defpackage.ek20
    public final boolean n(int i, int i2, Object obj) {
        return false;
    }
}

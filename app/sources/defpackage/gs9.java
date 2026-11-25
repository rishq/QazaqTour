package defpackage;

import android.graphics.Canvas;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import androidx.compose.runtime.b;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class gs9 extends b2p implements txs {
    public final Drawable f;
    public final uhl g;
    public final uhl h;
    public final v2y i;

    public gs9(Drawable drawable) {
        drawable.getClass();
        this.f = drawable;
        vlf vlfVar = vlf.t;
        this.g = b.d(0, vlfVar);
        xvh xvhVar = hs9.a;
        this.h = b.d(new bhw((drawable.getIntrinsicWidth() < 0 || drawable.getIntrinsicHeight() < 0) ? 9205357640488583168L : o41.b(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight())), vlfVar);
        this.i = myh.b(new ca6(this, (byte) 5));
        if (drawable.getIntrinsicWidth() < 0 || drawable.getIntrinsicHeight() < 0) {
            return;
        }
        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
    }

    @Override // defpackage.b2p
    public final void a(float f) {
        this.f.setAlpha(ixr.d(gmk.b(f * 255.0f), 0, 255));
    }

    @Override // defpackage.b2p
    public final void b(wz4 wz4Var) {
        this.f.setColorFilter(wz4Var != null ? wz4Var.a : null);
    }

    @Override // defpackage.b2p
    public final void c(huh huhVar) {
        huhVar.getClass();
        int i = es9.a[huhVar.ordinal()];
        int i2 = 1;
        if (i == 1) {
            i2 = 0;
        } else if (i != 2) {
            k530.a();
            return;
        }
        this.f.setLayoutDirection(i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.txs
    public final void d() {
        Drawable.Callback callback = (Drawable.Callback) this.i.getValue();
        Drawable drawable = this.f;
        drawable.setCallback(callback);
        drawable.setVisible(true, true);
        if (drawable instanceof Animatable) {
            ((Animatable) drawable).start();
        }
    }

    @Override // defpackage.b2p
    public final long g() {
        return ((bhw) ((nqw) this.h).getValue()).a;
    }

    @Override // defpackage.b2p
    public final void h(yr9 yr9Var) {
        yr9Var.getClass();
        k74 k74VarK = yr9Var.B0().k();
        ((Number) ((nqw) this.g).getValue()).intValue();
        int iB = gmk.b(bhw.e(yr9Var.e()));
        int iB2 = gmk.b(bhw.c(yr9Var.e()));
        Drawable drawable = this.f;
        drawable.setBounds(0, 0, iB, iB2);
        try {
            k74VarK.q();
            Canvas canvas = e31.a;
            drawable.draw(((d31) k74VarK).a);
        } finally {
            k74VarK.i();
        }
    }

    @Override // defpackage.txs
    public final void i() {
        k();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.txs
    public final void k() {
        Drawable drawable = this.f;
        if (drawable instanceof Animatable) {
            ((Animatable) drawable).stop();
        }
        drawable.setVisible(false, false);
        drawable.setCallback(null);
    }
}

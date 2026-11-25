package defpackage;

import android.graphics.drawable.Drawable;
import android.os.Handler;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class fs9 implements Drawable.Callback {
    public final /* synthetic */ gs9 b;

    public fs9(gs9 gs9Var) {
        this.b = gs9Var;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        drawable.getClass();
        gs9 gs9Var = this.b;
        uhl uhlVar = gs9Var.g;
        ((nqw) uhlVar).setValue(Integer.valueOf(((Number) ((nqw) uhlVar).getValue()).intValue() + 1));
        Drawable drawable2 = gs9Var.f;
        xvh xvhVar = hs9.a;
        ((nqw) gs9Var.h).setValue(new bhw((drawable2.getIntrinsicWidth() < 0 || drawable2.getIntrinsicHeight() < 0) ? 9205357640488583168L : o41.b(drawable2.getIntrinsicWidth(), drawable2.getIntrinsicHeight())));
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        drawable.getClass();
        runnable.getClass();
        ((Handler) hs9.a.getValue()).postAtTime(runnable, j);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        drawable.getClass();
        runnable.getClass();
        ((Handler) hs9.a.getValue()).removeCallbacks(runnable);
    }
}

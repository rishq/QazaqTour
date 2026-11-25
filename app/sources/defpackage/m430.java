package defpackage;

import android.view.View;
import android.view.WindowInsetsAnimation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class m430 extends n430 {
    public final WindowInsetsAnimation e;

    public m430(WindowInsetsAnimation windowInsetsAnimation) {
        super(0, null, 0L);
        this.e = windowInsetsAnimation;
    }

    public static zng f(WindowInsetsAnimation.Bounds bounds) {
        return zng.d(bounds.getUpperBound());
    }

    public static zng g(WindowInsetsAnimation.Bounds bounds) {
        return zng.d(bounds.getLowerBound());
    }

    public static void h(View view, bi4 bi4Var) {
        view.setWindowInsetsAnimationCallback(bi4Var != null ? new l430(bi4Var) : null);
    }

    @Override // defpackage.n430
    public final float a() {
        return this.e.getAlpha();
    }

    @Override // defpackage.n430
    public final long b() {
        return this.e.getDurationMillis();
    }

    @Override // defpackage.n430
    public final float c() {
        return this.e.getInterpolatedFraction();
    }

    @Override // defpackage.n430
    public final int d() {
        return this.e.getTypeMask();
    }

    @Override // defpackage.n430
    public final void e(float f) {
        this.e.setFraction(f);
    }
}

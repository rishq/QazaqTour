package defpackage;

import android.view.animation.PathInterpolator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class rpr extends npr {
    public static final PathInterpolator k = new PathInterpolator(0.0f, 0.0f, 0.25f, 1.0f);
    public final float g;
    public double h;
    public int i;
    public final boolean j;

    public rpr(float f) {
        super(hzg.c);
        this.g = f;
        this.h = ((double) f) * 10.0d;
        this.i = -16776961;
        this.j = true;
        setDuration(3000L);
        setRepeatMode(1);
        setRepeatCount(-1);
        setInterpolator(k);
    }

    @Override // defpackage.npr
    public final void c(Object obj, float f) {
        double dDoubleValue = ((Number) obj).doubleValue();
        float fC = this.j ? ixr.c(1.0f - ((float) (dDoubleValue / this.h)), 0.0f, 1.0f) : 1.0f;
        t9j t9jVar = this.d;
        if (t9jVar != null) {
            t9jVar.h(this.i, (float) dDoubleValue, Float.valueOf(f > 0.1f ? fC : 0.0f));
        }
    }

    public final void d() {
        if (this.h <= 0.0d) {
            this.h = ((double) this.g) * 10.0d;
        }
        if (!isRunning()) {
            a(new Double[]{Double.valueOf(0.0d), Double.valueOf(this.h)}, null);
        }
        addListener(new bc(this, (byte) 9));
    }
}

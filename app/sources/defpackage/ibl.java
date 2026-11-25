package defpackage;

import androidx.constraintlayout.motion.widget.MotionLayout;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ibl {
    public float a = Float.NaN;
    public float b = Float.NaN;
    public int c = -1;
    public int d = -1;
    public final /* synthetic */ MotionLayout e;

    public ibl(MotionLayout motionLayout) {
        this.e = motionLayout;
    }

    public final void a() {
        int i = this.c;
        MotionLayout motionLayout = this.e;
        if (i != -1 || this.d != -1) {
            int i2 = this.d;
            if (i == -1) {
                motionLayout.B(i2);
            } else if (i2 == -1) {
                motionLayout.x(i);
            } else {
                motionLayout.y(i, i2);
            }
            motionLayout.setState(kbl.SETUP);
        }
        boolean zIsNaN = Float.isNaN(this.b);
        float f = this.a;
        if (zIsNaN) {
            if (Float.isNaN(f)) {
                return;
            }
            motionLayout.setProgress(this.a);
            return;
        }
        float f2 = this.b;
        if (motionLayout.isAttachedToWindow()) {
            motionLayout.setProgress(f);
            motionLayout.setState(kbl.MOVING);
            motionLayout.u = f2;
            if (f2 != 0.0f) {
                motionLayout.p(f2 > 0.0f ? 1.0f : 0.0f);
            } else if (f != 0.0f && f != 1.0f) {
                motionLayout.p(f > 0.5f ? 1.0f : 0.0f);
            }
        } else {
            ibl iblVar = motionLayout.L1;
            if (iblVar == null) {
                iblVar = new ibl(motionLayout);
                motionLayout.L1 = iblVar;
            }
            iblVar.a = f;
            iblVar.b = f2;
        }
        this.a = Float.NaN;
        this.b = Float.NaN;
        this.c = -1;
        this.d = -1;
    }
}

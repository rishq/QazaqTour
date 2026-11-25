package defpackage;

import android.graphics.Rect;
import android.view.animation.Interpolator;
import androidx.constraintlayout.motion.widget.MotionLayout;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class nn20 {
    public final int a;
    public final int b;
    public final yal c;
    public final int d;
    public final f2w f;
    public final Interpolator g;
    public float i;
    public float j;
    public final boolean m;
    public final dhh e = new dhh((byte) 0);
    public boolean h = false;
    public final Rect l = new Rect();
    public long k = System.nanoTime();

    public nn20(f2w f2wVar, yal yalVar, int i, int i2, int i3, Interpolator interpolator, int i4, int i5) {
        this.m = false;
        this.f = f2wVar;
        this.c = yalVar;
        this.d = i2;
        ArrayList arrayList = (ArrayList) f2wVar.f;
        if (arrayList == null) {
            arrayList = new ArrayList();
            f2wVar.f = arrayList;
        }
        arrayList.add(this);
        this.g = interpolator;
        this.a = i4;
        this.b = i5;
        if (i3 == 3) {
            this.m = true;
        }
        this.j = i == 0 ? Float.MAX_VALUE : 1.0f / i;
        a();
    }

    public final void a() {
        boolean z = this.h;
        int i = this.b;
        int i2 = this.a;
        Interpolator interpolator = this.g;
        yal yalVar = this.c;
        f2w f2wVar = this.f;
        if (z) {
            long jNanoTime = System.nanoTime();
            long j = jNanoTime - this.k;
            this.k = jNanoTime;
            float interpolation = this.i - (((float) (j * 1.0E-6d)) * this.j);
            this.i = interpolation;
            if (interpolation < 0.0f) {
                this.i = 0.0f;
                interpolation = 0.0f;
            }
            if (interpolator != null) {
                interpolation = interpolator.getInterpolation(interpolation);
            }
            boolean zD = yalVar.d(interpolation, jNanoTime, this.e, yalVar.b);
            if (this.i <= 0.0f) {
                if (i2 != -1) {
                    yalVar.b.setTag(i2, Long.valueOf(System.nanoTime()));
                }
                if (i != -1) {
                    yalVar.b.setTag(i, null);
                }
                ((ArrayList) f2wVar.g).add(this);
            }
            if (this.i > 0.0f || zD) {
                ((MotionLayout) f2wVar.c).invalidate();
                return;
            }
            return;
        }
        long jNanoTime2 = System.nanoTime();
        long j2 = jNanoTime2 - this.k;
        this.k = jNanoTime2;
        float interpolation2 = (((float) (j2 * 1.0E-6d)) * this.j) + this.i;
        this.i = interpolation2;
        if (interpolation2 >= 1.0f) {
            this.i = 1.0f;
            interpolation2 = 1.0f;
        }
        if (interpolator != null) {
            interpolation2 = interpolator.getInterpolation(interpolation2);
        }
        boolean zD2 = yalVar.d(interpolation2, jNanoTime2, this.e, yalVar.b);
        if (this.i >= 1.0f) {
            if (i2 != -1) {
                yalVar.b.setTag(i2, Long.valueOf(System.nanoTime()));
            }
            if (i != -1) {
                yalVar.b.setTag(i, null);
            }
            if (!this.m) {
                ((ArrayList) f2wVar.g).add(this);
            }
        }
        if (this.i < 1.0f || zD2) {
            ((MotionLayout) f2wVar.c).invalidate();
        }
    }

    public final void b() {
        this.h = true;
        int i = this.d;
        if (i != -1) {
            this.j = i == 0 ? Float.MAX_VALUE : 1.0f / i;
        }
        ((MotionLayout) this.f.c).invalidate();
        this.k = System.nanoTime();
    }
}

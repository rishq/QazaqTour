package defpackage;

import android.graphics.Canvas;
import android.widget.EdgeEffect;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class d1f extends du8 implements xr9 {
    public final t51 r;
    public final ay9 s;
    public final cso t;

    public d1f(uwx uwxVar, t51 t51Var, ay9 ay9Var, cso csoVar) {
        this.r = t51Var;
        this.s = ay9Var;
        this.t = csoVar;
        c1(uwxVar);
    }

    public static boolean f1(float f, long j, EdgeEffect edgeEffect, Canvas canvas) {
        int iSave = canvas.save();
        canvas.rotate(f);
        canvas.translate(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)));
        boolean zDraw = edgeEffect.draw(canvas);
        canvas.restoreToCount(iSave);
        return zDraw;
    }

    @Override // defpackage.xr9
    public final void f(dvh dvhVar) {
        boolean zF1;
        char c;
        long j;
        m74 m74Var = dvhVar.b;
        long jE = m74Var.e();
        t51 t51Var = this.r;
        t51Var.i(jE);
        if (bhw.f(m74Var.e())) {
            dvhVar.a();
            return;
        }
        dvhVar.a();
        ((nqw) t51Var.d).getValue();
        Canvas canvasB = e31.b(m74Var.c.k());
        ay9 ay9Var = this.s;
        boolean zJ = ay9.j(ay9Var.f);
        cso csoVar = this.t;
        if (zJ) {
            zF1 = f1(270.0f, (((long) Float.floatToRawIntBits(dvhVar.x0(csoVar.b(dvhVar.getLayoutDirection())))) & 4294967295L) | (((long) Float.floatToRawIntBits(-Float.intBitsToFloat((int) (m74Var.e() & 4294967295L)))) << 32), ay9Var.g(), canvasB);
        } else {
            zF1 = false;
        }
        if (ay9.j(ay9Var.d)) {
            c = ' ';
            j = 4294967295L;
            zF1 = f1(0.0f, (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(dvhVar.x0(csoVar.b))) & 4294967295L), ay9Var.i(), canvasB) || zF1;
        } else {
            c = ' ';
            j = 4294967295L;
        }
        if (ay9.j(ay9Var.g)) {
            zF1 = f1(90.0f, (((long) Float.floatToRawIntBits(dvhVar.x0(csoVar.c(dvhVar.getLayoutDirection())) + (-((float) gmk.b(Float.intBitsToFloat((int) (m74Var.e() >> c))))))) & j) | (((long) Float.floatToRawIntBits(0.0f)) << c), ay9Var.h(), canvasB) || zF1;
        }
        if (ay9.j(ay9Var.e)) {
            EdgeEffect edgeEffectF = ay9Var.f();
            zF1 = f1(180.0f, (((long) Float.floatToRawIntBits(-Float.intBitsToFloat((int) (m74Var.e() >> c)))) << c) | (((long) Float.floatToRawIntBits((-Float.intBitsToFloat((int) (m74Var.e() & j))) + dvhVar.x0(csoVar.d))) & j), edgeEffectF, canvasB) || zF1;
        }
        if (zF1) {
            t51Var.d();
        }
    }
}

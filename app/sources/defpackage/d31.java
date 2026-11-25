package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Region;
import java.util.ArrayList;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class d31 implements k74 {
    public Canvas a = e31.a;
    public Rect b;
    public Rect c;

    @Override // defpackage.k74
    public final void a(float f, float f2) {
        this.a.scale(f, f2);
    }

    @Override // defpackage.k74
    public final void b(float f, long j, o71 o71Var) {
        this.a.drawCircle(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)), f, jq6.F(o71Var));
    }

    @Override // defpackage.k74
    public final void c(v71 v71Var, int i) {
        Canvas canvas = this.a;
        if (v71Var instanceof v71) {
            canvas.clipPath(v71Var.a, i == 0 ? Region.Op.DIFFERENCE : Region.Op.INTERSECT);
        } else {
            k530.o("Unable to obtain android.graphics.Path");
        }
    }

    @Override // defpackage.k74
    public final void d(float f, float f2, float f3, float f4, float f5, float f6, o71 o71Var) {
        this.a.drawRoundRect(f, f2, f3, f4, f5, f6, jq6.F(o71Var));
    }

    @Override // defpackage.k74
    public final void e(long j, long j2, o71 o71Var) {
        this.a.drawLine(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)), Float.intBitsToFloat((int) (j2 >> 32)), Float.intBitsToFloat((int) (j2 & 4294967295L)), jq6.F(o71Var));
    }

    @Override // defpackage.k74
    public final void f(float f, float f2, float f3, float f4, int i) {
        this.a.clipRect(f, f2, f3, f4, i == 0 ? Region.Op.DIFFERENCE : Region.Op.INTERSECT);
    }

    @Override // defpackage.k74
    public final void g(float f, float f2) {
        this.a.translate(f, f2);
    }

    @Override // defpackage.k74
    public final void h(l61 l61Var, long j, o71 o71Var) {
        this.a.drawBitmap(oo3.o(l61Var), Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)), jq6.F(o71Var));
    }

    @Override // defpackage.k74
    public final void i() {
        this.a.restore();
    }

    @Override // defpackage.k74
    public final void j(ArrayList arrayList, o71 o71Var) {
        if (s2j.U(1)) {
            v(arrayList, o71Var, 2);
            return;
        }
        if (s2j.U(2)) {
            v(arrayList, o71Var, 1);
            return;
        }
        if (s2j.U(0)) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                long j = ((z1o) arrayList.get(i)).a;
                this.a.drawPoint(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)), jq6.F(o71Var));
            }
        }
    }

    @Override // defpackage.k74
    public final void k(zis zisVar, o71 o71Var) {
        this.a.saveLayer(zisVar.a, zisVar.b, zisVar.c, zisVar.d, jq6.F(o71Var), 31);
    }

    @Override // defpackage.k74
    public final void l() {
        cn1.K(this.a, true);
    }

    @Override // defpackage.k74
    public final void m(float f, float f2, float f3, float f4, float f5, float f6, o71 o71Var) {
        this.a.drawArc(f, f2, f3, f4, f5, f6, false, jq6.F(o71Var));
    }

    @Override // defpackage.k74
    public final void n(float f) {
        this.a.rotate(f);
    }

    @Override // defpackage.k74
    public final void o(l61 l61Var, long j, long j2, long j3, o71 o71Var) {
        if (this.b == null) {
            this.b = new Rect();
            this.c = new Rect();
        }
        Canvas canvas = this.a;
        Bitmap bitmapO = oo3.o(l61Var);
        Rect rect = this.b;
        rect.getClass();
        int i = (int) (j >> 32);
        rect.left = i;
        int i2 = (int) (j & 4294967295L);
        rect.top = i2;
        rect.right = i + ((int) (j2 >> 32));
        rect.bottom = i2 + ((int) (j2 & 4294967295L));
        Unit unit = Unit.a;
        Rect rect2 = this.c;
        rect2.getClass();
        rect2.left = 0;
        rect2.top = 0;
        rect2.right = (int) (j3 >> 32);
        rect2.bottom = (int) (j3 & 4294967295L);
        canvas.drawBitmap(bitmapO, rect, rect2, jq6.F(o71Var));
    }

    @Override // defpackage.k74
    public final void p(v71 v71Var, o71 o71Var) {
        Canvas canvas = this.a;
        if (v71Var instanceof v71) {
            canvas.drawPath(v71Var.a, jq6.F(o71Var));
        } else {
            k530.o("Unable to obtain android.graphics.Path");
        }
    }

    @Override // defpackage.k74
    public final void q() {
        this.a.save();
    }

    @Override // defpackage.k74
    public final void r() {
        cn1.K(this.a, false);
    }

    @Override // defpackage.k74
    public final void s(float f, float f2, float f3, float f4, o71 o71Var) {
        this.a.drawRect(f, f2, f3, f4, jq6.F(o71Var));
    }

    @Override // defpackage.k74
    public final void t(float[] fArr) {
        if (cn1.V(fArr)) {
            return;
        }
        Matrix matrix = new Matrix();
        al6.R0(matrix, fArr);
        this.a.concat(matrix);
    }

    public final void v(ArrayList arrayList, o71 o71Var, int i) {
        if (arrayList.size() >= 2) {
            Paint paintF = jq6.F(o71Var);
            int i2 = 0;
            while (i2 < arrayList.size() - 1) {
                long j = ((z1o) arrayList.get(i2)).a;
                long j2 = ((z1o) arrayList.get(i2 + 1)).a;
                this.a.drawLine(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)), Float.intBitsToFloat((int) (j2 >> 32)), Float.intBitsToFloat((int) (j2 & 4294967295L)), paintF);
                i2 += i;
            }
        }
    }
}

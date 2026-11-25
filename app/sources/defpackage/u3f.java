package defpackage;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class u3f extends u63 {
    public xb20 A;
    public final String q;
    public final boolean r;
    public final qjj s;
    public final qjj t;
    public final RectF u;
    public final w3f v;
    public final int w;
    public final h3f x;
    public final jsq y;
    public final jsq z;

    public u3f(ylj yljVar, v33 v33Var, t3f t3fVar) {
        super(yljVar, v33Var, t3fVar.h.toPaintCap(), t3fVar.i.toPaintJoin(), t3fVar.j, t3fVar.d, t3fVar.g, t3fVar.k, t3fVar.l);
        this.s = new qjj((Object) null);
        this.t = new qjj((Object) null);
        this.u = new RectF();
        this.q = t3fVar.a;
        this.v = t3fVar.b;
        this.r = t3fVar.m;
        this.w = (int) (yljVar.b.b() / 32.0f);
        t33 t33VarA0 = t3fVar.c.a0();
        this.x = (h3f) t33VarA0;
        t33VarA0.a(this);
        v33Var.f(t33VarA0);
        t33 t33VarA1 = t3fVar.e.a0();
        this.y = (jsq) t33VarA1;
        t33VarA1.a(this);
        v33Var.f(t33VarA1);
        t33 t33VarA2 = t3fVar.f.a0();
        this.z = (jsq) t33VarA2;
        t33VarA2.a(this);
        v33Var.f(t33VarA2);
    }

    @Override // defpackage.u63, defpackage.rhh
    public final void d(s39 s39Var, Object obj) {
        super.d(s39Var, obj);
        if (obj == gmj.J) {
            xb20 xb20Var = this.A;
            v33 v33Var = this.f;
            if (xb20Var != null) {
                v33Var.m(xb20Var);
            }
            if (s39Var == null) {
                this.A = null;
                return;
            }
            xb20 xb20Var2 = new xb20(s39Var, null);
            this.A = xb20Var2;
            xb20Var2.a(this);
            v33Var.f(this.A);
        }
    }

    public final int[] f(int[] iArr) {
        xb20 xb20Var = this.A;
        if (xb20Var != null) {
            Integer[] numArr = (Integer[]) xb20Var.f();
            int i = 0;
            if (iArr.length == numArr.length) {
                while (i < iArr.length) {
                    iArr[i] = numArr[i].intValue();
                    i++;
                }
            } else {
                iArr = new int[numArr.length];
                while (i < numArr.length) {
                    iArr[i] = numArr[i].intValue();
                    i++;
                }
            }
        }
        return iArr;
    }

    @Override // defpackage.u63, defpackage.ht9
    public final void g(Canvas canvas, Matrix matrix, int i, yt9 yt9Var) {
        Shader shader;
        Shader radialGradient;
        if (this.r) {
            return;
        }
        e(this.u, matrix, false);
        w3f w3fVar = this.v;
        w3f w3fVar2 = w3f.LINEAR;
        h3f h3fVar = this.x;
        jsq jsqVar = this.z;
        jsq jsqVar2 = this.y;
        if (w3fVar == w3fVar2) {
            long jH = h();
            qjj qjjVar = this.s;
            shader = (LinearGradient) qjjVar.c(jH);
            if (shader == null) {
                PointF pointF = (PointF) jsqVar2.f();
                PointF pointF2 = (PointF) jsqVar.f();
                g3f g3fVar = (g3f) h3fVar.f();
                radialGradient = new LinearGradient(pointF.x, pointF.y, pointF2.x, pointF2.y, f(g3fVar.b), g3fVar.a, Shader.TileMode.CLAMP);
                qjjVar.g(jH, radialGradient);
                shader = radialGradient;
            }
        } else {
            long jH2 = h();
            qjj qjjVar2 = this.t;
            shader = (RadialGradient) qjjVar2.c(jH2);
            if (shader == null) {
                PointF pointF3 = (PointF) jsqVar2.f();
                PointF pointF4 = (PointF) jsqVar.f();
                g3f g3fVar2 = (g3f) h3fVar.f();
                int[] iArrF = f(g3fVar2.b);
                float[] fArr = g3fVar2.a;
                float f = pointF3.x;
                float f2 = pointF3.y;
                radialGradient = new RadialGradient(f, f2, (float) Math.hypot(pointF4.x - f, pointF4.y - f2), iArrF, fArr, Shader.TileMode.CLAMP);
                qjjVar2.g(jH2, radialGradient);
                shader = radialGradient;
            }
        }
        this.i.setShader(shader);
        super.g(canvas, matrix, i, yt9Var);
    }

    @Override // defpackage.ja6
    public final String getName() {
        return this.q;
    }

    public final int h() {
        float f = this.y.d;
        float f2 = this.w;
        int iRound = Math.round(f * f2);
        int iRound2 = Math.round(this.z.d * f2);
        int iRound3 = Math.round(this.x.d * f2);
        int i = iRound != 0 ? 527 * iRound : 17;
        if (iRound2 != 0) {
            i = i * 31 * iRound2;
        }
        return iRound3 != 0 ? i * 31 * iRound3 : i;
    }
}

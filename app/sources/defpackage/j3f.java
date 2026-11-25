package defpackage;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class j3f implements ht9, p33, shh {
    public final String a;
    public final boolean b;
    public final v33 c;
    public final qjj d = new qjj((Object) null);
    public final qjj e = new qjj((Object) null);
    public final Path f;
    public final mnh g;
    public final RectF h;
    public final ArrayList i;
    public final w3f j;
    public final h3f k;
    public final yz4 l;
    public final jsq m;
    public final jsq n;
    public xb20 o;
    public xb20 p;
    public final ylj q;
    public final int r;
    public t33 s;
    public float t;

    public j3f(ylj yljVar, elj eljVar, v33 v33Var, i3f i3fVar) {
        Path path = new Path();
        this.f = path;
        this.g = new mnh(1);
        this.h = new RectF();
        this.i = new ArrayList();
        this.t = 0.0f;
        this.c = v33Var;
        this.a = i3fVar.g;
        this.b = i3fVar.h;
        this.q = yljVar;
        this.j = i3fVar.a;
        path.setFillType(i3fVar.b);
        this.r = (int) (eljVar.b() / 32.0f);
        t33 t33VarA0 = i3fVar.c.a0();
        this.k = (h3f) t33VarA0;
        t33VarA0.a(this);
        v33Var.f(t33VarA0);
        t33 t33VarA1 = i3fVar.d.a0();
        this.l = (yz4) t33VarA1;
        t33VarA1.a(this);
        v33Var.f(t33VarA1);
        t33 t33VarA2 = i3fVar.e.a0();
        this.m = (jsq) t33VarA2;
        t33VarA2.a(this);
        v33Var.f(t33VarA2);
        t33 t33VarA3 = i3fVar.f.a0();
        this.n = (jsq) t33VarA3;
        t33VarA3.a(this);
        v33Var.f(t33VarA3);
        if (v33Var.j() != null) {
            ecd ecdVarA0 = ((jb1) v33Var.j().b).a0();
            this.s = ecdVarA0;
            ecdVarA0.a(this);
            v33Var.f(this.s);
        }
    }

    @Override // defpackage.p33
    public final void a() {
        this.q.invalidateSelf();
    }

    @Override // defpackage.ja6
    public final void b(List list, List list2) {
        for (int i = 0; i < list2.size(); i++) {
            ja6 ja6Var = (ja6) list2.get(i);
            if (ja6Var instanceof tqp) {
                this.i.add((tqp) ja6Var);
            }
        }
    }

    @Override // defpackage.rhh
    public final void c(qhh qhhVar, int i, ArrayList arrayList, qhh qhhVar2) {
        t4l.g(qhhVar, i, arrayList, qhhVar2, this);
    }

    @Override // defpackage.rhh
    public final void d(s39 s39Var, Object obj) {
        PointF pointF = gmj.a;
        if (obj == 4) {
            this.l.k(s39Var);
            return;
        }
        ColorFilter colorFilter = gmj.I;
        v33 v33Var = this.c;
        if (obj == colorFilter) {
            xb20 xb20Var = this.o;
            if (xb20Var != null) {
                v33Var.m(xb20Var);
            }
            if (s39Var == null) {
                this.o = null;
                return;
            }
            xb20 xb20Var2 = new xb20(s39Var, null);
            this.o = xb20Var2;
            xb20Var2.a(this);
            v33Var.f(this.o);
            return;
        }
        if (obj != gmj.J) {
            if (obj == gmj.e) {
                t33 t33Var = this.s;
                if (t33Var != null) {
                    t33Var.k(s39Var);
                    return;
                }
                xb20 xb20Var3 = new xb20(s39Var, null);
                this.s = xb20Var3;
                xb20Var3.a(this);
                v33Var.f(this.s);
                return;
            }
            return;
        }
        xb20 xb20Var4 = this.p;
        if (xb20Var4 != null) {
            v33Var.m(xb20Var4);
        }
        if (s39Var == null) {
            this.p = null;
            return;
        }
        this.d.a();
        this.e.a();
        xb20 xb20Var5 = new xb20(s39Var, null);
        this.p = xb20Var5;
        xb20Var5.a(this);
        v33Var.f(this.p);
    }

    @Override // defpackage.ht9
    public final void e(RectF rectF, Matrix matrix, boolean z) {
        Path path = this.f;
        path.reset();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.i;
            if (i >= arrayList.size()) {
                path.computeBounds(rectF, false);
                rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
                return;
            } else {
                path.addPath(((tqp) arrayList.get(i)).getPath(), matrix);
                i++;
            }
        }
    }

    public final int[] f(int[] iArr) {
        xb20 xb20Var = this.p;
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

    @Override // defpackage.ht9
    public final void g(Canvas canvas, Matrix matrix, int i, yt9 yt9Var) {
        float[] fArr;
        int[] iArr;
        Shader linearGradient;
        int[] iArr2;
        if (this.b) {
            return;
        }
        h82 h82Var = fnh.a;
        Path path = this.f;
        path.reset();
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.i;
            if (i2 >= arrayList.size()) {
                break;
            }
            path.addPath(((tqp) arrayList.get(i2)).getPath(), matrix);
            i2++;
        }
        path.computeBounds(this.h, false);
        w3f w3fVar = this.j;
        w3f w3fVar2 = w3f.LINEAR;
        h3f h3fVar = this.k;
        jsq jsqVar = this.n;
        jsq jsqVar2 = this.m;
        if (w3fVar == w3fVar2) {
            long jH = h();
            qjj qjjVar = this.d;
            linearGradient = (LinearGradient) qjjVar.c(jH);
            if (linearGradient == null) {
                PointF pointF = (PointF) jsqVar2.f();
                PointF pointF2 = (PointF) jsqVar.f();
                g3f g3fVar = (g3f) h3fVar.f();
                int[] iArrF = f(g3fVar.b);
                float[] fArr2 = g3fVar.a;
                if (iArrF.length < 2) {
                    fArr2 = new float[]{0.0f, 1.0f};
                    iArr2 = new int[]{iArrF[0], iArrF[0]};
                } else {
                    iArr2 = iArrF;
                }
                linearGradient = new LinearGradient(pointF.x, pointF.y, pointF2.x, pointF2.y, iArr2, fArr2, Shader.TileMode.CLAMP);
                qjjVar.g(jH, linearGradient);
            }
        } else {
            long jH2 = h();
            qjj qjjVar2 = this.e;
            RadialGradient radialGradient = (RadialGradient) qjjVar2.c(jH2);
            if (radialGradient != null) {
                linearGradient = radialGradient;
            } else {
                PointF pointF3 = (PointF) jsqVar2.f();
                PointF pointF4 = (PointF) jsqVar.f();
                g3f g3fVar2 = (g3f) h3fVar.f();
                int[] iArrF2 = f(g3fVar2.b);
                float[] fArr3 = g3fVar2.a;
                if (iArrF2.length < 2) {
                    iArr = new int[]{iArrF2[0], iArrF2[0]};
                    fArr = new float[]{0.0f, 1.0f};
                } else {
                    fArr = fArr3;
                    iArr = iArrF2;
                }
                float f = pointF3.x;
                float f2 = pointF3.y;
                float fHypot = (float) Math.hypot(pointF4.x - f, pointF4.y - f2);
                if (fHypot <= 0.0f) {
                    fHypot = 0.001f;
                }
                RadialGradient radialGradient2 = new RadialGradient(f, f2, fHypot, iArr, fArr, Shader.TileMode.CLAMP);
                qjjVar2.g(jH2, radialGradient2);
                linearGradient = radialGradient2;
            }
        }
        linearGradient.setLocalMatrix(matrix);
        mnh mnhVar = this.g;
        mnhVar.setShader(linearGradient);
        xb20 xb20Var = this.o;
        if (xb20Var != null) {
            mnhVar.setColorFilter((ColorFilter) xb20Var.f());
        }
        t33 t33Var = this.s;
        if (t33Var != null) {
            float fFloatValue = ((Float) t33Var.f()).floatValue();
            if (fFloatValue == 0.0f) {
                mnhVar.setMaskFilter(null);
            } else if (fFloatValue != this.t) {
                mnhVar.setMaskFilter(new BlurMaskFilter(fFloatValue, BlurMaskFilter.Blur.NORMAL));
            }
            this.t = fFloatValue;
        }
        float fIntValue = ((Integer) this.l.f()).intValue() / 100.0f;
        mnhVar.setAlpha(t4l.c((int) (i * fIntValue)));
        if (yt9Var != null) {
            yt9Var.b((int) (fIntValue * 255.0f), mnhVar);
        }
        canvas.drawPath(path, mnhVar);
        h82 h82Var2 = fnh.a;
    }

    @Override // defpackage.ja6
    public final String getName() {
        return this.a;
    }

    public final int h() {
        float f = this.m.d;
        float f2 = this.r;
        int iRound = Math.round(f * f2);
        int iRound2 = Math.round(this.n.d * f2);
        int iRound3 = Math.round(this.k.d * f2);
        int i = iRound != 0 ? 527 * iRound : 17;
        if (iRound2 != 0) {
            i = i * 31 * iRound2;
        }
        return iRound3 != 0 ? i * 31 * iRound3 : i;
    }
}

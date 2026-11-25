package defpackage;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.DashPathEffect;
import android.graphics.MaskFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class u63 implements p33, shh, ht9 {
    public final ylj e;
    public final v33 f;
    public final float[] h;
    public final mnh i;
    public final ecd j;
    public final yz4 k;
    public final ArrayList l;
    public final ecd m;
    public xb20 n;
    public t33 o;
    public float p;
    public final PathMeasure a = new PathMeasure();
    public final Path b = new Path();
    public final Path c = new Path();
    public final RectF d = new RectF();
    public final ArrayList g = new ArrayList();

    public u63(ylj yljVar, v33 v33Var, Paint.Cap cap, Paint.Join join, float f, ib1 ib1Var, jb1 jb1Var, ArrayList arrayList, jb1 jb1Var2) {
        mnh mnhVar = new mnh(1);
        this.i = mnhVar;
        this.p = 0.0f;
        this.e = yljVar;
        this.f = v33Var;
        mnhVar.setStyle(Paint.Style.STROKE);
        mnhVar.setStrokeCap(cap);
        mnhVar.setStrokeJoin(join);
        mnhVar.setStrokeMiter(f);
        this.k = (yz4) ib1Var.a0();
        this.j = jb1Var.a0();
        if (jb1Var2 == null) {
            this.m = null;
        } else {
            this.m = jb1Var2.a0();
        }
        this.l = new ArrayList(arrayList.size());
        this.h = new float[arrayList.size()];
        for (int i = 0; i < arrayList.size(); i++) {
            this.l.add(((jb1) arrayList.get(i)).a0());
        }
        v33Var.f(this.k);
        v33Var.f(this.j);
        for (int i2 = 0; i2 < this.l.size(); i2++) {
            v33Var.f((t33) this.l.get(i2));
        }
        ecd ecdVar = this.m;
        if (ecdVar != null) {
            v33Var.f(ecdVar);
        }
        this.k.a(this);
        this.j.a(this);
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            ((t33) this.l.get(i3)).a(this);
        }
        ecd ecdVar2 = this.m;
        if (ecdVar2 != null) {
            ecdVar2.a(this);
        }
        if (v33Var.j() != null) {
            ecd ecdVarA0 = v33Var.j().q().a0();
            this.o = ecdVarA0;
            ecdVarA0.a(this);
            v33Var.f(this.o);
        }
    }

    @Override // defpackage.p33
    public final void a() {
        this.e.invalidateSelf();
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0053  */
    /* JADX WARN: Code duplicated, block: B:24:0x0057 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:25:0x0059  */
    /* JADX WARN: Code duplicated, block: B:38:0x0065 A[SYNTHETIC] */
    @Override // defpackage.ja6
    public final void b(List list, List list2) {
        ArrayList arrayList;
        ArrayList arrayList2 = (ArrayList) list;
        t63 t63Var = null;
        at00 at00Var = null;
        for (int size = arrayList2.size() - 1; size >= 0; size--) {
            ja6 ja6Var = (ja6) arrayList2.get(size);
            if (ja6Var instanceof at00) {
                at00 at00Var2 = (at00) ja6Var;
                if (at00Var2.c == sxv.INDIVIDUALLY) {
                    at00Var = at00Var2;
                }
            }
        }
        if (at00Var != null) {
            at00Var.c(this);
        }
        int size2 = list2.size();
        while (true) {
            size2--;
            arrayList = this.g;
            if (size2 < 0) {
                break;
            }
            ja6 ja6Var2 = (ja6) list2.get(size2);
            if (ja6Var2 instanceof at00) {
                at00 at00Var3 = (at00) ja6Var2;
                if (at00Var3.c == sxv.INDIVIDUALLY) {
                    if (t63Var != null) {
                        arrayList.add(t63Var);
                    }
                    t63 t63Var2 = new t63(at00Var3);
                    at00Var3.c(this);
                    t63Var = t63Var2;
                } else if (!(ja6Var2 instanceof tqp)) {
                    if (t63Var == null) {
                        t63Var = new t63(at00Var);
                    }
                    t63Var.a.add((tqp) ja6Var2);
                }
            } else if (!(ja6Var2 instanceof tqp)) {
                if (t63Var == null) {
                    t63Var = new t63(at00Var);
                }
                t63Var.a.add((tqp) ja6Var2);
            }
        }
        if (t63Var != null) {
            arrayList.add(t63Var);
        }
    }

    @Override // defpackage.rhh
    public final void c(qhh qhhVar, int i, ArrayList arrayList, qhh qhhVar2) {
        t4l.g(qhhVar, i, arrayList, qhhVar2, this);
    }

    public void d(s39 s39Var, Object obj) {
        PointF pointF = gmj.a;
        if (obj == 4) {
            this.k.k(s39Var);
            return;
        }
        if (obj == gmj.q) {
            this.j.k(s39Var);
            return;
        }
        ColorFilter colorFilter = gmj.I;
        v33 v33Var = this.f;
        if (obj == colorFilter) {
            xb20 xb20Var = this.n;
            if (xb20Var != null) {
                v33Var.m(xb20Var);
            }
            if (s39Var == null) {
                this.n = null;
                return;
            }
            xb20 xb20Var2 = new xb20(s39Var, null);
            this.n = xb20Var2;
            xb20Var2.a(this);
            v33Var.f(this.n);
            return;
        }
        if (obj == gmj.e) {
            t33 t33Var = this.o;
            if (t33Var != null) {
                t33Var.k(s39Var);
                return;
            }
            xb20 xb20Var3 = new xb20(s39Var, null);
            this.o = xb20Var3;
            xb20Var3.a(this);
            v33Var.f(this.o);
        }
    }

    @Override // defpackage.ht9
    public final void e(RectF rectF, Matrix matrix, boolean z) {
        h82 h82Var = fnh.a;
        Path path = this.b;
        path.reset();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.g;
            if (i >= arrayList.size()) {
                RectF rectF2 = this.d;
                path.computeBounds(rectF2, false);
                float fM = this.j.m() / 2.0f;
                rectF2.set(rectF2.left - fM, rectF2.top - fM, rectF2.right + fM, rectF2.bottom + fM);
                rectF.set(rectF2);
                rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
                h82 h82Var2 = fnh.a;
                return;
            }
            t63 t63Var = (t63) arrayList.get(i);
            for (int i2 = 0; i2 < t63Var.a.size(); i2++) {
                path.addPath(((tqp) t63Var.a.get(i2)).getPath(), matrix);
            }
            i++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:78:0x01f8  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void g(Canvas canvas, Matrix matrix, int i, yt9 yt9Var) {
        int i2;
        float f;
        MaskFilter maskFilter;
        float[] fArr;
        u63 u63Var = this;
        h82 h82Var = fnh.a;
        float[] fArr2 = (float[]) ib20.e.get();
        boolean z = false;
        fArr2[0] = 0.0f;
        int i3 = 1;
        fArr2[1] = 0.0f;
        fArr2[2] = 37394.73f;
        fArr2[3] = 39575.234f;
        matrix.mapPoints(fArr2);
        if (fArr2[0] == fArr2[2] || fArr2[1] == fArr2[3]) {
            return;
        }
        float f2 = 100.0f;
        float fIntValue = ((Integer) u63Var.k.f()).intValue() / 100.0f;
        int iC = t4l.c((int) (i * fIntValue));
        mnh mnhVar = u63Var.i;
        mnhVar.setAlpha(iC);
        mnhVar.setStrokeWidth(u63Var.j.m());
        if (mnhVar.getStrokeWidth() <= 0.0f) {
            return;
        }
        ArrayList arrayList = u63Var.l;
        if (!arrayList.isEmpty()) {
            int i4 = 0;
            while (true) {
                int size = arrayList.size();
                fArr = u63Var.h;
                if (i4 >= size) {
                    break;
                }
                float fFloatValue = ((Float) ((t33) arrayList.get(i4)).f()).floatValue();
                fArr[i4] = fFloatValue;
                if (i4 % 2 == 0) {
                    if (fFloatValue < 1.0f) {
                        fArr[i4] = 1.0f;
                    }
                } else if (fFloatValue < 0.1f) {
                    fArr[i4] = 0.1f;
                }
                i4++;
            }
            ecd ecdVar = u63Var.m;
            mnhVar.setPathEffect(new DashPathEffect(fArr, ecdVar == null ? 0.0f : ((Float) ecdVar.f()).floatValue()));
            h82 h82Var2 = fnh.a;
        }
        xb20 xb20Var = u63Var.n;
        if (xb20Var != null) {
            mnhVar.setColorFilter((ColorFilter) xb20Var.f());
        }
        t33 t33Var = u63Var.o;
        if (t33Var != null) {
            float fFloatValue2 = ((Float) t33Var.f()).floatValue();
            if (fFloatValue2 == 0.0f) {
                mnhVar.setMaskFilter(null);
            } else if (fFloatValue2 != u63Var.p) {
                v33 v33Var = u63Var.f;
                if (v33Var.A == fFloatValue2) {
                    maskFilter = v33Var.B;
                } else {
                    BlurMaskFilter blurMaskFilter = new BlurMaskFilter(fFloatValue2 / 2.0f, BlurMaskFilter.Blur.NORMAL);
                    v33Var.B = blurMaskFilter;
                    v33Var.A = fFloatValue2;
                    maskFilter = blurMaskFilter;
                }
                mnhVar.setMaskFilter(maskFilter);
            }
            u63Var.p = fFloatValue2;
        }
        if (yt9Var != null) {
            yt9Var.b((int) (fIntValue * 255.0f), mnhVar);
        }
        canvas.save();
        canvas.concat(matrix);
        int i5 = 0;
        while (true) {
            ArrayList arrayList2 = u63Var.g;
            if (i5 >= arrayList2.size()) {
                canvas.restore();
                h82 h82Var3 = fnh.a;
                return;
            }
            t63 t63Var = (t63) arrayList2.get(i5);
            at00 at00Var = t63Var.b;
            ArrayList arrayList3 = t63Var.a;
            Path path = u63Var.b;
            if (at00Var != null) {
                h82 h82Var4 = fnh.a;
                path.reset();
                for (int size2 = arrayList3.size() - i3; size2 >= 0; size2--) {
                    path.addPath(((tqp) arrayList3.get(size2)).getPath());
                }
                float fFloatValue3 = ((Float) at00Var.d.f()).floatValue() / f2;
                float fFloatValue4 = ((Float) at00Var.e.f()).floatValue() / f2;
                float fFloatValue5 = ((Float) at00Var.f.f()).floatValue() / 360.0f;
                if (fFloatValue3 >= 0.01f || fFloatValue4 <= 0.99f) {
                    PathMeasure pathMeasure = u63Var.a;
                    pathMeasure.setPath(path, z);
                    float length = pathMeasure.getLength();
                    while (pathMeasure.nextContour()) {
                        length += pathMeasure.getLength();
                    }
                    float f3 = fFloatValue5 * length;
                    float f4 = (fFloatValue3 * length) + f3;
                    float fMin = Math.min((fFloatValue4 * length) + f3, (f4 + length) - 1.0f);
                    int size3 = arrayList3.size() - i3;
                    float f5 = 0.0f;
                    while (size3 >= 0) {
                        int i6 = i3;
                        Path path2 = ((tqp) arrayList3.get(size3)).getPath();
                        Path path3 = u63Var.c;
                        path3.set(path2);
                        pathMeasure.setPath(path3, z);
                        float length2 = pathMeasure.getLength();
                        if (fMin > length) {
                            float f6 = fMin - length;
                            if (f6 >= f5 + length2 || f5 >= f6) {
                                f = f5 + length2;
                                if (f < f4 && f5 <= fMin) {
                                    if (f > fMin || f4 >= f5) {
                                        ib20.a(path3, f4 < f5 ? 0.0f : (f4 - f5) / length2, fMin > f ? 1.0f : (fMin - f5) / length2, 0.0f);
                                        canvas.drawPath(path3, mnhVar);
                                    } else {
                                        canvas.drawPath(path3, mnhVar);
                                    }
                                }
                            } else {
                                ib20.a(path3, f4 > length ? (f4 - length) / length2 : 0.0f, Math.min(f6 / length2, 1.0f), 0.0f);
                                canvas.drawPath(path3, mnhVar);
                            }
                        } else {
                            f = f5 + length2;
                            if (f < f4) {
                            }
                        }
                        f5 += length2;
                        size3--;
                        u63Var = this;
                        i3 = i6;
                        z = false;
                    }
                    i2 = i3;
                    h82 h82Var5 = fnh.a;
                } else {
                    canvas.drawPath(path, mnhVar);
                    h82 h82Var6 = fnh.a;
                    i2 = i3;
                }
            } else {
                i2 = i3;
                h82 h82Var7 = fnh.a;
                path.reset();
                for (int size4 = arrayList3.size() - 1; size4 >= 0; size4--) {
                    path.addPath(((tqp) arrayList3.get(size4)).getPath());
                }
                h82 h82Var8 = fnh.a;
                canvas.drawPath(path, mnhVar);
            }
            i5++;
            u63Var = this;
            i3 = i2;
            z = false;
            f2 = 100.0f;
        }
    }
}

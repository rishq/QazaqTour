package defpackage;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.MaskFilter;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class dyc implements ht9, p33, shh {
    public final Path a;
    public final mnh b;
    public final v33 c;
    public final String d;
    public final boolean e;
    public final ArrayList f;
    public final yz4 g;
    public final yz4 h;
    public xb20 i;
    public final ylj j;
    public t33 k;
    public float l;

    public dyc(ylj yljVar, v33 v33Var, xwv xwvVar) {
        Path path = new Path();
        this.a = path;
        this.b = new mnh(1);
        this.f = new ArrayList();
        this.c = v33Var;
        String str = xwvVar.c;
        ib1 ib1Var = xwvVar.e;
        ib1 ib1Var2 = xwvVar.d;
        this.d = str;
        this.e = xwvVar.f;
        this.j = yljVar;
        if (v33Var.j() != null) {
            ecd ecdVarA0 = v33Var.j().q().a0();
            this.k = ecdVarA0;
            ecdVarA0.a(this);
            v33Var.f(this.k);
        }
        if (ib1Var2 == null) {
            this.g = null;
            this.h = null;
            return;
        }
        path.setFillType(xwvVar.b);
        t33 t33VarA0 = ib1Var2.a0();
        this.g = (yz4) t33VarA0;
        t33VarA0.a(this);
        v33Var.f(t33VarA0);
        t33 t33VarA1 = ib1Var.a0();
        this.h = (yz4) t33VarA1;
        t33VarA1.a(this);
        v33Var.f(t33VarA1);
    }

    @Override // defpackage.p33
    public final void a() {
        this.j.invalidateSelf();
    }

    @Override // defpackage.ja6
    public final void b(List list, List list2) {
        for (int i = 0; i < list2.size(); i++) {
            ja6 ja6Var = (ja6) list2.get(i);
            if (ja6Var instanceof tqp) {
                this.f.add((tqp) ja6Var);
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
        if (obj == 1) {
            this.g.k(s39Var);
            return;
        }
        if (obj == 4) {
            this.h.k(s39Var);
            return;
        }
        ColorFilter colorFilter = gmj.I;
        v33 v33Var = this.c;
        if (obj == colorFilter) {
            xb20 xb20Var = this.i;
            if (xb20Var != null) {
                v33Var.m(xb20Var);
            }
            if (s39Var == null) {
                this.i = null;
                return;
            }
            xb20 xb20Var2 = new xb20(s39Var, null);
            this.i = xb20Var2;
            xb20Var2.a(this);
            v33Var.f(this.i);
            return;
        }
        if (obj == gmj.e) {
            t33 t33Var = this.k;
            if (t33Var != null) {
                t33Var.k(s39Var);
                return;
            }
            xb20 xb20Var3 = new xb20(s39Var, null);
            this.k = xb20Var3;
            xb20Var3.a(this);
            v33Var.f(this.k);
        }
    }

    @Override // defpackage.ht9
    public final void e(RectF rectF, Matrix matrix, boolean z) {
        Path path = this.a;
        path.reset();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.f;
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
    @Override // defpackage.ht9
    public final void g(Canvas canvas, Matrix matrix, int i, yt9 yt9Var) {
        MaskFilter maskFilter;
        if (this.e) {
            return;
        }
        h82 h82Var = fnh.a;
        yz4 yz4Var = this.g;
        int iM = yz4Var.m(yz4Var.b(), yz4Var.d());
        float fIntValue = ((Integer) this.h.f()).intValue() / 100.0f;
        int iC = (t4l.c((int) (i * fIntValue)) << 24) | (iM & 16777215);
        mnh mnhVar = this.b;
        mnhVar.setColor(iC);
        xb20 xb20Var = this.i;
        if (xb20Var != null) {
            mnhVar.setColorFilter((ColorFilter) xb20Var.f());
        }
        t33 t33Var = this.k;
        if (t33Var != null) {
            float fFloatValue = ((Float) t33Var.f()).floatValue();
            if (fFloatValue == 0.0f) {
                mnhVar.setMaskFilter(null);
            } else if (fFloatValue != this.l) {
                v33 v33Var = this.c;
                if (v33Var.A == fFloatValue) {
                    maskFilter = v33Var.B;
                } else {
                    BlurMaskFilter blurMaskFilter = new BlurMaskFilter(fFloatValue / 2.0f, BlurMaskFilter.Blur.NORMAL);
                    v33Var.B = blurMaskFilter;
                    v33Var.A = fFloatValue;
                    maskFilter = blurMaskFilter;
                }
                mnhVar.setMaskFilter(maskFilter);
            }
            this.l = fFloatValue;
        }
        if (yt9Var != null) {
            yt9Var.b((int) (fIntValue * 255.0f), mnhVar);
        } else {
            mnhVar.clearShadowLayer();
        }
        Path path = this.a;
        path.reset();
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.f;
            if (i2 >= arrayList.size()) {
                canvas.drawPath(path, mnhVar);
                h82 h82Var2 = fnh.a;
                return;
            } else {
                path.addPath(((tqp) arrayList.get(i2)).getPath(), matrix);
                i2++;
            }
        }
    }

    @Override // defpackage.ja6
    public final String getName() {
        return this.d;
    }
}

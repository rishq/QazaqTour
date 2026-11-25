package defpackage;

import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class t33 {
    public final q33 c;
    public s39 e;
    public final ArrayList a = new ArrayList(1);
    public boolean b = false;
    public float d = 0.0f;
    public Object f = null;
    public float g = -1.0f;
    public float h = -1.0f;

    public t33(List list) {
        q33 s33Var;
        if (list.isEmpty()) {
            s33Var = new jy9((byte) 27);
        } else {
            s33Var = list.size() == 1 ? new s33(list) : new r33(list);
        }
        this.c = s33Var;
    }

    public final void a(p33 p33Var) {
        this.a.add(p33Var);
    }

    public final iih b() {
        h82 h82Var = fnh.a;
        return this.c.h();
    }

    public float c() {
        float f = this.h;
        if (f != -1.0f) {
            return f;
        }
        float fQ = this.c.q();
        this.h = fQ;
        return fQ;
    }

    public final float d() {
        Interpolator interpolator;
        iih iihVarB = b();
        if (iihVarB == null || iihVarB.c() || (interpolator = iihVarB.d) == null) {
            return 0.0f;
        }
        return interpolator.getInterpolation(e());
    }

    public final float e() {
        if (this.b) {
            return 0.0f;
        }
        iih iihVarB = b();
        if (iihVarB.c()) {
            return 0.0f;
        }
        return (this.d - iihVarB.b()) / (iihVarB.a() - iihVarB.b());
    }

    public Object f() {
        float fE = e();
        if (this.e == null && this.c.g(fE) && !l()) {
            return this.f;
        }
        iih iihVarB = b();
        Interpolator interpolator = iihVarB.e;
        Interpolator interpolator2 = iihVarB.f;
        Object objG = (interpolator == null || interpolator2 == null) ? g(iihVarB, d()) : h(iihVarB, fE, interpolator.getInterpolation(fE), interpolator2.getInterpolation(fE));
        this.f = objG;
        return objG;
    }

    public Object g(iih iihVar, float f) {
        Object obj;
        Object obj2 = iihVar.b;
        s39 s39Var = this.e;
        if (s39Var == null) {
            return (f != 1.0f || (obj = iihVar.c) == null) ? (uk9) obj2 : (uk9) obj;
        }
        float f2 = iihVar.g;
        Float f3 = iihVar.h;
        float fFloatValue = f3 == null ? Float.MAX_VALUE : f3.floatValue();
        uk9 uk9Var = (uk9) obj2;
        Object obj3 = iihVar.c;
        return (uk9) s39Var.E(f2, fFloatValue, uk9Var, obj3 == null ? uk9Var : (uk9) obj3, f, d(), this.d);
    }

    public Object h(iih iihVar, float f, float f2, float f3) {
        throw new UnsupportedOperationException("This animation does not support split dimensions!");
    }

    public void i() {
        h82 h82Var = fnh.a;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.a;
            if (i >= arrayList.size()) {
                h82 h82Var2 = fnh.a;
                return;
            } else {
                ((p33) arrayList.get(i)).a();
                i++;
            }
        }
    }

    public void j(float f) {
        h82 h82Var = fnh.a;
        q33 q33Var = this.c;
        if (q33Var.isEmpty()) {
            return;
        }
        float fK = this.g;
        if (fK == -1.0f) {
            fK = q33Var.k();
            this.g = fK;
        }
        float f2 = fK;
        if (f < fK) {
            if (f2 == -1.0f) {
                f = q33Var.k();
                this.g = f;
            } else {
                f = f2;
            }
        } else if (f > c()) {
            f = c();
        }
        if (f == this.d) {
            return;
        }
        this.d = f;
        if (q33Var.i(f)) {
            i();
        }
    }

    public final void k(s39 s39Var) {
        s39 s39Var2 = this.e;
        if (s39Var2 != null) {
            s39Var2.getClass();
        }
        this.e = s39Var;
    }

    public boolean l() {
        return false;
    }
}

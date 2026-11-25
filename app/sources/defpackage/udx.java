package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.PointF;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class udx extends u63 {
    public final v33 q;
    public final String r;
    public final boolean s;
    public final yz4 t;
    public xb20 u;

    public udx(ylj yljVar, v33 v33Var, qxv qxvVar) {
        super(yljVar, v33Var, qxvVar.g.toPaintCap(), qxvVar.h.toPaintJoin(), qxvVar.i, qxvVar.e, qxvVar.f, qxvVar.c, qxvVar.b);
        this.q = v33Var;
        this.r = qxvVar.a;
        this.s = qxvVar.j;
        t33 t33VarA0 = qxvVar.d.a0();
        this.t = (yz4) t33VarA0;
        t33VarA0.a(this);
        v33Var.f(t33VarA0);
    }

    @Override // defpackage.u63, defpackage.rhh
    public final void d(s39 s39Var, Object obj) {
        super.d(s39Var, obj);
        PointF pointF = gmj.a;
        yz4 yz4Var = this.t;
        if (obj == 2) {
            yz4Var.k(s39Var);
            return;
        }
        if (obj == gmj.I) {
            xb20 xb20Var = this.u;
            v33 v33Var = this.q;
            if (xb20Var != null) {
                v33Var.m(xb20Var);
            }
            if (s39Var == null) {
                this.u = null;
                return;
            }
            xb20 xb20Var2 = new xb20(s39Var, null);
            this.u = xb20Var2;
            xb20Var2.a(this);
            v33Var.f(yz4Var);
        }
    }

    @Override // defpackage.u63, defpackage.ht9
    public final void g(Canvas canvas, Matrix matrix, int i, yt9 yt9Var) {
        if (this.s) {
            return;
        }
        yz4 yz4Var = this.t;
        int iM = yz4Var.m(yz4Var.b(), yz4Var.d());
        mnh mnhVar = this.i;
        mnhVar.setColor(iM);
        xb20 xb20Var = this.u;
        if (xb20Var != null) {
            mnhVar.setColorFilter((ColorFilter) xb20Var.f());
        }
        super.g(canvas, matrix, i, yt9Var);
    }

    @Override // defpackage.ja6
    public final String getName() {
        return this.r;
    }
}

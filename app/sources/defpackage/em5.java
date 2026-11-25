package defpackage;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class em5 extends v33 {
    public t33 D;
    public final ArrayList E;
    public final RectF F;
    public final RectF G;
    public final RectF H;
    public final y1o I;
    public final kz2 J;
    public float K;
    public boolean L;
    public final cu9 M;

    public em5(ylj yljVar, rrh rrhVar, List list, elj eljVar) {
        v33 v33Var;
        v33 cxvVar;
        super(yljVar, rrhVar);
        this.E = new ArrayList();
        this.F = new RectF();
        this.G = new RectF();
        this.H = new RectF();
        this.I = new y1o();
        this.J = new kz2((byte) 7);
        this.L = true;
        jb1 jb1Var = rrhVar.s;
        if (jb1Var != null) {
            ecd ecdVarA0 = jb1Var.a0();
            this.D = ecdVarA0;
            f(ecdVarA0);
            this.D.a(this);
        } else {
            this.D = null;
        }
        qjj qjjVar = new qjj(eljVar.j.size());
        int size = list.size() - 1;
        v33 v33Var2 = null;
        while (true) {
            if (size < 0) {
                for (int i = 0; i < qjjVar.i(); i++) {
                    v33 v33Var3 = (v33) qjjVar.c(qjjVar.f(i));
                    if (v33Var3 != null && (v33Var = (v33) qjjVar.c(v33Var3.p.f)) != null) {
                        v33Var3.t = v33Var;
                    }
                }
                zt9 zt9Var = this.p.x;
                if (zt9Var != null) {
                    this.M = new cu9(this, this, zt9Var);
                    return;
                }
                return;
            }
            rrh rrhVar2 = (rrh) list.get(size);
            switch (u33.a[rrhVar2.e.ordinal()]) {
                case 1:
                    cxvVar = new cxv(yljVar, rrhVar2, this, eljVar);
                    break;
                case 2:
                    cxvVar = new em5(yljVar, rrhVar2, (List) eljVar.c.get(rrhVar2.g), eljVar);
                    break;
                case 3:
                    cxvVar = new xrw(yljVar, rrhVar2);
                    break;
                case 4:
                    cxvVar = new vbg(yljVar, rrhVar2);
                    break;
                case 5:
                    cxvVar = new cen(yljVar, rrhVar2);
                    break;
                case 6:
                    cxvVar = new any(yljVar, rrhVar2);
                    break;
                default:
                    ygj.b("Unknown layer type " + rrhVar2.e);
                    cxvVar = null;
                    break;
            }
            if (cxvVar != null) {
                qjjVar.g(cxvVar.p.d, cxvVar);
                if (v33Var2 != null) {
                    v33Var2.s = cxvVar;
                    v33Var2 = null;
                } else {
                    this.E.add(0, cxvVar);
                    int i2 = dm5.a[rrhVar2.u.ordinal()];
                    if (i2 == 1 || i2 == 2) {
                        v33Var2 = cxvVar;
                    }
                }
            }
            size--;
        }
    }

    @Override // defpackage.v33, defpackage.rhh
    public final void d(s39 s39Var, Object obj) {
        super.d(s39Var, obj);
        if (obj == gmj.C) {
            if (s39Var == null) {
                t33 t33Var = this.D;
                if (t33Var != null) {
                    t33Var.k(null);
                    return;
                }
                return;
            }
            xb20 xb20Var = new xb20(s39Var, null);
            this.D = xb20Var;
            xb20Var.a(this);
            f(this.D);
            return;
        }
        cu9 cu9Var = this.M;
        if (obj == 5 && cu9Var != null) {
            cu9Var.c(s39Var);
            return;
        }
        if (obj == gmj.E && cu9Var != null) {
            cu9Var.f(s39Var);
            return;
        }
        if (obj == gmj.F && cu9Var != null) {
            cu9Var.d(s39Var);
            return;
        }
        if (obj == gmj.G && cu9Var != null) {
            cu9Var.e(s39Var);
        } else {
            if (obj != gmj.H || cu9Var == null) {
                return;
            }
            cu9Var.g(s39Var);
        }
    }

    @Override // defpackage.v33, defpackage.ht9
    public final void e(RectF rectF, Matrix matrix, boolean z) {
        super.e(rectF, matrix, z);
        ArrayList arrayList = this.E;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            RectF rectF2 = this.F;
            rectF2.set(0.0f, 0.0f, 0.0f, 0.0f);
            ((v33) arrayList.get(size)).e(rectF2, this.n, true);
            rectF.union(rectF2);
        }
    }

    @Override // defpackage.v33
    public final void i(Canvas canvas, Matrix matrix, int i, yt9 yt9Var) {
        Canvas canvasE;
        h82 h82Var = fnh.a;
        boolean z = false;
        cu9 cu9Var = this.M;
        boolean z2 = (yt9Var == null && cu9Var == null) ? false : true;
        ylj yljVar = this.o;
        boolean z3 = yljVar.u;
        ArrayList<v33> arrayList = this.E;
        if ((z3 && arrayList.size() > 1 && i != 255) || (z2 && yljVar.v)) {
            z = true;
        }
        int i2 = z ? 255 : i;
        if (cu9Var != null) {
            yt9Var = cu9Var.b(matrix, i2);
        }
        boolean z4 = this.L;
        rrh rrhVar = this.p;
        RectF rectF = this.G;
        if (z4 || !"__container".equals(rrhVar.c)) {
            rectF.set(0.0f, 0.0f, rrhVar.o, rrhVar.p);
            matrix.mapRect(rectF);
        } else {
            rectF.setEmpty();
            for (v33 v33Var : arrayList) {
                RectF rectF2 = this.H;
                v33Var.e(rectF2, matrix, true);
                rectF.union(rectF2);
            }
        }
        y1o y1oVar = this.I;
        if (z) {
            kz2 kz2Var = this.J;
            kz2Var.l();
            kz2Var.c = i;
            if (yt9Var != null) {
                yt9Var.a(kz2Var);
                yt9Var = null;
            }
            canvasE = y1oVar.e(canvas, rectF, kz2Var);
        } else {
            canvasE = canvas;
        }
        canvas.save();
        if (canvas.clipRect(rectF)) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((v33) arrayList.get(size)).g(canvasE, matrix, i2, yt9Var);
            }
        }
        if (z) {
            y1oVar.c();
        }
        canvas.restore();
        h82 h82Var2 = fnh.a;
    }

    @Override // defpackage.v33
    public final void n(qhh qhhVar, int i, ArrayList arrayList, qhh qhhVar2) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList2 = this.E;
            if (i2 >= arrayList2.size()) {
                return;
            }
            ((v33) arrayList2.get(i2)).c(qhhVar, i, arrayList, qhhVar2);
            i2++;
        }
    }

    @Override // defpackage.v33
    public final void o(boolean z) {
        super.o(z);
        Iterator it = this.E.iterator();
        while (it.hasNext()) {
            ((v33) it.next()).o(z);
        }
    }

    @Override // defpackage.v33
    public final void p(float f) {
        h82 h82Var = fnh.a;
        this.K = f;
        super.p(f);
        t33 t33Var = this.D;
        rrh rrhVar = this.p;
        if (t33Var != null) {
            elj eljVar = this.o.b;
            f = ((((Float) t33Var.f()).floatValue() * rrhVar.b.n) - rrhVar.b.l) / ((eljVar.m - eljVar.l) + 0.01f);
        }
        if (this.D == null) {
            float f2 = rrhVar.n;
            elj eljVar2 = rrhVar.b;
            f -= f2 / (eljVar2.m - eljVar2.l);
        }
        if (rrhVar.m != 0.0f && !"__container".equals(rrhVar.c)) {
            f /= rrhVar.m;
        }
        ArrayList arrayList = this.E;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((v33) arrayList.get(size)).p(f);
        }
        h82 h82Var2 = fnh.a;
    }
}

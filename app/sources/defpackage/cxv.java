package defpackage;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class cxv extends v33 {
    public final lb6 D;
    public final em5 E;
    public final cu9 F;

    public cxv(ylj yljVar, rrh rrhVar, em5 em5Var, elj eljVar) {
        super(yljVar, rrhVar);
        this.E = em5Var;
        lb6 lb6Var = new lb6(yljVar, this, new zwv("__container", rrhVar.a, false), eljVar);
        this.D = lb6Var;
        List list = Collections.EMPTY_LIST;
        lb6Var.b(list, list);
        zt9 zt9Var = this.p.x;
        if (zt9Var != null) {
            this.F = new cu9(this, this, zt9Var);
        }
    }

    @Override // defpackage.v33, defpackage.rhh
    public final void d(s39 s39Var, Object obj) {
        super.d(s39Var, obj);
        PointF pointF = gmj.a;
        cu9 cu9Var = this.F;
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
        this.D.e(rectF, this.n, z);
    }

    @Override // defpackage.v33
    public final void i(Canvas canvas, Matrix matrix, int i, yt9 yt9Var) {
        cu9 cu9Var = this.F;
        if (cu9Var != null) {
            yt9Var = cu9Var.b(matrix, i);
        }
        this.D.g(canvas, matrix, i, yt9Var);
    }

    @Override // defpackage.v33
    public final xp30 j() {
        xp30 xp30Var = this.p.w;
        return xp30Var != null ? xp30Var : this.E.p.w;
    }

    @Override // defpackage.v33
    public final void n(qhh qhhVar, int i, ArrayList arrayList, qhh qhhVar2) {
        this.D.c(qhhVar, i, arrayList, qhhVar2);
    }
}

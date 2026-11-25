package defpackage;

import android.graphics.PointF;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ixw extends t33 {
    public final PointF i;
    public final PointF j;
    public final ecd k;
    public final ecd l;
    public s39 m;
    public s39 n;

    public ixw(ecd ecdVar, ecd ecdVar2) {
        super(Collections.EMPTY_LIST);
        this.i = new PointF();
        this.j = new PointF();
        this.k = ecdVar;
        this.l = ecdVar2;
        j(this.d);
    }

    @Override // defpackage.t33
    public final Object f() {
        return m();
    }

    @Override // defpackage.t33
    public final /* bridge */ /* synthetic */ Object g(iih iihVar, float f) {
        return m();
    }

    @Override // defpackage.t33
    public final void j(float f) {
        ecd ecdVar = this.k;
        ecdVar.j(f);
        ecd ecdVar2 = this.l;
        ecdVar2.j(f);
        this.i.set(((Float) ecdVar.f()).floatValue(), ((Float) ecdVar2.f()).floatValue());
        int i = 0;
        while (true) {
            ArrayList arrayList = this.a;
            if (i >= arrayList.size()) {
                return;
            }
            ((p33) arrayList.get(i)).a();
            i++;
        }
    }

    public final PointF m() {
        Float f;
        ecd ecdVar;
        iih iihVarB;
        ecd ecdVar2;
        iih iihVarB2;
        Float f2 = null;
        if (this.m == null || (iihVarB2 = (ecdVar2 = this.k).b()) == null) {
            f = null;
        } else {
            Float f3 = iihVarB2.h;
            s39 s39Var = this.m;
            float f4 = iihVarB2.g;
            f = (Float) s39Var.E(f4, f3 == null ? f4 : f3.floatValue(), (Float) iihVarB2.b, (Float) iihVarB2.c, ecdVar2.d(), ecdVar2.e(), ecdVar2.d);
        }
        if (this.n != null && (iihVarB = (ecdVar = this.l).b()) != null) {
            Float f5 = iihVarB.h;
            s39 s39Var2 = this.n;
            float f6 = iihVarB.g;
            f2 = (Float) s39Var2.E(f6, f5 == null ? f6 : f5.floatValue(), (Float) iihVarB.b, (Float) iihVarB.c, ecdVar.d(), ecdVar.e(), ecdVar.d);
        }
        PointF pointF = this.i;
        PointF pointF2 = this.j;
        if (f == null) {
            pointF2.set(pointF.x, 0.0f);
        } else {
            pointF2.set(f.floatValue(), 0.0f);
        }
        if (f2 == null) {
            pointF2.set(pointF2.x, pointF.y);
            return pointF2;
        }
        pointF2.set(pointF2.x, f2.floatValue());
        return pointF2;
    }
}

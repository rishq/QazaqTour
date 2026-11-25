package defpackage;

import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class gvh implements fhx, ook {
    public final /* synthetic */ jvh b;
    public final /* synthetic */ pvh c;

    public gvh(pvh pvhVar) {
        this.c = pvhVar;
        this.b = pvhVar.i;
    }

    @Override // defpackage.j39
    public final int C0(long j) {
        return this.b.C0(j);
    }

    @Override // defpackage.ook
    public final nok D0(int i, int i2, Map map, Function1 function1, Function1 function2) {
        return this.b.D0(i, i2, map, function1, function2);
    }

    @Override // defpackage.azg
    public final boolean H() {
        return this.b.H();
    }

    @Override // defpackage.j39
    public final long L0(long j) {
        return this.b.L0(j);
    }

    @Override // defpackage.j39
    public final int N(float f) {
        return this.b.N(f);
    }

    @Override // defpackage.j39
    public final float R(long j) {
        return this.b.R(j);
    }

    @Override // defpackage.j39
    public final float b() {
        return this.b.c;
    }

    @Override // defpackage.ook
    public final nok f0(int i, int i2, Map map, Function1 function1) {
        return this.b.D0(i, i2, map, null, function1);
    }

    @Override // defpackage.azg
    public final huh getLayoutDirection() {
        return this.b.b;
    }

    @Override // defpackage.fhx
    public final List j(Object obj, Function2 function2) {
        pvh pvhVar = this.c;
        bvh bvhVar = pvhVar.b;
        nhl nhlVar = pvhVar.h;
        bvh bvhVar2 = (bvh) nhlVar.g(obj);
        if (bvhVar2 != null && ((ail) bvhVar.p()).b.k(bvhVar2) < pvhVar.e) {
            return bvhVar2.n();
        }
        nhl nhlVar2 = pvhVar.m;
        nhl nhlVar3 = pvhVar.k;
        cil cilVar = pvhVar.n;
        if (cilVar.d < pvhVar.f) {
            gmg.a("Error: currentApproachIndex cannot be greater than the size of theapproachComposedSlotIds list.");
        }
        bvh bvhVar3 = (bvh) nhlVar.g(obj);
        int i = cilVar.d;
        int i2 = pvhVar.f;
        if (i == i2) {
            cilVar.c(obj);
        } else {
            Object[] objArr = cilVar.b;
            Object obj2 = objArr[i2];
            objArr[i2] = obj;
        }
        pvhVar.f++;
        boolean zB = nhlVar3.b(obj);
        if (zB || bvhVar3 != null) {
            if (!zB && bvhVar3 != null) {
                pvhVar.k(((ail) bvhVar.p()).b.k(bvhVar3), ((ail) bvhVar.p()).b.d);
                pvhVar.p++;
                nhlVar.j(obj);
                nhlVar3.l(obj, bvhVar3);
                nhlVar2.l(obj, pvhVar.d(obj));
                if (bvhVar.I()) {
                    pvhVar.i();
                }
            }
            bvh bvhVar4 = (bvh) nhlVar3.g(obj);
            hvh hvhVar = bvhVar4 != null ? (hvh) pvhVar.g.g(bvhVar4) : null;
            if (hvhVar != null && hvhVar.d) {
                pvhVar.n(bvhVar4, obj, false, function2);
            }
            if ((hvhVar != null ? hvhVar.f : null) != null) {
                pvhVar.b(hvhVar, true);
            }
        } else {
            pvhVar.l(obj, function2, false);
            nhlVar2.l(obj, pvhVar.d(obj));
        }
        bvh bvhVar5 = (bvh) nhlVar3.g(obj);
        if (bvhVar5 == null) {
            return y9a.b;
        }
        List listV0 = bvhVar5.H.p.v0();
        int size = listV0.size();
        for (int i3 = 0; i3 < size; i3++) {
            ((lok) ((ail) listV0).get(i3)).g.b = true;
        }
        return listV0;
    }

    @Override // defpackage.j39
    public final long o(float f) {
        return this.b.o(f);
    }

    @Override // defpackage.j39
    public final long p(long j) {
        return this.b.p(j);
    }

    @Override // defpackage.j39
    public final float p0(int i) {
        return this.b.p0(i);
    }

    @Override // defpackage.j39
    public final float q0(float f) {
        return f / this.b.b();
    }

    @Override // defpackage.j39
    public final float t(long j) {
        return this.b.t(j);
    }

    @Override // defpackage.j39
    public final float u0() {
        return this.b.d;
    }

    @Override // defpackage.j39
    public final float x0(float f) {
        return this.b.b() * f;
    }

    @Override // defpackage.j39
    public final long z(float f) {
        return this.b.z(f);
    }
}

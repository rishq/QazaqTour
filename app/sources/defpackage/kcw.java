package defpackage;

import java.util.List;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class kcw extends p3 {
    public final peh c;
    public final List d;
    public final boolean e;
    public final xvh f;
    public final fgh g;
    public final boolean h;
    public final boolean i;
    public final boolean j;
    public final ceh k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kcw(peh pehVar, List list, boolean z, xvh xvhVar, fgh fghVar, boolean z2, boolean z3, boolean z4, ceh cehVar, Function0 function0) {
        super(function0);
        pehVar.getClass();
        list.getClass();
        xvhVar.getClass();
        this.c = pehVar;
        this.d = list;
        this.e = z;
        this.f = xvhVar;
        this.g = fghVar;
        this.h = z2;
        this.i = z3;
        this.j = z4;
        this.k = cehVar;
    }

    @Override // defpackage.p3
    public final boolean C() {
        return this.h;
    }

    @Override // defpackage.p3
    public final boolean E() {
        return this.i;
    }

    @Override // defpackage.p3
    public final boolean H() {
        return false;
    }

    @Override // defpackage.p3
    public final boolean I() {
        return this.j;
    }

    @Override // defpackage.p3
    public final p3 J() {
        return null;
    }

    @Override // defpackage.p3
    public final p3 K(boolean z) {
        return new kcw(this.c, this.d, this.e && !z, this.f, this.g, z, this.i, this.j, this.k, null);
    }

    @Override // defpackage.p3
    public final p3 L(boolean z) {
        peh pehVar = this.c;
        boolean z2 = pehVar instanceof ceh;
        peh pehVarB = pehVar;
        if (z2) {
            ceh cehVar = (ceh) pehVar;
            if (z) {
                pehVarB = tos.a.b(vbh.F(cehVar));
            } else {
                Class clsG = vbh.G(cehVar);
                pehVarB = cehVar;
                if (clsG != null) {
                    pehVarB = tos.a.b(clsG);
                }
            }
        }
        return new kcw(pehVarB, this.d, z, this.f, this.g, false, this.i, this.j, this.k, null);
    }

    @Override // defpackage.p3
    public final p3 M() {
        return null;
    }

    @Override // defpackage.p3
    public final fgh d() {
        return this.g;
    }

    @Override // defpackage.fgh
    public final boolean f() {
        return this.e;
    }

    @Override // defpackage.fgh
    public final List getArguments() {
        return this.d;
    }

    @Override // defpackage.p3
    public final xvh n() {
        return this.f;
    }

    @Override // defpackage.fgh
    public final peh o() {
        return this.c;
    }

    @Override // defpackage.p3
    public final ceh s() {
        return this.k;
    }

    public /* synthetic */ kcw(peh pehVar, List list, boolean z, xvh xvhVar, fgh fghVar, boolean z2, boolean z3, boolean z4, ceh cehVar) {
        this(pehVar, list, z, xvhVar, fghVar, z2, z3, z4, cehVar, null);
    }
}

package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public class lc20 extends rc20 implements u2p {
    public final int h;
    public final boolean i;
    public final boolean j;
    public final boolean k;
    public final vmh l;
    public final lc20 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lc20(cw3 cw3Var, lc20 lc20Var, int i, zg1 zg1Var, ckl cklVar, vmh vmhVar, boolean z, boolean z2, boolean z3, vmh vmhVar2, ysw yswVar) {
        super(cw3Var, zg1Var, cklVar, vmhVar, yswVar);
        cw3Var.getClass();
        zg1Var.getClass();
        cklVar.getClass();
        vmhVar.getClass();
        yswVar.getClass();
        this.h = i;
        this.i = z;
        this.j = z2;
        this.k = z3;
        this.l = vmhVar2;
        this.m = lc20Var == null ? this : lc20Var;
    }

    public static final lc20 s0(cw3 cw3Var, lc20 lc20Var, int i, zg1 zg1Var, ckl cklVar, vmh vmhVar, boolean z, boolean z2, boolean z3, vmh vmhVar2, ysw yswVar, e6 e6Var) {
        zg1Var.getClass();
        cklVar.getClass();
        yswVar.getClass();
        return e6Var == null ? new lc20(cw3Var, lc20Var, i, zg1Var, cklVar, vmhVar, z, z2, z3, vmhVar2, yswVar) : new kc20(cw3Var, lc20Var, i, zg1Var, cklVar, vmhVar, z, z2, z3, vmhVar2, yswVar, e6Var);
    }

    @Override // defpackage.qc20
    public final boolean C() {
        return false;
    }

    @Override // defpackage.qc20
    public final z66 P() {
        return null;
    }

    @Override // defpackage.eh8
    public final Object Q(ih8 ih8Var, Object obj) {
        return ih8Var.f(this, obj);
    }

    @Override // defpackage.tnx
    public final gh8 e(m410 m410Var) {
        m410Var.getClass();
        if (m410Var.a.e()) {
            return this;
        }
        lr6.p();
        return null;
    }

    public final int getIndex() {
        return this.h;
    }

    @Override // defpackage.jh8, defpackage.xtk
    public final zt8 getVisibility() {
        z69 z69Var = a79.f;
        z69Var.getClass();
        return z69Var;
    }

    @Override // defpackage.cw3
    public final Collection i() {
        Collection collectionI = h().i();
        collectionI.getClass();
        Collection collection = collectionI;
        ArrayList arrayList = new ArrayList(jz4.q(10, collection));
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add((lc20) ((cw3) it.next()).x().get(this.h));
        }
        return arrayList;
    }

    public lc20 r0(t4e t4eVar, ckl cklVar, int i) {
        cklVar.getClass();
        zg1 annotations = getAnnotations();
        annotations.getClass();
        vmh type = getType();
        type.getClass();
        return new lc20(t4eVar, null, i, annotations, cklVar, type, t0(), this.j, this.k, this.l, ysw.P0);
    }

    public final boolean t0() {
        return this.i && ((fw3) h()).b().isReal();
    }

    @Override // defpackage.hh8, defpackage.eh8
    /* JADX INFO: renamed from: u0, reason: merged with bridge method [inline-methods] */
    public final cw3 h() {
        eh8 eh8VarH = super.h();
        eh8VarH.getClass();
        return (cw3) eh8VarH;
    }

    @Override // defpackage.hh8
    /* JADX INFO: renamed from: v0, reason: merged with bridge method [inline-methods] */
    public final lc20 q0() {
        lc20 lc20Var = this.m;
        return lc20Var == this ? this : lc20Var.q0();
    }

    public final vmh w0() {
        return this.l;
    }

    public final boolean x0() {
        return this.j;
    }

    public final boolean y0() {
        return this.k;
    }
}

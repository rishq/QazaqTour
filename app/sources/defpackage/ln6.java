package defpackage;

import java.util.List;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ln6 implements mok {
    public final /* synthetic */ x5i a;
    public final /* synthetic */ Function1 b;
    public final /* synthetic */ vly c;
    public final /* synthetic */ e2o d;
    public final /* synthetic */ j39 e;
    public final /* synthetic */ int f;

    public ln6(x5i x5iVar, Function1 function1, vly vlyVar, e2o e2oVar, j39 j39Var, int i) {
        this.a = x5iVar;
        this.b = function1;
        this.c = vlyVar;
        this.d = e2oVar;
        this.e = j39Var;
        this.f = i;
    }

    @Override // defpackage.mok
    public final int a(azg azgVar, List list, int i) {
        x5i x5iVar = this.a;
        x5iVar.a.a(azgVar.getLayoutDirection());
        g7 g7Var = x5iVar.a.g;
        if (g7Var != null) {
            return hzg.h(g7Var.c());
        }
        k530.f("layoutIntrinsics must be called first");
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:65:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:67:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:68:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:70:0x01da  */
    /* JADX WARN: Code duplicated, block: B:73:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:74:0x01ef  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3, types: [guh] */
    @Override // defpackage.mok
    public final nok b(ook ookVar, List list, long j) {
        eny enyVar;
        nok nokVar;
        eny enyVar2;
        eny enyVar3;
        ln6 ln6Var;
        x5i x5iVar;
        int i;
        int iH;
        ?? r14;
        x5i x5iVar2 = this.a;
        wpw wpwVarV = eo1.v();
        Function1 function1E = wpwVarV != null ? wpwVarV.e() : null;
        wpw wpwVarC = eo1.C(wpwVarV);
        try {
            fny fnyVarH = x5iVar2.h();
            eo1.H(wpwVarV, wpwVarC, function1E);
            eny enyVar4 = fnyVarH != null ? fnyVarH.a : null;
            xjy xjyVar = x5iVar2.a;
            huh layoutDirection = ookVar.getLayoutDirection();
            boolean z = xjyVar.c;
            int iD = Integer.MAX_VALUE;
            if (enyVar4 != null) {
                tel telVar = enyVar4.b;
                dny dnyVar = enyVar4.a;
                vf1 vf1Var = xjyVar.a;
                ioy ioyVar = xjyVar.b;
                List list2 = xjyVar.f;
                j39 j39Var = xjyVar.d;
                nokVar = null;
                fqd fqdVar = xjyVar.e;
                if (!telVar.a.b()) {
                    vf1 vf1Var2 = dnyVar.a;
                    eny enyVar5 = enyVar4;
                    long j2 = dnyVar.j;
                    if (Intrinsics.f(vf1Var2, vf1Var) && dnyVar.b.c(ioyVar) && Intrinsics.f(dnyVar.c, list2) && dnyVar.d == Integer.MAX_VALUE && dnyVar.e == z && dnyVar.f == 1 && Intrinsics.f(dnyVar.g, j39Var) && dnyVar.h == layoutDirection && Intrinsics.f(dnyVar.i, fqdVar) && b96.j(j) == b96.j(j2) && (!z || (b96.h(j) == b96.h(j2) && b96.g(j) == b96.g(j2)))) {
                        enyVar3 = new eny(new dny(dnyVar.a, xjyVar.b, dnyVar.c, dnyVar.d, dnyVar.e, dnyVar.f, dnyVar.g, dnyVar.h, dnyVar.i, j), telVar, e96.d(j, (((long) hzg.h(telVar.e)) & 4294967295L) | (((long) hzg.h(telVar.d)) << 32)));
                        enyVar2 = enyVar5;
                    } else {
                        enyVar = enyVar5;
                    }
                    long j3 = enyVar3.c;
                    Integer numValueOf = Integer.valueOf((int) (j3 >> 32));
                    Integer numValueOf2 = Integer.valueOf((int) (j3 & 4294967295L));
                    int iIntValue = numValueOf.intValue();
                    int iIntValue2 = numValueOf2.intValue();
                    if (Intrinsics.f(enyVar2, enyVar3)) {
                        ln6Var = this;
                        x5iVar = x5iVar2;
                        i = 0;
                    } else {
                        if (fnyVarH != 0) {
                            r14 = fnyVarH.c;
                        } else {
                            r14 = nokVar;
                        }
                        x5iVar = x5iVar2;
                        ((nqw) x5iVar.i).setValue(new fny(enyVar3, r14));
                        i = 0;
                        x5iVar.p = false;
                        ln6Var = this;
                        ln6Var.b.invoke(enyVar3);
                        cn3.m0(x5iVar, ln6Var.c, ln6Var.d);
                    }
                    if (ln6Var.f == 1) {
                        iH = hzg.h(enyVar3.b.b(i));
                    } else {
                        iH = i;
                    }
                    ((nqw) x5iVar.g).setValue(new fp9(ln6Var.e.p0(iH)));
                    return ookVar.f0(iIntValue, iIntValue2, sjk.e(new Pair(dz.a, Integer.valueOf(Math.round(enyVar3.d))), new Pair(dz.b, Integer.valueOf(Math.round(enyVar3.e)))), new r36((byte) 25));
                }
                enyVar = enyVar4;
            } else {
                enyVar = enyVar4;
                nokVar = null;
            }
            xjyVar.a(layoutDirection);
            int iJ = b96.j(j);
            if (z && b96.d(j)) {
                iD = b96.h(j);
            }
            if (iJ != iD) {
                g7 g7Var = xjyVar.g;
                if (g7Var == null) {
                    k530.f("layoutIntrinsics must be called first");
                    return nokVar;
                }
                iD = ixr.d(hzg.h(g7Var.c()), iJ, iD);
            }
            g7 g7Var2 = xjyVar.g;
            if (g7Var2 == null) {
                k530.f("layoutIntrinsics must be called first");
                return nokVar;
            }
            tel telVar2 = new tel(g7Var2, a930.D(0, iD, 0, b96.g(j)), Integer.MAX_VALUE, 1);
            enyVar2 = enyVar;
            enyVar3 = new eny(new dny(xjyVar.a, xjyVar.b, xjyVar.f, Integer.MAX_VALUE, xjyVar.c, 1, xjyVar.d, layoutDirection, xjyVar.e, j), telVar2, e96.d(j, (((long) hzg.h(telVar2.d)) << 32) | (((long) hzg.h(telVar2.e)) & 4294967295L)));
            long j4 = enyVar3.c;
            Integer numValueOf3 = Integer.valueOf((int) (j4 >> 32));
            Integer numValueOf4 = Integer.valueOf((int) (j4 & 4294967295L));
            int iIntValue3 = numValueOf3.intValue();
            int iIntValue4 = numValueOf4.intValue();
            if (Intrinsics.f(enyVar2, enyVar3)) {
                if (fnyVarH != 0) {
                    r14 = fnyVarH.c;
                } else {
                    r14 = nokVar;
                }
                x5iVar = x5iVar2;
                ((nqw) x5iVar.i).setValue(new fny(enyVar3, r14));
                i = 0;
                x5iVar.p = false;
                ln6Var = this;
                ln6Var.b.invoke(enyVar3);
                cn3.m0(x5iVar, ln6Var.c, ln6Var.d);
            } else {
                ln6Var = this;
                x5iVar = x5iVar2;
                i = 0;
            }
            if (ln6Var.f == 1) {
                iH = hzg.h(enyVar3.b.b(i));
            } else {
                iH = i;
            }
            ((nqw) x5iVar.g).setValue(new fp9(ln6Var.e.p0(iH)));
            return ookVar.f0(iIntValue3, iIntValue4, sjk.e(new Pair(dz.a, Integer.valueOf(Math.round(enyVar3.d))), new Pair(dz.b, Integer.valueOf(Math.round(enyVar3.e)))), new r36((byte) 25));
        } catch (Throwable th) {
            eo1.H(wpwVarV, wpwVarC, function1E);
            throw th;
        }
    }
}

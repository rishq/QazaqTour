package defpackage;

import ch.qos.logback.classic.Level;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.a;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ote {
    public final ofy a;
    public final xmx b;
    public final ov9 c;
    public final s9 d;
    public final v9 e;
    public final h9t f;

    public ote(ofy ofyVar, xmx xmxVar, ov9 ov9Var, s9 s9Var, v9 v9Var, h9t h9tVar) {
        ofyVar.getClass();
        xmxVar.getClass();
        s9Var.getClass();
        h9tVar.getClass();
        this.a = ofyVar;
        this.b = xmxVar;
        this.c = ov9Var;
        this.d = s9Var;
        this.e = v9Var;
        this.f = h9tVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(yk6 yk6Var) {
        lte lteVar;
        if (yk6Var instanceof lte) {
            lteVar = (lte) yk6Var;
            int i = lteVar.j;
            if ((i & Level.ALL_INT) != 0) {
                lteVar.j = i - Level.ALL_INT;
            } else {
                lteVar = new lte(this, yk6Var);
            }
        } else {
            lteVar = new lte(this, yk6Var);
        }
        Object obj = lteVar.h;
        Object obj2 = vo6.COROUTINE_SUSPENDED;
        int i2 = lteVar.j;
        if (i2 != 0) {
            if (i2 == 1) {
                hzg.W(obj);
                return ((gct) obj).b;
            }
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        hzg.W(obj);
        s9 s9Var = this.d;
        s9Var.getClass();
        ws10 ws10Var = s9Var.a.k;
        ws10Var.getClass();
        ess essVarG = ws10Var.g();
        lteVar.j = 1;
        Object objB = b(essVarG, lteVar);
        return objB == obj2 ? obj2 : objB;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0089, code lost:
    
        if (r10 == r1) goto L42;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(defpackage.ess r9, defpackage.yk6 r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof defpackage.mte
            if (r0 == 0) goto L13
            r0 = r10
            mte r0 = (defpackage.mte) r0
            int r1 = r0.k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.k = r1
            goto L18
        L13:
            mte r0 = new mte
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.i
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.k
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L3b
            if (r2 == r4) goto L31
            if (r2 != r3) goto L2b
            defpackage.hzg.W(r10)     // Catch: java.lang.Throwable -> La2
            goto L8c
        L2b:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r8)
            return r5
        L31:
            java.lang.String r9 = r0.h
            defpackage.hzg.W(r10)
            gct r10 = (defpackage.gct) r10
            java.lang.Object r10 = r10.b
            goto L59
        L3b:
            defpackage.hzg.W(r10)
            if (r9 == 0) goto Lbd
            long r9 = r9.a
            java.lang.String r9 = java.lang.String.valueOf(r9)
            if (r9 != 0) goto L4a
            goto Lbd
        L4a:
            r0.h = r9
            r0.k = r4
            ov9 r10 = r8.c
            r6 = 0
            java.lang.Object r10 = defpackage.ov9.y(r10, r6, r0, r4)
            if (r10 != r1) goto L59
            goto L8b
        L59:
            java.lang.Throwable r2 = defpackage.gct.b(r10)
            if (r2 != 0) goto Lb7
            j920 r10 = (defpackage.j920) r10
            e920 r2 = defpackage.e920.INSTANCE     // Catch: java.lang.Throwable -> La2
            boolean r2 = kotlin.jvm.internal.Intrinsics.f(r10, r2)     // Catch: java.lang.Throwable -> La2
            if (r2 != 0) goto L9b
            boolean r2 = r10 instanceof defpackage.d920     // Catch: java.lang.Throwable -> La2
            if (r2 == 0) goto L6e
            goto L9b
        L6e:
            boolean r2 = r10 instanceof defpackage.i920     // Catch: java.lang.Throwable -> La2
            if (r2 != 0) goto L95
            f920 r2 = defpackage.f920.INSTANCE     // Catch: java.lang.Throwable -> La2
            boolean r2 = kotlin.jvm.internal.Intrinsics.f(r10, r2)     // Catch: java.lang.Throwable -> La2
            if (r2 == 0) goto L7b
            goto L95
        L7b:
            boolean r2 = r10 instanceof defpackage.z820     // Catch: java.lang.Throwable -> La2
            if (r2 == 0) goto L8f
            z820 r10 = (defpackage.z820) r10     // Catch: java.lang.Throwable -> La2
            r0.h = r5     // Catch: java.lang.Throwable -> La2
            r0.k = r3     // Catch: java.lang.Throwable -> La2
            java.lang.Object r10 = r8.f(r9, r10, r0)     // Catch: java.lang.Throwable -> La2
            if (r10 != r1) goto L8c
        L8b:
            return r1
        L8c:
            dus r10 = (defpackage.dus) r10     // Catch: java.lang.Throwable -> La2
            goto L9f
        L8f:
            kotlin.NoWhenBranchMatchedException r8 = new kotlin.NoWhenBranchMatchedException     // Catch: java.lang.Throwable -> La2
            r8.<init>()     // Catch: java.lang.Throwable -> La2
            throw r8     // Catch: java.lang.Throwable -> La2
        L95:
            gts r10 = new gts     // Catch: java.lang.Throwable -> La2
            r10.<init>(r9)     // Catch: java.lang.Throwable -> La2
            goto L9f
        L9b:
            dts r10 = r8.d(r9)     // Catch: java.lang.Throwable -> La2
        L9f:
            ect r8 = defpackage.gct.c     // Catch: java.lang.Throwable -> La2
            goto Laa
        La2:
            r8 = move-exception
            ect r9 = defpackage.gct.c
            fct r10 = new fct
            r10.<init>(r8)
        Laa:
            java.lang.Throwable r8 = defpackage.gct.b(r10)
            if (r8 == 0) goto Lb6
            boolean r9 = r8 instanceof java.util.concurrent.CancellationException
            if (r9 != 0) goto Lb5
            goto Lb6
        Lb5:
            throw r8
        Lb6:
            return r10
        Lb7:
            fct r8 = new fct
            r8.<init>(r2)
            return r8
        Lbd:
            ect r8 = defpackage.gct.c
            hts r8 = defpackage.hts.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ote.b(ess, yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(String str, z820 z820Var, yk6 yk6Var) {
        nte nteVar;
        if (yk6Var instanceof nte) {
            nteVar = (nte) yk6Var;
            int i = nteVar.l;
            if ((i & Level.ALL_INT) != 0) {
                nteVar.l = i - Level.ALL_INT;
            } else {
                nteVar = new nte(this, yk6Var);
            }
        } else {
            nteVar = new nte(this, yk6Var);
        }
        Object objD = nteVar.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = nteVar.l;
        if (i2 == 0) {
            hzg.W(objD);
            tfj.i(this.a.a(), "GetReiMembershipStateImpl", "resolveForActiveDiscountUser", null, 12);
            Pair pairE = e(z820Var);
            if (pairE != null) {
                return new mts(str, z820Var.a, (wrs) pairE.b, (wrs) pairE.c);
            }
            f2t f2tVar = f2t.ReiAnnualOptIn;
            nteVar.h = str;
            nteVar.i = z820Var;
            nteVar.l = 1;
            objD = this.b.d(f2tVar, false, nteVar);
            if (objD == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z820Var = nteVar.i;
            str = nteVar.h;
            hzg.W(objD);
        }
        j2t j2tVar = (j2t) objD;
        h9t h9tVar = this.f;
        if (j2tVar == null || j2tVar.a != i2t.Rei) {
            rkx rkxVar = z820Var.a;
            return new sts(str, rkxVar, h9tVar.a(rkxVar), h9tVar.b(z820Var.a));
        }
        rkx rkxVar2 = z820Var.a;
        return new pts(str, rkxVar2, h9tVar.a(rkxVar2), h9tVar.b(z820Var.a));
    }

    public final dts d(String str) {
        r2r r2rVarB;
        tfj.i(this.a.a(), "GetReiMembershipStateImpl", "resolveFreeUser", null, 12);
        List<nnx> listJ = iz4.j(mnx.INSTANCE, lnx.INSTANCE);
        ArrayList arrayList = new ArrayList(jz4.q(10, listJ));
        for (nnx nnxVar : listJ) {
            h9t h9tVar = this.f;
            h9tVar.getClass();
            nnxVar.getClass();
            if (nnxVar.equals(mnx.INSTANCE)) {
                r2rVarB = o2r.b(y2r.Companion, h9tVar.a.a(false), "rei-member-discount-30");
            } else {
                if (!nnxVar.equals(lnx.INSTANCE)) {
                    k530.a();
                    return null;
                }
                r2rVarB = o2r.b(y2r.Companion, "com.qazaqtour.peak.int", "rei-member-discount-37");
            }
            arrayList.add(new vrs(r2rVarB));
        }
        return new dts(str, arrayList);
    }

    public final Pair e(z820 z820Var) {
        Object orsVar;
        rkx rkxVar = z820Var.b;
        if (rkxVar != null && rkxVar.j == dkx.ReiPartnership) {
            h9t h9tVar = this.f;
            r2r r2rVar = h9tVar.b;
            r2r r2rVar2 = h9tVar.c;
            smx smxVar = rkxVar.h;
            nnx nnxVar = rkxVar.b;
            int i = g9t.a[smxVar.ordinal()];
            if (i == 1) {
                String str = rkxVar.e;
                String str2 = rkxVar.f;
                orsVar = (str == null || str2 == null) ? null : new ors(o2r.b(y2r.Companion, str, str2));
                if (orsVar == null) {
                    k530.l("Pending Android sub missing info");
                }
            } else if (i == 2) {
                if (Intrinsics.f(nnxVar, mnx.INSTANCE)) {
                    r2rVar = r2rVar2;
                } else if (!Intrinsics.f(nnxVar, lnx.INSTANCE)) {
                    k530.a();
                    return null;
                }
                orsVar = new srs(r2rVar);
            } else {
                if (i != 3) {
                    k530.a();
                    return null;
                }
                if (Intrinsics.f(nnxVar, mnx.INSTANCE)) {
                    r2rVar = r2rVar2;
                } else if (!Intrinsics.f(nnxVar, lnx.INSTANCE)) {
                    k530.a();
                    return null;
                }
                orsVar = new vrs(r2rVar);
            }
            return new Pair(orsVar, h9tVar.b(z820Var.a));
        }
        return null;
    }

    public final Object f(String str, z820 z820Var, mte mteVar) {
        ofy ofyVar = this.a;
        tfj.i(ofyVar.a(), "GetReiMembershipStateImpl", "resolvePremiumUser", null, 12);
        rkx rkxVar = z820Var.a;
        rkxVar.getClass();
        if (rkxVar.j == dkx.ReiPartnership) {
            Object objC = c(str, z820Var, mteVar);
            return objC == vo6.COROUTINE_SUSPENDED ? objC : (cus) objC;
        }
        tfj.i(ofyVar.a(), "GetReiMembershipStateImpl", "resolveForInactiveDiscountUser", null, 12);
        Pair pairE = e(z820Var);
        if (pairE != null) {
            return new aus(str, rkxVar, (wrs) pairE.b, (wrs) pairE.c);
        }
        vei veiVarB = a.b();
        h9t h9tVar = this.f;
        veiVarB.add(h9tVar.a(rkxVar));
        wrs wrsVarB = h9tVar.b(rkxVar);
        if (wrsVarB != null) {
            veiVarB.add(wrsVarB);
        }
        Unit unit = Unit.a;
        return new wts(str, rkxVar, a.a(veiVarB));
    }
}

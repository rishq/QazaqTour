package defpackage;

import ch.qos.logback.classic.Level;
import com.qazaqtour.infra.plus.upsell.domain.UpsellTrigger;
import com.qazaqtour.infra.plus.upsell.domain.e0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class s9l extends bl20 implements ho8, a6x, hxa {
    public final g1s A;
    public final /* synthetic */ b6x c;
    public final /* synthetic */ dl20 d;
    public final zdk e;
    public final UpsellTrigger f;
    public final tfj g;
    public final ymx h;
    public final ssr i;
    public final v030 j;
    public final y8l k;
    public final td8 l;
    public final s9 m;
    public final dg10 n;
    public final dre o;
    public final fa p;
    public final r8f q;
    public final q8l r;
    public final tuc s;
    public y20 t;
    public cn10 u;
    public ArrayList v;
    public final v2y w;
    public final v2y x;
    public final nnx y;
    public final e6x z;

    public s9l(UpsellTrigger upsellTrigger, i08 i08Var, tfj tfjVar, ymx ymxVar, ssr ssrVar, v030 v030Var, n08 n08Var, y8l y8lVar, td8 td8Var, s9 s9Var, dg10 dg10Var, o08 o08Var, dre dreVar, fa faVar, r8f r8fVar) {
        upsellTrigger.getClass();
        i08Var.getClass();
        tfjVar.getClass();
        ymxVar.getClass();
        ssrVar.getClass();
        v030Var.getClass();
        n08Var.getClass();
        y8lVar.getClass();
        td8Var.getClass();
        s9Var.getClass();
        o08Var.getClass();
        faVar.getClass();
        p08 p08Var = (p08) i08Var.a.d;
        dte dteVar = (dte) p08Var.C.get();
        wvh wvhVarA = il9.a(p08Var.G);
        wvh wvhVarA2 = il9.a(p08Var.H);
        j08 j08Var = (j08) p08Var.I.get();
        k08 k08Var = (k08) p08Var.K.get();
        l08 l08Var = (l08) p08Var.L.get();
        j6b j6bVar = (j6b) p08Var.b.r3.get();
        j6bVar.getClass();
        byte b = 0;
        zdk zdkVar = new zdk(new y9t(dteVar, wvhVarA, wvhVarA2, j08Var, k08Var, l08Var, new dwe(j6bVar, (byte) 0), (m08) p08Var.N.get()), upsellTrigger);
        this.c = new b6x(pp10.b);
        Continuation continuation = null;
        this.d = new dl20(null, 3);
        this.e = zdkVar;
        this.f = upsellTrigger;
        this.g = tfjVar;
        this.h = ymxVar;
        this.i = ssrVar;
        this.j = v030Var;
        this.k = y8lVar;
        this.l = td8Var;
        this.m = s9Var;
        this.n = dg10Var;
        this.o = dreVar;
        this.p = faVar;
        this.q = r8fVar;
        e08 e08Var = n08Var.a;
        q8l q8lVar = new q8l(upsellTrigger, (hz0) e08Var.b.T2.get(), (aqr) ((p08) e08Var.d).U.get());
        this.r = q8lVar;
        e08 e08Var2 = o08Var.a;
        this.s = new tuc(q8lVar, (s9) e08Var2.b.V2.get(), (y8l) ((p08) e08Var2.d).W.get());
        this.w = myh.b(new k9l(this, b));
        v2y v2yVarB = myh.b(new k9l(this, (byte) 1));
        this.x = v2yVarB;
        this.y = e0.a(upsellTrigger);
        e6x e6xVarO = al6.O(v030Var.a(e030.Standard));
        this.z = e6xVarO;
        this.A = oo3.s(e6xVarO);
        onx onxVar = (onx) v2yVarB.getValue();
        onxVar.getClass();
        ofy ofyVar = y8lVar.a;
        x8l x8lVar = x8l.UpsellLoadUi;
        ofyVar.f(x8lVar);
        ofyVar.f(x8l.UpsellLoadProductsTrace);
        ofyVar.m(new dvp("upsell_trigger", upsellTrigger), x8lVar);
        ofyVar.m(new dvp("user_tier", onxVar.toString()), x8lVar);
        uq50.O(new ced(td8Var.f, new ewj(this, continuation, (byte) 20), (byte) 2), a930.G(this));
        ssrVar.c(new ryp((byte) 28), new hsk(1, this, s9l.class, "onPurchaseOutcome", "onPurchaseOutcome(Lcom/qazaqtour/infra/purchases/domain/purchasemanager/PurchasingDelegate$PurchaseOutcome;)V", 0, (byte) 3));
        ln1.f0(a930.G(this), null, null, new m9l(this, continuation, b), 3);
    }

    public static List I6(cn10 cn10Var) {
        if (cn10Var != null) {
            if (cn10Var instanceof bn10) {
                return ((bn10) cn10Var).a;
            }
            if (cn10Var instanceof ym10) {
                return ((ym10) cn10Var).a;
            }
            if (cn10Var instanceof zm10) {
                return a.c(((zm10) cn10Var).a);
            }
        }
        k530.a();
        return null;
    }

    @Override // defpackage.a6x
    /* JADX INFO: renamed from: B6, reason: merged with bridge method [inline-methods] */
    public final tp10 U4() {
        return (tp10) this.c.U4();
    }

    public final r20 C6() {
        y20 y20Var;
        y20 y20Var2 = this.t;
        if (y20Var2 != null) {
            y20.Companion.getClass();
            r20 r20VarB = b20.b(y20Var2);
            if (r20VarB != null) {
                return r20VarB;
            }
        }
        ArrayList arrayList = this.v;
        if (arrayList == null || (y20Var = (y20) CollectionsKt.firstOrNull(arrayList)) == null) {
            return null;
        }
        y20.Companion.getClass();
        return b20.b(y20Var);
    }

    public final String D6() {
        y20 y20Var = this.t;
        e20 e20Var = y20Var instanceof e20 ? (e20) y20Var : null;
        if (e20Var != null) {
            return e20Var.e;
        }
        return null;
    }

    public final long E6() {
        return ((Number) this.w.getValue()).longValue();
    }

    public final void F6() {
        ln1.f0(a930.G(this), null, null, new m9l(this, null, (byte) 1), 3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0121, code lost:
    
        if (O6(r4) == r5) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0142, code lost:
    
        if (N6(r1, r4) == r5) goto L52;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object G6(defpackage.yk6 r22) {
        /*
            Method dump skipped, instruction units count: 357
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s9l.G6(yk6):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r3v3, types: [y9a] */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.util.ArrayList] */
    public final void H6(boolean z) {
        ?? arrayList;
        r20 r20VarC6 = C6();
        ArrayList<y20> arrayList2 = this.v;
        if (arrayList2 != null) {
            arrayList = new ArrayList(jz4.q(10, arrayList2));
            for (y20 y20Var : arrayList2) {
                y20.Companion.getClass();
                arrayList.add(b20.a(y20Var));
            }
        } else {
            arrayList = 0;
        }
        if (arrayList == 0) {
            arrayList = y9a.b;
        }
        q8l q8lVar = this.r;
        q8lVar.getClass();
        UpsellTrigger upsellTrigger = this.f;
        upsellTrigger.getClass();
        arrayList.getClass();
        gh0 gh0Var = z ? gh0.Unknown : gh0.XOut;
        q8lVar.b.b(new rj10(gh0Var, a3j.x(arrayList), r20VarC6 != null ? s9j.B(r20VarC6) : null, q8lVar.a(), upsellTrigger.getC()));
    }

    @Override // defpackage.a6x
    public final void I4(Function1 function1) {
        this.c.I4(function1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r8v6 */
    public final void J6(p8l p8lVar) {
        Object value;
        Object value2;
        Object value3;
        Object value4;
        Object value5;
        tp10 tp10VarU4;
        Object value6;
        y20 y20Var;
        dl20 dl20Var = this.d;
        qxa qxaVar = dl20Var.c;
        b6x b6xVar = this.c;
        e6x e6xVar = b6xVar.c;
        boolean z = p8lVar instanceof k8l;
        byte b = 3;
        boolean z2 = true;
        q8l q8lVar = this.r;
        mq0 mq0VarB = 0;
        if (z) {
            ArrayList arrayList = this.v;
            if (arrayList != null) {
                Iterator it = arrayList.iterator();
                do {
                    if (!it.hasNext()) {
                        wg3.r("Collection contains no element matching the predicate.");
                        return;
                    }
                    y20Var = (y20) it.next();
                } while (!Intrinsics.f(y20Var.a(), ((k8l) p8lVar).a));
            } else {
                y20Var = null;
            }
            this.t = y20Var;
            if (y20Var != null) {
                y20.Companion.getClass();
                nnx nnxVarC = b20.c(y20Var.a());
                r20 r20VarC6 = C6();
                q8lVar.b.b(new hn10(nnxVarC != null ? s9j.O(nnxVarC) : null, r20VarC6 != null ? s9j.B(r20VarC6) : null, q8lVar.a.getC()));
                ln1.f0(a930.G(this), null, null, new w8l((Object) this, (Object) y20Var, (Continuation) mq0VarB, (byte) (z2 ? 1 : 0)), 3);
                return;
            }
            return;
        }
        boolean z3 = p8lVar instanceof a8l;
        byte b2 = 29;
        z8l z8lVar = z8l.a;
        byte b3 = 0;
        if (z3) {
            H6(false);
            if (qxaVar != null) {
                ((p8b) qxaVar).b(z8lVar);
            }
            ln1.f0(a930.G(dl20Var), null, null, new qs00(dl20Var, z8lVar, (Continuation) mq0VarB, b2), 3);
            return;
        }
        if (p8lVar instanceof e8l) {
            H6(true);
            if (qxaVar != null) {
                ((p8b) qxaVar).b(z8lVar);
            }
            ln1.f0(a930.G(dl20Var), null, null, new qs00(dl20Var, z8lVar, (Continuation) mq0VarB, b2), 3);
            return;
        }
        if (p8lVar instanceof g8l) {
            ln1.f0(a930.G(this), null, null, new m9l(this, mq0VarB, (byte) 2), 3);
            return;
        }
        if (p8lVar instanceof d8l) {
            r20 r20VarC7 = C6();
            q8lVar.getClass();
            mq0 mq0VarB2 = r20VarC7 != null ? s9j.B(r20VarC7) : null;
            q8lVar.b.b(new dar(Boolean.valueOf(mq0VarB2 == mq0.FreeTrial), mq0VarB2));
            return;
        }
        if (p8lVar instanceof h8l) {
            ln1.f0(a930.G(this), null, null, new m9l(this, mq0VarB, b), 3);
            return;
        }
        if (p8lVar instanceof i8l) {
            r20 r20VarC8 = C6();
            if (r20VarC8 != null) {
                q8lVar.getClass();
                mq0VarB = s9j.B(r20VarC8);
            }
            q8lVar.b.b(new sn10(mq0VarB, q8lVar.a.getC()));
            return;
        }
        if (p8lVar instanceof m8l) {
            this.k.a.c(x8l.UpsellLoadUi);
            return;
        }
        if (p8lVar instanceof j8l) {
            do {
                value6 = e6xVar.getValue();
                ((tp10) b6xVar.U4()).getClass();
            } while (!e6xVar.k(value6, zdk.I(U4(), ((j8l) p8lVar).a)));
            return;
        }
        if (p8lVar instanceof b8l) {
            do {
                value5 = e6xVar.getValue();
                ((tp10) b6xVar.U4()).getClass();
                tp10VarU4 = U4();
                tp10VarU4.getClass();
                if (tp10VarU4 instanceof sp10) {
                    tp10VarU4 = s2j.Z((sp10) tp10VarU4, new t9l(b3));
                }
            } while (!e6xVar.k(value5, tp10VarU4));
            return;
        }
        if (p8lVar instanceof f8l) {
            yi10 yi10Var = ((f8l) p8lVar).a;
            if (yi10Var == null) {
                return;
            }
            if (yi10Var instanceof ni10) {
                ni10 ni10Var = (ni10) yi10Var;
                b9l b9lVar = new b9l(ni10Var.e, ni10Var.f);
                if (qxaVar != null) {
                    ((p8b) qxaVar).b(b9lVar);
                }
                ln1.f0(a930.G(dl20Var), null, null, new qs00(dl20Var, b9lVar, (Continuation) mq0VarB, b2), 3);
                return;
            }
            if (yi10Var instanceof ti10) {
                b9l b9lVar2 = new b9l(((ti10) yi10Var).e, false);
                if (qxaVar != null) {
                    ((p8b) qxaVar).b(b9lVar2);
                }
                ln1.f0(a930.G(dl20Var), null, null, new qs00(dl20Var, b9lVar2, (Continuation) mq0VarB, b2), 3);
                return;
            }
            return;
        }
        if (p8lVar instanceof n8l) {
            q8lVar.b(xtp.a);
            do {
                value4 = e6xVar.getValue();
                ((tp10) b6xVar.U4()).getClass();
            } while (!e6xVar.k(value4, zdk.f(U4())));
            F6();
            return;
        }
        if (p8lVar instanceof o8l) {
            do {
                value3 = e6xVar.getValue();
                ((tp10) b6xVar.U4()).getClass();
            } while (!e6xVar.k(value3, zdk.f(U4())));
            ln1.f0(a930.G(this), null, null, new wdj((Object) this, (Continuation) mq0VarB, (byte) 8), 3);
            q8lVar.b(ytp.a);
            return;
        }
        if (p8lVar instanceof c8l) {
            do {
                value = e6xVar.getValue();
                ((tp10) b6xVar.U4()).getClass();
            } while (!e6xVar.k(value, zdk.f(U4())));
            do {
                value2 = e6xVar.getValue();
                ((tp10) b6xVar.U4()).getClass();
            } while (!e6xVar.k(value2, zdk.R(U4(), true)));
            q8lVar.b.b(new uln((byte) 4));
            return;
        }
        if (!(p8lVar instanceof l8l)) {
            k530.a();
            return;
        }
        r20 r20VarC9 = C6();
        q8lVar.b.b(new fup(r20VarC9 != null ? s9j.B(r20VarC9) : null));
        d9l d9lVar = d9l.a;
        if (qxaVar != null) {
            ((p8b) qxaVar).b(d9lVar);
        }
        ln1.f0(a930.G(dl20Var), null, null, new qs00(dl20Var, d9lVar, (Continuation) mq0VarB, b2), 3);
    }

    @Override // defpackage.hxa
    public final void K2(Function0 function0) {
        this.d.K2(function0);
    }

    public final void K6() {
        ws10 ws10Var = this.m.a.k;
        ws10Var.getClass();
        String str = "id " + ws10Var.p() + ", isFree " + ws10Var.s();
        StringBuilder sb = new StringBuilder("Error loading upsell - no products found \nTrigger: ");
        UpsellTrigger upsellTrigger = this.f;
        sb.append(upsellTrigger);
        sb.append(" \nuserData: ");
        sb.append((Object) str);
        tfj.k(this.g, "ModularUpsellViewModel", sb.toString(), null, null, null, 28);
        tuc tucVar = this.s;
        tucVar.getClass();
        upsellTrigger.getClass();
        y8l y8lVar = (y8l) tucVar.d;
        ws10 ws10Var2 = ((s9) tucVar.c).a.k;
        ws10Var2.getClass();
        onx onxVar = ws10Var2.i().a;
        y8lVar.getClass();
        onxVar.getClass();
        tfj.j(y8lVar.a.a(), qfj.INFO, "ModularUpsellPerformanceLogger", "upsell_no_products_available", null, sjk.e(new Pair("upsell_trigger", upsellTrigger.toString()), new Pair("user_tier", onxVar.toString())), luv.b(pfj.a), 8);
        dl20 dl20Var = this.d;
        qxa qxaVar = dl20Var.c;
        g9l g9lVar = g9l.a;
        if (qxaVar != null) {
            ((p8b) qxaVar).b(g9lVar);
        }
        ln1.f0(a930.G(dl20Var), null, null, new qs00((Object) dl20Var, (Object) g9lVar, (Continuation) null, (byte) 29), 3);
    }

    /* JADX WARN: Code duplicated, block: B:69:0x0159 A[PHI: r2 r13 r14 r15
  0x0159: PHI (r2v11 java.util.List) = (r2v10 java.util.List), (r2v10 java.util.List), (r2v10 java.util.List), (r2v14 java.util.List) binds: [B:56:0x0118, B:58:0x012a, B:60:0x0132, B:68:0x0157] A[DONT_GENERATE, DONT_INLINE]
  0x0159: PHI (r13v13 int) = (r13v12 int), (r13v12 int), (r13v12 int), (r13v15 int) binds: [B:56:0x0118, B:58:0x012a, B:60:0x0132, B:68:0x0157] A[DONT_GENERATE, DONT_INLINE]
  0x0159: PHI (r14v3 cn10) = (r14v1 cn10), (r14v1 cn10), (r14v1 cn10), (r14v5 cn10) binds: [B:56:0x0118, B:58:0x012a, B:60:0x0132, B:68:0x0157] A[DONT_GENERATE, DONT_INLINE]
  0x0159: PHI (r15v9 y20) = (r15v8 y20), (r15v8 y20), (r15v8 y20), (r15v11 y20) binds: [B:56:0x0118, B:58:0x012a, B:60:0x0132, B:68:0x0157] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0176, code lost:
    
        if (r15 == r1) goto L71;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.lang.Object, s9l] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r7v5, types: [y9a] */
    /* JADX WARN: Type inference failed for: r7v6, types: [java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object L6(java.util.Map r13, defpackage.cn10 r14, defpackage.yk6 r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 402
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s9l.L6(java.util.Map, cn10, yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object M6(ArrayList arrayList, yk6 yk6Var) {
        p9l p9lVar;
        if (yk6Var instanceof p9l) {
            p9lVar = (p9l) yk6Var;
            int i = p9lVar.k;
            if ((i & Level.ALL_INT) != 0) {
                p9lVar.k = i - Level.ALL_INT;
            } else {
                p9lVar = new p9l(this, yk6Var);
            }
        } else {
            p9lVar = new p9l(this, yk6Var);
        }
        Object objA = p9lVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = p9lVar.k;
        if (i2 == 0) {
            hzg.W(objA);
            p9lVar.h = arrayList;
            p9lVar.k = 1;
            objA = ((hnx) this.h).a(this.f, arrayList, p9lVar);
            if (objA == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            arrayList = p9lVar.h;
            hzg.W(objA);
        }
        y20 y20Var = (y20) objA;
        return y20Var == null ? (y20) CollectionsKt.U(arrayList) : y20Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object N6(boolean z, yk6 yk6Var) {
        q9l q9lVar;
        Object value;
        dl20 dl20Var = this.d;
        qxa qxaVar = dl20Var.c;
        if (yk6Var instanceof q9l) {
            q9lVar = (q9l) yk6Var;
            int i = q9lVar.k;
            if ((i & Level.ALL_INT) != 0) {
                q9lVar.k = i - Level.ALL_INT;
            } else {
                q9lVar = new q9l(this, yk6Var);
            }
        } else {
            q9lVar = new q9l(this, yk6Var);
        }
        Object objA = q9lVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = q9lVar.k;
        Continuation continuation = null;
        if (i2 == 0) {
            hzg.W(objA);
            E6();
            q9lVar.h = z;
            q9lVar.k = 1;
            objA = this.n.a(q9lVar);
            if (objA == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z = q9lVar.h;
            hzg.W(objA);
        }
        byte b = 29;
        if (((Boolean) objA).booleanValue()) {
            e9l e9lVar = e9l.a;
            if (qxaVar != null) {
                ((p8b) qxaVar).b(e9lVar);
            }
            ln1.f0(a930.G(dl20Var), null, null, new qs00(dl20Var, e9lVar, continuation, b), 3);
        } else {
            f9l f9lVar = new f9l(z);
            if (qxaVar != null) {
                ((p8b) qxaVar).b(f9lVar);
            }
            ln1.f0(a930.G(dl20Var), null, null, new qs00(dl20Var, f9lVar, continuation, b), 3);
        }
        b6x b6xVar = this.c;
        e6x e6xVar = b6xVar.c;
        do {
            value = e6xVar.getValue();
            ((tp10) b6xVar.U4()).getClass();
        } while (!e6xVar.k(value, zdk.R(U4(), true)));
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object O6(yk6 yk6Var) {
        r9l r9lVar;
        Object value;
        if (yk6Var instanceof r9l) {
            r9lVar = (r9l) yk6Var;
            int i = r9lVar.j;
            if ((i & Level.ALL_INT) != 0) {
                r9lVar.j = i - Level.ALL_INT;
            } else {
                r9lVar = new r9l(this, yk6Var);
            }
        } else {
            r9lVar = new r9l(this, yk6Var);
        }
        Object objA = r9lVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = r9lVar.j;
        Continuation continuation = null;
        if (i2 == 0) {
            hzg.W(objA);
            E6();
            r9lVar.j = 1;
            objA = this.n.a(r9lVar);
            if (objA == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objA);
        }
        boolean zBooleanValue = ((Boolean) objA).booleanValue();
        dl20 dl20Var = this.d;
        qxa qxaVar = dl20Var.c;
        byte b = 29;
        if (zBooleanValue) {
            e9l e9lVar = e9l.a;
            if (qxaVar != null) {
                ((p8b) qxaVar).b(e9lVar);
            }
            ln1.f0(a930.G(dl20Var), null, null, new qs00(dl20Var, e9lVar, continuation, b), 3);
        } else {
            h9l h9lVar = h9l.a;
            if (qxaVar != null) {
                ((p8b) qxaVar).b(h9lVar);
            }
            ln1.f0(a930.G(dl20Var), null, null, new qs00(dl20Var, h9lVar, continuation, b), 3);
        }
        b6x b6xVar = this.c;
        e6x e6xVar = b6xVar.c;
        do {
            value = e6xVar.getValue();
            ((tp10) b6xVar.U4()).getClass();
        } while (!e6xVar.k(value, zdk.R(U4(), true)));
        return Unit.a;
    }

    public final void P6(sqr sqrVar) {
        Object value;
        srr srrVar = new srr(sqrVar);
        dl20 dl20Var = this.d;
        qxa qxaVar = dl20Var.c;
        if (qxaVar != null) {
            ((p8b) qxaVar).b(srrVar);
        }
        ln1.f0(a930.G(dl20Var), null, null, new qs00((Object) dl20Var, (Object) srrVar, (Continuation) null, (byte) 29), 3);
        b6x b6xVar = this.c;
        e6x e6xVar = b6xVar.c;
        do {
            value = e6xVar.getValue();
            ((tp10) b6xVar.U4()).getClass();
        } while (!e6xVar.k(value, zdk.R(U4(), true)));
    }

    public final void Q6(boolean z) {
        xgg xggVar;
        Continuation continuation = null;
        td8 td8Var = this.l;
        if (!z) {
            ln1.f0(td8Var.c, null, null, new sd8(td8Var, continuation, (byte) 0), 3);
            return;
        }
        UpsellTrigger upsellTrigger = this.f;
        upsellTrigger.getClass();
        if (upsellTrigger instanceof UpsellTrigger.Feature) {
            xggVar = xgg.PaywallUpsell;
        } else if (upsellTrigger == UpsellTrigger.Generic.PostAuth) {
            xggVar = xgg.PostAuthUpsell;
        } else {
            xggVar = upsellTrigger == UpsellTrigger.Behavioral.SecondPageView ? xgg.NavigationUpsell : xgg.OtherUpsell;
        }
        td8Var.getClass();
        xggVar.getClass();
        ln1.f0(td8Var.c, null, null, new ym7((Object) td8Var, (Object) xggVar, continuation, (byte) 15), 3);
    }

    @Override // defpackage.ho8
    public final void onPause(l8i l8iVar) {
        Q6(false);
    }

    @Override // defpackage.ho8
    public final void onResume(l8i l8iVar) {
        l8iVar.getClass();
        Q6(true);
    }
}

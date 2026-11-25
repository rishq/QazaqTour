package defpackage;

import ch.qos.logback.classic.Level;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class fvs extends bl20 {
    public final chg c;
    public final xmx d;
    public final ofy e;
    public final sol f;
    public final hz0 g;
    public final wo4 h;
    public final pl40 i;
    public onx j;
    public final LinkedHashMap k;
    public final sm3 l;
    public final eh4 m;
    public final g1s n;
    public final m4w o;
    public zus p;
    public final e6x q;
    public final g1s r;
    public final g1s s;

    public fvs(ote oteVar, chg chgVar, xmx xmxVar, ofy ofyVar, sol solVar, s9 s9Var, v030 v030Var, hz0 hz0Var, wo4 wo4Var, pl40 pl40Var) {
        oteVar.getClass();
        xmxVar.getClass();
        ofyVar.getClass();
        solVar.getClass();
        s9Var.getClass();
        v030Var.getClass();
        hz0Var.getClass();
        wo4Var.getClass();
        this.c = chgVar;
        this.d = xmxVar;
        this.e = ofyVar;
        this.f = solVar;
        this.g = hz0Var;
        this.h = wo4Var;
        this.i = pl40Var;
        ws10 ws10Var = s9Var.a.k;
        ws10Var.getClass();
        this.j = ws10Var.i().a;
        this.k = new LinkedHashMap();
        sm3 sm3VarI = ut3.I(-2, null, null, 6);
        this.l = sm3VarI;
        this.m = j740.S(sm3VarI);
        this.n = oo3.s(al6.O(v030Var.a(e030.Rei)));
        m4w m4wVarC = cn1.c(0, 0, null, 7);
        this.o = m4wVarC;
        e6x e6xVarO = al6.O(null);
        this.q = e6xVarO;
        this.r = oo3.s(e6xVarO);
        this.s = oo3.U(new cgu(new djq(new ced(m4wVarC, new cb9(2, null, (byte) 27)), null, oteVar, this)), a930.G(this), new t4x(5000L, Long.MAX_VALUE), jvs.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void B6(oss ossVar) {
        Object value;
        uq0 uq0Var;
        byte b = 0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        Object[] objArr5 = 0;
        if (ossVar instanceof fss) {
            ln1.f0(a930.G(this), null, null, new bvs(this, ossVar, objArr5 == true ? 1 : 0, b), 3);
            return;
        }
        if (ossVar.equals(mss.a)) {
            Object value2 = this.s.b.getValue();
            kvs kvsVar = value2 instanceof kvs ? (kvs) value2 : null;
            if (kvsVar != null) {
                dus dusVar = kvsVar.a;
                dusVar.getClass();
                if ((dusVar instanceof dts) || (dusVar instanceof gts) || dusVar.equals(hts.INSTANCE)) {
                    uq0Var = null;
                } else if (dusVar instanceof mts) {
                    uq0Var = uq0.DiscountActivePendingClaim;
                } else if (dusVar instanceof pts) {
                    uq0Var = uq0.DiscountActiveReclaimEligible;
                } else if (dusVar instanceof sts) {
                    uq0Var = uq0.DiscountActiveReclaimIneligible;
                } else if (dusVar instanceof wts) {
                    uq0Var = uq0.DiscountInactiveClaimEligible;
                } else {
                    if (!(dusVar instanceof aus)) {
                        k530.a();
                        return;
                    }
                    uq0Var = uq0.DiscountInactivePendingClaim;
                }
                hws hwsVar = uq0Var != null ? new hws(uq0Var) : null;
                if (hwsVar != null) {
                    this.g.b(hwsVar);
                }
                Unit unit = Unit.a;
                return;
            }
            return;
        }
        byte b2 = 1;
        if (ossVar instanceof gss) {
            ln1.f0(a930.G(this), null, null, new bvs(this, ossVar, objArr4 == true ? 1 : 0, b2), 3);
            return;
        }
        if (ossVar.equals(hss.a)) {
            this.f.a(new rol(w52.X(new oul[]{new srl(null, ezf.Default, kib.INSTANCE, false), new ltl(ier.ChatWithSupport)})));
            Unit unit2 = Unit.a;
            return;
        }
        boolean zEquals = ossVar.equals(iss.a);
        krs krsVar = krs.a;
        e6x e6xVar = this.q;
        if (zEquals) {
            e6xVar.k(null, krsVar);
            return;
        }
        if (ossVar.equals(kss.a)) {
            do {
                value = e6xVar.getValue();
            } while (!e6xVar.k(value, null));
            Unit unit3 = Unit.a;
            return;
        }
        if (ossVar.equals(jss.a)) {
            if (e6xVar.k(krsVar, jrs.a)) {
                ln1.f0(a930.G(this), null, null, new moq(this, objArr3 == true ? 1 : 0, (byte) 6), 3);
            }
            Unit unit4 = Unit.a;
        } else if (ossVar instanceof lss) {
            ln1.f0(a930.G(this), null, null, new bio((Object) this, (Continuation) (objArr2 == true ? 1 : 0), (byte) 27), 3);
        } else if (ossVar instanceof nss) {
            ln1.f0(a930.G(this), null, null, new moq(ossVar, this, objArr == true ? 1 : 0, (byte) 7), 3);
        } else {
            k530.a();
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x007e  */
    /* JADX WARN: Code duplicated, block: B:56:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:57:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00dc, code lost:
    
        if (r8.o.emit(r11, r0) == r1) goto L60;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object C6(boolean r9, defpackage.nnx r10, defpackage.yk6 r11) {
        /*
            Method dump skipped, instruction units count: 226
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fvs.C6(boolean, nnx, yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Serializable D6(dus dusVar, yk6 yk6Var) {
        dvs dvsVar;
        Iterable iterableJ;
        ArrayList arrayList;
        Object next;
        if (yk6Var instanceof dvs) {
            dvsVar = (dvs) yk6Var;
            int i = dvsVar.k;
            if ((i & Level.ALL_INT) != 0) {
                dvsVar.k = i - Level.ALL_INT;
            } else {
                dvsVar = new dvs(this, yk6Var);
            }
        } else {
            dvsVar = new dvs(this, yk6Var);
        }
        Object obj = dvsVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = dvsVar.k;
        LinkedHashMap linkedHashMap = this.k;
        Continuation continuation = null;
        if (i2 == 0) {
            hzg.W(obj);
            if ((dusVar instanceof gts) || Intrinsics.f(dusVar, hts.INSTANCE)) {
                iterableJ = y9a.b;
            } else if (dusVar instanceof dts) {
                iterableJ = ((dts) dusVar).b;
            } else if (dusVar instanceof aus) {
                aus ausVar = (aus) dusVar;
                iterableJ = iz4.j(ausVar.c, ausVar.d);
            } else if (dusVar instanceof wts) {
                iterableJ = ((wts) dusVar).c;
            } else if (dusVar instanceof mts) {
                mts mtsVar = (mts) dusVar;
                iterableJ = iz4.j(mtsVar.c, mtsVar.d);
            } else if (dusVar instanceof pts) {
                pts ptsVar = (pts) dusVar;
                iterableJ = iz4.j(ptsVar.c, ptsVar.d);
            } else {
                if (!(dusVar instanceof sts)) {
                    k530.a();
                    return null;
                }
                sts stsVar = (sts) dusVar;
                iterableJ = iz4.j(stsVar.c, stsVar.d);
            }
            ArrayList arrayListS = CollectionsKt.S(iterableJ);
            ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayListS));
            Iterator it = arrayListS.iterator();
            while (it.hasNext()) {
                arrayList2.add(((wrs) it.next()).b());
            }
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : arrayList2) {
                if (linkedHashMap.get((r2r) obj2) == null) {
                    arrayList3.add(obj2);
                }
            }
            dvsVar.h = arrayList2;
            dvsVar.k = 1;
            xmx xmxVar = this.d;
            Object objK0 = ln1.K0(xmxVar.d, new a47(false, (Object) xmxVar, (Object) arrayList3, continuation, (byte) 10), dvsVar);
            if (objK0 == vo6Var) {
                return vo6Var;
            }
            obj = objK0;
            arrayList = arrayList2;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            arrayList = dvsVar.h;
            hzg.W(obj);
        }
        ArrayList arrayList4 = new ArrayList();
        Iterator it2 = ((Map) obj).entrySet().iterator();
        while (it2.hasNext()) {
            Object obj3 = ((gct) ((Map.Entry) it2.next()).getValue()).b;
            if (obj3 instanceof fct) {
                obj3 = null;
            }
            y20 y20Var = (y20) obj3;
            if (y20Var != null) {
                arrayList4.add(y20Var);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        for (Object obj4 : arrayList4) {
            if (obj4 instanceof e20) {
                arrayList5.add(obj4);
            }
        }
        int iA = rjk.a(jz4.q(10, arrayList));
        if (iA < 16) {
            iA = 16;
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(iA);
        for (Object obj5 : arrayList) {
            r2r r2rVar = (r2r) obj5;
            Iterator it3 = arrayList5.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    next = null;
                    break;
                }
                next = it3.next();
                e20 e20Var = (e20) next;
                if (Intrinsics.f(e20Var.a, r2rVar.a) && Intrinsics.f(e20Var.d, r2rVar.b)) {
                    break;
                }
            }
            linkedHashMap2.put(obj5, (e20) next);
        }
        for (Map.Entry entry : linkedHashMap2.entrySet()) {
            r2r r2rVar2 = (r2r) entry.getKey();
            e20 e20Var2 = (e20) entry.getValue();
            if (e20Var2 != null) {
                linkedHashMap.put(r2rVar2, e20Var2);
            } else if (linkedHashMap.get(r2rVar2) == null) {
                tfj.k(this.e.a(), "ReiMembershipStatusViewModel", "Play returned no discount offer for " + r2rVar2 + ", will use hardcoded REI pricing", null, null, luv.b(pfj.a), 12);
            }
        }
        return linkedHashMap;
    }
}

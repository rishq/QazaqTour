package defpackage;

import ch.qos.logback.classic.Level;
import com.alltrails.alltrails.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class imi extends bl20 {
    public final o220 c;
    public final s9 d;
    public final zfk e;
    public final hmu f;
    public final jli g;
    public final ko40 h;
    public final jiu i;
    public final k5s j;
    public final g830 k;
    public final e6x l;
    public final e6x m;
    public final g1s n;
    public final e6x o;
    public final g1s p;
    public final e6x q;
    public final g1s r;
    public final bps s;
    public final ycd t;
    public final gc2 u;
    public final gc2 v;
    public final LinkedHashSet w;

    public imi(o220 o220Var, s9 s9Var, zfk zfkVar, hmu hmuVar, jli jliVar, ko40 ko40Var, jiu jiuVar, k5s k5sVar, g830 g830Var, z8w z8wVar, s0o s0oVar, ycd ycdVar) {
        o220Var.getClass();
        s9Var.getClass();
        hmuVar.getClass();
        jiuVar.getClass();
        g830Var.getClass();
        z8wVar.getClass();
        s0oVar.getClass();
        ycdVar.getClass();
        this.c = o220Var;
        this.d = s9Var;
        this.e = zfkVar;
        this.f = hmuVar;
        this.g = jliVar;
        this.h = ko40Var;
        this.i = jiuVar;
        this.j = k5sVar;
        this.k = g830Var;
        this.l = al6.O(nsw.PersistedReorder);
        e6x e6xVarO = al6.O(lmi.a);
        this.m = e6xVarO;
        this.n = oo3.s(e6xVarO);
        Continuation continuation = null;
        e6x e6xVarO2 = al6.O(null);
        this.o = e6xVarO2;
        this.p = oo3.s(e6xVarO2);
        this.q = al6.O(null);
        this.r = oo3.U(new ced(ycdVar, new tzf((Object) this, continuation, (byte) 15), (byte) 2), a930.G(this), i5w.a, jaa.b);
        this.s = new bps();
        byte b = 0;
        this.t = j740.v(new nfd(j740.v(new w8w(z8wVar.a.a(), z8wVar, (byte) 0)), s0oVar.c(), new ami(3, continuation, b)));
        this.u = new gc2();
        this.v = new gc2();
        this.w = new LinkedHashSet();
        ln1.f0(a930.G(this), null, null, new gmi(this, continuation, b), 3);
        ln1.f0(a930.G(this), null, null, new gmi(this, continuation, (byte) 1), 3);
        ln1.f0(a930.G(this), null, null, new bio((Object) k5sVar, continuation, (byte) 20), 3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object B6(yk6 yk6Var) {
        yli yliVar;
        Object obj;
        els elsVar;
        cpy apyVar;
        if (yk6Var instanceof yli) {
            yliVar = (yli) yk6Var;
            int i = yliVar.k;
            if ((i & Level.ALL_INT) != 0) {
                yliVar.k = i - Level.ALL_INT;
            } else {
                yliVar = new yli(this, yk6Var);
            }
        } else {
            yliVar = new yli(this, yk6Var);
        }
        Object obj2 = yliVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = yliVar.k;
        Long l = null;
        if (i2 == 0) {
            els elsVarC = d6e.c(obj2);
            s9 s9Var = this.d;
            s9Var.getClass();
            ws10 ws10Var = s9Var.a.k;
            ws10Var.getClass();
            long jN = ws10Var.n();
            yliVar.h = elsVarC;
            yliVar.k = 1;
            Object objA = this.e.a(jN, yliVar, b40.PRESENTATION_TYPE_MAP);
            if (objA == vo6Var) {
                return vo6Var;
            }
            obj = objA;
            elsVar = elsVarC;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            elsVar = yliVar.h;
            hzg.W(obj2);
            obj = ((gct) obj2).b;
        }
        if (gct.b(obj) == null) {
            List list = (List) obj;
            b40 b40Var = (b40) CollectionsKt.firstOrNull(list);
            if (b40Var != null) {
                Long l2 = new Long(b40Var.getRemoteId());
                if (l2.longValue() > 0) {
                    l = l2;
                }
            }
            elsVar.b = l;
            apyVar = dpy.i(R.plurals.list_default_description, list.size(), dpy.f(String.valueOf(list.size())));
        } else {
            apyVar = new apy("");
        }
        return new kli(new bpy(R.string.custom_routes_tile_title), apyVar, new bpy(R.string.custom_routes_tile_title), (Long) elsVar.b);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object C6(yk6 yk6Var) {
        zli zliVar;
        List list;
        String str;
        uoy uoyVarE;
        bpy bpyVar;
        sf9 sf9Var;
        if (yk6Var instanceof zli) {
            zliVar = (zli) yk6Var;
            int i = zliVar.j;
            if ((i & Level.ALL_INT) != 0) {
                zliVar.j = i - Level.ALL_INT;
            } else {
                zliVar = new zli(this, yk6Var);
            }
        } else {
            zliVar = new zli(this, yk6Var);
        }
        Object objS = zliVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = zliVar.j;
        int i3 = 1;
        Double d = null;
        if (i2 == 0) {
            hzg.W(objS);
            Integer num = new Integer(10);
            zliVar.j = 1;
            objS = this.h.s(num, zliVar);
            if (objS == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objS);
        }
        osc oscVar = (osc) objS;
        boolean z = oscVar instanceof nsc;
        if (!z && !(oscVar instanceof lsc)) {
            if (Intrinsics.f(oscVar, msc.a)) {
                return null;
            }
            k530.a();
            return null;
        }
        nsc nscVar = z ? (nsc) oscVar : null;
        if (nscVar == null || (list = nscVar.b) == null) {
            list = y9a.b;
        }
        if (nscVar != null) {
            str = nscVar.a;
        } else {
            lsc lscVar = oscVar instanceof lsc ? (lsc) oscVar : null;
            str = lscVar != null ? lscVar.a : "";
        }
        apy apyVar = new apy(str);
        char c = 0;
        zoy zoyVarI = dpy.i(R.plurals.list_item_trail_count_string, list.size(), dpy.f(String.valueOf(list.size())));
        apy apyVar2 = new apy(str);
        ws10 ws10Var = this.d.a.k;
        ws10Var.getClass();
        boolean zU = ws10Var.u();
        List<isb> list2 = list;
        ArrayList arrayList = new ArrayList(jz4.q(10, list2));
        for (isb isbVar : list2) {
            long j = isbVar.a;
            bsb bsbVar = isbVar.h;
            String str2 = isbVar.c;
            char c2 = c;
            double d2 = isbVar.i;
            Double dValueOf = Double.valueOf(d2);
            if (d2 <= 0.0d) {
                dValueOf = d;
            }
            double d3 = isbVar.n;
            String strB = ec10.b((zU ? new xih(n3l.i(d3)) : new w3l(n3l.j(d3))).getValue());
            strB.getClass();
            apy apyVar3 = new apy(strB);
            if (zU) {
                cpy[] cpyVarArr = new cpy[i3];
                cpyVarArr[c2] = apyVar3;
                uoyVarE = dpy.e(R.string.distance_kilometers_label, cpyVarArr);
            } else {
                cpy[] cpyVarArr2 = new cpy[i3];
                cpyVarArr2[c2] = apyVar3;
                uoyVarE = dpy.e(R.string.distance_miles_label, cpyVarArr2);
            }
            int[] iArr = jmi.a;
            int i4 = iArr[bsbVar.ordinal()];
            boolean z2 = zU;
            if (i4 == 1) {
                bpyVar = new bpy(R.string.easy);
            } else if (i4 == 2) {
                bpyVar = new bpy(R.string.moderate);
            } else if (i4 == 3) {
                bpyVar = new bpy(R.string.hard);
            } else {
                if (i4 != 4) {
                    k530.a();
                    return d;
                }
                bpyVar = new bpy(R.string.trail_difficulty_strenuous);
            }
            int i5 = iArr[bsbVar.ordinal()];
            if (i5 == 1) {
                sf9Var = sf9.Easy;
            } else if (i5 == 2) {
                sf9Var = sf9.Moderate;
            } else if (i5 == 3) {
                sf9Var = sf9.Hard;
            } else {
                if (i5 != 4) {
                    k530.a();
                    return d;
                }
                sf9Var = sf9.Strenuous;
            }
            sf9 sf9Var2 = sf9Var;
            boolean zContains = ((Set) this.r.b.getValue()).contains(Long.valueOf(isbVar.a));
            long j2 = isbVar.m;
            tn9 tn9Var = tn9.a;
            arrayList.add(new yhz(j, dValueOf, str2, uoyVarE, bpyVar, sf9Var2, null, zContains, j2, al6.O(new pm9(tn9Var, tn9Var)), true, false, null, 28672));
            c = c2;
            d = d;
            i3 = 1;
            zU = z2;
        }
        return new nli(apyVar, zoyVarI, apyVar2, isg.c0(arrayList));
    }

    public final void D6() throws Exception {
        k5s k5sVar = this.j;
        e6x e6xVar = k5sVar.c;
        ofy ofyVar = k5sVar.b.b;
        caz cazVar = jli.c;
        ofyVar.f(cazVar);
        try {
            new laz(ofyVar, cazVar).a(new tz0(new r9w(so0.InspirationalListPage, at0.SavedListsPage)));
            ofyVar.c(cazVar);
            wz9 wz9Var = (wz9) e6xVar.getValue();
            int i = wz9Var.c;
            tfg tfgVar = wz9Var.a;
            int i2 = i + 6;
            e6xVar.m(null, new wz9(tfgVar, i2 < tfgVar.b.size(), i2));
        } catch (Exception e) {
            ofyVar.e(cazVar);
            throw e;
        }
    }

    public final void E6() {
        ln1.f0(a930.G(this), null, null, new lki(this, null, (byte) 2), 3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object F6(ArrayList arrayList, long j, List list, yk6 yk6Var) {
        hmi hmiVar;
        Object next;
        ArrayList arrayList2;
        char c;
        Object next2;
        nli nliVar;
        List list2;
        long j2;
        mli mliVar;
        Object next3;
        if (yk6Var instanceof hmi) {
            hmiVar = (hmi) yk6Var;
            int i = hmiVar.o;
            if ((i & Level.ALL_INT) != 0) {
                hmiVar.o = i - Level.ALL_INT;
            } else {
                hmiVar = new hmi(this, yk6Var);
            }
        } else {
            hmiVar = new hmi(this, yk6Var);
        }
        Object objB6 = hmiVar.m;
        Object obj = vo6.COROUTINE_SUSPENDED;
        int i2 = hmiVar.o;
        if (i2 == 0) {
            hzg.W(objB6);
            Iterator it = arrayList.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!l220.b(((j020) next).b(), 1000L));
            j020 j020Var = (j020) next;
            arrayList2 = new ArrayList();
            for (Object obj2 : arrayList) {
                if (((j020) obj2).getType() == s320.Custom) {
                    arrayList2.add(obj2);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            for (Object obj3 : list) {
                long j3 = ((e120) obj3).d;
                l220 l220Var = j020Var != null ? new l220(j020Var.b()) : null;
                if (l220Var != null && j3 == l220Var.a) {
                    arrayList3.add(obj3);
                }
            }
            c = 0;
            Iterator it2 = arrayList3.iterator();
            do {
                if (!it2.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it2.next();
            } while (((e120) next2).c != x120.Trail);
            e120 e120Var = (e120) next2;
            mli mliVar2 = new mli(new bpy(R.string.favorites), dpy.i(R.plurals.list_default_description, arrayList3.size(), dpy.f(String.valueOf(arrayList3.size()))), new bpy(R.string.favorites), j, e120Var != null ? new v30(e120Var.a) : null);
            nliVar = (nli) this.q.getValue();
            hmiVar.h = list;
            hmiVar.i = arrayList2;
            hmiVar.j = mliVar2;
            hmiVar.k = nliVar;
            hmiVar.l = j;
            hmiVar.o = 1;
            objB6 = B6(hmiVar);
            if (objB6 == obj) {
                return obj;
            }
            list2 = list;
            j2 = j;
            mliVar = mliVar2;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            long j4 = hmiVar.l;
            nliVar = hmiVar.k;
            mliVar = hmiVar.j;
            arrayList2 = hmiVar.i;
            list2 = hmiVar.h;
            hzg.W(objB6);
            j2 = j4;
            c = 0;
        }
        ArrayList<j020> arrayList4 = arrayList2;
        nli nliVar2 = nliVar;
        kli kliVar = (kli) objB6;
        ArrayList arrayList5 = new ArrayList(jz4.q(10, arrayList4));
        for (j020 j020Var2 : arrayList4) {
            ArrayList arrayList6 = new ArrayList();
            for (Object obj4 : list2) {
                if (l220.b(((e120) obj4).d, j020Var2.b())) {
                    arrayList6.add(obj4);
                }
            }
            apy apyVarF = dpy.f(j020Var2.getName());
            Iterator it3 = arrayList6.iterator();
            do {
                if (!it3.hasNext()) {
                    next3 = null;
                    break;
                }
                next3 = it3.next();
            } while (((e120) next3).c != x120.Trail);
            e120 e120Var2 = (e120) next3;
            v30 v30Var = e120Var2 != null ? new v30(e120Var2.a) : null;
            int size = arrayList6.size();
            cpy[] cpyVarArr = new cpy[1];
            cpyVarArr[c] = dpy.f(String.valueOf(arrayList6.size()));
            arrayList5.add(new wli(new rli(apyVarF, dpy.i(R.plurals.list_default_description, size, cpyVarArr), apyVarF, j020Var2.g(), j020Var2.b(), j020Var2.e(), j2, j020Var2.c() == j2 ? 1 : c, v30Var), j020Var2));
        }
        return new xli(mliVar, nliVar2, kliVar, arrayList5, (wz9) this.j.d.b.getValue());
    }

    public final void K5() throws Exception {
        ofy ofyVar = this.g.b;
        caz cazVar = jli.c;
        ofyVar.f(cazVar);
        try {
            new laz(ofyVar, cazVar).a(new tz0(new pu6(ck0.SavedTab)));
            ofyVar.c(cazVar);
        } catch (Exception e) {
            ofyVar.e(cazVar);
            throw e;
        }
    }
}

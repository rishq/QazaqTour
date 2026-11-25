package com.qazaqtour.qazaqtour.ui.homepage;

import android.location.Location;
import ch.qos.logback.classic.Level;
import com.qazaqtour.explore.header.ui.ExploreHeaderViewState;
import com.qazaqtour.model.filter.BoundingBoxFilter;
import com.qazaqtour.model.filter.Filter;
import com.qazaqtour.model.filter.FilterKt;
import com.qazaqtour.model.filter.LocationFilter;
import defpackage.a21;
import defpackage.a4v;
import defpackage.a6x;
import defpackage.a88;
import defpackage.a930;
import defpackage.al6;
import defpackage.anc;
import defpackage.aoy;
import defpackage.ar1;
import defpackage.b6x;
import defpackage.bb20;
import defpackage.bl20;
import defpackage.c6v;
import defpackage.cb9;
import defpackage.ced;
import defpackage.cgu;
import defpackage.cn1;
import defpackage.coi;
import defpackage.d6e;
import defpackage.d6v;
import defpackage.d7v;
import defpackage.dab;
import defpackage.ddb;
import defpackage.dl20;
import defpackage.dm;
import defpackage.dwb;
import defpackage.dzc;
import defpackage.e6x;
import defpackage.ewb;
import defpackage.f000;
import defpackage.f6v;
import defpackage.g1s;
import defpackage.g4i;
import defpackage.g7v;
import defpackage.ga6;
import defpackage.grf;
import defpackage.gvb;
import defpackage.h3v;
import defpackage.h7v;
import defpackage.hxa;
import defpackage.hyf;
import defpackage.hzg;
import defpackage.i5w;
import defpackage.i7v;
import defpackage.ia;
import defpackage.iib;
import defpackage.isg;
import defpackage.iyf;
import defpackage.j740;
import defpackage.j7v;
import defpackage.jz4;
import defpackage.k1d;
import defpackage.k530;
import defpackage.k7v;
import defpackage.kyi;
import defpackage.l7v;
import defpackage.lcw;
import defpackage.ln1;
import defpackage.luv;
import defpackage.lyf;
import defpackage.myf;
import defpackage.n030;
import defpackage.nf;
import defpackage.nfd;
import defpackage.nyf;
import defpackage.o41;
import defpackage.oo3;
import defpackage.orc;
import defpackage.oyf;
import defpackage.pfj;
import defpackage.phd;
import defpackage.pyf;
import defpackage.q3v;
import defpackage.qbw;
import defpackage.qm;
import defpackage.qsb;
import defpackage.qtr;
import defpackage.qwb;
import defpackage.qyf;
import defpackage.qyi;
import defpackage.rr4;
import defpackage.rwb;
import defpackage.ryf;
import defpackage.s0o;
import defpackage.spu;
import defpackage.t23;
import defpackage.t5s;
import defpackage.tbb;
import defpackage.tfj;
import defpackage.tq1;
import defpackage.ttr;
import defpackage.u5s;
import defpackage.um2;
import defpackage.un8;
import defpackage.uq1;
import defpackage.uq50;
import defpackage.ut3;
import defpackage.v7b;
import defpackage.v8;
import defpackage.veb;
import defpackage.vei;
import defpackage.vo6;
import defpackage.vok;
import defpackage.vtr;
import defpackage.wtr;
import defpackage.wvh;
import defpackage.wyc;
import defpackage.wzf;
import defpackage.x1v;
import defpackage.xme;
import defpackage.y3v;
import defpackage.y9a;
import defpackage.ycd;
import defpackage.yk6;
import defpackage.yob;
import defpackage.ytr;
import defpackage.yyf;
import defpackage.yz0;
import defpackage.z3s;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class c extends bl20 implements hxa, a6x {
    public final e6x A;
    public final e6x B;
    public final g1s C;
    public boolean D;
    public final g1s E;
    public final g1s F;
    public final g1s G;
    public final e6x H;
    public final e6x I;
    public final g1s J;
    public final /* synthetic */ dl20 c;
    public final /* synthetic */ b6x d;
    public final spu e;
    public final ga6 f;
    public final wvh g;
    public final tbb h;
    public final orc i;
    public final un8 j;
    public final anc k;
    public final s0o l;
    public final qsb m;
    public final v7b n;
    public final g4i o;
    public final n030 p;
    public final tfj q;
    public final xme r;
    public final iib s;
    public final grf t;
    public final k1d u;
    public final x1v v;
    public final anc w;
    public final rwb x;
    public final e6x y;
    public final ycd z;

    public c(spu spuVar, ga6 ga6Var, wvh wvhVar, tbb tbbVar, orc orcVar, z3s z3sVar, un8 un8Var, anc ancVar, s0o s0oVar, qsb qsbVar, v7b v7bVar, g4i g4iVar, n030 n030Var, tfj tfjVar, xme xmeVar, iib iibVar, tq1 tq1Var, grf grfVar, k1d k1dVar, x1v x1vVar, anc ancVar2, rwb rwbVar, f000 f000Var) {
        wvhVar.getClass();
        tbbVar.getClass();
        z3sVar.getClass();
        s0oVar.getClass();
        qsbVar.getClass();
        v7bVar.getClass();
        g4iVar.getClass();
        tfjVar.getClass();
        k1dVar.getClass();
        Continuation continuation = null;
        this.c = new dl20(null, 2);
        b6x b6xVar = new b6x(ExploreHeaderViewState.j);
        this.d = b6xVar;
        this.e = spuVar;
        this.f = ga6Var;
        this.g = wvhVar;
        this.h = tbbVar;
        this.i = orcVar;
        this.j = un8Var;
        this.k = ancVar;
        this.l = s0oVar;
        this.m = qsbVar;
        this.n = v7bVar;
        this.o = g4iVar;
        this.p = n030Var;
        this.q = tfjVar;
        this.r = xmeVar;
        this.s = iibVar;
        this.t = grfVar;
        this.u = k1dVar;
        this.v = x1vVar;
        this.w = ancVar2;
        this.x = rwbVar;
        HomepageState.Default r8 = HomepageState.Default.c;
        e6x e6xVarO = al6.O(new Pair(r8, r8));
        this.y = e6xVarO;
        g1s g1sVar = b6xVar.d;
        ycd ycdVarU = o41.u(j740.v(new t23(new yyf(g1sVar, (byte) 0), this, (byte) 7)), aoy.a);
        this.z = ycdVarU;
        byte b = 29;
        dm dmVar = new dm(new gvb(g1sVar, b), (byte) 18);
        e6x e6xVarO2 = al6.O(0);
        this.A = e6xVarO2;
        y9a y9aVar = y9a.b;
        e6x e6xVarO3 = al6.O(y9aVar);
        this.B = e6xVarO3;
        g1s g1sVarU = oo3.U(j740.v(ut3.e0(ycdVarU, cn1.i(((h3v) z3sVar).b()), dmVar, ut3.g0(new cgu(new yz0((Object) this, continuation, (byte) 6)), new ced(new cgu(new ia(this, continuation, b)), new cb9((byte) 9)), f000Var.u(), new ar1()), e6xVarO2, new nyf(this, null))), a930.G(this), i5w.a(2), c6v.a);
        this.C = g1sVarU;
        dab dabVar = (dab) tbbVar;
        this.E = oo3.U(new nfd(cn1.i(dabVar.c()), tq1Var.a(), new lyf((byte) 1)), a930.G(this), i5w.a(2), wyc.a());
        this.F = oo3.U(ut3.g0(grfVar.a(), e6xVarO2, e6xVarO3, new ryf()), a930.G(this), i5w.a(2), isg.H(new dzc[0]));
        this.G = oo3.U(new nf(new qm(y9aVar, new nfd(cn1.i(dabVar.c()), tq1Var.a(), new lyf((byte) 0)), new v8((Object) this, continuation, (byte) 29), (byte) 5), (byte) 3), a930.G(this), i5w.b, isg.H(new uq1[0]));
        uq50.O(new ced(cn1.i(dabVar.c()), new ddb(this, continuation, (byte) 4), (byte) 2), a930.G(this));
        ln1.f0(a930.G(this), null, null, new myf(this, continuation, (byte) 0), 3);
        uq50.O(new nfd(j740.v(new nfd(g1sVarU, grfVar.a(), new a21((Object) this, continuation, (byte) 8))), e6xVarO, new a(this, null)), a930.G(this));
        iyf iyfVar = iyf.a;
        e6x e6xVarO4 = al6.O(iyfVar);
        this.H = e6xVarO4;
        e6x e6xVarO5 = al6.O(Boolean.FALSE);
        this.I = e6xVarO5;
        this.J = oo3.U(ut3.g0(e6xVarO4, e6xVarO5, s0oVar.b(0L), new pyf(4, null)), a930.G(this), i5w.a(2), iyfVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object B6(Location location, yk6 yk6Var) {
        oyf oyfVar;
        if (yk6Var instanceof oyf) {
            oyfVar = (oyf) yk6Var;
            int i = oyfVar.j;
            if ((i & Level.ALL_INT) != 0) {
                oyfVar.j = i - Level.ALL_INT;
            } else {
                oyfVar = new oyf(this, yk6Var);
            }
        } else {
            oyfVar = new oyf(this, yk6Var);
        }
        Object objL = oyfVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = oyfVar.j;
        if (i2 == 0) {
            hzg.W(objL);
            ytr ytrVar = new ytr(location.getLatitude(), new Double(location.getLongitude()));
            oyfVar.j = 1;
            objL = this.r.l(ytrVar, oyfVar);
            if (objL == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objL);
        }
        wtr wtrVar = (wtr) objL;
        int iX = phd.x(wtrVar);
        tfj tfjVar = this.q;
        if (iX != 0) {
            if (iX == 1) {
                tfj.i(tfjVar, "HomepageHeaderViewModel", "QuerySuggestions: device is offline", null, 12);
                return new h7v(y9a.b);
            }
            if (iX != 2) {
                k530.a();
                return null;
            }
            tfj.k(this.q, "HomepageHeaderViewModel", "QuerySuggestions: fetch failed", ((ttr) wtrVar).a(), null, null, 24);
            return new h7v(y9a.b);
        }
        vtr vtrVar = (vtr) wtrVar;
        List listB = vtrVar.a().b();
        ArrayList arrayList = new ArrayList(jz4.q(10, listB));
        Iterator it = listB.iterator();
        while (true) {
            boolean z = false;
            Object[] objArr = 0;
            if (!it.hasNext()) {
                tfj.i(tfjVar, "HomepageHeaderViewModel", coi.g("QuerySuggestions: fetched ", vtrVar.a().a(), " suggestions: ", CollectionsKt.b0(vtrVar.a().b(), null, null, null, new hyf(objArr == true ? 1 : 0), 31)), null, 12);
                return new h7v(arrayList);
            }
            qtr qtrVar = (qtr) it.next();
            arrayList.add(new j7v(new q3v(qtrVar.a(), qtrVar.a(), ""), z));
        }
    }

    @Override // defpackage.a6x
    /* JADX INFO: renamed from: C6, reason: merged with bridge method [inline-methods] */
    public final ExploreHeaderViewState U4() {
        return (ExploreHeaderViewState) this.d.U4();
    }

    public final boolean D6() {
        return ((ExploreHeaderViewState) this.d.d.b.getValue()).f;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:7:0x0023  */
    public final Object E6(String str, Location location, qyi qyiVar, l7v l7vVar, int i, u5s u5sVar, boolean z, yk6 yk6Var) {
        qyf qyfVar;
        ArrayList arrayList;
        ewb ewbVar;
        Iterable iterableS0;
        Iterable iterableS1;
        Object value;
        String str2 = str;
        l7v l7vVar2 = l7vVar;
        int i2 = i;
        pfj pfjVar = pfj.a;
        if (yk6Var instanceof qyf) {
            qyfVar = (qyf) yk6Var;
            int i3 = qyfVar.l;
            if ((i3 & Level.ALL_INT) != 0) {
                qyfVar.l = i3 - Level.ALL_INT;
            } else {
                qyfVar = new qyf(this, yk6Var);
            }
        } else {
            qyfVar = new qyf(this, yk6Var);
        }
        Object objB = qyfVar.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i4 = qyfVar.l;
        n030 n030Var = this.p;
        e6x e6xVar = this.B;
        boolean z2 = false;
        boolean z3 = true;
        if (i4 == 0) {
            hzg.W(objB);
            if (StringsKt.T(str2)) {
                if (!(l7vVar2 instanceof i7v) && (!(l7vVar2 instanceof h7v) || ((h7v) l7vVar2).b().isEmpty())) {
                    l7vVar2 = null;
                }
                vei veiVarB = kotlin.collections.a.b();
                if (l7vVar2 != null) {
                    veiVarB.add(l7vVar2);
                }
                veiVarB.add(g7v.a);
                if (z) {
                    veiVarB.add(k7v.a);
                }
                vei veiVarA = kotlin.collections.a.a(veiVarB);
                Integer num = new Integer(5);
                if (qyiVar instanceof kyi) {
                    Object obj = ((kyi) qyiVar).a;
                    if (((Collection) obj).isEmpty()) {
                        iterableS0 = y9a.b;
                    } else {
                        List list = (List) obj;
                        List listF0 = CollectionsKt.F0(num.intValue(), list);
                        if (listF0 != null) {
                            list = listF0;
                        }
                        List listC = kotlin.collections.a.c(new d7v());
                        List list2 = list;
                        ArrayList arrayList2 = new ArrayList(jz4.q(10, list2));
                        Iterator it = list2.iterator();
                        while (it.hasNext()) {
                            arrayList2.add(new j7v((y3v) it.next(), z3));
                        }
                        iterableS0 = CollectionsKt.s0(listC, arrayList2);
                    }
                } else {
                    iterableS0 = y9a.b;
                }
                ArrayList arrayListS0 = CollectionsKt.s0(veiVarA, iterableS0);
                if (u5sVar instanceof t5s) {
                    t5s t5sVar = (t5s) u5sVar;
                    ArrayList arrayListB = this.x.b(new qwb(t5sVar.b(), y9a.b));
                    ArrayList arrayList3 = new ArrayList(jz4.q(10, arrayListB));
                    Iterator it2 = arrayListB.iterator();
                    while (it2.hasNext()) {
                        arrayList3.add(new j7v(a4v.a((yob) it2.next(), n030Var.k() == vok.Metric), false, t5sVar.a()));
                    }
                    iterableS1 = arrayList3.isEmpty() ? y9a.b : CollectionsKt.s0(kotlin.collections.a.c(new d7v(t5sVar.c())), arrayList3);
                } else {
                    iterableS1 = y9a.b;
                }
                return new f6v(isg.c0(CollectionsKt.s0(arrayListS0, iterableS1)));
            }
            Integer numValueOf = Integer.valueOf(i2);
            if (i2 == 0) {
                numValueOf = null;
            }
            if (numValueOf == null || (ewbVar = (ewb) CollectionsKt.W(numValueOf.intValue(), (List) e6xVar.getValue())) == null) {
                arrayList = null;
            } else {
                List listA = ewbVar.a();
                arrayList = new ArrayList(jz4.q(10, listA));
                Iterator it3 = listA.iterator();
                while (it3.hasNext()) {
                    arrayList.add(((dwb) it3.next()).a());
                }
            }
            qyfVar.h = str2;
            qyfVar.i = i2;
            qyfVar.l = 1;
            objB = this.i.b(str2, location, arrayList, qyfVar);
            if (objB == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i4 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            int i5 = qyfVar.i;
            String str3 = qyfVar.h;
            hzg.W(objB);
            i2 = i5;
            str2 = str3;
        }
        wzf wzfVar = (wzf) objB;
        do {
            value = e6xVar.getValue();
        } while (!e6xVar.k(value, wzfVar.a()));
        List listB = wzfVar.b();
        ArrayList arrayList4 = new ArrayList(jz4.q(10, listB));
        Iterator it4 = listB.iterator();
        while (it4.hasNext()) {
            arrayList4.add(new j7v(a4v.a((yob) it4.next(), n030Var.k() == vok.Metric), z2));
        }
        z2 = i2 != 0;
        boolean zIsEmpty = arrayList4.isEmpty();
        tfj tfjVar = this.q;
        if (!zIsEmpty) {
            tfj.i(tfjVar, "HomepageHeaderViewModel", d6e.h(arrayList4.size(), "Emitting ", " search items"), luv.b(pfjVar), 4);
            return new f6v(isg.c0(arrayList4), z2);
        }
        tfj.b(tfjVar, "HomepageHeaderViewModel", rr4.l("Search returned no results: ", str2), luv.b(pfjVar), 4);
        ewb ewbVar2 = (ewb) CollectionsKt.W(i2, (List) e6xVar.getValue());
        x1v.d(this.v, ewbVar2 != null ? ewbVar2.b() : null);
        return new d6v(z2);
    }

    public final void F6(String str) {
        e6x e6xVar;
        Object value;
        str.getClass();
        if (str.length() == 0) {
            do {
                e6xVar = this.A;
                value = e6xVar.getValue();
                ((Number) value).intValue();
            } while (!e6xVar.k(value, 0));
        }
        this.d.I4(new um2(this, str, (byte) 8));
    }

    public final void G6(Filter filter) {
        String str;
        veb exploreLocation;
        String strB;
        veb exploreLocation2;
        BoundingBoxFilter exploreBox;
        filter.getClass();
        dab dabVar = (dab) this.h;
        LocationFilter location = dabVar.d().getLocation();
        BoundingBoxFilter boundingBox = location != null ? location.getBoundingBox() : null;
        qbw simpleBounds = boundingBox != null ? FilterKt.toSimpleBounds(boundingBox) : null;
        lcw lcwVarM = simpleBounds != null ? bb20.m(simpleBounds) : null;
        Filter filterD = dabVar.d();
        LocationFilter location2 = filterD.getLocation();
        if (location2 == null || (exploreBox = location2.getExploreBox()) == null || (strB = exploreBox.getName()) == null) {
            LocationFilter location3 = filterD.getLocation();
            if (location3 == null || (exploreLocation2 = location3.getExploreLocation()) == null) {
                LocationFilter location4 = filterD.getLocation();
                if (location4 == null || (exploreLocation = location4.getExploreLocation()) == null) {
                    str = null;
                } else {
                    strB = exploreLocation.b;
                }
            } else {
                strB = exploreLocation2.b();
            }
            str = strB;
        } else {
            str = strB;
        }
        ln1.f0(a930.G(this), null, null, new a88(filter.getNlsQuery(), this, filter, str, lcwVarM, null), 3);
    }

    @Override // defpackage.a6x
    public final void I4(Function1 function1) {
        this.d.I4(function1);
    }

    @Override // defpackage.hxa
    public final void K2(Function0 function0) {
        this.c.K2(function0);
    }
}

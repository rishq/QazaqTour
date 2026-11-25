package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class prt implements p73 {
    public final oit b;
    public final int c;
    public final List d;
    public final rc0 e;
    public final Map f;
    public final Map g;
    public final Map h;
    public final List i;
    public final Map j;
    public final Map k;
    public final Map l;
    public final Map m;
    public final boolean n;
    public final v2y o;
    public final v2y p;
    public final v2y q;

    public prt(oit oitVar, int i, List list, rc0 rc0Var, Map map, Map map2, Map map3, List list2, Map map4, Map map5, Map map6, Map map7, boolean z) {
        list.getClass();
        map.getClass();
        map3.getClass();
        list2.getClass();
        map4.getClass();
        map5.getClass();
        map6.getClass();
        map7.getClass();
        this.b = oitVar;
        this.c = i;
        this.d = list;
        this.e = rc0Var;
        this.f = map;
        this.g = map2;
        this.h = map3;
        this.i = list2;
        this.j = map4;
        this.k = map5;
        this.l = map6;
        this.m = map7;
        this.n = z;
        final byte b = 0;
        this.o = myh.b(new Function0(this) { // from class: ort
            public final /* synthetic */ prt c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                tnp tnpVar;
                byte b2 = b;
                prt prtVar = this.c;
                switch (b2) {
                    case 0:
                        tfg tfgVarC0 = isg.c0(prtVar.f.keySet());
                        Set<ljz> set = prtVar.b.k;
                        ArrayList arrayList = new ArrayList(jz4.q(10, set));
                        for (ljz ljzVar : set) {
                            arrayList.add(new jl4(ljzVar.b, ljzVar.c));
                        }
                        return new rqt(tfgVarC0, isg.c0(arrayList));
                    case 1:
                        return new pht(isg.c0(xe9.getEntries()), prtVar.b.p);
                    default:
                        Map map8 = prtVar.k;
                        oit oitVar2 = prtVar.b;
                        tfg tfgVarC1 = isg.c0(map8.keySet());
                        tfg tfgVarC2 = isg.c0(prtVar.l.keySet());
                        List listB0 = CollectionsKt.B0(ujk.o(prtVar.m), new y0o((byte) 12));
                        ArrayList arrayList2 = new ArrayList(jz4.q(10, listB0));
                        Iterator it = listB0.iterator();
                        while (true) {
                            bpy bpyVar = null;
                            if (!it.hasNext()) {
                                tfg tfgVarC3 = isg.c0(arrayList2);
                                Set set2 = oitVar2.m;
                                ArrayList arrayList3 = new ArrayList(jz4.q(10, set2));
                                Iterator it2 = set2.iterator();
                                while (it2.hasNext()) {
                                    arrayList3.add(new jl4(((nnp) it2.next()).a(), null));
                                }
                                bgg bggVarD0 = isg.d0(arrayList3);
                                Set set3 = oitVar2.n;
                                ArrayList arrayList4 = new ArrayList(jz4.q(10, set3));
                                Iterator it3 = set3.iterator();
                                while (it3.hasNext()) {
                                    arrayList4.add(new jl4(((pnp) it3.next()).a(), null));
                                }
                                bgg bggVarD1 = isg.d0(arrayList4);
                                qnp qnpVar = oitVar2.o;
                                if (qnpVar != null) {
                                    String str = qnpVar.c;
                                    eng engVar = new eng(qnpVar.d, rr4.l("Parking Condition: ", str));
                                    apy apyVarF = dpy.f(str);
                                    snp.a.getClass();
                                    Integer numC = onp.c(qnpVar);
                                    tnpVar = new tnp(engVar, apyVarF, numC != null ? new bpy(numC.intValue()) : null);
                                } else {
                                    tnpVar = null;
                                }
                                return new wnt(tfgVarC1, bggVarD0, tfgVarC2, bggVarD1, tfgVarC3, tnpVar);
                            }
                            Pair pair = (Pair) it.next();
                            gng gngVar = (gng) pair.b;
                            qnp qnpVar2 = (qnp) pair.c;
                            apy apyVarF2 = dpy.f(qnpVar2.c);
                            snp.a.getClass();
                            Integer numC2 = onp.c(qnpVar2);
                            if (numC2 != null) {
                                bpyVar = new bpy(numC2.intValue());
                            }
                            arrayList2.add(new tnp(gngVar, apyVarF2, bpyVar));
                        }
                        break;
                }
            }
        });
        final byte b2 = 1;
        this.p = myh.b(new Function0(this) { // from class: ort
            public final /* synthetic */ prt c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                tnp tnpVar;
                byte b3 = b2;
                prt prtVar = this.c;
                switch (b3) {
                    case 0:
                        tfg tfgVarC0 = isg.c0(prtVar.f.keySet());
                        Set<ljz> set = prtVar.b.k;
                        ArrayList arrayList = new ArrayList(jz4.q(10, set));
                        for (ljz ljzVar : set) {
                            arrayList.add(new jl4(ljzVar.b, ljzVar.c));
                        }
                        return new rqt(tfgVarC0, isg.c0(arrayList));
                    case 1:
                        return new pht(isg.c0(xe9.getEntries()), prtVar.b.p);
                    default:
                        Map map8 = prtVar.k;
                        oit oitVar2 = prtVar.b;
                        tfg tfgVarC1 = isg.c0(map8.keySet());
                        tfg tfgVarC2 = isg.c0(prtVar.l.keySet());
                        List listB0 = CollectionsKt.B0(ujk.o(prtVar.m), new y0o((byte) 12));
                        ArrayList arrayList2 = new ArrayList(jz4.q(10, listB0));
                        Iterator it = listB0.iterator();
                        while (true) {
                            bpy bpyVar = null;
                            if (!it.hasNext()) {
                                tfg tfgVarC3 = isg.c0(arrayList2);
                                Set set2 = oitVar2.m;
                                ArrayList arrayList3 = new ArrayList(jz4.q(10, set2));
                                Iterator it2 = set2.iterator();
                                while (it2.hasNext()) {
                                    arrayList3.add(new jl4(((nnp) it2.next()).a(), null));
                                }
                                bgg bggVarD0 = isg.d0(arrayList3);
                                Set set3 = oitVar2.n;
                                ArrayList arrayList4 = new ArrayList(jz4.q(10, set3));
                                Iterator it3 = set3.iterator();
                                while (it3.hasNext()) {
                                    arrayList4.add(new jl4(((pnp) it3.next()).a(), null));
                                }
                                bgg bggVarD1 = isg.d0(arrayList4);
                                qnp qnpVar = oitVar2.o;
                                if (qnpVar != null) {
                                    String str = qnpVar.c;
                                    eng engVar = new eng(qnpVar.d, rr4.l("Parking Condition: ", str));
                                    apy apyVarF = dpy.f(str);
                                    snp.a.getClass();
                                    Integer numC = onp.c(qnpVar);
                                    tnpVar = new tnp(engVar, apyVarF, numC != null ? new bpy(numC.intValue()) : null);
                                } else {
                                    tnpVar = null;
                                }
                                return new wnt(tfgVarC1, bggVarD0, tfgVarC2, bggVarD1, tfgVarC3, tnpVar);
                            }
                            Pair pair = (Pair) it.next();
                            gng gngVar = (gng) pair.b;
                            qnp qnpVar2 = (qnp) pair.c;
                            apy apyVarF2 = dpy.f(qnpVar2.c);
                            snp.a.getClass();
                            Integer numC2 = onp.c(qnpVar2);
                            if (numC2 != null) {
                                bpyVar = new bpy(numC2.intValue());
                            }
                            arrayList2.add(new tnp(gngVar, apyVarF2, bpyVar));
                        }
                        break;
                }
            }
        });
        final byte b3 = 2;
        this.q = myh.b(new Function0(this) { // from class: ort
            public final /* synthetic */ prt c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                tnp tnpVar;
                byte b4 = b3;
                prt prtVar = this.c;
                switch (b4) {
                    case 0:
                        tfg tfgVarC0 = isg.c0(prtVar.f.keySet());
                        Set<ljz> set = prtVar.b.k;
                        ArrayList arrayList = new ArrayList(jz4.q(10, set));
                        for (ljz ljzVar : set) {
                            arrayList.add(new jl4(ljzVar.b, ljzVar.c));
                        }
                        return new rqt(tfgVarC0, isg.c0(arrayList));
                    case 1:
                        return new pht(isg.c0(xe9.getEntries()), prtVar.b.p);
                    default:
                        Map map8 = prtVar.k;
                        oit oitVar2 = prtVar.b;
                        tfg tfgVarC1 = isg.c0(map8.keySet());
                        tfg tfgVarC2 = isg.c0(prtVar.l.keySet());
                        List listB0 = CollectionsKt.B0(ujk.o(prtVar.m), new y0o((byte) 12));
                        ArrayList arrayList2 = new ArrayList(jz4.q(10, listB0));
                        Iterator it = listB0.iterator();
                        while (true) {
                            bpy bpyVar = null;
                            if (!it.hasNext()) {
                                tfg tfgVarC3 = isg.c0(arrayList2);
                                Set set2 = oitVar2.m;
                                ArrayList arrayList3 = new ArrayList(jz4.q(10, set2));
                                Iterator it2 = set2.iterator();
                                while (it2.hasNext()) {
                                    arrayList3.add(new jl4(((nnp) it2.next()).a(), null));
                                }
                                bgg bggVarD0 = isg.d0(arrayList3);
                                Set set3 = oitVar2.n;
                                ArrayList arrayList4 = new ArrayList(jz4.q(10, set3));
                                Iterator it3 = set3.iterator();
                                while (it3.hasNext()) {
                                    arrayList4.add(new jl4(((pnp) it3.next()).a(), null));
                                }
                                bgg bggVarD1 = isg.d0(arrayList4);
                                qnp qnpVar = oitVar2.o;
                                if (qnpVar != null) {
                                    String str = qnpVar.c;
                                    eng engVar = new eng(qnpVar.d, rr4.l("Parking Condition: ", str));
                                    apy apyVarF = dpy.f(str);
                                    snp.a.getClass();
                                    Integer numC = onp.c(qnpVar);
                                    tnpVar = new tnp(engVar, apyVarF, numC != null ? new bpy(numC.intValue()) : null);
                                } else {
                                    tnpVar = null;
                                }
                                return new wnt(tfgVarC1, bggVarD0, tfgVarC2, bggVarD1, tfgVarC3, tnpVar);
                            }
                            Pair pair = (Pair) it.next();
                            gng gngVar = (gng) pair.b;
                            qnp qnpVar2 = (qnp) pair.c;
                            apy apyVarF2 = dpy.f(qnpVar2.c);
                            snp.a.getClass();
                            Integer numC2 = onp.c(qnpVar2);
                            if (numC2 != null) {
                                bpyVar = new bpy(numC2.intValue());
                            }
                            arrayList2.add(new tnp(gngVar, apyVarF2, bpyVar));
                        }
                        break;
                }
            }
        });
    }

    public static prt c(prt prtVar, oit oitVar, ArrayList arrayList, rc0 rc0Var, LinkedHashMap linkedHashMap, LinkedHashMap linkedHashMap2, List list, LinkedHashMap linkedHashMap3, LinkedHashMap linkedHashMap4, LinkedHashMap linkedHashMap5, LinkedHashMap linkedHashMap6, boolean z, int i) {
        oit oitVar2 = (i & 1) != 0 ? prtVar.b : oitVar;
        prtVar.getClass();
        int i2 = (i & 4) != 0 ? prtVar.c : 0;
        List list2 = (i & 8) != 0 ? prtVar.d : arrayList;
        rc0 rc0Var2 = (i & 16) != 0 ? prtVar.e : rc0Var;
        prtVar.getClass();
        Map map = (i & 64) != 0 ? prtVar.f : linkedHashMap;
        Map map2 = prtVar.g;
        Map map3 = (i & 256) != 0 ? prtVar.h : linkedHashMap2;
        List list3 = (i & 512) != 0 ? prtVar.i : list;
        Map map4 = (i & 1024) != 0 ? prtVar.j : linkedHashMap3;
        Map map5 = (i & 2048) != 0 ? prtVar.k : linkedHashMap4;
        Map map6 = (i & 4096) != 0 ? prtVar.l : linkedHashMap5;
        Map map7 = (i & 8192) != 0 ? prtVar.m : linkedHashMap6;
        boolean z2 = (i & 16384) != 0 ? prtVar.n : z;
        prtVar.getClass();
        list2.getClass();
        map.getClass();
        map3.getClass();
        list3.getClass();
        map4.getClass();
        map5.getClass();
        map6.getClass();
        map7.getClass();
        return new prt(oitVar2, i2, list2, rc0Var2, map, map2, map3, list3, map4, map5, map6, map7, z2);
    }

    public final boolean d() {
        oit oitVar = this.b;
        Integer num = oitVar.c;
        rc0 rc0Var = this.e;
        if (!Intrinsics.f(num, rc0Var.j) || !Intrinsics.f(oitVar.d, rc0Var.m) || !Intrinsics.f(oitVar.f, rc0Var.n)) {
            return true;
        }
        qt qtVar = oitVar.g;
        String str = qtVar != null ? qtVar.a : null;
        qt qtVar2 = rc0Var.o;
        if (!Intrinsics.f(str, qtVar2 != null ? qtVar2.a : null)) {
            return true;
        }
        String str2 = oitVar.e;
        if (str2 == null) {
            str2 = "";
        }
        String str3 = rc0Var.h;
        return (str2.equals(str3 != null ? str3 : "") && Intrinsics.f(oitVar.k, rc0Var.i) && oitVar.p == rc0Var.k && Intrinsics.f(oitVar.b(), rc0Var.l)) ? false : true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof prt)) {
            return false;
        }
        prt prtVar = (prt) obj;
        return this.b.equals(prtVar.b) && this.c == prtVar.c && Intrinsics.f(this.d, prtVar.d) && this.e.equals(prtVar.e) && Intrinsics.f(this.f, prtVar.f) && this.g.equals(prtVar.g) && Intrinsics.f(this.h, prtVar.h) && Intrinsics.f(this.i, prtVar.i) && Intrinsics.f(this.j, prtVar.j) && Intrinsics.f(this.k, prtVar.k) && Intrinsics.f(this.l, prtVar.l) && Intrinsics.f(this.m, prtVar.m) && this.n == prtVar.n;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.n) + yjx.a(yjx.a(yjx.a(yjx.a(fbu.b(yjx.a(yjx.a(yjx.a(jg3.b((this.e.hashCode() + fbu.b(d6e.a(this.c, jg3.b(this.b.hashCode() * 31, 31, false), 31), 31, this.d)) * 31, 31, false), 31, this.f), 31, this.g), 31, this.h), 31, this.i), 31, this.j), 31, this.k), 31, this.l), 31, this.m);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ReviewViewState(reviewFlowData=");
        sb.append(this.b);
        sb.append(", shouldShowInitialAnimation=false, currentPosition=");
        sb.append(this.c);
        sb.append(", steps=");
        sb.append(this.d);
        sb.append(", analyticsData=");
        sb.append(this.e);
        sb.append(", hasBeenConfigured=false, chipsPropsToTrailCondition=");
        sb.append(this.f);
        sb.append(", inputGroupToDifficulty=");
        sb.append(this.g);
        sb.append(", difficultiesToChipProps=");
        sb.append(this.h);
        sb.append(", selectedDifficultyReasonChips=");
        sb.append(this.i);
        sb.append(", chipPropsToDifficultyReasonUids=");
        sb.append(this.j);
        sb.append(", chipsPropsToParkingAccess=");
        sb.append(this.k);
        sb.append(", chipsPropsToParkingCost=");
        sb.append(this.l);
        sb.append(", inputGroupToParkingLotSize=");
        sb.append(this.m);
        sb.append(", showCloseDialog=");
        return u.m(")", sb, this.n);
    }
}

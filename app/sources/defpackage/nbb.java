package defpackage;

import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.model.filter.Filter;
import com.qazaqtour.model.filter.FilterKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class nbb extends bl20 implements uab {
    public final eab c;
    public final g1d d;
    public final k1d e;
    public final mpd f;
    public final p9b g;
    public final wbb h;
    public final tab i;
    public final mq50 j;
    public final io6 k;
    public final ibb l;
    public List m;
    public Filter n;
    public Filter o;
    public Filter p;
    public final e6x q;
    public final g1s r;
    public Float s;
    public final m4w t;
    public final e1s u;
    public int v;
    public y1x w;
    public boolean x;

    public nbb(eab eabVar, g1d g1dVar, k1d k1dVar, mpd mpdVar, p9b p9bVar, wbb wbbVar, tab tabVar, mq50 mq50Var, io6 io6Var) {
        eabVar.getClass();
        g1dVar.getClass();
        k1dVar.getClass();
        wbbVar.getClass();
        io6Var.getClass();
        this.c = eabVar;
        this.d = g1dVar;
        this.e = k1dVar;
        this.f = mpdVar;
        this.g = p9bVar;
        this.h = wbbVar;
        this.i = tabVar;
        this.j = mq50Var;
        this.k = io6Var;
        this.l = g1dVar == g1d.ALL ? ibb.Full : ibb.Mini;
        this.m = y9a.b;
        this.n = new Filter(null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, 33554431, null);
        this.o = new Filter(null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, 33554431, null);
        this.p = new Filter(null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, 33554431, null);
        e6x e6xVarO = al6.O(obb.d);
        this.q = e6xVarO;
        this.r = oo3.s(e6xVarO);
        m4w m4wVarC = cn1.c(0, 1, null, 5);
        this.t = m4wVarC;
        this.u = oo3.r(m4wVarC);
        ln1.f0(a930.G(this), io6Var, null, new vc1(this, null, (byte) 3), 2);
    }

    @Override // defpackage.uab
    public final void A1() {
        E6(aab.SwipeDown);
    }

    @Override // defpackage.uab
    public final void B3() {
        ln1.f0(a930.G(this), this.k, null, new t36(this, null, (byte) 26), 2);
    }

    @Override // defpackage.uab
    public final void B5() {
        bab babVar;
        switch (jbb.a[this.d.ordinal()]) {
            case 1:
                babVar = bab.AllFilters;
                break;
            case 2:
                babVar = bab.Difficulty;
                break;
            case 3:
                babVar = bab.Length;
                break;
            case 4:
                babVar = bab.ElevationGain;
                break;
            case 5:
                babVar = bab.Activity;
                break;
            case 6:
                babVar = bab.Features;
                break;
            default:
                babVar = bab.AllFilters;
                break;
        }
        eab eabVar = this.c;
        oab oabVar = new oab(eabVar, babVar);
        tab tabVar = this.i;
        tabVar.K(oabVar);
        tabVar.K(new nab(eabVar, babVar));
    }

    /* JADX WARN: Code duplicated, block: B:100:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:103:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:105:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:106:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:110:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:112:0x0319  */
    /* JADX WARN: Code duplicated, block: B:114:0x035d  */
    /* JADX WARN: Code duplicated, block: B:116:0x036a  */
    /* JADX WARN: Code duplicated, block: B:118:0x0374  */
    /* JADX WARN: Code duplicated, block: B:121:0x0390  */
    /* JADX WARN: Code duplicated, block: B:123:0x03bc  */
    /* JADX WARN: Code duplicated, block: B:125:0x03bf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:126:0x03c1  */
    /* JADX WARN: Code duplicated, block: B:127:0x03c4  */
    /* JADX WARN: Code duplicated, block: B:129:0x03cf  */
    /* JADX WARN: Code duplicated, block: B:130:0x03d8  */
    /* JADX WARN: Code duplicated, block: B:133:0x03f1  */
    /* JADX WARN: Code duplicated, block: B:135:0x03ff  */
    /* JADX WARN: Code duplicated, block: B:139:0x041d  */
    /* JADX WARN: Code duplicated, block: B:141:0x0420  */
    /* JADX WARN: Code duplicated, block: B:142:0x0426  */
    /* JADX WARN: Code duplicated, block: B:143:0x042f  */
    /* JADX WARN: Code duplicated, block: B:146:0x0443  */
    /* JADX WARN: Code duplicated, block: B:147:0x0445  */
    /* JADX WARN: Code duplicated, block: B:149:0x044d  */
    /* JADX WARN: Code duplicated, block: B:150:0x0453  */
    /* JADX WARN: Code duplicated, block: B:158:0x0238 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x023c  */
    /* JADX WARN: Code duplicated, block: B:67:0x023f  */
    /* JADX WARN: Code duplicated, block: B:69:0x024c  */
    /* JADX WARN: Code duplicated, block: B:70:0x0250  */
    /* JADX WARN: Code duplicated, block: B:72:0x0253  */
    /* JADX WARN: Code duplicated, block: B:73:0x025a  */
    /* JADX WARN: Code duplicated, block: B:75:0x025d  */
    /* JADX WARN: Code duplicated, block: B:76:0x0266  */
    /* JADX WARN: Code duplicated, block: B:79:0x0284  */
    /* JADX WARN: Code duplicated, block: B:7:0x0043  */
    /* JADX WARN: Code duplicated, block: B:80:0x028b  */
    /* JADX WARN: Code duplicated, block: B:83:0x0292  */
    /* JADX WARN: Code duplicated, block: B:84:0x0296  */
    /* JADX WARN: Code duplicated, block: B:86:0x0299  */
    /* JADX WARN: Code duplicated, block: B:87:0x029c  */
    /* JADX WARN: Code duplicated, block: B:89:0x029f  */
    /* JADX WARN: Code duplicated, block: B:92:0x02af  */
    /* JADX WARN: Code duplicated, block: B:93:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:95:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:96:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:99:0x02be  */
    public final void B6() {
        Iterator it;
        Iterable iterableC;
        int i;
        Iterable iterableC2;
        qzc qzcVarH;
        int i2;
        int i3;
        ArrayList arrayList;
        int i4;
        bpy bpyVar;
        Integer numValueOf;
        Object fabVar;
        String strB;
        int[] iArr;
        int i5;
        x8g x8gVar;
        x8g x8gVar2;
        g1d g1dVarI;
        String strB2;
        ufx ufxVar;
        int iR;
        int i6;
        Object objFirstOrNull;
        fyr fyrVar;
        hyr hyrVar;
        iab iabVar;
        Object objFirstOrNull2;
        sj9 sj9Var;
        Integer numValueOf2;
        Integer numValueOf3;
        Integer numValueOf4;
        float f;
        float f2;
        sj9 sj9Var2;
        int iD;
        int i7;
        int i8;
        int i9;
        e6x e6xVar = this.q;
        obb obbVar = (obb) e6xVar.getValue();
        List list = this.m;
        Filter filter = this.n;
        int i10 = this.v;
        list.getClass();
        filter.getClass();
        List listB0 = CollectionsKt.B0(list, new ms7((byte) 12));
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = listB0.iterator();
        while (it2.hasNext()) {
            kw2 kw2Var = (kw2) it2.next();
            Map map = rbb.a;
            if (kw2Var == null) {
                it = it2;
                qzcVarH = kw2Var.h();
                i2 = kw2Var.b;
                switch (qbb.a[qzcVarH.ordinal()]) {
                    case 1:
                    case 2:
                        i3 = 1;
                        List<vzc> list2 = kw2Var.d;
                        arrayList = new ArrayList(jz4.q(10, list2));
                        for (vzc vzcVar : list2) {
                            String strB3 = vzcVar.b();
                            bpy bpyVar2 = new bpy(vzcVar.a());
                            boolean zC = vzcVar.c(filter);
                            g1d g1dVarI2 = kw2Var.i();
                            strB = vzcVar.b();
                            iArr = qbb.b;
                            i5 = iArr[g1dVarI2.ordinal()];
                            if (i5 != i3) {
                                x8gVar = (x8g) rbb.c.get(strB);
                            } else if (i5 != 3) {
                                if (i5 != 4) {
                                    x8gVar2 = null;
                                } else {
                                    x8gVar = (x8g) rbb.d.get(strB);
                                }
                                g1dVarI = kw2Var.i();
                                strB2 = vzcVar.b();
                                if (iArr[g1dVarI.ordinal()] == 4) {
                                    ufxVar = (ufx) rbb.e.get(strB2);
                                } else {
                                    ufxVar = null;
                                }
                                arrayList.add(new hl4(strB3, bpyVar2, zC, x8gVar2, ufxVar));
                                i3 = 1;
                            } else {
                                x8gVar = (x8g) rbb.b.get(strB);
                            }
                            x8gVar2 = x8gVar;
                            g1dVarI = kw2Var.i();
                            strB2 = vzcVar.b();
                            if (iArr[g1dVarI.ordinal()] == 4) {
                                ufxVar = (ufx) rbb.e.get(strB2);
                            } else {
                                ufxVar = null;
                            }
                            arrayList.add(new hl4(strB3, bpyVar2, zC, x8gVar2, ufxVar));
                            i3 = 1;
                        }
                        i4 = qbb.b[kw2Var.i().ordinal()];
                        if (i4 != 1) {
                            bpyVar = new bpy(R.string.explore_filter_features_title);
                        } else if (i4 != 2) {
                            bpyVar = new bpy(i2);
                        } else {
                            bpyVar = new bpy(R.string.explore_filter_visitation_title);
                        }
                        String strD = rbb.d(kw2Var);
                        if (!kw2Var.f()) {
                            numValueOf = null;
                        } else if (kw2Var.i() == g1d.ACTIVITY) {
                            numValueOf = 7;
                        } else {
                            numValueOf = Integer.valueOf(kw2Var.g());
                        }
                        fabVar = new fab(strD, bpyVar, arrayList, numValueOf);
                        iterableC = iz4.k(fabVar);
                        break;
                    case 3:
                        gxr gxrVar = (gxr) kw2Var;
                        String strD2 = rbb.d(gxrVar);
                        bpy bpyVar3 = new bpy(gxrVar.b);
                        uoy uoyVarA = rbb.a(gxrVar, gxrVar.s(), gxrVar.o(), gxrVar.w());
                        or4 or4Var = new or4(gxrVar.u(), gxrVar.q());
                        or4 or4Var2 = new or4(0.0f, gxrVar.r());
                        iR = gxrVar.r() - 1;
                        if (iR < 0) {
                            i6 = 0;
                        } else {
                            i6 = iR;
                        }
                        fabVar = new gab(strD2, bpyVar3, uoyVarA, or4Var, or4Var2, i6);
                        iterableC = iz4.k(fabVar);
                        break;
                    case 4:
                        objFirstOrNull = CollectionsKt.firstOrNull(kw2Var.d);
                        if (objFirstOrNull instanceof fyr) {
                            fyrVar = (fyr) objFirstOrNull;
                        } else {
                            fyrVar = null;
                        }
                        if (fyrVar != null) {
                            hyrVar = hyr.Any;
                        } else {
                            hyrVar = hyr.Any;
                        }
                        int size = hyr.getEntries().size();
                        iabVar = new iab(rbb.d(kw2Var), new bpy(R.string.explore_filter_community_rating_title), null, rbb.c(hyrVar), hyrVar.ordinal(), new or4(0.0f, size - 1), size - 2, i10, 132);
                        fabVar = iabVar;
                        iterableC = iz4.k(fabVar);
                        break;
                    case 5:
                        rj9 rj9Var = (rj9) kw2Var;
                        objFirstOrNull2 = CollectionsKt.firstOrNull(kw2Var.d);
                        if (objFirstOrNull2 instanceof sj9) {
                            sj9Var = (sj9) objFirstOrNull2;
                        } else {
                            sj9Var = null;
                        }
                        if (sj9Var != null) {
                            numValueOf2 = Integer.valueOf(sj9Var.d);
                        } else {
                            numValueOf2 = null;
                        }
                        if (sj9Var != null) {
                            numValueOf3 = Integer.valueOf(sj9Var.d());
                        } else {
                            numValueOf3 = null;
                        }
                        boolean zF = Intrinsics.f(numValueOf2, numValueOf3);
                        String strD3 = rbb.d(kw2Var);
                        bpy bpyVar4 = new bpy(i2);
                        bpy bpyVar5 = new bpy(R.string.explore_filter_distance_away_subtitle);
                        boolean z = rj9Var.g;
                        if (sj9Var != null) {
                            numValueOf4 = Integer.valueOf(sj9Var.d);
                        } else {
                            numValueOf4 = null;
                        }
                        cpy cpyVarB = rbb.b(z, numValueOf4, zF);
                        if (sj9Var != null) {
                            f = sj9Var.d;
                        } else {
                            f = 0.0f;
                        }
                        if (sj9Var != null) {
                            f2 = 1.0f;
                        } else {
                            f2 = 0.0f;
                        }
                        if (sj9Var != null) {
                        }
                        sj9Var2 = sj9Var;
                        float f3 = f;
                        or4 or4Var3 = new or4(f2, fD);
                        if (sj9Var2 != null) {
                            iD = sj9Var2.d();
                        } else {
                            iD = 0;
                        }
                        if (sj9Var2 != null) {
                            i7 = 1;
                        } else {
                            i7 = 0;
                        }
                        i8 = (iD - i7) - 1;
                        if (i8 < 0) {
                            i9 = 0;
                        } else {
                            i9 = i8;
                        }
                        iabVar = new iab(strD3, bpyVar4, bpyVar5, cpyVarB, f3, or4Var3, i9, i10, 384);
                        fabVar = iabVar;
                        iterableC = iz4.k(fabVar);
                        break;
                    case 6:
                    case 7:
                        fabVar = null;
                        iterableC = iz4.k(fabVar);
                        break;
                    default:
                        k530.a();
                        return;
                }
            } else if (kw2Var instanceof tpx) {
                tpx tpxVar = (tpx) kw2Var;
                List list3 = tpxVar.d;
                ArrayList<vzc> arrayList3 = new ArrayList();
                for (Object obj : list3) {
                    vzc vzcVar2 = (vzc) obj;
                    if (Intrinsics.f(vzcVar2.b(), Filter.SuitabilityType.Dogs.getId()) || Intrinsics.f(vzcVar2.b(), Filter.SuitabilityType.Kids.getId())) {
                        arrayList3.add(obj);
                    }
                }
                String strD4 = rbb.d(tpxVar);
                ArrayList arrayList4 = new ArrayList(jz4.q(10, arrayList3));
                for (vzc vzcVar3 : arrayList3) {
                    arrayList4.add(new jab(d6e.B(strD4, "_", vzcVar3.b()), new bpy(vzcVar3.a()), vzcVar3.c(filter)));
                }
                List list4 = tpxVar.d;
                ArrayList<vzc> arrayList5 = new ArrayList();
                for (Object obj2 : list4) {
                    vzc vzcVar4 = (vzc) obj2;
                    if (!Intrinsics.f(vzcVar4.b(), Filter.SuitabilityType.Dogs.getId()) && !Intrinsics.f(vzcVar4.b(), Filter.SuitabilityType.Kids.getId())) {
                        arrayList5.add(obj2);
                    }
                }
                if (arrayList5.isEmpty()) {
                    iterableC2 = y9a.b;
                } else {
                    String strConcat = rbb.d(tpxVar).concat("_accessibility");
                    bpy bpyVar6 = new bpy(R.string.explore_filter_accessibility_title);
                    ArrayList arrayList6 = new ArrayList(jz4.q(10, arrayList5));
                    for (vzc vzcVar5 : arrayList5) {
                        arrayList6.add(new hl4(vzcVar5.b(), new bpy(vzcVar5.a()), vzcVar5.c(filter), null, null));
                    }
                    iterableC2 = a.c(new fab(strConcat, bpyVar6, arrayList6, null));
                }
                iterableC = CollectionsKt.s0(arrayList4, iterableC2);
                it = it2;
            } else if (kw2Var instanceof aku) {
                aku akuVar = (aku) kw2Var;
                String strD5 = rbb.d(akuVar);
                bpy bpyVar7 = new bpy(R.string.explore_filter_my_trails_title);
                vei veiVarE = rbb.e(akuVar);
                ArrayList arrayList7 = new ArrayList(jz4.q(10, veiVarE));
                ListIterator listIterator = veiVarE.listIterator(0);
                while (true) {
                    uei ueiVar = (uei) listIterator;
                    if (!ueiVar.hasNext()) {
                        it = it2;
                        iterableC = a.c(new hab(strD5, bpyVar7, arrayList7));
                        break;
                    }
                    Pair pair = (Pair) ueiVar.next();
                    cpy cpyVar = (cpy) pair.b;
                    List list5 = (List) pair.c;
                    vei veiVarB = a.b();
                    veiVarB.add(new bpy(R.string.explore_filter_segment_all));
                    List list6 = list5;
                    Iterator it3 = list6.iterator();
                    while (it3.hasNext()) {
                        veiVarB.add(new bpy(((vzc) it3.next()).a()));
                        it2 = it2;
                    }
                    Iterator it4 = it2;
                    vei veiVarA = a.a(veiVarB);
                    Iterator it5 = list6.iterator();
                    int i11 = 0;
                    while (true) {
                        if (!it5.hasNext()) {
                            i = 0;
                            break;
                        }
                        Object next = it5.next();
                        i = i11 + 1;
                        if (i11 < 0) {
                            iz4.p();
                            throw null;
                        }
                        if (((vzc) next).c(filter)) {
                            break;
                        } else {
                            i11 = i;
                        }
                    }
                    arrayList7.add(new rdv(cpyVar, veiVarA, i));
                    it2 = it4;
                }
            } else {
                it = it2;
                qzcVarH = kw2Var.h();
                i2 = kw2Var.b;
                switch (qbb.a[qzcVarH.ordinal()]) {
                    case 1:
                    case 2:
                        i3 = 1;
                        List<vzc> list7 = kw2Var.d;
                        arrayList = new ArrayList(jz4.q(10, list7));
                        while (r3.hasNext()) {
                            String strB4 = vzcVar.b();
                            bpy bpyVar8 = new bpy(vzcVar.a());
                            boolean zC2 = vzcVar.c(filter);
                            g1d g1dVarI3 = kw2Var.i();
                            strB = vzcVar.b();
                            iArr = qbb.b;
                            i5 = iArr[g1dVarI3.ordinal()];
                            if (i5 != i3) {
                                x8gVar = (x8g) rbb.c.get(strB);
                            } else if (i5 != 3) {
                                if (i5 != 4) {
                                    x8gVar2 = null;
                                } else {
                                    x8gVar = (x8g) rbb.d.get(strB);
                                }
                                g1dVarI = kw2Var.i();
                                strB2 = vzcVar.b();
                                if (iArr[g1dVarI.ordinal()] == 4) {
                                    ufxVar = (ufx) rbb.e.get(strB2);
                                } else {
                                    ufxVar = null;
                                }
                                arrayList.add(new hl4(strB4, bpyVar8, zC2, x8gVar2, ufxVar));
                                i3 = 1;
                            } else {
                                x8gVar = (x8g) rbb.b.get(strB);
                            }
                            x8gVar2 = x8gVar;
                            g1dVarI = kw2Var.i();
                            strB2 = vzcVar.b();
                            if (iArr[g1dVarI.ordinal()] == 4) {
                                ufxVar = (ufx) rbb.e.get(strB2);
                            } else {
                                ufxVar = null;
                            }
                            arrayList.add(new hl4(strB4, bpyVar8, zC2, x8gVar2, ufxVar));
                            i3 = 1;
                        }
                        i4 = qbb.b[kw2Var.i().ordinal()];
                        if (i4 != 1) {
                            bpyVar = new bpy(R.string.explore_filter_features_title);
                        } else if (i4 != 2) {
                            bpyVar = new bpy(i2);
                        } else {
                            bpyVar = new bpy(R.string.explore_filter_visitation_title);
                        }
                        String strD6 = rbb.d(kw2Var);
                        if (!kw2Var.f()) {
                            numValueOf = null;
                        } else if (kw2Var.i() == g1d.ACTIVITY) {
                            numValueOf = 7;
                        } else {
                            numValueOf = Integer.valueOf(kw2Var.g());
                        }
                        fabVar = new fab(strD6, bpyVar, arrayList, numValueOf);
                        iterableC = iz4.k(fabVar);
                        break;
                    case 3:
                        gxr gxrVar2 = (gxr) kw2Var;
                        String strD7 = rbb.d(gxrVar2);
                        bpy bpyVar9 = new bpy(gxrVar2.b);
                        uoy uoyVarA2 = rbb.a(gxrVar2, gxrVar2.s(), gxrVar2.o(), gxrVar2.w());
                        or4 or4Var4 = new or4(gxrVar2.u(), gxrVar2.q());
                        or4 or4Var5 = new or4(0.0f, gxrVar2.r());
                        iR = gxrVar2.r() - 1;
                        if (iR < 0) {
                            i6 = 0;
                        } else {
                            i6 = iR;
                        }
                        fabVar = new gab(strD7, bpyVar9, uoyVarA2, or4Var4, or4Var5, i6);
                        iterableC = iz4.k(fabVar);
                        break;
                    case 4:
                        objFirstOrNull = CollectionsKt.firstOrNull(kw2Var.d);
                        if (objFirstOrNull instanceof fyr) {
                            fyrVar = (fyr) objFirstOrNull;
                        } else {
                            fyrVar = null;
                        }
                        if (fyrVar != null || (hyrVar = fyrVar.c) == null) {
                            hyrVar = hyr.Any;
                        }
                        int size2 = hyr.getEntries().size();
                        iabVar = new iab(rbb.d(kw2Var), new bpy(R.string.explore_filter_community_rating_title), null, rbb.c(hyrVar), hyrVar.ordinal(), new or4(0.0f, size2 - 1), size2 - 2, i10, 132);
                        fabVar = iabVar;
                        iterableC = iz4.k(fabVar);
                        break;
                    case 5:
                        rj9 rj9Var2 = (rj9) kw2Var;
                        objFirstOrNull2 = CollectionsKt.firstOrNull(kw2Var.d);
                        if (objFirstOrNull2 instanceof sj9) {
                            sj9Var = (sj9) objFirstOrNull2;
                        } else {
                            sj9Var = null;
                        }
                        if (sj9Var != null) {
                            numValueOf2 = Integer.valueOf(sj9Var.d);
                        } else {
                            numValueOf2 = null;
                        }
                        if (sj9Var != null) {
                            numValueOf3 = Integer.valueOf(sj9Var.d());
                        } else {
                            numValueOf3 = null;
                        }
                        boolean zF2 = Intrinsics.f(numValueOf2, numValueOf3);
                        String strD8 = rbb.d(kw2Var);
                        bpy bpyVar10 = new bpy(i2);
                        bpy bpyVar11 = new bpy(R.string.explore_filter_distance_away_subtitle);
                        boolean z2 = rj9Var2.g;
                        if (sj9Var != null) {
                            numValueOf4 = Integer.valueOf(sj9Var.d);
                        } else {
                            numValueOf4 = null;
                        }
                        cpy cpyVarB2 = rbb.b(z2, numValueOf4, zF2);
                        if (sj9Var != null) {
                            f = sj9Var.d;
                        } else {
                            f = 0.0f;
                        }
                        if (sj9Var != null) {
                            f2 = 1.0f;
                        } else {
                            f2 = 0.0f;
                        }
                        float fD = sj9Var != null ? sj9Var.d() : 0.0f;
                        sj9Var2 = sj9Var;
                        float f4 = f;
                        or4 or4Var6 = new or4(f2, fD);
                        if (sj9Var2 != null) {
                            iD = sj9Var2.d();
                        } else {
                            iD = 0;
                        }
                        if (sj9Var2 != null) {
                            i7 = 1;
                        } else {
                            i7 = 0;
                        }
                        i8 = (iD - i7) - 1;
                        if (i8 < 0) {
                            i9 = 0;
                        } else {
                            i9 = i8;
                        }
                        iabVar = new iab(strD8, bpyVar10, bpyVar11, cpyVarB2, f4, or4Var6, i9, i10, 384);
                        fabVar = iabVar;
                        iterableC = iz4.k(fabVar);
                        break;
                    case 6:
                    case 7:
                        fabVar = null;
                        iterableC = iz4.k(fabVar);
                        break;
                    default:
                        k530.a();
                        return;
                }
            }
            oz4.w(arrayList2, iterableC);
            it2 = it;
        }
        obb obbVarA = obb.a(obbVar, isg.c0(arrayList2), null, !Intrinsics.f(this.n, this.p), 2);
        e6xVar.getClass();
        e6xVar.m(null, obbVarA);
    }

    public final void C6() {
        y1x y1xVar = this.w;
        Continuation continuation = null;
        if (y1xVar != null) {
            y1xVar.a(null);
        }
        this.w = ln1.f0(a930.G(this), this.k, null, new ia((Object) this, continuation, (byte) 20), 2);
    }

    @Override // defpackage.uab
    public final void D0(String str, pr4 pr4Var) {
        e6x e6xVar;
        Object value;
        obb obbVar;
        ArrayList arrayList;
        kw2 kw2VarD6 = D6(str);
        gxr gxrVar = kw2VarD6 instanceof gxr ? (gxr) kw2VarD6 : null;
        if (gxrVar == null) {
            return;
        }
        int iFloatValue = (int) ((Number) pr4Var.f()).floatValue();
        int iFloatValue2 = (int) ((Number) pr4Var.l()).floatValue();
        uoy uoyVarA = rbb.a(gxrVar, gxrVar.l(gxrVar.m(iFloatValue)), gxrVar.l(gxrVar.m(iFloatValue2)), iFloatValue2 >= gxrVar.r());
        do {
            e6xVar = this.q;
            value = e6xVar.getValue();
            obbVar = (obb) value;
            tfg tfgVar = obbVar.a;
            arrayList = new ArrayList(jz4.q(10, tfgVar));
            for (kab gabVar : tfgVar.b) {
                if (gabVar instanceof gab) {
                    gab gabVar2 = (gab) gabVar;
                    String str2 = gabVar2.a;
                    if (str2.equals(str)) {
                        gabVar = new gab(str2, gabVar2.b, uoyVarA, gabVar2.d, gabVar2.e, gabVar2.f);
                    }
                }
                arrayList.add(gabVar);
            }
        } while (!e6xVar.k(value, obb.a(obbVar, isg.c0(arrayList), null, false, 6)));
    }

    public final kw2 D6(String str) {
        Object obj;
        Object next;
        kw2 kw2Var;
        String lowerCase;
        Iterator it = this.m.iterator();
        do {
            obj = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            kw2Var = (kw2) next;
            lowerCase = kw2Var.i().name().toLowerCase(Locale.ROOT);
            lowerCase.getClass();
        } while (!(lowerCase + "_" + kw2Var.a).equals(str));
        kw2 kw2Var2 = (kw2) next;
        if (kw2Var2 != null) {
            return kw2Var2;
        }
        for (Object obj2 : this.m) {
            kw2 kw2Var3 = (kw2) obj2;
            String lowerCase2 = kw2Var3.i().name().toLowerCase(Locale.ROOT);
            lowerCase2.getClass();
            if (c.t(str, u.j(lowerCase2, "_", kw2Var3.a, "_"), false)) {
                obj = obj2;
                break;
            }
        }
        return (kw2) obj;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0061 A[LOOP:0: B:34:0x0061->B:50:?, LOOP_START] */
    /* JADX WARN: Code duplicated, block: B:37:0x0085  */
    /* JADX WARN: Code duplicated, block: B:39:0x008f  */
    /* JADX WARN: Code duplicated, block: B:41:0x009d  */
    /* JADX WARN: Code duplicated, block: B:43:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:54:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.uab
    public final void E2(String str, float f) {
        cpy cpyVar;
        cpy cpyVarB;
        e6x e6xVar;
        Object value;
        obb obbVar;
        ArrayList arrayList;
        obb obbVar2;
        ArrayList arrayList2;
        kab iabVar;
        iab iabVar2;
        String str2;
        str.getClass();
        kw2 kw2VarD6 = D6(str);
        if (kw2VarD6 == null) {
            return;
        }
        int i = (int) f;
        if (!(kw2VarD6 instanceof cyr)) {
            if (kw2VarD6 instanceof rj9) {
                Object objFirstOrNull = CollectionsKt.firstOrNull(kw2VarD6.d);
                sj9 sj9Var = objFirstOrNull instanceof sj9 ? (sj9) objFirstOrNull : null;
                boolean z = ((rj9) kw2VarD6).g;
                Integer numValueOf = Integer.valueOf(i);
                if (sj9Var == null) {
                    numValueOf = null;
                }
                cpyVarB = rbb.b(z, numValueOf, sj9Var != null && i == sj9Var.d());
            } else {
                cpyVar = null;
            }
            if (cpyVar == null) {
                return;
            }
            do {
                e6xVar = this.q;
                value = e6xVar.getValue();
                obbVar = (obb) value;
                tfg tfgVar = obbVar.a;
                arrayList = new ArrayList(jz4.q(10, tfgVar));
                for (kab kabVar : tfgVar.b) {
                    if (kabVar instanceof iab) {
                        iabVar2 = (iab) kabVar;
                        str2 = iabVar2.a;
                        if (Intrinsics.f(str2, str)) {
                            ArrayList arrayList3 = arrayList;
                            cpy cpyVar2 = iabVar2.b;
                            cpy cpyVar3 = iabVar2.c;
                            float f2 = iabVar2.e;
                            pr4 pr4Var = iabVar2.f;
                            int i2 = iabVar2.g;
                            i1r i1rVar = iabVar2.h;
                            boolean z2 = iabVar2.i;
                            int i3 = iabVar2.j;
                            str2.getClass();
                            cpyVar2.getClass();
                            pr4Var.getClass();
                            arrayList2 = arrayList3;
                            obbVar2 = obbVar;
                            iabVar = new iab(str2, cpyVar2, cpyVar3, cpyVar, f2, pr4Var, i2, i1rVar, z2, i3);
                        }
                        arrayList2.add(iabVar);
                        obbVar = obbVar2;
                        arrayList = arrayList2;
                    }
                    obbVar2 = obbVar;
                    arrayList2 = arrayList;
                    iabVar = kabVar;
                    arrayList2.add(iabVar);
                    obbVar = obbVar2;
                    arrayList = arrayList2;
                }
            } while (!e6xVar.k(value, obb.a(obbVar, isg.c0(arrayList), null, false, 6)));
        }
        wra entries = hyr.getEntries();
        cpyVarB = rbb.c((hyr) ((i < 0 || i >= entries.size()) ? hyr.Any : entries.get(i)));
        cpyVar = cpyVarB;
        if (cpyVar == null) {
            return;
        }
        do {
            e6xVar = this.q;
            value = e6xVar.getValue();
            obbVar = (obb) value;
            tfg tfgVar2 = obbVar.a;
            arrayList = new ArrayList(jz4.q(10, tfgVar2));
            while (r16.hasNext()) {
                if (kabVar instanceof iab) {
                    iabVar2 = (iab) kabVar;
                    str2 = iabVar2.a;
                    if (Intrinsics.f(str2, str)) {
                        ArrayList arrayList4 = arrayList;
                        cpy cpyVar4 = iabVar2.b;
                        cpy cpyVar5 = iabVar2.c;
                        float f3 = iabVar2.e;
                        pr4 pr4Var2 = iabVar2.f;
                        int i4 = iabVar2.g;
                        i1r i1rVar2 = iabVar2.h;
                        boolean z3 = iabVar2.i;
                        int i5 = iabVar2.j;
                        str2.getClass();
                        cpyVar4.getClass();
                        pr4Var2.getClass();
                        arrayList2 = arrayList4;
                        obbVar2 = obbVar;
                        iabVar = new iab(str2, cpyVar4, cpyVar5, cpyVar, f3, pr4Var2, i4, i1rVar2, z3, i5);
                    }
                    arrayList2.add(iabVar);
                    obbVar = obbVar2;
                    arrayList = arrayList2;
                }
                obbVar2 = obbVar;
                arrayList2 = arrayList;
                iabVar = kabVar;
                arrayList2.add(iabVar);
                obbVar = obbVar2;
                arrayList = arrayList2;
            }
        } while (!e6xVar.k(value, obb.a(obbVar, isg.c0(arrayList), null, false, 6)));
    }

    public final void E6(aab aabVar) {
        if (Intrinsics.f(this.n, this.o)) {
            return;
        }
        mab mabVar = new mab(FilterKt.appliedFilterCount(this.n) > 0);
        tab tabVar = this.i;
        tabVar.K(mabVar);
        Filter filter = this.n;
        Integer num = ((obb) this.r.b.getValue()).b;
        tabVar.K(new pab(filter, num != null ? num.intValue() : 0, this.c, this.h.a.e(), this.l, aabVar));
        Filter filter2 = this.n;
        mpd mpdVar = this.f;
        mpdVar.getClass();
        filter2.getClass();
        dab dabVar = (dab) ((tbb) mpdVar.c);
        dabVar.getClass();
        tbb.a(dabVar, filter2, 4);
    }

    @Override // defpackage.uab
    public final void W(int i, cpy cpyVar, String str) {
        ln1.f0(a930.G(this), this.k, null, new lbb(this, str, cpyVar, i, null), 2);
    }

    @Override // defpackage.uab
    public final void W0(String str, float f) {
        str.getClass();
        ln1.f0(a930.G(this), this.k, null, new mbb(this, str, f, (Continuation) null), 2);
    }

    @Override // defpackage.uab
    public final void Z0() {
        E6(aab.ButtonTap);
    }

    @Override // defpackage.uab
    public final void h0(String str, boolean z) {
        ln1.f0(a930.G(this), this.k, null, new v6b((Object) this, (Object) str, (Continuation) null, (byte) 3), 2);
    }

    @Override // defpackage.uab
    public final void m1(String str, pr4 pr4Var) {
        ln1.f0(a930.G(this), this.k, null, new qs(this, str, pr4Var, null, (byte) 20), 2);
    }

    @Override // defpackage.uab
    public final void x3(String str, String str2) {
        ln1.f0(a930.G(this), this.k, null, new t36((Object) this, (Object) str, (Object) str2, (Continuation) null, (byte) 25), 2);
    }
}

package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class h4k implements p73 {
    public static final h4k w;
    public final tfg b;
    public final int c;
    public final bsh d;
    public final boolean e;
    public final boolean f;
    public final i1r g;
    public final e60 h;
    public final k9p i;
    public final List j;
    public final lxm k;
    public final boolean l;
    public final f7w m;
    public final y5f n;
    public final boolean o;
    public final boolean p;
    public final Integer q;
    public final o5f r;
    public final tfg s;
    public final b3k t;
    public final tfg u;
    public final boolean v;

    static {
        n5y n5yVar = n5y.BaseMap;
        y9a y9aVar = y9a.b;
        tfg tfgVarH = isg.H(new b3k(n5yVar, false, (List) y9aVar, false, false, false, (ArrayList) null, (Set) null, 448), new b3k(n5y.Conditions, false, (List) y9aVar, false, false, false, (ArrayList) null, (Set) null, 448), new b3k(n5y.Extras, false, (List) y9aVar, false, false, false, (ArrayList) null, (Set) null, 448));
        aaa aaaVar = aaa.b;
        aaaVar.getClass();
        w = new h4k(tfgVarH, 0, new bsh(aaaVar, j9p.a, y9aVar, false), false, false, null, null, null, y9aVar, jxm.c, false, f7w.MidExpanded, null, false, false, null);
    }

    /* JADX WARN: Code duplicated, block: B:59:0x01a5 A[PHI: r18 r20 r23
  0x01a5: PHI (r18v4 java.util.Iterator) = (r18v2 java.util.Iterator), (r18v2 java.util.Iterator), (r18v5 java.util.Iterator) binds: [B:80:0x0227, B:69:0x01e9, B:57:0x01a1] A[DONT_GENERATE, DONT_INLINE]
  0x01a5: PHI (r20v8 java.lang.Throwable) = (r20v7 java.lang.Throwable), (r20v7 java.lang.Throwable), (r20v9 java.lang.Throwable) binds: [B:80:0x0227, B:69:0x01e9, B:57:0x01a1] A[DONT_GENERATE, DONT_INLINE]
  0x01a5: PHI (r23v4 java.util.ArrayList) = (r23v2 java.util.ArrayList), (r23v2 java.util.ArrayList), (r23v5 java.util.ArrayList) binds: [B:80:0x0227, B:69:0x01e9, B:57:0x01a1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:70:0x01eb A[PHI: r6
  0x01eb: PHI (r6v13 java.lang.Object) = (r6v8 java.lang.Object), (r6v15 java.lang.Object) binds: [B:80:0x0227, B:69:0x01e9] A[DONT_GENERATE, DONT_INLINE]] */
    public h4k(tfg tfgVar, int i, bsh bshVar, boolean z, boolean z2, i1r i1rVar, e60 e60Var, k9p k9pVar, List list, lxm lxmVar, boolean z3, f7w f7wVar, y5f y5fVar, boolean z4, boolean z5, Integer num) throws Throwable {
        h7c h7cVar;
        o5f o5fVar;
        h7c parentOption;
        Throwable th;
        Iterator it;
        ArrayList arrayList;
        Object l5fVar;
        Object j5fVar;
        i1r i1rVar2 = i1rVar;
        list.getClass();
        lxmVar.getClass();
        f7wVar.getClass();
        this.b = tfgVar;
        this.c = i;
        this.d = bshVar;
        this.e = z;
        this.f = z2;
        this.g = i1rVar2;
        this.h = e60Var;
        this.i = k9pVar;
        this.j = list;
        this.k = lxmVar;
        this.l = z3;
        this.m = f7wVar;
        this.n = y5fVar;
        this.o = z4;
        this.p = z5;
        this.q = num;
        if (y5fVar != null) {
            i1rVar2 = i1rVar2 != i1r.Peak ? null : i1rVar2;
            ArrayList arrayListG = coj.G(tfgVar, n5y.BaseMap, i1rVar2);
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayListG) {
                if (((p5f) obj).a instanceof z33) {
                    arrayList2.add(obj);
                }
            }
            int iA = rjk.a(jz4.q(10, arrayList2));
            LinkedHashMap linkedHashMap = new LinkedHashMap(iA < 16 ? 16 : iA);
            for (Object obj2 : arrayList2) {
                r2k r2kVar = ((p5f) obj2).a;
                r2kVar.getClass();
                linkedHashMap.put(((z33) r2kVar).c, obj2);
            }
            Map mapU = coj.u(coj.G(tfgVar, n5y.Conditions, i1rVar2));
            Map mapU2 = coj.u(coj.G(tfgVar, n5y.Extras, i1rVar2));
            List list2 = y5fVar.a;
            ArrayList arrayList3 = new ArrayList();
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                w5f w5fVar = (w5f) it2.next();
                ArrayList<v5f> arrayList4 = w5fVar.b;
                ArrayList arrayList5 = new ArrayList();
                for (v5f v5fVar : arrayList4) {
                    if (v5fVar != null) {
                        if (v5fVar instanceof s5f) {
                            s5f s5fVar = (s5f) v5fVar;
                            ArrayList arrayList6 = s5fVar.a;
                            th = null;
                            ArrayList arrayList7 = new ArrayList();
                            Iterator it3 = arrayList6.iterator();
                            while (it3.hasNext()) {
                                p5f p5fVar = (p5f) linkedHashMap.get((String) it3.next());
                                if (p5fVar != null) {
                                    arrayList7.add(p5fVar);
                                }
                            }
                            tfg tfgVarC0 = isg.c0(arrayList7);
                            ArrayList arrayList8 = s5fVar.b;
                            ArrayList arrayList9 = new ArrayList();
                            Iterator it4 = arrayList8.iterator();
                            while (it4.hasNext()) {
                                Iterator it5 = it2;
                                p5f p5fVar2 = (p5f) linkedHashMap.get((String) it4.next());
                                if (p5fVar2 != null) {
                                    arrayList9.add(p5fVar2);
                                }
                                it2 = it5;
                            }
                            it = it2;
                            tfg tfgVarC1 = isg.c0(arrayList9);
                            ArrayList arrayList10 = new ArrayList();
                            Iterator it6 = arrayListG.iterator();
                            while (it6.hasNext()) {
                                Iterator it7 = it6;
                                Object next = it7.next();
                                ArrayList arrayList11 = arrayListG;
                                if (!(((p5f) next).a instanceof z33)) {
                                    arrayList10.add(next);
                                }
                                it6 = it7;
                                arrayListG = arrayList11;
                            }
                            arrayList = arrayListG;
                            tfg tfgVarC2 = isg.c0(arrayList10);
                            j5fVar = new j5f(tfgVarC0, tfgVarC1, tfgVarC2, s5fVar.c);
                            if (tfgVarC0.b.isEmpty() && tfgVarC1.b.isEmpty() && tfgVarC2.b.isEmpty()) {
                                j5fVar = th;
                            }
                        } else {
                            it = it2;
                            arrayList = arrayListG;
                            th = null;
                            if (v5fVar instanceof t5f) {
                                t5f t5fVar = (t5f) v5fVar;
                                ArrayList arrayList12 = t5fVar.a;
                                ArrayList arrayList13 = new ArrayList();
                                Iterator it8 = arrayList12.iterator();
                                while (it8.hasNext()) {
                                    p5f p5fVar3 = (p5f) mapU.get((qlo) it8.next());
                                    if (p5fVar3 != null) {
                                        arrayList13.add(p5fVar3);
                                    }
                                }
                                tfg tfgVarC3 = isg.c0(arrayList13);
                                l5fVar = new k5f(tfgVarC3, num, t5fVar.b);
                                if (tfgVarC3.b.isEmpty()) {
                                    j5fVar = th;
                                } else {
                                    j5fVar = l5fVar;
                                }
                            } else if (v5fVar instanceof u5f) {
                                u5f u5fVar = (u5f) v5fVar;
                                ArrayList arrayList14 = u5fVar.a;
                                ArrayList arrayList15 = new ArrayList();
                                Iterator it9 = arrayList14.iterator();
                                while (it9.hasNext()) {
                                    p5f p5fVar4 = (p5f) mapU2.get((qlo) it9.next());
                                    if (p5fVar4 != null) {
                                        arrayList15.add(p5fVar4);
                                    }
                                }
                                tfg tfgVarC4 = isg.c0(arrayList15);
                                l5fVar = new l5f(u5fVar.b, tfgVarC4);
                                if (tfgVarC4.b.isEmpty()) {
                                    j5fVar = th;
                                } else {
                                    j5fVar = l5fVar;
                                }
                            }
                        }
                        if (j5fVar != null) {
                            arrayList5.add(j5fVar);
                        }
                        it2 = it;
                        arrayListG = arrayList;
                    } else {
                        th = null;
                    }
                    k530.a();
                    throw th;
                }
                Iterator it10 = it2;
                ArrayList arrayList16 = arrayListG;
                n5f n5fVar = arrayList5.isEmpty() ? null : new n5f(new bpy(w5fVar.a), isg.c0(arrayList5), w5fVar.c);
                if (n5fVar != null) {
                    arrayList3.add(n5fVar);
                }
                it2 = it10;
                arrayListG = arrayList16;
            }
            h7cVar = null;
            tfg tfgVarC5 = isg.c0(arrayList3);
            Iterator it11 = arrayList3.iterator();
            int i2 = 0;
            while (true) {
                if (!it11.hasNext()) {
                    i2 = -1;
                    break;
                } else if (((n5f) it11.next()).c == y5fVar.b) {
                    break;
                } else {
                    i2++;
                }
            }
            o5fVar = new o5f(i2 < 0 ? 0 : i2, tfgVarC5);
        } else {
            h7cVar = null;
            o5fVar = null;
        }
        this.r = o5fVar;
        tfg tfgVar2 = this.b;
        ArrayList arrayList17 = new ArrayList(jz4.q(10, tfgVar2));
        Iterator it12 = tfgVar2.b.iterator();
        while (it12.hasNext()) {
            arrayList17.add(new mbv(((b3k) it12.next()).a.getTitle()));
        }
        this.s = isg.c0(arrayList17);
        this.t = (b3k) this.b.b.get(this.c);
        tfg tfgVar3 = this.b;
        ArrayList arrayList18 = new ArrayList();
        for (b3k b3kVar : tfgVar3.b) {
            tfg tfgVar4 = b3kVar.j;
            ArrayList arrayList19 = new ArrayList();
            for (Object obj3 : tfgVar4.b) {
                r2k r2kVar2 = (r2k) obj3;
                tfg tfgVar5 = b3kVar.j;
                h7c h7cVar2 = r2kVar2 instanceof h7c ? (h7c) r2kVar2 : h7cVar;
                if ((h7cVar2 == null || (parentOption = h7cVar2.getParentOption()) == null) ? true : tfgVar5.b.contains(parentOption)) {
                    arrayList19.add(obj3);
                }
            }
            oz4.w(arrayList18, arrayList19);
        }
        this.u = isg.c0(arrayList18);
        this.v = this.t.a == n5y.BaseMap;
    }

    public static h4k d(h4k h4kVar, tfg tfgVar, int i, boolean z, boolean z2, i1r i1rVar, e60 e60Var, k9p k9pVar, List list, lxm lxmVar, boolean z3, f7w f7wVar, y5f y5fVar, boolean z4, Integer num, int i2) {
        tfg tfgVar2 = (i2 & 1) != 0 ? h4kVar.b : tfgVar;
        int i3 = (i2 & 2) != 0 ? h4kVar.c : i;
        bsh bshVar = h4kVar.d;
        boolean z5 = (i2 & 8) != 0 ? h4kVar.e : z;
        boolean z6 = (i2 & 16) != 0 ? h4kVar.f : z2;
        i1r i1rVar2 = (i2 & 32) != 0 ? h4kVar.g : i1rVar;
        e60 e60Var2 = (i2 & 64) != 0 ? h4kVar.h : e60Var;
        k9p k9pVar2 = (i2 & 128) != 0 ? h4kVar.i : k9pVar;
        List list2 = (i2 & 256) != 0 ? h4kVar.j : list;
        lxm lxmVar2 = (i2 & 512) != 0 ? h4kVar.k : lxmVar;
        boolean z7 = (i2 & 1024) != 0 ? h4kVar.l : z3;
        f7w f7wVar2 = (i2 & 2048) != 0 ? h4kVar.m : f7wVar;
        y5f y5fVar2 = (i2 & 4096) != 0 ? h4kVar.n : y5fVar;
        boolean z8 = (i2 & 8192) != 0 ? h4kVar.o : true;
        boolean z9 = (i2 & 16384) != 0 ? h4kVar.p : z4;
        Integer num2 = (i2 & 32768) != 0 ? h4kVar.q : num;
        h4kVar.getClass();
        list2.getClass();
        lxmVar2.getClass();
        f7wVar2.getClass();
        return new h4k(tfgVar2, i3, bshVar, z5, z6, i1rVar2, e60Var2, k9pVar2, list2, lxmVar2, z7, f7wVar2, y5fVar2, z8, z9, num2);
    }

    public final w23 c(qlo qloVar) {
        yfg yfgVar;
        Set setKeySet;
        qloVar.getClass();
        b3k b3kVarE = e();
        Object obj = null;
        if (b3kVarE == null || (yfgVar = b3kVarE.i) == null || (setKeySet = yfgVar.b.keySet()) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : setKeySet) {
            if (obj2 instanceof w23) {
                arrayList.add(obj2);
            }
        }
        for (Object obj3 : arrayList) {
            if (((w23) obj3).getOverlayType() == qloVar) {
                obj = obj3;
                break;
            }
        }
        return (w23) obj;
    }

    public final b3k e() {
        Object next;
        Iterator it = this.b.b.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (((b3k) next).a == n5y.Conditions) {
                return (b3k) next;
            }
        }
        next = null;
        return (b3k) next;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h4k)) {
            return false;
        }
        h4k h4kVar = (h4k) obj;
        return this.b.equals(h4kVar.b) && this.c == h4kVar.c && this.d.equals(h4kVar.d) && this.e == h4kVar.e && this.f == h4kVar.f && this.g == h4kVar.g && Intrinsics.f(this.h, h4kVar.h) && Intrinsics.f(this.i, h4kVar.i) && Intrinsics.f(this.j, h4kVar.j) && Intrinsics.f(this.k, h4kVar.k) && this.l == h4kVar.l && this.m == h4kVar.m && Intrinsics.f(this.n, h4kVar.n) && this.o == h4kVar.o && this.p == h4kVar.p && Intrinsics.f(this.q, h4kVar.q);
    }

    public final ArrayList f() {
        b3k b3kVarE = e();
        Iterable iterable = b3kVarE != null ? b3kVarE.j : null;
        if (iterable == null) {
            iterable = y9a.b;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterable) {
            if (obj instanceof w23) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final int hashCode() {
        int iB = jg3.b(jg3.b((this.d.hashCode() + d6e.a(this.c, this.b.b.hashCode() * 31, 31)) * 31, 31, this.e), 31, this.f);
        i1r i1rVar = this.g;
        int iHashCode = (iB + (i1rVar == null ? 0 : i1rVar.hashCode())) * 31;
        e60 e60Var = this.h;
        int iHashCode2 = (iHashCode + (e60Var == null ? 0 : e60Var.hashCode())) * 31;
        k9p k9pVar = this.i;
        int iHashCode3 = (this.m.hashCode() + jg3.b((this.k.hashCode() + fbu.b((iHashCode2 + (k9pVar == null ? 0 : k9pVar.hashCode())) * 31, 31, this.j)) * 31, 31, this.l)) * 31;
        y5f y5fVar = this.n;
        int iB2 = jg3.b(jg3.b((iHashCode3 + (y5fVar == null ? 0 : y5fVar.hashCode())) * 31, 31, this.o), 31, this.p);
        Integer num = this.q;
        return iB2 + (num != null ? num.hashCode() : 0);
    }

    public final boolean j(w23 w23Var) {
        w23Var.getClass();
        Integer num = this.q;
        if (num != null) {
            return !k(w23Var) && f().size() >= num.intValue();
        }
        return false;
    }

    public final boolean k(w23 w23Var) {
        yfg yfgVar;
        ith ithVar;
        w23Var.getClass();
        b3k b3kVarE = e();
        return (b3kVarE == null || (yfgVar = b3kVarE.i) == null || (ithVar = (ith) yfgVar.b.get(w23Var)) == null || !(ithVar instanceof fth)) ? false : true;
    }

    public final int m(r2k r2kVar) {
        r2kVar.getClass();
        int i = this.c;
        Integer numValueOf = Integer.valueOf(i);
        if (!this.t.i.b.containsKey(r2kVar)) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        Iterator it = this.b.b.iterator();
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                i2 = -1;
                break;
            }
            if (((b3k) it.next()).i.b.containsKey(r2kVar)) {
                break;
            }
            i2++;
        }
        Integer numValueOf2 = i2 >= 0 ? Integer.valueOf(i2) : null;
        return numValueOf2 != null ? numValueOf2.intValue() : i;
    }

    public final ith n(r2k r2kVar) {
        r2kVar.getClass();
        return (ith) ((b3k) this.b.b.get(m(r2kVar))).i.b.get(r2kVar);
    }

    public final String toString() {
        return "MapLayerMenuViewState(sections=" + this.b + ", selectedTabIndex=" + this.c + ", layerDownloadStatusUiModel=" + this.d + ", showOfflineToast=" + this.e + ", showHeatmapInfo=" + this.f + ", userTierBadge=" + this.g + ", parkSummary=" + this.h + ", parkDownload=" + this.i + ", areaDownload=" + this.j + ", networkConstraintTier=" + this.k + ", shouldInclude3dToggle=" + this.l + ", sheetState=" + this.m + ", gridLayout=" + this.n + ", isLoaded=" + this.o + ", showOverlayLimitDialog=" + this.p + ", maxSelectedOverlays=" + this.q + ")";
    }
}

package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class nr implements mok {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ d7w b;
    public final /* synthetic */ d7w c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ ks e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ Function1 g;
    public final /* synthetic */ t6w h;
    public final /* synthetic */ d7w i;
    public final /* synthetic */ Map j;
    public final /* synthetic */ ArrayList k;

    public nr(ArrayList arrayList, d7w d7wVar, d7w d7wVar2, boolean z, ks ksVar, boolean z2, Function1 function1, t6w t6wVar, d7w d7wVar3, Map map, ArrayList arrayList2) {
        this.a = arrayList;
        this.b = d7wVar;
        this.c = d7wVar2;
        this.d = z;
        this.e = ksVar;
        this.f = z2;
        this.g = function1;
        this.h = t6wVar;
        this.i = d7wVar3;
        this.j = map;
        this.k = arrayList2;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:48:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:50:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:51:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:55:0x00fa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:57:0x00ff A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:58:0x0101  */
    /* JADX WARN: Code duplicated, block: B:59:0x0104  */
    public static final void f(idq idqVar, vge vgeVar, f7w f7wVar, f7w f7wVar2, float f, int i) {
        oav oavVar;
        lav lavVar;
        lav lavVar2;
        jdq jdqVar;
        Object obj;
        jdq jdqVar2;
        int i2;
        jdq jdqVar3;
        int iW;
        d7w d7wVar = (d7w) vgeVar.c;
        LinkedHashMap linkedHashMap = (LinkedHashMap) vgeVar.e;
        int i3 = i;
        for (c8v c8vVar : CollectionsKt.B0(d7wVar.b.values(), new gp6((byte) 9))) {
            f8v f8vVarA = c8vVar.a(f7wVar);
            f8v f8vVar = c8vVar.a;
            f8v f8vVarA2 = c8vVar.a(f7wVar2);
            boolean z = f8vVarA != f8vVarA2;
            r90 r90Var = (r90) c8vVar.e.get(f8vVarA2 == null ? f8vVarA : f8vVarA2);
            mav mavVar = mav.a;
            if (r90Var == null || (oavVar = r90Var.b) == null) {
                oavVar = mavVar;
            }
            if (z) {
                if (oavVar.equals(mavVar)) {
                    lavVar2 = new lav(1.0f - ixr.c(f / 0.5f, 0.0f, 1.0f), ixr.c((f - 0.5f) / 0.5f, 0.0f, 1.0f), f);
                } else if (!oavVar.equals(nav.a)) {
                    k530.a();
                    return;
                } else {
                    boolean z2 = f >= 1.0f;
                    lavVar = new lav(z2 ? 0.0f : 1.0f, z2 ? 1.0f : 0.0f, z2 ? 1.0f : 0.0f);
                }
                jdqVar = (jdq) linkedHashMap.get(new u5w(f8vVar, f8vVarA, d7wVar.a));
                obj = linkedHashMap.get(new u5w(f8vVar, f8vVarA2, d7wVar.a));
                if (!z) {
                    obj = null;
                }
                jdqVar2 = (jdq) obj;
                if (jdqVar != null) {
                    i2 = 0;
                    idqVar.x(jdqVar, 0, i3, 0.0f, new iq(lavVar, (byte) 0));
                } else {
                    i2 = 0;
                }
                if (jdqVar2 != null) {
                    jdqVar3 = jdqVar2;
                    idqVar.x(jdqVar3, 0, i3, 0.0f, new iq(lavVar, (byte) 1));
                } else {
                    jdqVar3 = jdqVar2;
                }
                if (jdqVar == null && jdqVar3 != null) {
                    iW = p45.W(jdqVar.c, lavVar.c, jdqVar3.c);
                } else if (jdqVar != null) {
                    iW = jdqVar.c;
                } else if (jdqVar3 != null) {
                    iW = jdqVar3.c;
                } else {
                    iW = i2;
                }
                i3 += iW;
            } else {
                lavVar2 = nn1.b;
            }
            lavVar = lavVar2;
            jdqVar = (jdq) linkedHashMap.get(new u5w(f8vVar, f8vVarA, d7wVar.a));
            obj = linkedHashMap.get(new u5w(f8vVar, f8vVarA2, d7wVar.a));
            if (!z) {
                obj = null;
            }
            jdqVar2 = (jdq) obj;
            if (jdqVar != null) {
                i2 = 0;
                idqVar.x(jdqVar, 0, i3, 0.0f, new iq(lavVar, (byte) 0));
            } else {
                i2 = 0;
            }
            if (jdqVar2 != null) {
                jdqVar3 = jdqVar2;
                idqVar.x(jdqVar3, 0, i3, 0.0f, new iq(lavVar, (byte) 1));
            } else {
                jdqVar3 = jdqVar2;
            }
            if (jdqVar == null) {
                if (jdqVar != null) {
                    iW = jdqVar.c;
                } else if (jdqVar3 != null) {
                    iW = jdqVar3.c;
                } else {
                    iW = i2;
                }
            } else if (jdqVar != null) {
                iW = jdqVar.c;
            } else if (jdqVar3 != null) {
                iW = jdqVar3.c;
            } else {
                iW = i2;
            }
            i3 += iW;
        }
    }

    public static final vge g(ook ookVar, int i, LinkedHashMap linkedHashMap, long j, LinkedHashMap linkedHashMap2, Function1 function1, t6w t6wVar, int i2, d7w d7wVar, Function1 function2) {
        long j2;
        long jB;
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        Map map = d7wVar.b;
        Object obj = d7wVar.a;
        ArrayList arrayListK = psg.K(map);
        Map map2 = d7wVar.b;
        Collection collectionValues = map2.values();
        ArrayList<c8v> arrayList = new ArrayList();
        for (Object obj2 : collectionValues) {
            if (!arrayListK.contains((c8v) obj2)) {
                arrayList.add(obj2);
            }
        }
        for (c8v c8vVar : arrayList) {
            for (u5w u5wVar : keh.x(c8vVar, obj)) {
                znk znkVar = (znk) linkedHashMap.get(u5wVar);
                if (znkVar != null) {
                    fp9 fp9Var = c8vVar.c;
                    if (fp9Var != null) {
                        jB = b96.a(j, 0, 0, 0, ookVar.N(fp9Var.b), 7);
                    } else {
                        if (c8vVar.b instanceof n9v) {
                            jB = e96.b(b96.j(j), b96.h(j), 0, 0, 12);
                        } else {
                            j2 = j;
                        }
                        linkedHashMap3.put(u5wVar, znkVar.S(j2));
                    }
                    j2 = jB;
                    linkedHashMap3.put(u5wVar, znkVar.S(j2));
                }
            }
        }
        w6w w6wVar = new w6w(map2, ookVar.p0(i), new lr(ookVar, linkedHashMap2, function1, (byte) 1), new me((Object) linkedHashMap3, (Object) d7wVar, (Object) ookVar, (byte) 2), new o1(ookVar, t6wVar, (byte) 3));
        f7w f7wVar = (f7w) function2.invoke(w6wVar);
        f7wVar.getClass();
        fp9 fp9Var2 = new fp9(w6wVar.g - w6wVar.b(vzd.H(f7wVar), false));
        fp9 fp9Var3 = new fp9(0.0f);
        if (fp9Var2.compareTo(fp9Var3) < 0) {
            fp9Var2 = fp9Var3;
        }
        int iN = ookVar.N(fp9Var2.b);
        Iterator it = arrayListK.iterator();
        while (it.hasNext()) {
            for (u5w u5wVar2 : keh.x((c8v) it.next(), obj)) {
                znk znkVar2 = (znk) linkedHashMap.get(u5wVar2);
                if (znkVar2 != null) {
                    linkedHashMap3.put(u5wVar2, znkVar2.S(e96.a(i2, i2, iN, iN)));
                }
            }
        }
        return new vge(d7wVar, w6wVar, linkedHashMap3);
    }

    @Override // defpackage.mok
    public final nok b(ook ookVar, List list, long j) {
        ook ookVar2;
        final vge vgeVarG;
        int i;
        f7w f7wVarK;
        list.getClass();
        int iG = b96.g(j);
        if (iG == Integer.MAX_VALUE) {
            k530.l("AdaptiveSheet needs a bounded height. Do not place it inside unbounded vertical scrolling.");
            return null;
        }
        List list2 = list;
        int iA = rjk.a(jz4.q(10, list2));
        if (iA < 16) {
            iA = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
        for (Object obj : list2) {
            linkedHashMap.put(hzg.x((znk) obj), obj);
        }
        int iH = b96.h(j);
        long jB = e96.b(iH, iH, 0, iG, 4);
        ArrayList arrayList = this.a;
        int iA2 = rjk.a(jz4.q(10, arrayList));
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(iA2 >= 16 ? iA2 : 16);
        for (Object obj2 : arrayList) {
            znk znkVar = (znk) linkedHashMap.get(new v5w((f7w) obj2));
            linkedHashMap2.put(obj2, znkVar != null ? znkVar.S(jB) : null);
        }
        ks ksVar = this.e;
        uq uqVar = new uq(ksVar, (byte) 5);
        Function1 function1 = this.g;
        t6w t6wVar = this.h;
        final d7w d7wVar = this.b;
        LinkedHashMap linkedHashMap3 = linkedHashMap2;
        final vge vgeVarG2 = g(ookVar, iG, linkedHashMap, jB, linkedHashMap3, function1, t6wVar, iH, d7wVar, uqVar);
        Float f = null;
        if (this.c != null) {
            Map map = this.j;
            d7w d7wVar2 = this.i;
            lr lrVar = new lr(map, d7wVar2, ksVar, (byte) 0);
            ookVar2 = ookVar;
            vgeVarG = g(ookVar2, iG, linkedHashMap, jB, linkedHashMap3, this.g, this.h, iH, d7wVar2, lrVar);
        } else {
            ookVar2 = ookVar;
            vgeVarG = null;
        }
        w6w w6wVar = (w6w) vgeVarG2.d;
        int iN = this.d ? ookVar2.N(w6wVar.h) : 0;
        f7w f7wVarK2 = ksVar.k();
        hqw hqwVar = ksVar.r;
        hqw hqwVar2 = ksVar.k;
        hqw hqwVar3 = ksVar.j;
        fqw fqwVar = ksVar.i;
        final f7w f7wVarA = w6wVar.a(f7wVarK2);
        final int i2 = iN;
        LinkedHashMap linkedHashMap4 = w6wVar.f;
        final LinkedHashMap linkedHashMap5 = new LinkedHashMap(rjk.a(linkedHashMap4.size()));
        Iterator it = linkedHashMap4.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            linkedHashMap5.put(entry.getKey(), Integer.valueOf(ookVar2.N(((fp9) entry.getValue()).b)));
            it = it;
            linkedHashMap3 = linkedHashMap3;
        }
        final LinkedHashMap linkedHashMap6 = linkedHashMap3;
        final int iN2 = ookVar2.N(w6wVar.g);
        ksVar.f.h(iN2);
        ksVar.g.h(iG);
        ((nqw) ksVar.h).setValue(linkedHashMap5);
        if (linkedHashMap5.isEmpty()) {
            i = iG;
        } else {
            es esVar = (es) ((nqw) ksVar.q).getValue();
            if (esVar == null || (f7wVarK = esVar.a) == null) {
                f7wVarK = ksVar.k();
            }
            if (((Integer) linkedHashMap5.get(f7wVarK)) == null || f7wVarK == null) {
                LinkedHashMap linkedHashMap7 = new LinkedHashMap();
                for (Map.Entry entry2 : linkedHashMap5.entrySet()) {
                    int i3 = iG;
                    if (((f7w) entry2.getKey()) != f7w.Hidden) {
                        linkedHashMap7.put(entry2.getKey(), entry2.getValue());
                    }
                    iG = i3;
                }
                i = iG;
                if (linkedHashMap7.isEmpty()) {
                    linkedHashMap7 = linkedHashMap5;
                }
                Iterator it2 = linkedHashMap7.entrySet().iterator();
                if (!it2.hasNext()) {
                    ea20.f();
                    return null;
                }
                Object next = it2.next();
                if (it2.hasNext()) {
                    int iIntValue = ((Number) ((Map.Entry) next).getValue()).intValue();
                    while (true) {
                        Object next2 = it2.next();
                        Iterator it3 = it2;
                        int iIntValue2 = ((Number) ((Map.Entry) next2).getValue()).intValue();
                        if (iIntValue > iIntValue2) {
                            iIntValue = iIntValue2;
                            next = next2;
                        }
                        if (!it3.hasNext()) {
                            break;
                        }
                        it2 = it3;
                    }
                }
                f7wVarK = (f7w) ((Map.Entry) next).getKey();
            } else {
                i = iG;
            }
            e21 e21Var = ksVar.a;
            f7wVarK.getClass();
            if (!linkedHashMap5.equals(ksVar.s) || iN2 != ksVar.t) {
                boolean z = ((nqw) e21Var.l).getValue() != null;
                float fE = e21Var.e();
                Float fValueOf = Float.valueOf(ksVar.t - fE);
                boolean z2 = z;
                if (ksVar.t < 0) {
                    fValueOf = null;
                }
                ksVar.s = linkedHashMap5;
                ksVar.t = iN2;
                e21Var.j(j62.j(new cs(linkedHashMap5, iN2, (byte) 0)), ksVar.m() && linkedHashMap5.containsKey(ksVar.g()) ? ksVar.g() : f7wVarK);
                if (!z2 && ((nqw) e21Var.l).getValue() != null) {
                    ((nqw) ksVar.p).setValue(Boolean.TRUE);
                }
                if (ksVar.m() && !Float.isNaN(fE)) {
                    e21Var.c(fE - e21Var.e());
                }
                float fE2 = iN2 - e21Var.e();
                if (fValueOf != null) {
                    float fFloatValue = fValueOf.floatValue() - fE2;
                    Float fValueOf2 = Float.valueOf(fFloatValue);
                    if (this.f && !ksVar.m() && !Float.isNaN(fFloatValue) && fFloatValue != 0.0f) {
                        f = fValueOf2;
                    }
                    if (f != null) {
                        fqwVar.h(fqwVar.g() + f.floatValue());
                        hqwVar3.h(Math.max(hqwVar3.g(), ((int) Math.ceil(fqwVar.g() + fE2)) - iN2));
                        hqwVar2.h(hqwVar2.g() + 1);
                    }
                }
                hqwVar.h(hqwVar.g() + 1);
            }
        }
        int iG2 = hqwVar3.g() + iN2;
        final ks ksVar2 = this.e;
        final Function1 function2 = this.g;
        final Map map2 = this.j;
        final ArrayList arrayList2 = this.k;
        final int i4 = i;
        return ook.w0(ookVar, iH, iG2, new Function1() { // from class: mr
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj3) {
                int iNextIndex;
                Object next3;
                float f2;
                jdq jdqVar;
                int i5;
                jdq jdqVar2;
                int iW;
                int i6;
                f7w f7wVar;
                f7w f7wVar2;
                idq idqVar = (idq) obj3;
                idqVar.getClass();
                ks ksVar3 = ksVar2;
                float fL = ksVar3.l();
                fqw fqwVar2 = ksVar3.m;
                LinkedHashMap linkedHashMap8 = linkedHashMap5;
                List listB0 = CollectionsKt.B0(linkedHashMap8.entrySet(), new gp6((byte) 7));
                ListIterator listIterator = listB0.listIterator(listB0.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        iNextIndex = -1;
                        break;
                    }
                    if (((Number) ((Map.Entry) listIterator.previous()).getValue()).intValue() <= fL) {
                        iNextIndex = listIterator.nextIndex();
                        break;
                    }
                }
                if (iNextIndex < 0) {
                    iNextIndex = 0;
                }
                Map.Entry entry3 = (Map.Entry) CollectionsKt.W(iNextIndex, listB0);
                Map.Entry entry4 = (Map.Entry) CollectionsKt.W(iNextIndex + 1, listB0);
                if (entry4 == null) {
                    entry4 = entry3;
                }
                t5w t5wVar = (entry3 == null || entry4 == null) ? null : new t5w((f7w) entry3.getKey(), (f7w) entry4.getKey(), psg.L(fL, ((Number) entry3.getValue()).intValue(), ((Number) entry4.getValue()).intValue()));
                f7w f7wVar3 = f7wVarA;
                f7w f7wVar4 = (t5wVar == null || (f7wVar2 = t5wVar.a) == null) ? f7wVar3 : f7wVar2;
                f7w f7wVar5 = (t5wVar == null || (f7wVar = t5wVar.b) == null) ? f7wVar3 : f7wVar;
                float f3 = t5wVar != null ? t5wVar.c : 0.0f;
                int i7 = i2;
                float f4 = i7;
                float fL2 = ksVar3.l();
                Integer num = (Integer) linkedHashMap8.get(f7w.Expanded);
                Float fValueOf3 = num != null ? Float.valueOf(num.intValue()) : null;
                Collection collectionValues = linkedHashMap8.values();
                ArrayList arrayList3 = new ArrayList();
                for (Object obj4 : collectionValues) {
                    if (((Number) obj4).intValue() < (fValueOf3 != null ? fValueOf3.floatValue() : 0.0f)) {
                        arrayList3.add(obj4);
                    }
                }
                Integer num2 = (Integer) CollectionsKt.g0(arrayList3);
                float fL3 = f4 * (fValueOf3 != null ? psg.L(fL2, num2 != null ? num2.intValue() : 0.0f, fValueOf3.floatValue()) : 0.0f);
                if (fqwVar2.g() != fL3) {
                    fqwVar2.h(fL3);
                }
                float f5 = ksVar3.f();
                if (f5 <= fL3) {
                    fL3 = f5;
                }
                if (ksVar3.f() != fL3) {
                    ksVar3.l.h(fL3);
                }
                Iterator it4 = linkedHashMap8.entrySet().iterator();
                if (it4.hasNext()) {
                    next3 = it4.next();
                    if (it4.hasNext()) {
                        int iIntValue3 = ((Number) ((Map.Entry) next3).getValue()).intValue();
                        do {
                            Object next4 = it4.next();
                            int iIntValue4 = ((Number) ((Map.Entry) next4).getValue()).intValue();
                            if (iIntValue3 < iIntValue4) {
                                next3 = next4;
                                iIntValue3 = iIntValue4;
                            }
                        } while (it4.hasNext());
                    }
                } else {
                    next3 = null;
                }
                Map.Entry entry5 = (Map.Entry) next3;
                boolean z3 = i7 > 0 && iN2 < i4 && ksVar3.g() == (entry5 != null ? (f7w) entry5.getKey() : null);
                int i8 = -gmk.b(fL3);
                boolean z4 = f7wVar5 != f7wVar4;
                LinkedHashMap linkedHashMap9 = linkedHashMap6;
                jdq jdqVar3 = (jdq) linkedHashMap9.get(f7wVar4);
                Object obj5 = linkedHashMap9.get(f7wVar5);
                jdq jdqVar4 = (jdq) (z4 ? obj5 : null);
                int i9 = z3 ? 0 : i8;
                lav lavVar = z4 ? new lav(1.0f - f3, f3, f3) : nn1.b;
                float f6 = z3 ? 1.0f : 0.0f;
                if (jdqVar3 != null) {
                    i5 = 0;
                    f2 = f6;
                    jdqVar = jdqVar3;
                    idqVar.x(jdqVar, 0, i9, f2, new iq(lavVar, (byte) 0));
                } else {
                    f2 = f6;
                    jdqVar = jdqVar3;
                    i5 = 0;
                }
                if (jdqVar4 != null) {
                    jdqVar2 = jdqVar4;
                    idqVar.x(jdqVar2, 0, i9, f2, new iq(lavVar, (byte) 1));
                } else {
                    jdqVar2 = jdqVar4;
                }
                if (jdqVar != 0 && jdqVar2 != null) {
                    iW = p45.W(jdqVar.c, lavVar.c, jdqVar2.c);
                } else if (jdqVar != 0) {
                    iW = jdqVar.c;
                } else {
                    iW = jdqVar2 != null ? jdqVar2.c : i5;
                }
                int i10 = i8 + iW;
                Function1 function3 = function2;
                int iN3 = idqVar.N(p45.V(((fp9) function3.invoke(f7wVar4)).b, ((fp9) function3.invoke(f7wVar5)).b, f3)) + i10;
                Map map3 = map2;
                Set setKeySet = map3.keySet();
                ArrayList arrayList4 = arrayList2;
                ArrayList arrayList5 = new ArrayList(jz4.q(10, arrayList4));
                Iterator it5 = arrayList4.iterator();
                while (it5.hasNext()) {
                    arrayList5.add(((d7w) it5.next()).a);
                }
                setKeySet.retainAll(CollectionsKt.Q0(arrayList5));
                vge vgeVar = vgeVarG;
                if (vgeVar != null) {
                    xto xtoVar = (xto) map3.get(((d7w) vgeVar.c).a);
                    if (xtoVar == null) {
                        f7w f7wVarA2 = ((w6w) vgeVar.d).a(ksVar3.g());
                        i6 = iN3;
                        xtoVar = new xto(f7wVarA2, f7wVarA2, 0.0f, i6, f7wVarA2);
                    } else {
                        i6 = iN3;
                    }
                    nr.f(idqVar, vgeVar, xtoVar.a, xtoVar.b, xtoVar.c, xtoVar.d);
                } else {
                    i6 = iN3;
                }
                map3.put(d7wVar.a, new xto(f7wVar4, f7wVar5, f3, i6, f7wVar3));
                nr.f(idqVar, vgeVarG2, f7wVar4, f7wVar5, f3, i6);
                return Unit.a;
            }
        });
    }
}

package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class e49 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ LinkedHashMap c;

    public /* synthetic */ e49(LinkedHashMap linkedHashMap, byte b) {
        this.b = b;
        this.c = linkedHashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        Object[] objArr = 0;
        final LinkedHashMap linkedHashMap = this.c;
        final byte b2 = 1;
        switch (b) {
            case 0:
                l6i l6iVar = (l6i) obj;
                l6iVar.getClass();
                return (Comparable) sjk.c(new v30(l6iVar.a.c.b), linkedHashMap);
            case 1:
                to5 to5Var = (to5) obj;
                to5Var.getClass();
                int iG0 = uq50.g0(((vz4) sjk.c(to5Var, linkedHashMap)).a);
                float[] fArr = {(iG0 >> 16) & 255, (iG0 >> 8) & 255, iG0 & 255, ((iG0 >> 24) & 255) / 255.0f};
                b5c[] b5cVarArr = {new b5c(fArr[0]), new b5c(fArr[1]), new b5c(fArr[2]), new b5c(fArr[3])};
                y4c y4cVar = new y4c("rgba");
                for (int i = 0; i < 4; i++) {
                    y4cVar.a(b5cVarArr[i]);
                }
                return y4cVar.c();
            case 2:
                ya30 ya30Var = (ya30) obj;
                ya30Var.getClass();
                final qty qtyVar = (qty) ya30Var;
                new de5(new pe5() { // from class: mty
                    @Override // defpackage.pe5
                    public final void d(ee5 ee5Var) {
                        byte b3 = b2;
                        byte b4 = 27;
                        LinkedHashMap linkedHashMap2 = linkedHashMap;
                        qty qtyVar2 = qtyVar;
                        switch (b3) {
                            case 0:
                                if (uq50.p(qtyVar2.e)) {
                                    String str = qtyVar2.d;
                                    str.getClass();
                                    new s5d((byte) 2);
                                    gvp gvpVar = new gvp(str, "assignMapRemoteIds");
                                    aaa aaaVar = aaa.b;
                                    aaaVar.getClass();
                                    lgj lgjVar = new lgj(new anc(new z(aaaVar), qfj.INFO), (byte) 0);
                                    lgjVar.f(gvpVar);
                                    List<s0k> listA = qtyVar2.d().z().a();
                                    ArrayList arrayList = new ArrayList(jz4.q(10, listA));
                                    for (s0k s0kVar : listA) {
                                        arrayList.add(new Pair(s0kVar, linkedHashMap2.get(Long.valueOf(s0kVar.b))));
                                    }
                                    ArrayList<Pair> arrayList2 = new ArrayList();
                                    for (Object obj2 : arrayList) {
                                        if (((Pair) obj2).c != null) {
                                            arrayList2.add(obj2);
                                        }
                                    }
                                    ArrayList arrayList3 = new ArrayList(jz4.q(10, arrayList2));
                                    for (Pair pair : arrayList2) {
                                        arrayList3.add(s0k.a((s0k) pair.b, 0L, 0L, null, 0, (Long) pair.c, 6143));
                                    }
                                    String strH = rr4.h(arrayList3.size(), " map layer downloads to update");
                                    ((ykg) lgjVar.o()).g(gvpVar, new ruw(strH, gvpVar.asSpanRoot()), hvw.a(strH));
                                    s58 s58VarZ = qtyVar2.d().z();
                                    ((Number) khg.x0(s58VarZ.a, false, true, new nb4((Object) s58VarZ, (Object) arrayList3, (byte) 27))).intValue();
                                    String str2 = StringsKt.T("") ? null : "";
                                    if (str2 != null) {
                                        ((ykg) lgjVar.o()).g(gvpVar, new ruw(str2, gvpVar.asSpanRoot()), hvw.a(str2));
                                    }
                                    lgjVar.c(gvpVar);
                                    ee5Var.a();
                                } else {
                                    ee5Var.onError(new q2((byte) 10));
                                }
                                break;
                            default:
                                if (uq50.p(qtyVar2.e)) {
                                    String str3 = qtyVar2.d;
                                    str3.getClass();
                                    new s5d((byte) 2);
                                    gvp gvpVar2 = new gvp(str3, "assignMapLocalIds");
                                    aaa aaaVar2 = aaa.b;
                                    aaaVar2.getClass();
                                    lgj lgjVar2 = new lgj(new anc(new z(aaaVar2), qfj.INFO), (byte) 0);
                                    lgjVar2.f(gvpVar2);
                                    List<s0k> listA2 = qtyVar2.d().z().a();
                                    ArrayList arrayList4 = new ArrayList(jz4.q(10, listA2));
                                    for (s0k s0kVar2 : listA2) {
                                        arrayList4.add(new Pair(s0kVar2, linkedHashMap2.get(s0kVar2.l)));
                                    }
                                    ArrayList<Pair> arrayList5 = new ArrayList();
                                    for (Object obj3 : arrayList4) {
                                        if (((Pair) obj3).c != null) {
                                            arrayList5.add(obj3);
                                        }
                                    }
                                    ArrayList arrayList6 = new ArrayList(jz4.q(10, arrayList5));
                                    for (Pair pair2 : arrayList5) {
                                        s0k s0kVar3 = (s0k) pair2.b;
                                        Long l = (Long) pair2.c;
                                        arrayList6.add(s0k.a(s0kVar3, 0L, l != null ? l.longValue() : s0kVar3.b, null, 0, null, 8189));
                                    }
                                    String strH2 = rr4.h(arrayList6.size(), " map layer downloads to update");
                                    ((ykg) lgjVar2.o()).g(gvpVar2, new ruw(strH2, gvpVar2.asSpanRoot()), hvw.a(strH2));
                                    s58 s58VarZ2 = qtyVar2.d().z();
                                    ((Number) khg.x0(s58VarZ2.a, false, true, new nb4(s58VarZ2, arrayList6, b4))).intValue();
                                    String str4 = !StringsKt.T("") ? "" : null;
                                    if (str4 != null) {
                                        ((ykg) lgjVar2.o()).g(gvpVar2, new ruw(str4, gvpVar2.asSpanRoot()), hvw.a(str4));
                                    }
                                    lgjVar2.c(gvpVar2);
                                    ee5Var.a();
                                } else {
                                    ee5Var.onError(new q2((byte) 10));
                                }
                                break;
                        }
                    }
                }, (byte) 1).d();
                return Unit.a;
            default:
                ya30 ya30Var2 = (ya30) obj;
                ya30Var2.getClass();
                final qty qtyVar2 = (qty) ya30Var2;
                final Object[] objArr2 = objArr == true ? 1 : 0;
                new de5(new pe5() { // from class: mty
                    @Override // defpackage.pe5
                    public final void d(ee5 ee5Var) {
                        byte b3 = objArr2;
                        byte b4 = 27;
                        LinkedHashMap linkedHashMap2 = linkedHashMap;
                        qty qtyVar3 = qtyVar2;
                        switch (b3) {
                            case 0:
                                if (uq50.p(qtyVar3.e)) {
                                    String str = qtyVar3.d;
                                    str.getClass();
                                    new s5d((byte) 2);
                                    gvp gvpVar = new gvp(str, "assignMapRemoteIds");
                                    aaa aaaVar = aaa.b;
                                    aaaVar.getClass();
                                    lgj lgjVar = new lgj(new anc(new z(aaaVar), qfj.INFO), (byte) 0);
                                    lgjVar.f(gvpVar);
                                    List<s0k> listA = qtyVar3.d().z().a();
                                    ArrayList arrayList = new ArrayList(jz4.q(10, listA));
                                    for (s0k s0kVar : listA) {
                                        arrayList.add(new Pair(s0kVar, linkedHashMap2.get(Long.valueOf(s0kVar.b))));
                                    }
                                    ArrayList<Pair> arrayList2 = new ArrayList();
                                    for (Object obj2 : arrayList) {
                                        if (((Pair) obj2).c != null) {
                                            arrayList2.add(obj2);
                                        }
                                    }
                                    ArrayList arrayList3 = new ArrayList(jz4.q(10, arrayList2));
                                    for (Pair pair : arrayList2) {
                                        arrayList3.add(s0k.a((s0k) pair.b, 0L, 0L, null, 0, (Long) pair.c, 6143));
                                    }
                                    String strH = rr4.h(arrayList3.size(), " map layer downloads to update");
                                    ((ykg) lgjVar.o()).g(gvpVar, new ruw(strH, gvpVar.asSpanRoot()), hvw.a(strH));
                                    s58 s58VarZ = qtyVar3.d().z();
                                    ((Number) khg.x0(s58VarZ.a, false, true, new nb4((Object) s58VarZ, (Object) arrayList3, (byte) 27))).intValue();
                                    String str2 = StringsKt.T("") ? null : "";
                                    if (str2 != null) {
                                        ((ykg) lgjVar.o()).g(gvpVar, new ruw(str2, gvpVar.asSpanRoot()), hvw.a(str2));
                                    }
                                    lgjVar.c(gvpVar);
                                    ee5Var.a();
                                } else {
                                    ee5Var.onError(new q2((byte) 10));
                                }
                                break;
                            default:
                                if (uq50.p(qtyVar3.e)) {
                                    String str3 = qtyVar3.d;
                                    str3.getClass();
                                    new s5d((byte) 2);
                                    gvp gvpVar2 = new gvp(str3, "assignMapLocalIds");
                                    aaa aaaVar2 = aaa.b;
                                    aaaVar2.getClass();
                                    lgj lgjVar2 = new lgj(new anc(new z(aaaVar2), qfj.INFO), (byte) 0);
                                    lgjVar2.f(gvpVar2);
                                    List<s0k> listA2 = qtyVar3.d().z().a();
                                    ArrayList arrayList4 = new ArrayList(jz4.q(10, listA2));
                                    for (s0k s0kVar2 : listA2) {
                                        arrayList4.add(new Pair(s0kVar2, linkedHashMap2.get(s0kVar2.l)));
                                    }
                                    ArrayList<Pair> arrayList5 = new ArrayList();
                                    for (Object obj3 : arrayList4) {
                                        if (((Pair) obj3).c != null) {
                                            arrayList5.add(obj3);
                                        }
                                    }
                                    ArrayList arrayList6 = new ArrayList(jz4.q(10, arrayList5));
                                    for (Pair pair2 : arrayList5) {
                                        s0k s0kVar3 = (s0k) pair2.b;
                                        Long l = (Long) pair2.c;
                                        arrayList6.add(s0k.a(s0kVar3, 0L, l != null ? l.longValue() : s0kVar3.b, null, 0, null, 8189));
                                    }
                                    String strH2 = rr4.h(arrayList6.size(), " map layer downloads to update");
                                    ((ykg) lgjVar2.o()).g(gvpVar2, new ruw(strH2, gvpVar2.asSpanRoot()), hvw.a(strH2));
                                    s58 s58VarZ2 = qtyVar3.d().z();
                                    ((Number) khg.x0(s58VarZ2.a, false, true, new nb4(s58VarZ2, arrayList6, b4))).intValue();
                                    String str4 = !StringsKt.T("") ? "" : null;
                                    if (str4 != null) {
                                        ((ykg) lgjVar2.o()).g(gvpVar2, new ruw(str4, gvpVar2.asSpanRoot()), hvw.a(str4));
                                    }
                                    lgjVar2.c(gvpVar2);
                                    ee5Var.a();
                                } else {
                                    ee5Var.onError(new q2((byte) 10));
                                }
                                break;
                        }
                    }
                }, (byte) 1).d();
                return Unit.a;
        }
    }
}

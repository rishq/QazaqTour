package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class wfj implements mok {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;

    public /* synthetic */ wfj(float f, byte b) {
        this.a = b;
        this.b = f;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x009a  */
    /* JADX WARN: Code duplicated, block: B:23:0x009f  */
    /* JADX WARN: Code duplicated, block: B:25:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:26:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:29:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:30:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:33:0x00da  */
    /* JADX WARN: Code duplicated, block: B:38:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:82:0x00f0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:0x00d4 A[SYNTHETIC] */
    @Override // defpackage.mok
    public final nok b(ook ookVar, List list, long j) {
        int iN;
        int iH;
        Pair pair;
        int iIntValue;
        Iterator it;
        Integer numValueOf;
        Integer num;
        Integer numValueOf2;
        byte b = this.a;
        float f = this.b;
        switch (b) {
            case 0:
                list.getClass();
                int iN2 = ookVar.N(f);
                if (b96.d(j)) {
                    iN = (b96.h(j) - (iN2 * 2)) / 3;
                    if (iN < 0) {
                        iN = 0;
                    }
                } else {
                    List list2 = xfj.a;
                    iN = ookVar.N(42.0f);
                }
                int i = iN + iN2;
                List<znk> list3 = list;
                ArrayList arrayList = new ArrayList(jz4.q(10, list3));
                for (znk znkVar : list3) {
                    if (!((iN >= 0) & (iN >= 0))) {
                        img.a("width and height must be >= 0");
                    }
                    arrayList.add(znkVar.S(e96.h(iN, iN, iN, iN)));
                }
                if (b96.d(j)) {
                    iH = b96.h(j);
                } else {
                    int size = (arrayList.size() * i) - iN2;
                    iH = size >= 0 ? size : 0;
                }
                return ook.w0(ookVar, iH, iN, new vj7(arrayList, i, (byte) 2));
            case 1:
                list.getClass();
                znk znkVar2 = (znk) list.get(0);
                znk znkVar3 = (znk) list.get(1);
                znk znkVar4 = (znk) list.get(2);
                final int iN3 = ookVar.N(f);
                long jA = b96.a(j, 0, 0, 0, 0, 10);
                final jdq jdqVarS = znkVar2.S(jA);
                final jdq jdqVarS2 = znkVar3.S(jA);
                int iM = znkVar4.M(Integer.MAX_VALUE);
                final int i2 = jdqVarS.b + iN3 + jdqVarS2.b + iN3 + iM;
                if (i2 > b96.h(j)) {
                    jdq jdqVarS3 = znkVar4.S(jA);
                    int iH2 = b96.h(j);
                    return ook.w0(ookVar, iH2, e96.f(jdqVarS.c + iN3 + jdqVarS3.c, j), new wx(jdqVarS, iH2, jdqVarS3, iN3, (byte) 1));
                }
                final jdq jdqVarS4 = znkVar4.S(b96.a(jA, 0, iM, 0, 0, 13));
                final int iF = e96.f(Math.max(jdqVarS.c, Math.max(jdqVarS2.c, jdqVarS4.c)), j);
                final int iG = e96.g(i2, j);
                return ook.w0(ookVar, iG, iF, new Function1() { // from class: niw
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        idq idqVar = (idq) obj;
                        idqVar.getClass();
                        int i3 = (iG - i2) / 2;
                        for (jdq jdqVar : iz4.j(jdqVarS, jdqVarS2, jdqVarS4)) {
                            idqVar.r(jdqVar, i3, (iF - jdqVar.c) / 2, 0.0f);
                            i3 += jdqVar.b + iN3;
                        }
                        return Unit.a;
                    }
                });
            default:
                list.getClass();
                int iN4 = ookVar.N(f);
                List list4 = list;
                ArrayList<jdq> arrayList2 = new ArrayList(jz4.q(10, list4));
                Iterator it2 = list4.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((znk) it2.next()).S(b96.a(j, 0, 0, 0, 0, 14)));
                }
                ArrayList arrayList3 = new ArrayList();
                for (jdq jdqVar : arrayList2) {
                    Pair pair2 = (Pair) CollectionsKt.f0(arrayList3);
                    int iIntValue2 = pair2 != null ? ((Number) pair2.c).intValue() + ((jdq) pair2.b).b + iN4 : 0;
                    if (!arrayList3.isEmpty() && jdqVar.b + iIntValue2 > b96.h(j)) {
                        if (b96.d(j)) {
                            iIntValue = b96.h(j);
                        } else {
                            pair = (Pair) CollectionsKt.f0(arrayList3);
                            if (pair != null) {
                                iIntValue = ((Number) pair.c).intValue() + ((jdq) pair.b).b;
                            } else {
                                iIntValue = 0;
                            }
                        }
                        it = arrayList3.iterator();
                        if (it.hasNext()) {
                            numValueOf = Integer.valueOf(((jdq) ((Pair) it.next()).b).c);
                            while (it.hasNext()) {
                                numValueOf2 = Integer.valueOf(((jdq) ((Pair) it.next()).b).c);
                                if (numValueOf.compareTo(numValueOf2) < 0) {
                                    numValueOf = numValueOf2;
                                }
                            }
                            num = numValueOf;
                        } else {
                            num = null;
                        }
                        return ook.w0(ookVar, iIntValue, num != null ? num.intValue() : 0, new xf1(arrayList3, (byte) 7));
                    }
                    arrayList3.add(new Pair(jdqVar, Integer.valueOf(iIntValue2)));
                }
                if (b96.d(j)) {
                    iIntValue = b96.h(j);
                } else {
                    pair = (Pair) CollectionsKt.f0(arrayList3);
                    if (pair != null) {
                        iIntValue = ((Number) pair.c).intValue() + ((jdq) pair.b).b;
                    } else {
                        iIntValue = 0;
                    }
                }
                it = arrayList3.iterator();
                if (it.hasNext()) {
                    num = null;
                } else {
                    numValueOf = Integer.valueOf(((jdq) ((Pair) it.next()).b).c);
                    while (it.hasNext()) {
                        numValueOf2 = Integer.valueOf(((jdq) ((Pair) it.next()).b).c);
                        if (numValueOf.compareTo(numValueOf2) < 0) {
                            numValueOf = numValueOf2;
                        }
                    }
                    num = numValueOf;
                }
                return ook.w0(ookVar, iIntValue, num != null ? num.intValue() : 0, new xf1(arrayList3, (byte) 7));
        }
    }
}

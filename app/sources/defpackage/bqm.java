package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class bqm implements mok {
    public final /* synthetic */ int a;
    public final /* synthetic */ hqw b;
    public final /* synthetic */ hqw c;
    public final /* synthetic */ hqw d;
    public final /* synthetic */ hqw e;

    public bqm(int i, hqw hqwVar, hqw hqwVar2, hqw hqwVar3, hqw hqwVar4) {
        this.a = i;
        this.b = hqwVar;
        this.c = hqwVar2;
        this.d = hqwVar3;
        this.e = hqwVar4;
    }

    @Override // defpackage.mok
    public final nok b(ook ookVar, List list, final long j) {
        list.getClass();
        List list2 = list;
        final ArrayList arrayList = new ArrayList(jz4.q(10, list2));
        Iterator it = list2.iterator();
        int i = 0;
        while (true) {
            boolean zHasNext = it.hasNext();
            hqw hqwVar = this.b;
            if (!zHasNext) {
                int iCeil = (int) Math.ceil(arrayList.size() / 3.0f);
                int iMax = (Math.max(iCeil - 1, 0) * this.a) + (hqwVar.g() * iCeil);
                int iH = b96.h(j);
                final int i2 = this.a;
                final hqw hqwVar2 = this.b;
                final hqw hqwVar3 = this.d;
                final hqw hqwVar4 = this.e;
                return ook.w0(ookVar, iH, iMax, new Function1() { // from class: aqm
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        idq idqVar = (idq) obj;
                        idqVar.getClass();
                        int i3 = 0;
                        for (Object obj2 : CollectionsKt.R0(arrayList, 3, 3, true)) {
                            int i4 = i3 + 1;
                            if (i3 < 0) {
                                iz4.p();
                                throw null;
                            }
                            int i5 = 0;
                            for (Object obj3 : (List) obj2) {
                                int i6 = i5 + 1;
                                if (i5 < 0) {
                                    iz4.p();
                                    throw null;
                                }
                                jdq jdqVar = (jdq) obj3;
                                int i7 = i3 > 0 ? i2 : 0;
                                int i8 = cqm.a;
                                int iG = (hqwVar2.g() * i3) + i7;
                                if (i5 != 0) {
                                    long j2 = j;
                                    if (i5 == 1) {
                                        idqVar.r(jdqVar, (b96.h(j2) / 2) - (hqwVar3.g() / 2), iG, 0.0f);
                                    } else if (i5 == 2) {
                                        idqVar.r(jdqVar, b96.h(j2) - hqwVar4.g(), iG, 0.0f);
                                    }
                                } else {
                                    idqVar.r(jdqVar, 0, iG, 0.0f);
                                }
                                i5 = i6;
                            }
                            i3 = i4;
                        }
                        return Unit.a;
                    }
                });
            }
            Object next = it.next();
            int i3 = i + 1;
            if (i < 0) {
                iz4.p();
                throw null;
            }
            jdq jdqVarS = ((znk) next).S(j);
            hqwVar.h(Math.max(hqwVar.g(), jdqVarS.c));
            int i4 = i % 3;
            if (i4 == 0) {
                hqw hqwVar5 = this.c;
                hqwVar5.h(Math.max(hqwVar5.g(), jdqVarS.b));
            } else if (i4 == 1) {
                hqw hqwVar6 = this.d;
                hqwVar6.h(Math.max(hqwVar6.g(), jdqVarS.b));
            } else if (i4 == 2) {
                hqw hqwVar7 = this.e;
                hqwVar7.h(Math.max(hqwVar7.g(), jdqVarS.b));
            }
            arrayList.add(jdqVarS);
            i = i3;
        }
    }
}

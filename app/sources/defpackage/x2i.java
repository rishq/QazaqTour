package defpackage;

import java.util.ArrayList;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class x2i implements Function1 {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;

    public /* synthetic */ x2i(int i, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, ArrayList arrayList5, int i2) {
        this.c = i;
        this.e = arrayList;
        this.f = arrayList2;
        this.g = arrayList3;
        this.h = arrayList4;
        this.i = arrayList5;
        this.d = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        int i = this.d;
        Object obj2 = this.i;
        Object obj3 = this.h;
        Object obj4 = this.g;
        Object obj5 = this.f;
        Object obj6 = this.e;
        int i2 = this.c;
        switch (b) {
            case 0:
                ja3 ja3Var = (ja3) obj6;
                jdq jdqVar = (jdq) obj5;
                jdq jdqVar2 = (jdq) obj4;
                jdq jdqVar3 = (jdq) obj3;
                idq idqVar = (idq) obj;
                idqVar.getClass();
                idqVar.h(jdqVar, 0, ja3Var.a(jdqVar.c, i2), 0.0f);
                idqVar.h(jdqVar2, b96.h(((b96) obj2).a) - jdqVar2.b, ja3Var.a(jdqVar2.c, i2), 0.0f);
                idqVar.h(jdqVar3, i, ja3Var.a(jdqVar3.c, i2), 0.0f);
                return Unit.a;
            default:
                ArrayList arrayList = (ArrayList) obj5;
                ArrayList arrayList2 = (ArrayList) obj4;
                ArrayList arrayList3 = (ArrayList) obj3;
                ArrayList arrayList4 = (ArrayList) obj2;
                idq idqVar2 = (idq) obj;
                idqVar2.getClass();
                int i3 = i2;
                int i4 = 0;
                for (Object obj7 : (ArrayList) obj6) {
                    int i5 = i4 + 1;
                    if (i4 < 0) {
                        iz4.p();
                        throw null;
                    }
                    int iIntValue = ((Number) obj7).intValue();
                    int iIntValue2 = ((Number) arrayList.get(i4)).intValue() + i3;
                    jdq jdqVar4 = (jdq) arrayList2.get(i4);
                    ArrayList arrayList5 = arrayList2;
                    idqVar2.r(jdqVar4, 0, iIntValue2 - swi.B(jdqVar4), 0.0f);
                    jdq jdqVar5 = (jdq) arrayList3.get(i4);
                    idqVar2.r(jdqVar5, i - jdqVar5.b, iIntValue2 - swi.B(jdqVar5), 0.0f);
                    jdq jdqVar6 = (jdq) CollectionsKt.W(i4, arrayList4);
                    if (jdqVar6 != null) {
                        idqVar2.r(jdqVar6, 0, ((i2 - jdqVar6.c) / 2) + i3 + iIntValue, 0.0f);
                    }
                    i3 += iIntValue + i2;
                    arrayList2 = arrayList5;
                    i4 = i5;
                }
                return Unit.a;
        }
    }

    public /* synthetic */ x2i(ja3 ja3Var, jdq jdqVar, int i, jdq jdqVar2, b96 b96Var, jdq jdqVar3, int i2) {
        this.e = ja3Var;
        this.f = jdqVar;
        this.c = i;
        this.g = jdqVar2;
        this.i = b96Var;
        this.h = jdqVar3;
        this.d = i2;
    }
}

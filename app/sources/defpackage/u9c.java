package defpackage;

import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class u9c implements Function1 {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ b5c c;
    public final /* synthetic */ List d;

    public /* synthetic */ u9c(b5c b5cVar, List list) {
        this.c = b5cVar;
        this.d = list;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        List<Pair> list = this.d;
        b5c b5cVar = this.c;
        switch (b) {
            case 0:
                a5c a5cVar = (a5c) obj;
                a5cVar.getClass();
                a5cVar.o();
                a5cVar.n();
                for (Pair pair : list) {
                    double dDoubleValue = ((Number) pair.b).doubleValue();
                    List<Pair> list2 = (List) pair.c;
                    a5cVar.f(dDoubleValue);
                    a5c a5cVar2 = new a5c();
                    a5cVar2.o();
                    a5cVar2.b.add(b5cVar);
                    for (Pair pair2 : list2) {
                        double dDoubleValue2 = ((Number) pair2.b).doubleValue();
                        double dDoubleValue3 = ((Number) pair2.c).doubleValue();
                        a5cVar2.f(dDoubleValue2);
                        a5cVar2.f(dDoubleValue3);
                    }
                    Unit unit = Unit.a;
                    a5cVar.b.add(a5cVar2.c());
                }
                break;
            default:
                a5c a5cVar3 = (a5c) obj;
                a5cVar3.getClass();
                a5cVar3.o();
                a5cVar3.b.add(b5cVar);
                for (Pair pair3 : list) {
                    double dDoubleValue4 = ((Number) pair3.b).doubleValue();
                    long jLongValue = ((Number) pair3.c).longValue();
                    a5cVar3.f(dDoubleValue4);
                    a5cVar3.l((jLongValue >> 16) & 255, (jLongValue >> 8) & 255, jLongValue & 255, 1.0d);
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ u9c(List list, b5c b5cVar) {
        this.d = list;
        this.c = b5cVar;
    }
}

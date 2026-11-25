package defpackage;

import io.netty.handler.codec.http.HttpConstants;
import kotlin.Unit;
import kotlin.coroutines.h;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class y6b implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ y6b(Object obj, Object obj2, Object obj3, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        Object obj2 = this.c;
        Object obj3 = this.d;
        Object obj4 = this.e;
        switch (b) {
            case 0:
                p5b p5bVar = (p5b) obj;
                p5bVar.getClass();
                ln1.f0((to6) obj2, null, null, new x6b((vhi) obj3, p5bVar, (t5b) obj4, null, (byte) 0), 3);
                break;
            default:
                k730 k730Var = (k730) obj4;
                m7i m7iVar = (m7i) obj3;
                zhf zhfVar = (zhf) obj2;
                h hVar = h.b;
                if (zhfVar.isDispatchNeeded(hVar)) {
                    zhfVar.dispatch(hVar, new a6e(m7iVar, k730Var, HttpConstants.CR));
                } else {
                    m7iVar.c(k730Var);
                }
                break;
        }
        return Unit.a;
    }
}

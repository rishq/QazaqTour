package defpackage;

import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class m7o extends v4e implements y3e {
    public static final m7o b = new m7o(3, n7o.class, "register", "register(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        n7o n7oVar = (n7o) obj;
        wdv wdvVar = (wdv) obj2;
        long j = n7oVar.a;
        if (j <= 0) {
            wdvVar.f = Unit.a;
        } else {
            z21 z21Var = new z21(wdvVar, n7oVar, (byte) 18);
            wdvVar.getClass();
            CoroutineContext coroutineContext = wdvVar.b;
            wdvVar.d = cn1.P(coroutineContext).o(j, z21Var, coroutineContext);
        }
        return Unit.a;
    }
}

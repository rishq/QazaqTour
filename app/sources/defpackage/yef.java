package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class yef extends v4e implements c4e {
    @Override // defpackage.c4e
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        long j = ((u9f) obj).a;
        String str = (String) obj2;
        hff hffVar = (hff) obj3;
        str.getClass();
        hffVar.getClass();
        nff nffVar = (nff) this.receiver;
        nffVar.getClass();
        nffVar.f.b(j, hffVar.toAnalyticsEnumeration(), (Integer) obj4, (Integer) obj5);
        dl20 dl20Var = nffVar.c;
        dl20Var.getClass();
        dff dffVar = new dff(j, str);
        qxa qxaVar = dl20Var.c;
        if (qxaVar != null) {
            ((p8b) qxaVar).b(dffVar);
        }
        ln1.f0(a930.G(dl20Var), null, null, new qs00(dl20Var, dffVar, (Continuation) null, (byte) 29), 3);
        return Unit.a;
    }
}

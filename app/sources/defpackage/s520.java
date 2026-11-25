package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class s520 extends lwx implements Function2 {
    public /* synthetic */ Object h;

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        s520 s520Var = new s520(2, continuation);
        s520Var.h = obj;
        return s520Var;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((s520) create((s56) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        s56 s56Var = (s56) this.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        List<s56.a> users = s56Var.getUsers();
        ArrayList arrayList = new ArrayList(jz4.q(10, users));
        Iterator<T> it = users.iterator();
        while (it.hasNext()) {
            Object domain = t56.toDomain((s56.a) it.next());
            hzg.W(domain);
            arrayList.add((ruk) domain);
        }
        return arrayList;
    }
}

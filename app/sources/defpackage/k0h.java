package defpackage;

import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class k0h extends lwx implements Function2 {
    public /* synthetic */ Object h;

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        k0h k0hVar = new k0h(2, continuation);
        k0hVar.h = obj;
        return k0hVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((k0h) create((v6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        v6.a aVar;
        v6.a aVar2;
        v6 v6Var = (v6) this.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        List lists = v6Var.getLists();
        Long id = (lists == null || (aVar2 = (v6.a) CollectionsKt.firstOrNull(lists)) == null) ? null : aVar2.getId();
        List lists2 = v6Var.getLists();
        Long ownerId = (lists2 == null || (aVar = (v6.a) CollectionsKt.firstOrNull(lists2)) == null) ? null : aVar.getOwnerId();
        if (id != null && ownerId != null) {
            return new Pair(new l220(id.longValue()), new h0t(ownerId.longValue()));
        }
        k530.f("List ID and owner ID not found in list invitation response");
        return null;
    }
}

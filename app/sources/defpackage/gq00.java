package defpackage;

import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class gq00 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ tnt j;
    public final /* synthetic */ long k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gq00(tnt tntVar, long j, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = tntVar;
        this.k = j;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.h) {
            case 0:
                return new gq00(this.j, this.k, continuation, (byte) 0);
            default:
                return new gq00(this.j, this.k, continuation, (byte) 1);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        to6 to6Var = (to6) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.h) {
            case 0:
                break;
        }
        return ((gq00) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) throws Exception {
        List list;
        List list2;
        byte b = this.h;
        tnt tntVar = this.j;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    nq00 nq00Var = (nq00) tntVar.b;
                    String remoteModelId = mq00.Waypoints.getRemoteModelId();
                    String remoteAttributeId = lq00.WaypointDescription.getRemoteAttributeId();
                    this.i = true;
                    obj = nq00Var.a(remoteModelId, remoteAttributeId, this.k, this);
                    if (obj == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (!z) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                lbt lbtVar = (lbt) obj;
                Object obj2 = lbtVar.b;
                kbt kbtVar = lbtVar.a;
                List list3 = (List) obj2;
                if (kbtVar.b() && (list = list3) != null && !list.isEmpty()) {
                    return list3.get(0);
                }
                if (kbtVar.b()) {
                    throw new Exception("error retrieving description translation");
                }
                throw new Exception(kbtVar.d);
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    nq00 nq00Var2 = (nq00) tntVar.b;
                    String remoteModelId2 = mq00.Waypoints.getRemoteModelId();
                    String remoteAttributeId2 = lq00.WaypointTitle.getRemoteAttributeId();
                    this.i = true;
                    obj = nq00Var2.a(remoteModelId2, remoteAttributeId2, this.k, this);
                    if (obj == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (!z2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                lbt lbtVar2 = (lbt) obj;
                Object obj3 = lbtVar2.b;
                kbt kbtVar2 = lbtVar2.a;
                List list4 = (List) obj3;
                if (kbtVar2.b() && (list2 = list4) != null && !list2.isEmpty()) {
                    return list4.get(0);
                }
                if (kbtVar2.b()) {
                    throw new Exception("error retrieving title translation");
                }
                throw new Exception(kbtVar2.d);
        }
    }
}

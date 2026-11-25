package defpackage;

import com.qazaqtour.model.rpc.response.UserCollectionResponse;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ode extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public /* synthetic */ Object i;
    public final /* synthetic */ wde j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ode(wde wdeVar, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = wdeVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        wde wdeVar = this.j;
        switch (b) {
            case 0:
                ode odeVar = new ode(wdeVar, continuation, (byte) 0);
                odeVar.i = obj;
                return odeVar;
            default:
                ode odeVar2 = new ode(wdeVar, continuation, (byte) 1);
                odeVar2.i = obj;
                return odeVar2;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((ode) create((kea) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((ode) create((UserCollectionResponse) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        wde wdeVar = this.j;
        Object obj2 = this.i;
        switch (b) {
            case 0:
                kea keaVar = (kea) obj2;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                tfj tfjVarA = wdeVar.e.a();
                long j = keaVar.a;
                List<String> list = keaVar.b;
                tfj.i(tfjVarA, "GarminDataRepositoryImpl", "Garmin GET /garmin/users success: userId=" + j + ", permissions=" + list, null, 12);
                ArrayList arrayList = new ArrayList();
                for (String str : list) {
                    str.getClass();
                    gee geeVar = str.equals("ACTIVITY_EXPORT") ? gee.ACTIVITY_EXPORT : str.equals("COURSE_IMPORT") ? gee.COURSE_IMPORT : null;
                    if (geeVar != null) {
                        arrayList.add(geeVar);
                    }
                }
                return new uj4(arrayList);
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                wq10 wq10VarA = wdeVar.d.A((UserCollectionResponse) obj2);
                if (wq10VarA != null) {
                    return wq10VarA;
                }
                k530.f("Failed to parse user collection response");
                return null;
        }
    }
}

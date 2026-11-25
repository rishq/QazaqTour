package defpackage;

import com.qazaqtour.model.rpc.request.UpdateProfileRequest;
import com.qazaqtour.model.rpc.response.UserCollectionResponse;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class wnk extends lwx implements Function2 {
    public boolean h;
    public final /* synthetic */ wq10 i;
    public final /* synthetic */ xnk j;
    public final /* synthetic */ lvw k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wnk(wq10 wq10Var, xnk xnkVar, lvw lvwVar, Continuation continuation) {
        super(2, continuation);
        this.i = wq10Var;
        this.j = xnkVar;
        this.k = lvwVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new wnk(this.i, this.j, this.k, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((wnk) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        UpdateProfileRequest.UpdateCalorieRequest updateCalorieRequest;
        Object objB;
        xnk xnkVar = this.j;
        xyx xyxVar = xnkVar.o;
        s9 s9Var = xnkVar.l;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.h;
        byte b = 1;
        Continuation continuation = null;
        if (!z) {
            hzg.W(obj);
            wq10 wq10Var = this.i;
            String firstName = wq10Var.getFirstName();
            String lastName = wq10Var.getLastName();
            String strL = s9Var.a.k.l();
            String strJ = s9Var.a.k.j();
            String strValueOf = String.valueOf(wq10Var.isMetric());
            String strValueOf2 = String.valueOf(xyxVar.a.d());
            boolean zA = xyxVar.a.a();
            String strC = xyxVar.a.c();
            if (wq10Var.getCalorieInfo() != null) {
                qx3 calorieInfo = wq10Var.getCalorieInfo();
                calorieInfo.getClass();
                updateCalorieRequest = new UpdateProfileRequest.UpdateCalorieRequest(calorieInfo);
            } else {
                updateCalorieRequest = null;
            }
            UpdateProfileRequest updateProfileRequest = new UpdateProfileRequest(firstName, lastName, strL, strJ, strValueOf, strValueOf2, zA, strC, null, updateCalorieRequest, xnkVar.n.a.e0(), null, s9Var.a.k.f());
            yza yzaVar = xnkVar.p;
            f4k f4kVar = new f4k(xnkVar, updateProfileRequest, continuation, b);
            this.h = true;
            objB = yzaVar.b(f4kVar, this);
            if (objB == vo6Var) {
                return vo6Var;
            }
        } else {
            if (!z) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
            objB = ((gct) obj).b;
        }
        Throwable thB = gct.b(objB);
        if (thB == null) {
            UserCollectionResponse userCollectionResponse = (UserCollectionResponse) objB;
            if (cn3.Y(userCollectionResponse)) {
                Iterator it = gzx.b(userCollectionResponse.getErrors()).iterator();
                while (it.hasNext()) {
                    xnkVar.B((String) it.next());
                }
            }
        } else {
            this.k.d.e(vzd.c, "syncDeviceToServer Failed", thB, new LinkedHashMap(), new LinkedHashSet());
            xnkVar.B(tos.a.b(thB.getClass()).A() + ": " + thB.getMessage());
        }
        return Unit.a;
    }
}

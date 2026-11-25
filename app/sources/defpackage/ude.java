package defpackage;

import com.alltrails.alltrails.util.network.ExecuteNetworkCall$ResponseFailureException;
import com.alltrails.model.rpc.Error;
import com.alltrails.model.rpc.ErrorCollection;
import com.alltrails.model.rpc.response.UserCollectionResponse;
import com.google.gson.Gson;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ude extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ wde j;
    public final /* synthetic */ String k;
    public final /* synthetic */ String l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ude(wde wdeVar, String str, String str2, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = wdeVar;
        this.k = str;
        this.l = str2;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.h) {
            case 0:
                return new ude(this.j, this.k, this.l, continuation, (byte) 0);
            default:
                return new ude(this.j, this.k, this.l, continuation, (byte) 1);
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
        return ((ude) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:52:0x00d4  */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object objC;
        Object objC2;
        Object fctVar;
        aee aeeVar;
        ErrorCollection errors;
        List<Error> errors2;
        Error error;
        switch (this.h) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    wde wdeVar = this.j;
                    tde tdeVar = new tde(wdeVar, this.k, this.l, null, (byte) 0);
                    this.i = true;
                    objC = wdeVar.c(tdeVar, this);
                    if (objC == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (!z) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objC = ((gct) obj).b;
                }
                return new gct(objC);
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                Object obj2 = null;
                boolean z3 = false;
                wde wdeVar2 = this.j;
                if (!z2) {
                    hzg.W(obj);
                    tde tdeVar2 = new tde(wdeVar2, this.k, this.l, z3 ? 1 : 0, (byte) 1);
                    this.i = true;
                    objC2 = wdeVar2.c(tdeVar2, this);
                    if (objC2 == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (!z2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objC2 = ((gct) obj).b;
                }
                Throwable thB = gct.b(objC2);
                if (thB == null) {
                    return kde.a;
                }
                tfj.k(wdeVar2.e.a(), "GarminDataRepositoryImpl", "Garmin PKCE token exchange failed", thB, null, null, 24);
                Gson gson = wdeVar2.i;
                try {
                    ExecuteNetworkCall$ResponseFailureException executeNetworkCall$ResponseFailureException = thB instanceof ExecuteNetworkCall$ResponseFailureException ? (ExecuteNetworkCall$ResponseFailureException) thB : null;
                    UserCollectionResponse userCollectionResponse = (UserCollectionResponse) gson.fromJson(executeNetworkCall$ResponseFailureException != null ? executeNetworkCall$ResponseFailureException.d : null, UserCollectionResponse.class);
                    fctVar = (userCollectionResponse != null && (errors = userCollectionResponse.getErrors()) != null && (errors2 = errors.getErrors()) != null && (error = (Error) CollectionsKt.firstOrNull(errors2)) != null) ? error.getCode() : null;
                    break;
                } catch (Throwable th) {
                    ect ectVar = gct.c;
                    fctVar = new fct(th);
                }
                boolean z4 = fctVar instanceof fct;
                Object obj3 = fctVar;
                if (z4) {
                    obj3 = null;
                }
                String str = (String) obj3;
                aee.Companion.getClass();
                if (str != null) {
                    for (Object obj4 : aee.getEntries()) {
                        if (Intrinsics.f(((aee) obj4).getErrorCode(), str)) {
                            obj2 = obj4;
                            aeeVar = (aee) obj2;
                            if (aeeVar == null) {
                                aeeVar = aee.Other;
                            }
                            if (aeeVar == null) {
                                aeeVar = aee.Other;
                            }
                        }
                    }
                    aeeVar = (aee) obj2;
                    if (aeeVar == null) {
                        aeeVar = aee.Other;
                    }
                    if (aeeVar == null) {
                        aeeVar = aee.Other;
                    }
                } else {
                    aeeVar = aee.Other;
                }
                return new jde(aeeVar);
        }
    }
}

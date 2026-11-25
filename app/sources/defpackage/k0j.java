package defpackage;

import com.qazaqtour.qazaqtour.apiclient.IQazaqTourService;
import com.qazaqtour.model.rpc.response.UserListCollectionResponse;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class k0j extends lwx implements Function2 {
    public byte h;
    public final /* synthetic */ o0j i;
    public final /* synthetic */ String j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0j(o0j o0jVar, String str, Continuation continuation) {
        super(2, continuation);
        this.i = o0jVar;
        this.j = str;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new k0j(this.i, this.j, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((k0j) create((fvp) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        byte b = this.h;
        o0j o0jVar = this.i;
        if (b == 0) {
            hzg.W(obj);
            IQazaqTourService iQazaqTourService = o0jVar.a;
            this.h = (byte) 1;
            obj = iQazaqTourService.getListBySlugSuspend(this.j, this);
            if (obj != vo6Var) {
            }
        }
        if (b != 1) {
            if (b == 2) {
                hzg.W(obj);
                return obj;
            }
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        hzg.W(obj);
        List<UserListCollectionResponse.NetworkUserList> userLists = ((UserListCollectionResponse) obj).getUserLists();
        userLists.getClass();
        UserListCollectionResponse.NetworkUserList networkUserList = (UserListCollectionResponse.NetworkUserList) CollectionsKt.U(userLists);
        long remoteId = networkUserList.getRemoteId();
        long ownerId = networkUserList.getOwnerId();
        this.h = (byte) 2;
        Object objD = o0jVar.d(remoteId, ownerId, networkUserList, this);
        return objD == vo6Var ? vo6Var : objD;
    }
}

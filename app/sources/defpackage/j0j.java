package defpackage;

import com.alltrails.alltrails.apiclient.IAllTrailsService;
import com.alltrails.model.rpc.response.UserListCollectionResponse;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class j0j extends lwx implements Function2 {
    public boolean h;
    public /* synthetic */ Object i;
    public final /* synthetic */ long j;
    public final /* synthetic */ o0j k;
    public final /* synthetic */ long l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0j(long j, long j2, o0j o0jVar, Continuation continuation) {
        super(2, continuation);
        this.j = j;
        this.k = o0jVar;
        this.l = j2;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        o0j o0jVar = this.k;
        j0j j0jVar = new j0j(this.j, this.l, o0jVar, continuation);
        j0jVar.i = obj;
        return j0jVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((j0j) create((fvp) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Integer itemsCount;
        fvp fvpVar = (fvp) this.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.h;
        if (!z) {
            hzg.W(obj);
            IAllTrailsService.IdArrayRequest idArrayRequest = new IAllTrailsService.IdArrayRequest(this.j);
            IAllTrailsService iAllTrailsService = this.k.a;
            this.i = fvpVar;
            this.h = true;
            obj = iAllTrailsService.getListsSuspend(idArrayRequest, this);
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
        List<UserListCollectionResponse.NetworkUserList> userLists = ((UserListCollectionResponse) obj).getUserLists();
        userLists.getClass();
        UserListCollectionResponse.NetworkUserList networkUserList = (UserListCollectionResponse.NetworkUserList) CollectionsKt.U(userLists);
        networkUserList.setUserId(this.l);
        hli hliVar = ili.Companion;
        i2l metadata = networkUserList.getMetadata();
        int iIntValue = (metadata == null || (itemsCount = metadata.getItemsCount()) == null) ? 0 : itemsCount.intValue();
        hliVar.getClass();
        fvpVar.a.m(new dvp("item_count", Integer.valueOf(iIntValue)), fvpVar.b);
        return networkUserList;
    }
}

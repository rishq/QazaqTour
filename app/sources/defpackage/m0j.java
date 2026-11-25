package defpackage;

import com.alltrails.alltrails.apiclient.EndpointGetMaps;
import com.alltrails.alltrails.apiclient.IAllTrailsService;
import com.alltrails.model.rpc.response.MapCollectionResponse;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class m0j extends lwx implements Function2 {
    public EndpointGetMaps.IdArrayMediumRequest h;
    public boolean i;
    public /* synthetic */ Object j;
    public final /* synthetic */ List k;
    public final /* synthetic */ o0j l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0j(List list, o0j o0jVar, Continuation continuation) {
        super(2, continuation);
        this.k = list;
        this.l = o0jVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        m0j m0jVar = new m0j(this.k, this.l, continuation);
        m0jVar.j = obj;
        return m0jVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((m0j) create((fvp) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        EndpointGetMaps.IdArrayMediumRequest idArrayMediumRequest;
        fvp fvpVar = (fvp) this.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.i;
        if (!z) {
            hzg.W(obj);
            EndpointGetMaps.IdArrayMediumRequest idArrayMediumRequest2 = new EndpointGetMaps.IdArrayMediumRequest(this.k);
            IAllTrailsService iAllTrailsService = this.l.a;
            this.j = fvpVar;
            this.h = idArrayMediumRequest2;
            this.i = true;
            Object mapsSuspend = iAllTrailsService.getMapsSuspend(idArrayMediumRequest2, this);
            if (mapsSuspend == vo6Var) {
                return vo6Var;
            }
            obj = mapsSuspend;
            idArrayMediumRequest = idArrayMediumRequest2;
        } else {
            if (!z) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            idArrayMediumRequest = this.h;
            hzg.W(obj);
        }
        List<b40> maps = ((MapCollectionResponse) obj).getMaps();
        hli hliVar = ili.Companion;
        int size = maps.size();
        hliVar.getClass();
        dvp dvpVar = new dvp("item_count", Integer.valueOf(size));
        ofy ofyVar = fvpVar.a;
        eaz eazVar = fvpVar.b;
        ofyVar.m(dvpVar, eazVar);
        String detail = idArrayMediumRequest.getDetail();
        detail.getClass();
        fvpVar.a.m(new dvp("depth", detail), eazVar);
        return maps;
    }
}

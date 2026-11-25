package defpackage;

import com.alltrails.alltrails.ui.parks.ParkActivityNavigationBehavior;
import com.alltrails.alltrails.ui.parks.b;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class amp extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ b i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ amp(byte b, b bVar, Continuation continuation) {
        super(2, continuation);
        this.h = b;
        this.i = bVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        b bVar = this.i;
        switch (b) {
            case 0:
                return new amp((byte) 0, bVar, continuation);
            default:
                return new amp((byte) 1, bVar, continuation);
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
        return ((amp) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Continuation continuation = null;
        Object[] objArr = 0;
        switch (this.h) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                b bVar = this.i;
                if (((ParkActivityNavigationBehavior) bVar.w.getValue()) instanceof ParkActivityNavigationBehavior.WelcomeToParkAutoDownload) {
                    spu spuVar = bVar.d;
                    spuVar.getClass();
                    Boolean bool = (Boolean) spuVar.b.h("ParkAutoDownloadHandledKey");
                    if (!(bool != null ? bool.booleanValue() : false)) {
                        ln1.f0(a930.G(bVar), null, null, new xko((Object) bVar.c.d, (Object) new ibd(bVar, continuation, (byte) 25), continuation, (byte) 21), 3);
                    }
                }
                break;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                b bVar2 = this.i;
                byte b = 1;
                uq50.O(new ced(new d1o(new vz2((ycd[]) CollectionsKt.M0(iz4.j(ued.c(bVar2.z, new dmp(b, bVar2, continuation)), ued.c(bVar2.A, new dmp(objArr == true ? 1 : 0, bVar2, continuation)), ued.c(bVar2.B, new dmp((byte) 2, bVar2, continuation)), ued.c(bVar2.u, new emp(b, bVar2, continuation)), oo3.s(bVar2.r.c), ((zif) bVar2.q).a(ffe.b), j740.v(bVar2.t.u()))).toArray(new ycd[0]), (byte) 8), bVar2, (byte) 14), new mth(2, bVar2, b.class, "updateState", "updateState(Lcom/alltrails/parks/ui/ParkPageResult;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, (byte) 17), (byte) 2), a930.G(bVar2));
                break;
        }
        return Unit.a;
    }
}

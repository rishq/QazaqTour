package defpackage;

import com.qazaqtour.qazaqtour.ui.homepage.HomepageActivity;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ywf extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public /* synthetic */ Object i;
    public final /* synthetic */ HomepageActivity j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ywf(byte b, HomepageActivity homepageActivity, Continuation continuation) {
        super(2, continuation);
        this.h = b;
        this.j = homepageActivity;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        HomepageActivity homepageActivity = this.j;
        switch (b) {
            case 0:
                ywf ywfVar = new ywf((byte) 0, homepageActivity, continuation);
                ywfVar.i = obj;
                return ywfVar;
            default:
                ywf ywfVar2 = new ywf((byte) 1, homepageActivity, continuation);
                ywfVar2.i = obj;
                return ywfVar2;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Continuation continuation = (Continuation) obj2;
        switch (this.h) {
            case 0:
                break;
        }
        return ((ywf) create(obj, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        HomepageActivity homepageActivity = this.j;
        Object obj2 = this.i;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((xi9) obj2).a(homepageActivity);
                return Unit.a;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                b0g b0gVar = (b0g) obj2;
                if (b0gVar == null || !(b0gVar instanceof b0g)) {
                    k530.a();
                    return null;
                }
                int i = HomepageActivity.O1;
                e6x e6xVar = homepageActivity.G1;
                Boolean bool = Boolean.TRUE;
                e6xVar.getClass();
                e6xVar.m(null, bool);
                return Unit.a;
        }
    }
}

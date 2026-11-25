package defpackage;

import com.qazaqtour.qazaqtour.ui.settings.facebookconnection.FacebookConnectionFragment;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class t7c extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public /* synthetic */ Object i;
    public final /* synthetic */ FacebookConnectionFragment j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t7c(Continuation continuation, FacebookConnectionFragment facebookConnectionFragment, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = facebookConnectionFragment;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        FacebookConnectionFragment facebookConnectionFragment = this.j;
        switch (b) {
            case 0:
                t7c t7cVar = new t7c(continuation, facebookConnectionFragment, (byte) 0);
                t7cVar.i = obj;
                return t7cVar;
            default:
                t7c t7cVar2 = new t7c(continuation, facebookConnectionFragment, (byte) 1);
                t7cVar2.i = obj;
                return t7cVar2;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Continuation continuation = (Continuation) obj2;
        switch (this.h) {
            case 0:
                break;
        }
        return ((t7c) create(obj, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        FacebookConnectionFragment facebookConnectionFragment = this.j;
        Object obj2 = this.i;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                z7c z7cVar = (z7c) obj2;
                if (z7cVar != null) {
                    if (z7cVar instanceof y7c) {
                        ArrayList arrayList = ((y7c) z7cVar).a;
                        us5 us5Var = FacebookConnectionFragment.k;
                        facebookConnectionFragment.c0(arrayList);
                    } else if (z7cVar instanceof x7c) {
                        List list = ((x7c) z7cVar).b;
                        if (!list.isEmpty()) {
                            us5 us5Var2 = FacebookConnectionFragment.k;
                            facebookConnectionFragment.c0(list);
                        }
                    }
                    return Unit.a;
                }
                k530.a();
                return null;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                a8c a8cVar = (a8c) obj2;
                if (a8cVar != null) {
                    a8cVar.a(facebookConnectionFragment);
                }
                return Unit.a;
        }
    }
}

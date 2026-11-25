package defpackage;

import com.alltrails.alltrails.ui.navigator.a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class pdm extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ a i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pdm(a aVar, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.i = aVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        a aVar = this.i;
        switch (b) {
            case 0:
                return new pdm(aVar, continuation, (byte) 0);
            default:
                return new pdm(aVar, continuation, (byte) 1);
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
        return ((pdm) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object value;
        byte b = this.h;
        a aVar = this.i;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                i3m i3mVar = aVar.b2;
                boolean z = ((ypm) aVar.E6().getValue()).b.q;
                i3mVar.getClass();
                i3mVar.c.b(new aon(Boolean.FALSE, z ? eo0.ActiveRecordingNavigatorMap : eo0.PreRecordingNavigatorMap, Boolean.valueOf(i3mVar.h.isConnected())));
                break;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                jv20 jv20Var = aVar.h;
                jv20Var.h = null;
                e6x e6xVar = jv20Var.d;
                do {
                    value = e6xVar.getValue();
                } while (!e6xVar.k(value, qv20.a((qv20) value, isg.H(new h50[0]), null, null, false, 10)));
                break;
        }
        return Unit.a;
    }
}

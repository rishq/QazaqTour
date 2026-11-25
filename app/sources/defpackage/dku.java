package defpackage;

import com.qazaqtour.saved.area.ui.SavedAreasFragment;
import io.netty.handler.codec.http.HttpConstants;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class dku extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ SavedAreasFragment j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dku(SavedAreasFragment savedAreasFragment, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = savedAreasFragment;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        SavedAreasFragment savedAreasFragment = this.j;
        switch (b) {
            case 0:
                return new dku(savedAreasFragment, continuation, (byte) 0);
            default:
                return new dku(savedAreasFragment, continuation, (byte) 1);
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
        return ((dku) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        SavedAreasFragment savedAreasFragment = this.j;
        Continuation continuation = null;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    e1s e1sVar = ((uku) savedAreasFragment.b.getValue()).d.e;
                    jit jitVar = new jit(savedAreasFragment, (Continuation) null, HttpConstants.CR);
                    e1sVar.getClass();
                    this.i = true;
                    if (uq50.r(e1sVar, jitVar, this) == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (!z) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                k530.f("SharedFlow never completes, this call should never return.");
                return null;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    m7i lifecycle = savedAreasFragment.getViewLifecycleOwner().getLifecycle();
                    k7i k7iVar = k7i.STARTED;
                    dku dkuVar = new dku(savedAreasFragment, continuation, (byte) 0);
                    this.i = true;
                    if (e78.P(lifecycle, k7iVar, dkuVar, this) == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (!z2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
        }
    }
}

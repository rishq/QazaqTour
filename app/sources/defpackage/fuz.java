package defpackage;

import android.content.Context;
import com.qazaqtour.qazaqtour.ui.sharing.ShareActivity;
import com.qazaqtour.qazaqtour.ui.trail.TrailDetailsFragment;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class fuz extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ TrailDetailsFragment i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fuz(byte b, TrailDetailsFragment trailDetailsFragment, Continuation continuation) {
        super(2, continuation);
        this.h = b;
        this.i = trailDetailsFragment;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        TrailDetailsFragment trailDetailsFragment = this.i;
        switch (b) {
            case 0:
                return new fuz((byte) 0, trailDetailsFragment, continuation);
            case 1:
                return new fuz((byte) 1, trailDetailsFragment, continuation);
            default:
                return new fuz((byte) 2, trailDetailsFragment, continuation);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        to6 to6Var = (to6) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.h) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((fuz) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object value;
        byte b = this.h;
        boolean z = false;
        TrailDetailsFragment trailDetailsFragment = this.i;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ftg ftgVarU0 = trailDetailsFragment.u0();
                long jV0 = trailDetailsFragment.v0();
                dnj dnjVarU4 = trailDetailsFragment.r0().U4();
                if (dnjVarU4.b && !dnjVarU4.c) {
                    z = true;
                }
                ((hz0) ftgVarU0.c).b(new q500(String.valueOf(jV0), z));
                break;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                wtz wtzVar = TrailDetailsFragment.A2;
                int i = ShareActivity.I;
                Context contextRequireContext = trailDetailsFragment.requireContext();
                contextRequireContext.getClass();
                trailDetailsFragment.startActivity(wku.i(contextRequireContext, trailDetailsFragment.v0(), false));
                e6x e6xVar = trailDetailsFragment.p0().l;
                do {
                    value = e6xVar.getValue();
                } while (!e6xVar.k(value, cxz.a((cxz) value, false)));
                break;
            default:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (trailDetailsFragment.getViewLifecycleOwner().getLifecycle().b().isAtLeast(k7i.RESUMED)) {
                    wtz wtzVar2 = TrailDetailsFragment.A2;
                    trailDetailsFragment.V0();
                    int i2 = ShareActivity.I;
                    Context contextRequireContext2 = trailDetailsFragment.requireContext();
                    contextRequireContext2.getClass();
                    trailDetailsFragment.startActivity(wku.i(contextRequireContext2, trailDetailsFragment.v0(), true));
                }
                break;
        }
        return Unit.a;
    }
}

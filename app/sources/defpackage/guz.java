package defpackage;

import androidx.fragment.app.q;
import com.qazaqtour.qazaqtour.ui.trail.TrailDetailsFragment;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class guz extends lwx implements Function2 {
    public final /* synthetic */ TrailDetailsFragment h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public guz(TrailDetailsFragment trailDetailsFragment, Continuation continuation) {
        super(2, continuation);
        this.h = trailDetailsFragment;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new guz(this.h, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((guz) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        TrailDetailsFragment trailDetailsFragment = this.h;
        if (!trailDetailsFragment.getViewLifecycleOwner().getLifecycle().b().isAtLeast(k7i.RESUMED)) {
            return Unit.a;
        }
        q activity = trailDetailsFragment.getActivity();
        if (activity == null) {
            return Unit.a;
        }
        try {
            activity.registerScreenCaptureCallback(activity.getMainExecutor(), yll.d(trailDetailsFragment.z2.getValue()));
        } catch (IllegalStateException e) {
            tfj.h(trailDetailsFragment.getTelemetry().a(), "TrailDetailsFragment", "Unable to register screenshot detection callback", e, null, null, 24);
        }
        return Unit.a;
    }
}

package defpackage;

import com.qazaqtour.shared.custom.route.gallery.ui.CustomRoutePhotoTourActivity;
import com.qazaqtour.shared.custom.route.gallery.ui.a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ga7 extends lwx implements Function1 {
    public final /* synthetic */ ka7 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ga7(ka7 ka7Var, Continuation continuation) {
        super(1, continuation);
        this.h = ka7Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Continuation continuation) {
        return new ga7(this.h, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((ga7) create((Continuation) obj)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        ka7 ka7Var = this.h;
        d40 d40Var = (d40) ka7Var.d.f;
        if (d40Var != null) {
            CustomRoutePhotoTourActivity.CustomRoutePhotoTourArgs customRoutePhotoTourArgsH6 = ka7Var.H6(d40Var, a.List);
            dl20 dl20Var = ka7Var.j;
            dl20Var.getClass();
            o97 o97Var = new o97(customRoutePhotoTourArgsH6);
            qxa qxaVar = dl20Var.c;
            if (qxaVar != null) {
                ((p8b) qxaVar).b(o97Var);
            }
            ln1.f0(a930.G(dl20Var), null, null, new qs00(dl20Var, o97Var, (Continuation) null, (byte) 29), 3);
        } else {
            tfj.k(ka7Var.u.a(), "CustomRouteDetailsViewModel", "QazaqTourTrailMapDomain is null when handle withPremiumFeature for photo tour in CRD.", null, null, null, 28);
        }
        return Unit.a;
    }
}

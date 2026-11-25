package defpackage;

import com.qazaqtour.qazaqtour.ui.navigator.NavigatorComposeFragment;
import com.qazaqtour.shared.poi.ui.page.PoiPageType;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class p7m extends lwx implements Function2 {
    public final /* synthetic */ NavigatorComposeFragment h;
    public final /* synthetic */ ilq i;
    public final /* synthetic */ PoiPageType.Navigator j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p7m(NavigatorComposeFragment navigatorComposeFragment, ilq ilqVar, PoiPageType.Navigator navigator, Continuation continuation) {
        super(2, continuation);
        this.h = navigatorComposeFragment;
        this.i = ilqVar;
        this.j = navigator;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new p7m(this.h, this.i, this.j, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((p7m) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        ((boq) this.h.E1.getValue()).C6(this.i.a, this.j);
        return Unit.a;
    }
}

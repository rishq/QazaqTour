package defpackage;

import com.qazaqtour.byot.ui.CustomRouteEditorActivity;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class od7 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ CustomRouteEditorActivity j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ od7(byte b, CustomRouteEditorActivity customRouteEditorActivity, Continuation continuation) {
        super(2, continuation);
        this.h = b;
        this.j = customRouteEditorActivity;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        CustomRouteEditorActivity customRouteEditorActivity = this.j;
        switch (b) {
            case 0:
                return new od7((byte) 0, customRouteEditorActivity, continuation);
            default:
                return new od7((byte) 1, customRouteEditorActivity, continuation);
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
        return ((od7) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        CustomRouteEditorActivity customRouteEditorActivity = this.j;
        Continuation continuation = null;
        switch (b) {
            case 0:
                Object obj2 = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    yko ykoVar = customRouteEditorActivity.i;
                    if (ykoVar == null) {
                        Intrinsics.l("overlayStackPersistence");
                        throw null;
                    }
                    uad uadVarU = customRouteEditorActivity.u();
                    this.i = true;
                    hgc hgcVar = ykoVar.b.b;
                    Object objR = uq50.r(j740.v(new nfd(hgcVar.a(ggc.LayerMenuRedesign), hgcVar.a(ggc.MultiSelectOverlays), new x00(3, null, (byte) 12))), new q93(ykoVar, uadVarU, null), this);
                    if (objR != obj2) {
                        objR = Unit.a;
                    }
                    if (objR == obj2) {
                        return obj2;
                    }
                } else {
                    if (!z) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            default:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    k7i k7iVar = k7i.STARTED;
                    l26 l26Var = new l26(customRouteEditorActivity, continuation, (byte) 23);
                    this.i = true;
                    if (e78.Q(customRouteEditorActivity, k7iVar, l26Var, this) == vo6Var) {
                        return vo6Var;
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

package defpackage;

import android.app.Activity;
import com.qazaqtour.infra.plus.upsell.domain.UpsellTrigger;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class vm9 extends lwx implements Function2 {
    public boolean h;
    public /* synthetic */ boolean i;
    public final /* synthetic */ o38 j;
    public final /* synthetic */ Activity k;
    public final /* synthetic */ qzi l;
    public final /* synthetic */ fy10 m;
    public final /* synthetic */ h220 n;
    public final /* synthetic */ l8i o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vm9(o38 o38Var, Activity activity, qzi qziVar, fy10 fy10Var, h220 h220Var, l8i l8iVar, Continuation continuation) {
        super(2, continuation);
        this.j = o38Var;
        this.k = activity;
        this.l = qziVar;
        this.m = fy10Var;
        this.n = h220Var;
        this.o = l8iVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        vm9 vm9Var = new vm9(this.j, this.k, this.l, this.m, this.n, this.o, continuation);
        vm9Var.i = ((Boolean) obj).booleanValue();
        return vm9Var;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        return ((vm9) create(bool, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        boolean z = this.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z2 = this.h;
        if (!z2) {
            hzg.W(obj);
            o38 o38Var = this.j;
            ige igeVar = (ige) o38Var.n;
            ox50 ox50Var = new ox50(o38Var, (byte) 19);
            UpsellTrigger.Feature.Paywall paywall = UpsellTrigger.Feature.Paywall.DownloadList;
            um9 um9Var = new um9(o38Var, this.l, this.m, this.n, this.o, null);
            this.i = z;
            this.h = true;
            if (igeVar.a(ox50Var, this.k, paywall, z, um9Var, this) == vo6Var) {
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

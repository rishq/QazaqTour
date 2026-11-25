package defpackage;

import android.app.Activity;
import androidx.fragment.app.y;
import com.qazaqtour.infra.plus.upsell.domain.UpsellTrigger;
import com.qazaqtour.model.MapIdentifier;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ca2 extends lwx implements Function2 {
    public boolean h;
    public /* synthetic */ boolean i;
    public final /* synthetic */ da2 j;
    public final /* synthetic */ cm9 k;
    public final /* synthetic */ Activity l;
    public final /* synthetic */ UpsellTrigger m;
    public final /* synthetic */ MapIdentifier n;
    public final /* synthetic */ l8i o;
    public final /* synthetic */ y p;
    public final /* synthetic */ Function1 q;
    public final /* synthetic */ Function0 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ca2(da2 da2Var, cm9 cm9Var, Activity activity, UpsellTrigger upsellTrigger, MapIdentifier mapIdentifier, l8i l8iVar, y yVar, Function1 function1, Function0 function0, Continuation continuation) {
        super(2, continuation);
        this.j = da2Var;
        this.k = cm9Var;
        this.l = activity;
        this.m = upsellTrigger;
        this.n = mapIdentifier;
        this.o = l8iVar;
        this.p = yVar;
        this.q = function1;
        this.r = function0;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        ca2 ca2Var = new ca2(this.j, this.k, this.l, this.m, this.n, this.o, this.p, this.q, this.r, continuation);
        ca2Var.i = ((Boolean) obj).booleanValue();
        return ca2Var;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        return ((ca2) create(bool, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        boolean z = this.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z2 = this.h;
        if (!z2) {
            hzg.W(obj);
            da2 da2Var = this.j;
            ige igeVar = da2Var.a;
            Function0 function0 = this.r;
            MapIdentifier mapIdentifier = this.n;
            l8i l8iVar = this.o;
            y yVar = this.p;
            Activity activity = this.l;
            Function1 function1 = this.q;
            cm9 cm9Var = this.k;
            ba2 ba2Var = new ba2(da2Var, mapIdentifier, l8iVar, yVar, activity, function1, cm9Var, function0, null);
            this.i = z;
            this.h = true;
            if (igeVar.a(cm9Var, activity, this.m, z, ba2Var, this) == vo6Var) {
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

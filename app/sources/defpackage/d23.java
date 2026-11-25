package defpackage;

import androidx.fragment.app.y;
import com.alltrails.infra.plus.upsell.domain.UpsellTrigger;
import com.alltrails.model.MapIdentifier;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class d23 extends lwx implements Function2 {
    public final /* synthetic */ e23 h;
    public final /* synthetic */ MapIdentifier i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d23(e23 e23Var, MapIdentifier mapIdentifier, Continuation continuation) {
        super(2, continuation);
        this.h = e23Var;
        this.i = mapIdentifier;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new d23(this.h, this.i, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((d23) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        e23 e23Var = this.h;
        da2 da2Var = e23Var.j;
        mk1 mk1Var = e23Var.a;
        y supportFragmentManager = e23Var.c.requireActivity().getSupportFragmentManager();
        supportFragmentManager.getClass();
        da2Var.a(this.i, mk1Var, supportFragmentManager, e23Var.c, new xp30(e23Var), UpsellTrigger.Feature.Paywall.TrailCardDownloadCta, new au1((byte) 5), (320 & 128) != 0 ? new y92((byte) 1) : null);
        return Unit.a;
    }
}

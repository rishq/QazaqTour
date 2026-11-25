package defpackage;

import com.alltrails.alltrails.ui.explore.TrailDetailsActivity;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class xlz extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ TrailDetailsActivity j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xlz(TrailDetailsActivity trailDetailsActivity, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = trailDetailsActivity;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        TrailDetailsActivity trailDetailsActivity = this.j;
        switch (b) {
            case 0:
                return new xlz(trailDetailsActivity, continuation, (byte) 0);
            case 1:
                return new xlz(trailDetailsActivity, continuation, (byte) 1);
            case 2:
                return new xlz(trailDetailsActivity, continuation, (byte) 2);
            default:
                return new xlz(trailDetailsActivity, continuation, (byte) 3);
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
            case 2:
                break;
        }
        return ((xlz) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        byte b2 = 0;
        TrailDetailsActivity trailDetailsActivity = this.j;
        byte b3 = 1;
        Continuation continuation = null;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    lce lceVar = trailDetailsActivity.x;
                    if (lceVar == null) {
                        Intrinsics.l("galleryEventBridge");
                        throw null;
                    }
                    m4w m4wVar = lceVar.b;
                    wlz wlzVar = new wlz(trailDetailsActivity, b2);
                    this.i = true;
                    if (m4w.m(m4wVar, wlzVar, this) == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (!z) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                lr6.f();
                return null;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    k7i k7iVar = k7i.RESUMED;
                    xlz xlzVar = new xlz(trailDetailsActivity, continuation, b2);
                    this.i = true;
                    if (e78.Q(trailDetailsActivity, k7iVar, xlzVar, this) == vo6Var2) {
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
            case 2:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (!z3) {
                    hzg.W(obj);
                    akz akzVar = trailDetailsActivity.y;
                    if (akzVar == null) {
                        Intrinsics.l("conditionsEventBridge");
                        throw null;
                    }
                    e1s e1sVar = akzVar.b;
                    wlz wlzVar2 = new wlz(trailDetailsActivity, b3);
                    this.i = true;
                    if (e1sVar.b.collect(wlzVar2, this) == vo6Var3) {
                        return vo6Var3;
                    }
                } else {
                    if (!z3) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                lr6.f();
                return null;
            default:
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                boolean z4 = this.i;
                if (!z4) {
                    hzg.W(obj);
                    k7i k7iVar2 = k7i.RESUMED;
                    xlz xlzVar2 = new xlz(trailDetailsActivity, continuation, (byte) 2);
                    this.i = true;
                    if (e78.Q(trailDetailsActivity, k7iVar2, xlzVar2, this) == vo6Var4) {
                        return vo6Var4;
                    }
                } else {
                    if (!z4) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
        }
    }
}

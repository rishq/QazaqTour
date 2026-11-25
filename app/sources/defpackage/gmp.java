package defpackage;

import com.qazaqtour.qazaqtour.ui.parks.ParkActivityNavigationBehavior;
import com.qazaqtour.qazaqtour.ui.parks.b;
import com.qazaqtour.parks.ui.deeplink.android.ParkScreenDeepLink;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class gmp extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ b j;
    public final /* synthetic */ b k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gmp(b bVar, Continuation continuation, b bVar2, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = bVar;
        this.k = bVar2;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        b bVar = this.k;
        b bVar2 = this.j;
        switch (b) {
            case 0:
                return new gmp(bVar2, continuation, bVar, (byte) 0);
            case 1:
                return new gmp(bVar2, continuation, bVar, (byte) 1);
            case 2:
                return new gmp(bVar2, continuation, bVar, (byte) 2);
            case 3:
                return new gmp(bVar2, continuation, bVar, (byte) 3);
            default:
                return new gmp(bVar2, continuation, bVar, (byte) 4);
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
            case 3:
                break;
        }
        return ((gmp) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        b bVar = this.k;
        b bVar2 = this.j;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    sm3 sm3Var = bVar2.x;
                    hlp hlpVar = new hlp(bVar.C6(), ((ParkScreenDeepLink) bVar.v.getValue()) instanceof ParkScreenDeepLink.General);
                    this.i = true;
                    if (sm3Var.send(hlpVar, this) == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (!z) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    sm3 sm3Var2 = bVar2.x;
                    llp llpVar = new llp(bVar.C6(), (ParkActivityNavigationBehavior) bVar.w.getValue());
                    this.i = true;
                    if (sm3Var2.send(llpVar, this) == vo6Var2) {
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
                    sm3 sm3Var3 = bVar2.x;
                    mlp mlpVar = new mlp(new a7p(bVar.C6(), ece.Seasons, null, null));
                    this.i = true;
                    if (sm3Var3.send(mlpVar, this) == vo6Var3) {
                        return vo6Var3;
                    }
                } else {
                    if (!z3) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 3:
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                boolean z4 = this.i;
                if (!z4) {
                    hzg.W(obj);
                    sm3 sm3Var4 = bVar2.x;
                    rlp rlpVar = new rlp(bVar.C6());
                    this.i = true;
                    if (sm3Var4.send(rlpVar, this) == vo6Var4) {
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
            default:
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                boolean z5 = this.i;
                if (!z5) {
                    hzg.W(obj);
                    sm3 sm3Var5 = bVar2.x;
                    vlp vlpVar = new vlp(bVar.C6());
                    this.i = true;
                    if (sm3Var5.send(vlpVar, this) == vo6Var5) {
                        return vo6Var5;
                    }
                } else {
                    if (!z5) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
        }
    }
}

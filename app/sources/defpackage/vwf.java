package defpackage;

import androidx.fragment.app.a;
import androidx.fragment.app.y;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.ui.homepage.HomepageActivity;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class vwf extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ HomepageActivity j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vwf(byte b, HomepageActivity homepageActivity, Continuation continuation) {
        super(2, continuation);
        this.h = b;
        this.j = homepageActivity;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        HomepageActivity homepageActivity = this.j;
        switch (b) {
            case 0:
                return new vwf((byte) 0, homepageActivity, continuation);
            case 1:
                return new vwf((byte) 1, homepageActivity, continuation);
            case 2:
                return new vwf((byte) 2, homepageActivity, continuation);
            default:
                return new vwf((byte) 3, homepageActivity, continuation);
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
        return ((vwf) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        byte b2 = 0;
        HomepageActivity homepageActivity = this.j;
        Continuation continuation = null;
        byte b3 = 1;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    int i = HomepageActivity.O1;
                    k8w k8wVar = (k8w) homepageActivity.W.getValue();
                    this.i = true;
                    obj = k8wVar.a(this);
                    if (obj == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (!z) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                if (((Boolean) obj).booleanValue()) {
                    int i2 = HomepageActivity.O1;
                    swp swpVar = (swp) homepageActivity.A1.getValue();
                    tyr tyrVar = tyr.a;
                    swpVar.j(tyrVar, tyrVar, true, homepageActivity.Y());
                }
                return Unit.a;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    k7i k7iVar = k7i.RESUMED;
                    xwf xwfVar = new xwf(b2, homepageActivity, continuation);
                    this.i = true;
                    if (e78.Q(homepageActivity, k7iVar, xwfVar, this) == vo6Var2) {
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
                    y.h("HomepageActivity", "launch checkToDisplayReferralsThanksForJoiningDialog");
                    io6 io6Var = homepageActivity.u;
                    if (io6Var == null) {
                        Intrinsics.l("ioDispatcher");
                        throw null;
                    }
                    xwf xwfVar2 = new xwf(b3, homepageActivity, continuation);
                    this.i = true;
                    obj = ln1.K0(io6Var, xwfVar2, this);
                    if (obj == vo6Var3) {
                        return vo6Var3;
                    }
                } else {
                    if (!z3) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                y.h("HomepageActivity", "check: " + zBooleanValue + " ,  checkToDisplayReferralsThanksForJoiningDialog");
                if (!zBooleanValue) {
                    int i3 = HomepageActivity.O1;
                    ln1.f0(vbh.B(homepageActivity.getLifecycle()), null, null, new uwf(homepageActivity, continuation, b2), 3);
                }
                return Unit.a;
            default:
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                boolean z4 = this.i;
                if (!z4) {
                    hzg.W(obj);
                    int i4 = HomepageActivity.O1;
                    hxf hxfVar = (hxf) homepageActivity.z1.getValue();
                    this.i = true;
                    obj = hxfVar.D6(this);
                    if (obj == vo6Var4) {
                        return vo6Var4;
                    }
                } else {
                    if (!z4) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                if (((Boolean) obj).booleanValue()) {
                    int i5 = HomepageActivity.O1;
                    y supportFragmentManager = homepageActivity.getSupportFragmentManager();
                    a aVarD = rr4.d(supportFragmentManager, supportFragmentManager);
                    aVarD.j(R.id.activityBottomNavCoordinator, p510.X(), "GdprEmailSignupFragment", 1);
                    aVarD.d("GdprEmailSignupFragment");
                    aVarD.h(true, true);
                }
                int i6 = HomepageActivity.O1;
                ((ea2) homepageActivity.Q.getValue()).a(new nwf(homepageActivity, b3), new y92((byte) 3));
                return Unit.a;
        }
    }
}

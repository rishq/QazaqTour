package defpackage;

import android.widget.ImageView;
import com.airbnb.lottie.LottieAnimationView;
import com.alltrails.alltrails.ui.user.detail.UserDetailsFragment;
import com.alltrails.denali.view.DenaliButtonDefaultMedium;
import com.alltrails.denali.view.DenaliButtonDestructiveMedium;
import com.alltrails.denali.view.DenaliButtonPrimaryMedium;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class tu10 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public /* synthetic */ Object i;
    public final /* synthetic */ UserDetailsFragment j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tu10(UserDetailsFragment userDetailsFragment, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 0;
        this.j = userDetailsFragment;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        UserDetailsFragment userDetailsFragment = this.j;
        switch (b) {
            case 0:
                tu10 tu10Var = new tu10(userDetailsFragment, continuation);
                tu10Var.i = obj;
                return tu10Var;
            case 1:
                tu10 tu10Var2 = new tu10((byte) 1, userDetailsFragment, continuation);
                tu10Var2.i = obj;
                return tu10Var2;
            case 2:
                tu10 tu10Var3 = new tu10((byte) 2, userDetailsFragment, continuation);
                tu10Var3.i = obj;
                return tu10Var3;
            case 3:
                tu10 tu10Var4 = new tu10((byte) 3, userDetailsFragment, continuation);
                tu10Var4.i = obj;
                return tu10Var4;
            default:
                tu10 tu10Var5 = new tu10((byte) 4, userDetailsFragment, continuation);
                tu10Var5.i = obj;
                return tu10Var5;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((tu10) create((xu5) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((tu10) create(obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((tu10) create(obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 3:
                return ((tu10) create(obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((tu10) create(obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        UserDetailsFragment userDetailsFragment = this.j;
        Object obj2 = this.i;
        switch (b) {
            case 0:
                xu5 xu5Var = (xu5) obj2;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                kmu kmuVar = UserDetailsFragment.z;
                qcr qcrVar = userDetailsFragment.V().u.m.h;
                DenaliButtonPrimaryMedium denaliButtonPrimaryMedium = qcrVar.v;
                denaliButtonPrimaryMedium.getClass();
                UserDetailsFragment.T(denaliButtonPrimaryMedium, xu5Var);
                DenaliButtonDefaultMedium denaliButtonDefaultMedium = qcrVar.w;
                denaliButtonDefaultMedium.getClass();
                UserDetailsFragment.T(denaliButtonDefaultMedium, xu5Var);
                DenaliButtonDestructiveMedium denaliButtonDestructiveMedium = qcrVar.t;
                denaliButtonDestructiveMedium.getClass();
                UserDetailsFragment.T(denaliButtonDestructiveMedium, xu5Var);
                qcrVar.v.setVisibility(xu5Var.g);
                denaliButtonDefaultMedium.setVisibility(xu5Var.h);
                denaliButtonDestructiveMedium.setVisibility(xu5Var.i);
                LottieAnimationView lottieAnimationView = qcrVar.u;
                lottieAnimationView.getClass();
                al6.Y(lottieAnimationView, xu5Var.e);
                lottieAnimationView.setVisibility(xu5Var.j);
                return Unit.a;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                Pair pair = (Pair) obj2;
                b6j b6jVar = (b6j) pair.b;
                long jLongValue = ((Number) pair.c).longValue();
                kmu kmuVar2 = UserDetailsFragment.z;
                ImageView imageView = userDetailsFragment.V().u.m.m;
                unm unmVar = userDetailsFragment.g;
                if (unmVar != null) {
                    keh.u(imageView, b6jVar, new rdr(unmVar, jLongValue));
                    return Unit.a;
                }
                Intrinsics.l("cachingFactory");
                throw null;
            case 2:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                kmu kmuVar3 = UserDetailsFragment.z;
                userDetailsFragment.V().u.u.setRefreshing(((kx10) obj2).p);
                return Unit.a;
            case 3:
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((d610) obj2).a(userDetailsFragment);
                return Unit.a;
            default:
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                int i = su10.a[((ru10) obj2).ordinal()];
                if (i == 1) {
                    kmu kmuVar4 = UserDetailsFragment.z;
                    userDetailsFragment.h0(true);
                    userDetailsFragment.j0(false);
                    userDetailsFragment.i0(false, false);
                    userDetailsFragment.c0();
                    userDetailsFragment.U(true);
                } else if (i == 2) {
                    kmu kmuVar5 = UserDetailsFragment.z;
                    userDetailsFragment.j0(false);
                    userDetailsFragment.i0(false, false);
                    userDetailsFragment.h0(false);
                    userDetailsFragment.c0();
                    userDetailsFragment.U(false);
                } else if (i == 3) {
                    kmu kmuVar6 = UserDetailsFragment.z;
                    userDetailsFragment.j0(true);
                    userDetailsFragment.i0(false, false);
                    userDetailsFragment.h0(false);
                    userDetailsFragment.c0();
                    userDetailsFragment.U(true);
                } else {
                    if (i != 4) {
                        k530.a();
                        return null;
                    }
                    kmu kmuVar7 = UserDetailsFragment.z;
                    userDetailsFragment.h0(false);
                    userDetailsFragment.j0(false);
                    userDetailsFragment.i0(true, userDetailsFragment.d0());
                    userDetailsFragment.U(true);
                }
                return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tu10(byte b, UserDetailsFragment userDetailsFragment, Continuation continuation) {
        super(2, continuation);
        this.h = b;
        this.j = userDetailsFragment;
    }
}

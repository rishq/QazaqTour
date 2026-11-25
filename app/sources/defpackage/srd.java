package defpackage;

import android.os.Build;
import android.view.Window;
import com.qazaqtour.qazaqtour.ui.foryou.ForYouActivity;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class srd extends lwx implements Function2 {
    public final /* synthetic */ byte h = 1;
    public boolean i;
    public final /* synthetic */ ForYouActivity j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public srd(ForYouActivity forYouActivity, boolean z, Continuation continuation) {
        super(2, continuation);
        this.j = forYouActivity;
        this.i = z;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        ForYouActivity forYouActivity = this.j;
        switch (b) {
            case 0:
                return new srd(forYouActivity, this.i, continuation);
            default:
                return new srd(forYouActivity, continuation);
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
        return ((srd) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        qpy l530Var;
        byte b = this.h;
        ForYouActivity forYouActivity = this.j;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                boolean z = forYouActivity.W().a.size() == 1;
                forYouActivity.U(z);
                if (Intrinsics.f(forYouActivity.W().a(), yvk.INSTANCE)) {
                    return Unit.a;
                }
                Window window = forYouActivity.getWindow();
                c6j c6jVar = new c6j(forYouActivity.getWindow().getDecorView());
                int i = Build.VERSION.SDK_INT;
                if (i >= 35) {
                    l530Var = new m530(window, c6jVar);
                } else {
                    l530Var = i >= 30 ? new l530(window, c6jVar) : new j530(window, c6jVar);
                }
                l530Var.g(z && this.i);
                return Unit.a;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    owm owmVar = forYouActivity.K;
                    if (owmVar == null) {
                        Intrinsics.l("slotRoot");
                        throw null;
                    }
                    this.i = true;
                    obj = owmVar.g0(this);
                    if (obj == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (!z2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                if (!Intrinsics.f(obj, yvk.INSTANCE)) {
                    super/*v23*/.T();
                }
                return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public srd(ForYouActivity forYouActivity, Continuation continuation) {
        super(2, continuation);
        this.j = forYouActivity;
    }
}

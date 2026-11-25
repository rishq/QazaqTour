package defpackage;

import com.alltrails.alltrails.ui.user.profile.feed.UserProfileFeedFragment;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class j420 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public /* synthetic */ Object i;
    public final /* synthetic */ UserProfileFeedFragment j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j420(Continuation continuation, UserProfileFeedFragment userProfileFeedFragment, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = userProfileFeedFragment;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        UserProfileFeedFragment userProfileFeedFragment = this.j;
        switch (b) {
            case 0:
                j420 j420Var = new j420(continuation, userProfileFeedFragment, (byte) 0);
                j420Var.i = obj;
                return j420Var;
            default:
                j420 j420Var2 = new j420(continuation, userProfileFeedFragment, (byte) 1);
                j420Var2.i = obj;
                return j420Var2;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Continuation continuation = (Continuation) obj2;
        switch (this.h) {
            case 0:
                break;
        }
        return ((j420) create(obj, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        UserProfileFeedFragment userProfileFeedFragment = this.j;
        Object obj2 = this.i;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                lcr lcrVar = (lcr) obj2;
                i420 i420Var = UserProfileFeedFragment.o;
                if (lcrVar == null) {
                    k530.a();
                    return null;
                }
                l85 l85VarB0 = userProfileFeedFragment.b0();
                String str = lcrVar.a;
                ln1.f0(a930.G(l85VarB0), null, null, new g85(l85VarB0, lcrVar.b, lcrVar.c, lcrVar.d, str, null), 3);
                return Unit.a;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                i420 i420Var2 = UserProfileFeedFragment.o;
                if (((voc) obj2) instanceof soc) {
                    userProfileFeedFragment.b();
                }
                return Unit.a;
        }
    }
}

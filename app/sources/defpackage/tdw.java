package defpackage;

import com.alltrails.invalid.localmunity.feed.singlepost.SingleCommunityFeedPostFragment;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class tdw extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ ycd j;
    public final /* synthetic */ SingleCommunityFeedPostFragment k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tdw(ycd ycdVar, Continuation continuation, SingleCommunityFeedPostFragment singleCommunityFeedPostFragment, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = ycdVar;
        this.k = singleCommunityFeedPostFragment;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        SingleCommunityFeedPostFragment singleCommunityFeedPostFragment = this.k;
        ycd ycdVar = this.j;
        switch (b) {
            case 0:
                return new tdw(ycdVar, continuation, singleCommunityFeedPostFragment, (byte) 0);
            default:
                return new tdw(ycdVar, continuation, singleCommunityFeedPostFragment, (byte) 1);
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
        return ((tdw) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        SingleCommunityFeedPostFragment singleCommunityFeedPostFragment = this.k;
        ycd ycdVar = this.j;
        byte b2 = 1;
        Continuation continuation = null;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    sdw sdwVar = new sdw(continuation, singleCommunityFeedPostFragment, b2);
                    this.i = true;
                    if (uq50.r(ycdVar, sdwVar, this) == vo6Var) {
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
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    jit jitVar = new jit((Continuation) null, singleCommunityFeedPostFragment, (byte) 25);
                    this.i = true;
                    if (uq50.r(ycdVar, jitVar, this) == vo6Var2) {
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
        }
    }
}

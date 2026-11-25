package defpackage;

import com.alltrails.alltrails.community.feedpages.CommunityFeedPagesFragment;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class y65 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ CommunityFeedPagesFragment j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y65(byte b, CommunityFeedPagesFragment communityFeedPagesFragment, Continuation continuation) {
        super(2, continuation);
        this.h = b;
        this.j = communityFeedPagesFragment;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        CommunityFeedPagesFragment communityFeedPagesFragment = this.j;
        switch (b) {
            case 0:
                return new y65((byte) 0, communityFeedPagesFragment, continuation);
            case 1:
                return new y65((byte) 1, communityFeedPagesFragment, continuation);
            case 2:
                return new y65((byte) 2, communityFeedPagesFragment, continuation);
            default:
                return new y65((byte) 3, communityFeedPagesFragment, continuation);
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
        return ((y65) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        CommunityFeedPagesFragment communityFeedPagesFragment = this.j;
        byte b2 = 1;
        Continuation continuation = null;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    s2l s2lVar = CommunityFeedPagesFragment.B;
                    e1s e1sVar = ((c55) communityFeedPagesFragment.t.getValue()).g;
                    w8 w8Var = new w8(communityFeedPagesFragment, (byte) 21);
                    this.i = true;
                    if (e1sVar.b.collect(w8Var, this) == vo6Var) {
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
                    l8i viewLifecycleOwner = communityFeedPagesFragment.getViewLifecycleOwner();
                    viewLifecycleOwner.getClass();
                    k7i k7iVar = k7i.RESUMED;
                    x65 x65Var = new x65(communityFeedPagesFragment, null);
                    this.i = true;
                    if (e78.Q(viewLifecycleOwner, k7iVar, x65Var, this) == vo6Var2) {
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
                    this.i = true;
                    s2l s2lVar2 = CommunityFeedPagesFragment.B;
                    if (communityFeedPagesFragment.d0(this) == vo6Var3) {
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
            default:
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                boolean z4 = this.i;
                if (!z4) {
                    hzg.W(obj);
                    s0o s0oVar = communityFeedPagesFragment.w;
                    if (s0oVar == null) {
                        Intrinsics.l("offlineController");
                        throw null;
                    }
                    ycd ycdVarB = s0oVar.b(0L);
                    a10 a10Var = new a10(communityFeedPagesFragment, continuation, b2);
                    this.i = true;
                    if (uq50.r(ycdVarB, a10Var, this) == vo6Var4) {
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

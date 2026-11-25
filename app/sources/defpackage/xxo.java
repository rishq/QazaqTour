package defpackage;

import com.alltrails.alltrails.community.feed.community.PagedCommunityFeedFragment;
import com.alltrails.snackbar.SnackbarView;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class xxo extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ PagedCommunityFeedFragment j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xxo(PagedCommunityFeedFragment pagedCommunityFeedFragment, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = pagedCommunityFeedFragment;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        PagedCommunityFeedFragment pagedCommunityFeedFragment = this.j;
        switch (b) {
            case 0:
                return new xxo(pagedCommunityFeedFragment, continuation, (byte) 0);
            default:
                return new xxo(pagedCommunityFeedFragment, continuation, (byte) 1);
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
        return ((xxo) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        PagedCommunityFeedFragment pagedCommunityFeedFragment = this.j;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    this.i = true;
                    if (cn1.I(500L, this) == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (!z) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                vs5 vs5Var = PagedCommunityFeedFragment.A;
                pagedCommunityFeedFragment.a0().u.setRefreshing(false);
                return Unit.a;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    vs5 vs5Var2 = PagedCommunityFeedFragment.A;
                    SnackbarView snackbarView = pagedCommunityFeedFragment.a0().s;
                    snackbarView.getClass();
                    long j = cpw.a;
                    this.i = true;
                    if (cpw.a(snackbarView, j, this) == vo6Var2) {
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

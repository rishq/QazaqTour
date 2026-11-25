package defpackage;

import com.qazaqtour.qazaqtour.ui.homepage.HomepageState;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class nyn extends lwx implements Function2 {
    public /* synthetic */ Object h;
    public final /* synthetic */ xef i;
    public final /* synthetic */ xef j;
    public final /* synthetic */ tbb k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nyn(xef xefVar, xef xefVar2, tbb tbbVar, Continuation continuation) {
        super(2, continuation);
        this.i = xefVar;
        this.j = xefVar2;
        this.k = tbbVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        nyn nynVar = new nyn(this.i, this.j, this.k, continuation);
        nynVar.h = obj;
        return nynVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((nyn) create((HomepageState) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) throws Exception {
        HomepageState homepageState = (HomepageState) this.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        boolean z = homepageState instanceof HomepageState.InputMode;
        xef xefVar = this.i;
        if (z) {
            xefVar.invoke(((HomepageState.InputMode) homepageState).d);
        } else if (homepageState instanceof HomepageState.Default) {
            xefVar.invoke("");
        } else {
            if (!(homepageState instanceof HomepageState.HybridMapResults) && !Intrinsics.f(homepageState, HomepageState.HybridListResults.c) && !Intrinsics.f(homepageState, HomepageState.HybridSplitResults.c)) {
                k530.a();
                return null;
            }
            this.j.invoke(((dab) this.k).d());
        }
        return Unit.a;
    }
}

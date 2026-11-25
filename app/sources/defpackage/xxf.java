package defpackage;

import com.alltrails.alltrails.ui.homepage.HomepageFragment;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class xxf extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ HomepageFragment j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xxf(byte b, HomepageFragment homepageFragment, Continuation continuation) {
        super(2, continuation);
        this.h = b;
        this.j = homepageFragment;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        HomepageFragment homepageFragment = this.j;
        switch (b) {
            case 0:
                return new xxf((byte) 0, homepageFragment, continuation);
            default:
                return new xxf((byte) 1, homepageFragment, continuation);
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
        return ((xxf) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        HomepageFragment homepageFragment = this.j;
        Continuation continuation = null;
        byte b2 = 1;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    c56 c56Var = HomepageFragment.G;
                    byf byfVarA0 = homepageFragment.a0();
                    e42 e42Var = new e42(homepageFragment, (byte) 15);
                    this.i = true;
                    Object objCollect = new w8b(a930.p(new oa0(byfVarA0, continuation, (byte) 16)), (byte) 1).collect(new ql8(e42Var, b2), this);
                    if (objCollect != vo6Var) {
                        objCollect = Unit.a;
                    }
                    if (objCollect == vo6Var) {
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
                    l8i viewLifecycleOwner = homepageFragment.getViewLifecycleOwner();
                    viewLifecycleOwner.getClass();
                    k7i k7iVar = k7i.RESUMED;
                    h2f h2fVar = new h2f(homepageFragment, continuation, (byte) 7);
                    this.i = true;
                    if (e78.Q(viewLifecycleOwner, k7iVar, h2fVar, this) == vo6Var2) {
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

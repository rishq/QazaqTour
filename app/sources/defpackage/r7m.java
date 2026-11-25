package defpackage;

import com.qazaqtour.qazaqtour.ui.navigator.NavigatorComposeFragment;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class r7m extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ NavigatorComposeFragment j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r7m(NavigatorComposeFragment navigatorComposeFragment, boolean z, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 0;
        this.j = navigatorComposeFragment;
        this.i = z;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        NavigatorComposeFragment navigatorComposeFragment = this.j;
        switch (b) {
            case 0:
                return new r7m(navigatorComposeFragment, this.i, continuation);
            case 1:
                return new r7m((byte) 1, navigatorComposeFragment, continuation);
            case 2:
                return new r7m((byte) 2, navigatorComposeFragment, continuation);
            case 3:
                return new r7m((byte) 3, navigatorComposeFragment, continuation);
            case 4:
                return new r7m((byte) 4, navigatorComposeFragment, continuation);
            default:
                return new r7m((byte) 5, navigatorComposeFragment, continuation);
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
            case 4:
                break;
        }
        return ((r7m) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        byte b2 = 4;
        NavigatorComposeFragment navigatorComposeFragment = this.j;
        Continuation continuation = null;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ugm ugmVarS0 = navigatorComposeFragment.s0();
                boolean z = this.i;
                ugmVarS0.setPanGestureEnabled(!z);
                if (z) {
                    navigatorComposeFragment.o0().v();
                } else {
                    navigatorComposeFragment.o0().N();
                }
                return Unit.a;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    dm dmVar = navigatorComposeFragment.r0().n2;
                    x7m x7mVar = new x7m(navigatorComposeFragment, (byte) 1);
                    this.i = true;
                    if (dmVar.collect(x7mVar, this) == vo6Var2) {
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
                    w8b w8bVar = new w8b(new ubk(navigatorComposeFragment.q0(), (byte) 12), (byte) 1);
                    x7m x7mVar2 = new x7m(navigatorComposeFragment, (byte) 4);
                    this.i = true;
                    if (w8bVar.collect(x7mVar2, this) == vo6Var3) {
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
                    g1s g1sVar = navigatorComposeFragment.p0().v;
                    x7m x7mVar3 = new x7m(navigatorComposeFragment, (byte) 8);
                    this.i = true;
                    if (g1sVar.b.collect(x7mVar3, this) == vo6Var4) {
                        return vo6Var4;
                    }
                } else {
                    if (!z4) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                lr6.f();
                return null;
            case 4:
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                boolean z5 = this.i;
                if (!z5) {
                    hzg.W(obj);
                    nd10 nd10Var = navigatorComposeFragment.y;
                    if (nd10Var == null) {
                        Intrinsics.l("unsupportedMapLayerCubit");
                        throw null;
                    }
                    ubk ubkVar = new ubk(navigatorComposeFragment.s0().q(), (byte) 14);
                    this.i = true;
                    Object objCollect = ubkVar.collect(new vkm(nd10Var, (byte) 29), this);
                    if (objCollect != vo6Var5) {
                        objCollect = Unit.a;
                    }
                    if (objCollect == vo6Var5) {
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
            default:
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                boolean z6 = this.i;
                if (!z6) {
                    hzg.W(obj);
                    k7i k7iVar = k7i.RESUMED;
                    r7m r7mVar = new r7m(b2, navigatorComposeFragment, continuation);
                    this.i = true;
                    if (e78.Q(navigatorComposeFragment, k7iVar, r7mVar, this) == vo6Var6) {
                        return vo6Var6;
                    }
                } else {
                    if (!z6) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r7m(byte b, NavigatorComposeFragment navigatorComposeFragment, Continuation continuation) {
        super(2, continuation);
        this.h = b;
        this.j = navigatorComposeFragment;
    }
}

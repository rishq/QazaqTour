package defpackage;

import com.alltrails.alltrails.ui.navigator.NavigatorComposeFragment;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class g8m extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ un8 j;
    public final /* synthetic */ k7i k;
    public final /* synthetic */ ycd l;
    public final /* synthetic */ NavigatorComposeFragment m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g8m(un8 un8Var, k7i k7iVar, ycd ycdVar, Continuation continuation, NavigatorComposeFragment navigatorComposeFragment, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = un8Var;
        this.k = k7iVar;
        this.l = ycdVar;
        this.m = navigatorComposeFragment;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.h) {
            case 0:
                return new g8m(this.j, this.k, this.l, continuation, this.m, (byte) 0);
            case 1:
                return new g8m(this.j, this.k, this.l, continuation, this.m, (byte) 1);
            case 2:
                return new g8m(this.j, this.k, this.l, continuation, this.m, (byte) 2);
            case 3:
                return new g8m(this.j, this.k, this.l, continuation, this.m, (byte) 3);
            case 4:
                return new g8m(this.j, this.k, this.l, continuation, this.m, (byte) 4);
            case 5:
                return new g8m(this.j, this.k, this.l, continuation, this.m, (byte) 5);
            case 6:
                return new g8m(this.j, this.k, this.l, continuation, this.m, (byte) 6);
            default:
                return new g8m(this.j, this.k, this.l, continuation, this.m, (byte) 7);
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
            case 5:
                break;
            case 6:
                break;
        }
        return ((g8m) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        NavigatorComposeFragment navigatorComposeFragment = this.m;
        ycd ycdVar = this.l;
        k7i k7iVar = this.k;
        un8 un8Var = this.j;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    l8i l8iVar = (l8i) un8Var.c;
                    f8m f8mVar = new f8m(ycdVar, null, navigatorComposeFragment, (byte) 0);
                    this.i = true;
                    if (e78.Q(l8iVar, k7iVar, f8mVar, this) == vo6Var) {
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
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    l8i l8iVar2 = (l8i) un8Var.c;
                    f8m f8mVar2 = new f8m(ycdVar, null, navigatorComposeFragment, (byte) 1);
                    this.i = true;
                    if (e78.Q(l8iVar2, k7iVar, f8mVar2, this) == vo6Var2) {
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
                    l8i l8iVar3 = (l8i) un8Var.c;
                    f8m f8mVar3 = new f8m(ycdVar, null, navigatorComposeFragment, (byte) 2);
                    this.i = true;
                    if (e78.Q(l8iVar3, k7iVar, f8mVar3, this) == vo6Var3) {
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
                    l8i l8iVar4 = (l8i) un8Var.c;
                    f8m f8mVar4 = new f8m(ycdVar, null, navigatorComposeFragment, (byte) 3);
                    this.i = true;
                    if (e78.Q(l8iVar4, k7iVar, f8mVar4, this) == vo6Var4) {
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
            case 4:
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                boolean z5 = this.i;
                if (!z5) {
                    hzg.W(obj);
                    l8i l8iVar5 = (l8i) un8Var.c;
                    f8m f8mVar5 = new f8m(ycdVar, null, navigatorComposeFragment, (byte) 4);
                    this.i = true;
                    if (e78.Q(l8iVar5, k7iVar, f8mVar5, this) == vo6Var5) {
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
            case 5:
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                boolean z6 = this.i;
                if (!z6) {
                    hzg.W(obj);
                    l8i l8iVar6 = (l8i) un8Var.c;
                    f8m f8mVar6 = new f8m(ycdVar, null, navigatorComposeFragment, (byte) 5);
                    this.i = true;
                    if (e78.Q(l8iVar6, k7iVar, f8mVar6, this) == vo6Var6) {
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
            case 6:
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                boolean z7 = this.i;
                if (!z7) {
                    hzg.W(obj);
                    l8i l8iVar7 = (l8i) un8Var.c;
                    f8m f8mVar7 = new f8m(ycdVar, null, navigatorComposeFragment, (byte) 6);
                    this.i = true;
                    if (e78.Q(l8iVar7, k7iVar, f8mVar7, this) == vo6Var7) {
                        return vo6Var7;
                    }
                } else {
                    if (!z7) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            default:
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                boolean z8 = this.i;
                if (!z8) {
                    hzg.W(obj);
                    l8i l8iVar8 = (l8i) un8Var.c;
                    f8m f8mVar8 = new f8m(ycdVar, null, navigatorComposeFragment, (byte) 7);
                    this.i = true;
                    if (e78.Q(l8iVar8, k7iVar, f8mVar8, this) == vo6Var8) {
                        return vo6Var8;
                    }
                } else {
                    if (!z8) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
        }
    }
}

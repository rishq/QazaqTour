package defpackage;

import com.alltrails.alltrails.util.debugdrawer.ToolboxActivity;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class j1z extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ ToolboxActivity j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j1z(ToolboxActivity toolboxActivity, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = toolboxActivity;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        ToolboxActivity toolboxActivity = this.j;
        switch (b) {
            case 0:
                return new j1z(toolboxActivity, continuation, (byte) 0);
            case 1:
                return new j1z(toolboxActivity, continuation, (byte) 1);
            case 2:
                return new j1z(toolboxActivity, continuation, (byte) 2);
            default:
                return new j1z(toolboxActivity, continuation, (byte) 3);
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
        return ((j1z) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        ToolboxActivity toolboxActivity = this.j;
        Continuation continuation = null;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    int i = ToolboxActivity.t;
                    nw3 nw3VarI = cn1.i(((g0k) toolboxActivity.r.getValue()).e);
                    vkm vkmVar = new vkm(toolboxActivity, (byte) 26);
                    this.i = true;
                    if (nw3VarI.collect(vkmVar, this) == vo6Var) {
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
                    k7i k7iVar = k7i.STARTED;
                    j1z j1zVar = new j1z(toolboxActivity, continuation, (byte) 0);
                    this.i = true;
                    if (e78.Q(toolboxActivity, k7iVar, j1zVar, this) == vo6Var2) {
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
                    p9b p9bVar = toolboxActivity.m;
                    if (p9bVar == null) {
                        Intrinsics.l("listHighlightDismissalRepository");
                        throw null;
                    }
                    this.i = true;
                    if (p9bVar.a(this) == vo6Var3) {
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
                    kt00 kt00Var = toolboxActivity.n;
                    if (kt00Var == null) {
                        Intrinsics.l("tripAssistantBetaDisclaimerRepository");
                        throw null;
                    }
                    this.i = true;
                    if (kt00Var.a(this) == vo6Var4) {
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

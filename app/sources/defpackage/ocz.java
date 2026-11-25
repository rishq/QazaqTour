package defpackage;

import android.view.View;
import com.qazaqtour.qazaqtour.R;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ocz extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public /* synthetic */ Object j;
    public final /* synthetic */ Object k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ocz(cl20 cl20Var, Object obj, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 4;
        this.k = cl20Var;
        this.j = obj;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.k;
        switch (b) {
            case 0:
                ocz oczVar = new ocz(obj2, continuation, (byte) 0);
                oczVar.j = obj;
                return oczVar;
            case 1:
                ocz oczVar2 = new ocz(obj2, continuation, (byte) 1);
                oczVar2.j = obj;
                return oczVar2;
            case 2:
                return new ocz((oh4) this.j, continuation, (voi) obj2);
            case 3:
                return new ocz((ycd) this.j, (c9j) obj2, continuation, (byte) 3);
            case 4:
                return new ocz((cl20) obj2, this.j, continuation);
            default:
                return new ocz((m6s) this.j, (View) obj2, continuation, (byte) 5);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((ocz) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((ocz) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((ocz) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 3:
                return ((ocz) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 4:
                return ((ocz) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((ocz) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        Object obj2 = this.k;
        byte b2 = 1;
        Continuation continuation = null;
        switch (b) {
            case 0:
                pcz pczVar = (pcz) obj2;
                to6 to6Var = (to6) this.j;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    tez tezVar = pczVar.g;
                    this.j = to6Var;
                    this.i = true;
                    obj = tezVar.a(this);
                    if (obj == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (!z) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                wq10 wq10Var = (wq10) obj;
                if (wq10Var != null) {
                    pczVar.J = wq10Var.getCalorieInfo();
                    pczVar.G();
                } else {
                    pczVar.J = null;
                }
                return Unit.a;
            case 1:
                q810 q810Var = (q810) obj2;
                add addVar = (add) this.j;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    int iIntValue = ((Number) q810Var.b.j().getValue()).intValue();
                    if (iIntValue > 1) {
                        tfj.h(q810Var.a.a(), "UiAlertEventService", rr4.h(iIntValue, " consumers subscribed to receive UI Alerts - only one consumer should be subscribing at any given time"), null, null, null, 28);
                    }
                    Unit unit = Unit.a;
                    this.j = null;
                    this.i = true;
                    if (addVar.emit(unit, this) == vo6Var2) {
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
                    oh4 oh4Var = (oh4) this.j;
                    ya0 ya0Var = new ya0(continuation, (b4e) obj2, (byte) 12);
                    this.i = true;
                    if (uq50.r(oh4Var, ya0Var, this) == vo6Var3) {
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
                    ycd ycdVar = (ycd) this.j;
                    ql8 ql8Var = new ql8((c9j) obj2, (byte) 4);
                    this.i = true;
                    if (ycdVar.collect(ql8Var, this) == vo6Var4) {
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
                    sm3 sm3Var = ((cl20) obj2).c;
                    Object obj3 = this.j;
                    this.i = true;
                    if (sm3Var.send(obj3, this) == vo6Var5) {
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
                m6s m6sVar = (m6s) this.j;
                View view = (View) obj2;
                Object obj4 = vo6.COROUTINE_SUSPENDED;
                boolean z6 = this.i;
                try {
                    if (!z6) {
                        hzg.W(obj);
                        this.i = true;
                        Object objN = cn3.N(m6sVar.u, new z5b(2, continuation, b2), this);
                        if (objN != obj4) {
                            objN = Unit.a;
                        }
                        if (objN == obj4) {
                            return obj4;
                        }
                    } else {
                        if (!z6) {
                            k530.f("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        hzg.W(obj);
                    }
                    if (f630.a(view) == m6sVar) {
                        view.setTag(R.id.androidx_compose_ui_view_composition_context, null);
                    }
                    return Unit.a;
                } catch (Throwable th) {
                    if (f630.a(view) != m6sVar) {
                        throw th;
                    }
                    view.setTag(R.id.androidx_compose_ui_view_composition_context, null);
                    throw th;
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ocz(oh4 oh4Var, Continuation continuation, voi voiVar) {
        super(2, continuation);
        this.h = (byte) 2;
        this.j = oh4Var;
        this.k = voiVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ocz(Object obj, Object obj2, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = obj;
        this.k = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ocz(Object obj, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.k = obj;
    }
}

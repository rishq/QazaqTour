package defpackage;

import com.alltrails.alltrails.ui.trail.TrailDetailsFragment;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ytz extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ TrailDetailsFragment j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ytz(byte b, TrailDetailsFragment trailDetailsFragment, Continuation continuation) {
        super(2, continuation);
        this.h = b;
        this.j = trailDetailsFragment;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        TrailDetailsFragment trailDetailsFragment = this.j;
        switch (b) {
            case 0:
                ytz ytzVar = new ytz((byte) 0, trailDetailsFragment, continuation);
                ytzVar.i = ((Boolean) obj).booleanValue();
                return ytzVar;
            case 1:
                return new ytz((byte) 1, trailDetailsFragment, continuation);
            case 2:
                return new ytz((byte) 2, trailDetailsFragment, continuation);
            case 3:
                return new ytz((byte) 3, trailDetailsFragment, continuation);
            case 4:
                return new ytz((byte) 4, trailDetailsFragment, continuation);
            case 5:
                return new ytz((byte) 5, trailDetailsFragment, continuation);
            case 6:
                return new ytz((byte) 6, trailDetailsFragment, continuation);
            case 7:
                return new ytz((byte) 7, trailDetailsFragment, continuation);
            case 8:
                return new ytz((byte) 8, trailDetailsFragment, continuation);
            case 9:
                return new ytz((byte) 9, trailDetailsFragment, continuation);
            default:
                return new ytz((byte) 10, trailDetailsFragment, continuation);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                return ((ytz) create(bool, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((ytz) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((ytz) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 3:
                return ((ytz) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 4:
                return ((ytz) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 5:
                return ((ytz) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 6:
                return ((ytz) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 7:
                return ((ytz) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 8:
                return ((ytz) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 9:
                return ((ytz) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((ytz) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        byte b2 = 0;
        TrailDetailsFragment trailDetailsFragment = this.j;
        byte b3 = 1;
        Continuation continuation = null;
        switch (b) {
            case 0:
                boolean z = this.i;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                e6x e6xVar = trailDetailsFragment.x0().i;
                aqt aqtVar = aqt.a;
                ypt yptVar = ypt.a;
                xpt xptVar = xpt.a;
                if (z) {
                    cqt cqtVar = (cqt) e6xVar.getValue();
                    if (!Intrinsics.f(cqtVar, xptVar) && !(cqtVar instanceof bqt) && !Intrinsics.f(cqtVar, yptVar) && !Intrinsics.f(cqtVar, aqtVar)) {
                        if (!(cqtVar instanceof zpt)) {
                            k530.a();
                            return null;
                        }
                        e6xVar.m(null, xptVar);
                    }
                } else {
                    cqt cqtVar2 = (cqt) e6xVar.getValue();
                    if (!(cqtVar2 instanceof bqt)) {
                        if (Intrinsics.f(cqtVar2, xptVar) || Intrinsics.f(cqtVar2, yptVar) || Intrinsics.f(cqtVar2, aqtVar)) {
                            e6xVar.m(null, zpt.a);
                        } else if (!(cqtVar2 instanceof zpt)) {
                            k530.a();
                            return null;
                        }
                    }
                }
                return Unit.a;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    s0o s0oVar = trailDetailsFragment.r;
                    if (s0oVar == null) {
                        Intrinsics.l("offlineController");
                        throw null;
                    }
                    ycd ycdVarB = s0oVar.b(0L);
                    ytz ytzVar = new ytz(b2, trailDetailsFragment, continuation);
                    this.i = true;
                    if (uq50.r(ycdVarB, ytzVar, this) == vo6Var2) {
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
                    l8i viewLifecycleOwner = trailDetailsFragment.getViewLifecycleOwner();
                    viewLifecycleOwner.getClass();
                    k7i k7iVar = k7i.RESUMED;
                    ytz ytzVar2 = new ytz(b3, trailDetailsFragment, continuation);
                    this.i = true;
                    if (e78.Q(viewLifecycleOwner, k7iVar, ytzVar2, this) == vo6Var3) {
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
                    wtz wtzVar = TrailDetailsFragment.A2;
                    n500 n500VarY0 = trailDetailsFragment.y0();
                    long jV0 = trailDetailsFragment.v0();
                    dyz dyzVar = dyz.TrailHighlight;
                    this.i = true;
                    if (n500VarY0.e.d(jV0, dyzVar, this) == vo6Var4) {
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
                    wtz wtzVar2 = TrailDetailsFragment.A2;
                    n500 n500VarY1 = trailDetailsFragment.y0();
                    this.i = true;
                    Object objB = n500VarY1.e.b(jwz.a, this);
                    if (objB != vo6.COROUTINE_SUSPENDED) {
                        objB = Unit.a;
                    }
                    if (objB == vo6Var5) {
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
                    wtz wtzVar3 = TrailDetailsFragment.A2;
                    n500 n500VarY2 = trailDetailsFragment.y0();
                    this.i = true;
                    if (n500VarY2.e.e(this) == vo6Var6) {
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
                    akz akzVar = trailDetailsFragment.Q;
                    if (akzVar == null) {
                        Intrinsics.l("conditionsUiEventBridge");
                        throw null;
                    }
                    e1s e1sVar = akzVar.b;
                    ztz ztzVar = new ztz(trailDetailsFragment, b2);
                    this.i = true;
                    if (e1sVar.b.collect(ztzVar, this) == vo6Var7) {
                        return vo6Var7;
                    }
                } else {
                    if (!z7) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                lr6.f();
                return null;
            case 7:
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                boolean z8 = this.i;
                if (!z8) {
                    hzg.W(obj);
                    k7i k7iVar2 = k7i.STARTED;
                    ytz ytzVar3 = new ytz((byte) 6, trailDetailsFragment, continuation);
                    this.i = true;
                    if (e78.Q(trailDetailsFragment, k7iVar2, ytzVar3, this) == vo6Var8) {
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
            case 8:
                vo6 vo6Var9 = vo6.COROUTINE_SUSPENDED;
                boolean z9 = this.i;
                if (!z9) {
                    hzg.W(obj);
                    wtz wtzVar4 = TrailDetailsFragment.A2;
                    e1s e1sVar2 = ((fs6) trailDetailsFragment.y1.getValue()).i;
                    ztz ztzVar2 = new ztz(trailDetailsFragment, b3);
                    this.i = true;
                    if (e1sVar2.b.collect(ztzVar2, this) == vo6Var9) {
                        return vo6Var9;
                    }
                } else {
                    if (!z9) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                lr6.f();
                return null;
            case 9:
                vo6 vo6Var10 = vo6.COROUTINE_SUSPENDED;
                boolean z10 = this.i;
                if (!z10) {
                    hzg.W(obj);
                    l8i viewLifecycleOwner2 = trailDetailsFragment.getViewLifecycleOwner();
                    viewLifecycleOwner2.getClass();
                    k7i k7iVar3 = k7i.STARTED;
                    ytz ytzVar4 = new ytz((byte) 8, trailDetailsFragment, continuation);
                    this.i = true;
                    if (e78.Q(viewLifecycleOwner2, k7iVar3, ytzVar4, this) == vo6Var10) {
                        return vo6Var10;
                    }
                } else {
                    if (!z10) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            default:
                vo6 vo6Var11 = vo6.COROUTINE_SUSPENDED;
                boolean z11 = this.i;
                if (!z11) {
                    hzg.W(obj);
                    wtz wtzVar5 = TrailDetailsFragment.A2;
                    e1s e1sVar3 = trailDetailsFragment.r0().c.e;
                    auz auzVar = new auz(trailDetailsFragment);
                    this.i = true;
                    if (e1sVar3.b.collect(auzVar, this) == vo6Var11) {
                        return vo6Var11;
                    }
                } else {
                    if (!z11) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                lr6.f();
                return null;
        }
    }
}

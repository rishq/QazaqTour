package defpackage;

import com.alltrails.alltrails.ui.settings.AllTrailsSettingsFragment;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class w00 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ un8 j;
    public final /* synthetic */ k7i k;
    public final /* synthetic */ ycd l;
    public final /* synthetic */ AllTrailsSettingsFragment m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w00(un8 un8Var, k7i k7iVar, ycd ycdVar, Continuation continuation, AllTrailsSettingsFragment allTrailsSettingsFragment, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = un8Var;
        this.k = k7iVar;
        this.l = ycdVar;
        this.m = allTrailsSettingsFragment;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.h) {
            case 0:
                return new w00(this.j, this.k, this.l, continuation, this.m, (byte) 0);
            case 1:
                return new w00(this.j, this.k, this.l, continuation, this.m, (byte) 1);
            case 2:
                return new w00(this.j, this.k, this.l, continuation, this.m, (byte) 2);
            case 3:
                return new w00(this.j, this.k, this.l, continuation, this.m, (byte) 3);
            default:
                return new w00(this.j, this.k, this.l, continuation, this.m, (byte) 4);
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
        }
        return ((w00) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        AllTrailsSettingsFragment allTrailsSettingsFragment = this.m;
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
                    v00 v00Var = new v00(ycdVar, null, allTrailsSettingsFragment, (byte) 0);
                    this.i = true;
                    if (e78.Q(l8iVar, k7iVar, v00Var, this) == vo6Var) {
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
                    v00 v00Var2 = new v00(ycdVar, null, allTrailsSettingsFragment, (byte) 1);
                    this.i = true;
                    if (e78.Q(l8iVar2, k7iVar, v00Var2, this) == vo6Var2) {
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
                    v00 v00Var3 = new v00(ycdVar, null, allTrailsSettingsFragment, (byte) 2);
                    this.i = true;
                    if (e78.Q(l8iVar3, k7iVar, v00Var3, this) == vo6Var3) {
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
                    v00 v00Var4 = new v00(ycdVar, null, allTrailsSettingsFragment, (byte) 3);
                    this.i = true;
                    if (e78.Q(l8iVar4, k7iVar, v00Var4, this) == vo6Var4) {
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
            default:
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                boolean z5 = this.i;
                if (!z5) {
                    hzg.W(obj);
                    l8i l8iVar5 = (l8i) un8Var.c;
                    v00 v00Var5 = new v00(ycdVar, null, allTrailsSettingsFragment, (byte) 4);
                    this.i = true;
                    if (e78.Q(l8iVar5, k7iVar, v00Var5, this) == vo6Var5) {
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
        }
    }
}

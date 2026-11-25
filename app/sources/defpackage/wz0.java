package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class wz0 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public oil i;
    public boolean j;
    public final /* synthetic */ b01 k;
    public final /* synthetic */ b01 l;
    public final /* synthetic */ String m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wz0(b01 b01Var, Continuation continuation, b01 b01Var2, String str, byte b) {
        super(2, continuation);
        this.h = b;
        this.k = b01Var;
        this.l = b01Var2;
        this.m = str;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.h) {
            case 0:
                return new wz0(this.k, continuation, this.l, this.m, (byte) 0);
            default:
                return new wz0(this.k, continuation, this.l, this.m, (byte) 1);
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
        return ((wz0) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        oil oilVar;
        oil oilVar2;
        byte b = this.h;
        String str = this.m;
        b01 b01Var = this.l;
        b01 b01Var2 = this.k;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.j;
                if (!z) {
                    hzg.W(obj);
                    oil oilVar3 = b01Var2.d;
                    this.i = oilVar3;
                    this.j = true;
                    if (oilVar3.a(this) == vo6Var) {
                        return vo6Var;
                    }
                    oilVar = oilVar3;
                } else {
                    if (!z) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    oilVar = this.i;
                    hzg.W(obj);
                }
                try {
                    if (((ouy) b01Var.e.get(str)) != null) {
                        y.a("AnalyticsTimer", "Cancelling event ".concat(str));
                        b01Var.e.remove(str);
                    }
                    Unit unit = Unit.a;
                    return Unit.a;
                } finally {
                    oilVar.c(null);
                }
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.j;
                if (!z2) {
                    hzg.W(obj);
                    oil oilVar4 = b01Var2.d;
                    this.i = oilVar4;
                    this.j = true;
                    if (oilVar4.a(this) == vo6Var2) {
                        return vo6Var2;
                    }
                    oilVar2 = oilVar4;
                } else {
                    if (!z2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    oilVar2 = this.i;
                    hzg.W(obj);
                }
                try {
                    b01Var.a(str, null);
                    Unit unit2 = Unit.a;
                    return Unit.a;
                } finally {
                    oilVar2.c(null);
                }
        }
    }
}

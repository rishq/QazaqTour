package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class h2h extends lwx implements Function2 {
    public boolean h;
    public byte i;
    public final /* synthetic */ i2h j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h2h(i2h i2hVar, Continuation continuation) {
        super(2, continuation);
        this.j = i2hVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new h2h(this.j, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((h2h) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        boolean z;
        i2h i2hVar = this.j;
        j6b j6bVar = i2hVar.a;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        byte b = this.i;
        if (b == 0) {
            hzg.W(obj);
            ggc ggcVar = ggc.IdentityService;
            this.i = (byte) 1;
            obj = j6bVar.e(ggcVar, this);
            if (obj != vo6Var) {
            }
            return vo6Var;
        }
        if (b == 1) {
            hzg.W(obj);
        } else {
            if (b != 2) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z = this.h;
            hzg.W(obj);
        }
        return Boolean.valueOf(z);
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        tfj.i(i2hVar.b.a(), "IsIdentityServiceAuthTokenEnabled", d6e.p("Feature IdentityService is enabled: ", zBooleanValue), null, 12);
        ggc ggcVar2 = ggc.IdentityService;
        this.h = zBooleanValue;
        this.i = (byte) 2;
        if (j6bVar.c(ggcVar2, this) != vo6Var) {
            z = zBooleanValue;
            return Boolean.valueOf(z);
        }
        return vo6Var;
    }
}

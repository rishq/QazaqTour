package defpackage;

import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ytv extends lwx implements Function2 {
    public boolean h;
    public boolean i;
    public /* synthetic */ Object j;
    public final /* synthetic */ ztv k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ytv(ztv ztvVar, Continuation continuation) {
        super(2, continuation);
        this.k = ztvVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        ytv ytvVar = new ytv(this.k, continuation);
        ytvVar.j = obj;
        return ytvVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ytv) create((Boolean) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        boolean z;
        Boolean bool = (Boolean) this.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z2 = this.i;
        ztv ztvVar = this.k;
        if (!z2) {
            hzg.W(obj);
            bool.getClass();
            boolean zBooleanValue = bool.booleanValue();
            this.j = null;
            this.h = zBooleanValue;
            this.i = true;
            Object objA = ztvVar.b.a(this);
            if (objA == vo6Var) {
                return vo6Var;
            }
            obj = objA;
            z = zBooleanValue;
        } else {
            if (!z2) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z = this.h;
            hzg.W(obj);
        }
        ztvVar.c.a(sjk.e(new Pair("location_available", String.valueOf(z)), new Pair("location_permission", ((Boolean) obj).booleanValue() ? "granted" : "denied")));
        return Unit.a;
    }
}

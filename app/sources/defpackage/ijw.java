package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ijw extends lwx implements Function2 {
    public boolean h;
    public final /* synthetic */ wiw i;
    public final /* synthetic */ float j;
    public final /* synthetic */ float k;
    public final /* synthetic */ float l;
    public final /* synthetic */ Function0 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ijw(wiw wiwVar, float f, float f2, float f3, Function0 function0, Continuation continuation) {
        super(2, continuation);
        this.i = wiwVar;
        this.j = f;
        this.k = f2;
        this.l = f3;
        this.m = function0;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new ijw(this.i, this.j, this.k, this.l, this.m, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ijw) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.h;
        if (!z) {
            hzg.W(obj);
            this.h = true;
            o7l o7lVar = rjw.a;
            kjw kjwVar = new kjw(this.j, this.k, this.l, null);
            Object objA = this.i.a(fil.Default, kjwVar, this);
            if (objA != vo6Var) {
                objA = Unit.a;
            }
            if (objA == vo6Var) {
                return vo6Var;
            }
        } else {
            if (!z) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
        }
        Function0 function0 = this.m;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.a;
    }
}

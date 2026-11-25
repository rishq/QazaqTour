package defpackage;

import com.facebook.AccessToken;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class vrk extends lwx implements Function2 {
    public boolean h;
    public /* synthetic */ Object i;
    public final /* synthetic */ ry7 j;
    public final /* synthetic */ String k;
    public final /* synthetic */ AccessToken l;
    public final /* synthetic */ String m;
    public final /* synthetic */ double n;
    public final /* synthetic */ double o;
    public final /* synthetic */ Boolean p;
    public final /* synthetic */ boolean q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vrk(ry7 ry7Var, String str, AccessToken accessToken, String str2, double d, double d2, Boolean bool, boolean z, Continuation continuation) {
        super(2, continuation);
        this.j = ry7Var;
        this.k = str;
        this.l = accessToken;
        this.m = str2;
        this.n = d;
        this.o = d2;
        this.p = bool;
        this.q = z;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        vrk vrkVar = new vrk(this.j, this.k, this.l, this.m, this.n, this.o, this.p, this.q, continuation);
        vrkVar.i = obj;
        return vrkVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((vrk) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        to6 to6Var = (to6) this.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.h;
        if (!z) {
            hzg.W(obj);
            String str = this.m;
            str.getClass();
            this.i = null;
            this.h = true;
            if (this.j.b(to6Var, this.k, this.l, str, this.n, this.o, this.p, this.q, this) == vo6Var) {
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
    }
}

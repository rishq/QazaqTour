package defpackage;

import com.facebook.AccessToken;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class xrk extends lwx implements Function2 {
    public boolean h;
    public final /* synthetic */ ry7 i;
    public final /* synthetic */ String j;
    public final /* synthetic */ AccessToken k;
    public final /* synthetic */ String l;
    public final /* synthetic */ double m;
    public final /* synthetic */ double n;
    public final /* synthetic */ Boolean o;
    public final /* synthetic */ boolean p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xrk(ry7 ry7Var, String str, AccessToken accessToken, String str2, double d, double d2, Boolean bool, boolean z, Continuation continuation) {
        super(2, continuation);
        this.i = ry7Var;
        this.j = str;
        this.k = accessToken;
        this.l = str2;
        this.m = d;
        this.n = d2;
        this.o = bool;
        this.p = z;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new xrk(this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.p, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((xrk) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.h;
        if (!z) {
            hzg.W(obj);
            this.h = true;
            if (this.i.c(this.j, this.k, this.l, this.m, this.n, this.o, this.p, this) == vo6Var) {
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

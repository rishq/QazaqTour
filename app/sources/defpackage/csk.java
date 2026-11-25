package defpackage;

import com.alltrails.alltrails.apiclient.IAllTrailsAuthenticationService;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class csk extends lwx implements Function2 {
    public final /* synthetic */ ry7 h;
    public final /* synthetic */ String i;
    public final /* synthetic */ double j;
    public final /* synthetic */ double k;
    public final /* synthetic */ boolean l;
    public final /* synthetic */ boolean m;
    public final /* synthetic */ pg2 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public csk(double d, double d2, pg2 pg2Var, ry7 ry7Var, String str, Continuation continuation, boolean z, boolean z2) {
        super(2, continuation);
        this.h = ry7Var;
        this.i = str;
        this.j = d;
        this.k = d2;
        this.l = z;
        this.m = z2;
        this.n = pg2Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        boolean z = this.m;
        return new csk(this.j, this.k, this.n, this.h, this.i, continuation, this.l, z);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((csk) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        final Double d = new Double(this.j);
        final Double d2 = new Double(this.k);
        final Boolean boolValueOf = Boolean.valueOf(this.m);
        ry7 ry7Var = this.h;
        final String strC = ((sr1) ry7Var.c).c();
        final String str = this.i;
        str.getClass();
        final en2 en2Var = (en2) ((n030) ry7Var.e).b;
        final boolean z = this.l;
        final pg2 pg2Var = this.n;
        ((al5) ry7Var.k).a(cn1.k0(ln1.R(new vf3(new uin() { // from class: zm2
            @Override // defpackage.uin
            public final void f(ihn ihnVar) {
                hvp hvpVar = new hvp("AuthenticationWorker", "loginWithGoogle");
                pg2 pg2Var2 = pg2Var;
                IAllTrailsAuthenticationService.GoogleLoginRequest googleLoginRequest = new IAllTrailsAuthenticationService.GoogleLoginRequest(str, d, d2, z, boolValueOf, pg2Var2.a, strC, null, pg2Var2.b, 128, null);
                en2 en2Var2 = en2Var;
                en2Var2.b.b();
                en2Var2.h.a(cn1.k0(ln1.l0(en2Var2.a.loginWithGoogle(googleLoginRequest)), new wm2(hvpVar, ihnVar, (byte) 0), null, new xm2(hvpVar, en2Var2, ihnVar, (byte) 0), 2));
            }
        }, (byte) 2)), (rrk) ry7Var.m, null, (rrk) ry7Var.l, 2));
        return Unit.a;
    }
}

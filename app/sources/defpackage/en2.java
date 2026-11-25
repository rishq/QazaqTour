package defpackage;

import ch.qos.logback.classic.Level;
import com.alltrails.alltrails.apiclient.IAllTrailsAuthenticationService;
import com.alltrails.model.rpc.response.LoginRegisterResponse;
import com.google.gson.Gson;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class en2 implements avp {
    public final IAllTrailsAuthenticationService a;
    public final hm2 b;
    public final ba20 c;
    public final z420 d;
    public final nj2 e;
    public final Gson f;
    public final io6 g;
    public final al5 h = new al5();

    public en2(IAllTrailsAuthenticationService iAllTrailsAuthenticationService, hm2 hm2Var, ba20 ba20Var, z420 z420Var, nj2 nj2Var, Gson gson, io6 io6Var) {
        this.a = iAllTrailsAuthenticationService;
        this.b = hm2Var;
        this.c = ba20Var;
        this.d = z420Var;
        this.e = nj2Var;
        this.f = gson;
        this.g = io6Var;
    }

    public final boolean a(lbt lbtVar, nm2 nm2Var) {
        LoginRegisterResponse loginRegisterResponse = (LoginRegisterResponse) lbtVar.b;
        if (lbtVar.a.b()) {
            if ((loginRegisterResponse != null ? loginRegisterResponse.getUser() : null) != null && loginRegisterResponse.getPermissions() != null) {
                wq10 user = loginRegisterResponse.getUser();
                user.getClass();
                this.b.g((wq10) this.c.i0(user).f(), loginRegisterResponse.getPermissions(), nm2Var);
                return true;
            }
        }
        y.e("AuthenticationWorker", "Authentication Response is invalid: " + lbtVar);
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(yk6 yk6Var) {
        dn2 dn2Var;
        if (yk6Var instanceof dn2) {
            dn2Var = (dn2) yk6Var;
            int i = dn2Var.j;
            if ((i & Level.ALL_INT) != 0) {
                dn2Var.j = i - Level.ALL_INT;
            } else {
                dn2Var = new dn2(this, yk6Var);
            }
        } else {
            dn2Var = new dn2(this, yk6Var);
        }
        Object objK0 = dn2Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = dn2Var.j;
        Continuation continuation = null;
        if (i2 == 0) {
            hzg.W(objK0);
            pi9 pi9Var = pi9.a;
            yn8 yn8Var = yn8.b;
            l0 l0Var = new l0(this, continuation, (byte) 19);
            dn2Var.j = 1;
            objK0 = ln1.K0(yn8Var, l0Var, dn2Var);
            if (objK0 == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objK0);
        }
        return ((gct) objK0).b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c(final hvp hvpVar, final ihn ihnVar, final boolean z) {
        this.h.a(cn1.i0(new de5(new f2b(false, this.d), (byte) 1), new um2(hvpVar, ihnVar, 0 == true ? 1 : 0), new Function0() { // from class: vm2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                hvp hvpVar2 = hvpVar;
                hvpVar2.e("Me update completed");
                this.e.b(mj2.Valid);
                qm2 qm2Var = new qm2(z);
                ihn ihnVar2 = ihnVar;
                ihnVar2.c(qm2Var);
                ihnVar2.a();
                hvpVar2.b("");
                return Unit.a;
            }
        }));
    }
}

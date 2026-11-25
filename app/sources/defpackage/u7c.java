package defpackage;

import com.alltrails.alltrails.ui.settings.facebookconnection.FacebookConnectionFragment;
import java.util.concurrent.TimeUnit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class u7c implements hu5 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ FacebookConnectionFragment c;

    public /* synthetic */ u7c(FacebookConnectionFragment facebookConnectionFragment, byte b) {
        this.b = b;
        this.c = facebookConnectionFragment;
    }

    @Override // defpackage.hu5
    public final void Q() {
        byte b = this.b;
        byte b2 = 3;
        byte b3 = 18;
        Continuation continuation = null;
        FacebookConnectionFragment facebookConnectionFragment = this.c;
        switch (b) {
            case 0:
                us5 us5Var = FacebookConnectionFragment.k;
                n8c n8cVarA0 = facebookConnectionFragment.a0();
                e6x e6xVar = n8cVarA0.r;
                n8cVarA0.c.getClass();
                y7c y7cVarA = cv5.a();
                e6xVar.getClass();
                e6xVar.m(null, y7cVarA);
                ba20 ba20Var = n8cVarA0.l;
                ba20Var.getClass();
                vf3 vf3Var = new vf3(new u920(ba20Var, (byte) 1), (byte) 2);
                qvu qvuVar = awu.b;
                cn1.d0(TimeUnit.SECONDS, "unit is null");
                cn1.d0(qvuVar, "scheduler is null");
                vnh vnhVarD0 = ln1.D0(new lhn(vf3Var, qvuVar, (byte) 0).E(n8cVarA0.o).w(n8cVarA0.p).o(new m00(new h8c(n8cVarA0, b2), b3)), "FacebookConnectionViewModel", null, null, new h8c(n8cVarA0, (byte) 4), 6);
                al5 al5Var = n8cVarA0.x;
                al5Var.getClass();
                al5Var.a(vnhVarD0);
                zz5 zz5Var = n8cVarA0.e;
                gi0 gi0Var = gi0.DisconnectLoginWithFacebook;
                zz5Var.getClass();
                gi0Var.getClass();
                zz5Var.b.b(new fvv(gi0Var));
                break;
            default:
                us5 us5Var2 = FacebookConnectionFragment.k;
                zz5 zz5Var2 = facebookConnectionFragment.a0().e;
                ye0 ye0Var = ye0.Facebook;
                we0 we0Var = we0.FacebookSettings;
                ye0Var.getClass();
                we0Var.getClass();
                zz5Var2.getClass();
                zz5Var2.b.b(new w55(ye0Var, we0Var));
                n8c n8cVarA1 = facebookConnectionFragment.a0();
                e6x e6xVar2 = n8cVarA1.r;
                n8cVarA1.c.getClass();
                y7c y7cVarA2 = cv5.a();
                e6xVar2.getClass();
                e6xVar2.m(null, y7cVarA2);
                ln1.f0(a930.G(n8cVarA1), null, null, new jn5(n8cVarA1, continuation, b3), 3);
                break;
        }
    }
}

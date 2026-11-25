package defpackage;

import android.location.Location;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.apiclient.IAllTrailsService;
import com.alltrails.alltrails.ui.settings.facebookconnection.FacebookConnectionFragment;
import com.facebook.AccessToken;
import com.facebook.FacebookException;
import io.netty.handler.codec.http.HttpConstants;
import kotlin.Pair;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class n8c extends bl20 implements t8c {
    public final cv5 c;
    public final fv5 d;
    public final zz5 e;
    public final p7c f;
    public final g0r g;
    public final sr1 h;
    public final r7c i;
    public final p8c j;
    public final c9c k;
    public final ba20 l;
    public final z420 m;
    public final o16 n;
    public final q0b o;
    public final gif p;
    public final anc q;
    public final e6x r;
    public final cl20 s;
    public final eh4 t;
    public final bps u;
    public boolean v;
    public final xdd w;
    public final al5 x;

    public n8c(cv5 cv5Var, fv5 fv5Var, zz5 zz5Var, p7c p7cVar, g0r g0rVar, sr1 sr1Var, r7c r7cVar, p8c p8cVar, c9c c9cVar, ba20 ba20Var, z420 z420Var, o16 o16Var, io6 io6Var, q0b q0bVar, gif gifVar, anc ancVar) {
        zz5Var.getClass();
        p7cVar.getClass();
        g0rVar.getClass();
        r7cVar.getClass();
        p8cVar.getClass();
        c9cVar.getClass();
        ba20Var.getClass();
        z420Var.getClass();
        o16Var.getClass();
        io6Var.getClass();
        this.c = cv5Var;
        this.d = fv5Var;
        this.e = zz5Var;
        this.f = p7cVar;
        this.g = g0rVar;
        this.h = sr1Var;
        this.i = r7cVar;
        this.j = p8cVar;
        this.k = c9cVar;
        this.l = ba20Var;
        this.m = z420Var;
        this.n = o16Var;
        this.o = q0bVar;
        this.p = gifVar;
        this.q = ancVar;
        this.r = al6.O(cv5.a());
        cl20 cl20Var = new cl20(this);
        this.s = cl20Var;
        this.t = j740.S(cl20Var.c);
        bps bpsVar = new bps();
        this.u = bpsVar;
        Continuation continuation = null;
        this.w = eo1.m(new ucb(new ycd[]{cn1.i(ba20Var.c0(ba20Var.u.k.p())), p45.G(cn1.i(o16Var.a.getFacebookTokenStatus(o16Var.b()).m()), o16Var.e)}, this, (byte) 5), "FacebookConnectionViewModel", null);
        this.x = new al5();
        uq50.O(p45.G(eo1.m(new ced(ued.c(bpsVar, new v8(continuation, (Object) this, (byte) 22)), new mf9((Object) this, continuation, (byte) 16), (byte) 2), "FacebookConnectionViewModel", null), io6Var), a930.G(this));
        zz5Var.b.b(new uln((byte) 27));
    }

    @Override // defpackage.bl20
    public final void A6() {
        this.x.d();
    }

    public final void B6(int i) {
        y9a y9aVar = y9a.b;
        this.c.getClass();
        y9aVar.getClass();
        x7c x7cVar = new x7c(i, y9aVar);
        e6x e6xVar = this.r;
        e6xVar.getClass();
        e6xVar.m(null, x7cVar);
    }

    public final void C6(FacebookConnectionFragment facebookConnectionFragment) {
        this.c.getClass();
        y7c y7cVarA = cv5.a();
        e6x e6xVar = this.r;
        e6xVar.getClass();
        e6xVar.m(null, y7cVarA);
        ljn ljnVarA = this.k.a(facebookConnectionFragment);
        q0b q0bVar = this.o;
        byte b = 16;
        re5 re5VarF = new zd5(new tew(ljnVarA.l(q0bVar).g(q0bVar), new m00(new rjb(b), (byte) 19), (byte) 3), new k8c(new h8c(this, (byte) 5), (byte) 0), (byte) 2).f(new i8c((byte) 0));
        m00 m00Var = new m00(new h8c(this, (byte) 1), b);
        h5e h5eVar = cn1.f;
        g5e g5eVar = cn1.e;
        cj9 cj9VarC0 = ln1.C0(new re5(re5VarF, h5eVar, m00Var, g5eVar, g5eVar, g5eVar), "FacebookConnectionViewModel", new j8c(this, (byte) 0), 2);
        al5 al5Var = this.x;
        al5Var.getClass();
        al5Var.a(cj9VarC0);
    }

    @Override // defpackage.t8c
    public final void K() {
        y.e("FacebookConnectionViewModel", "onFacebookLoginFailedInsufficientPermissions");
        this.f.getClass();
        p7c.a("facebook_insufficient_permissions");
        B6(R.string.error_facebook_log_in_issue_permissions);
    }

    @Override // defpackage.t8c
    public final void P3() {
        y.e("FacebookConnectionViewModel", "onFacebookLoginCanceled");
        this.f.getClass();
        p7c.a("facebook_canceled");
    }

    @Override // defpackage.t8c
    public final void k2(AccessToken accessToken, Boolean bool) {
        Pair pair;
        this.c.getClass();
        y7c y7cVarA = cv5.a();
        e6x e6xVar = this.r;
        e6xVar.getClass();
        e6xVar.m(null, y7cVarA);
        Double dValueOf = Double.valueOf(0.0d);
        vie vieVarU = this.q.u();
        if (vieVarU != null) {
            Location locationM = c0f.M(vieVarU);
            pair = new Pair(Double.valueOf(locationM.getLatitude()), Double.valueOf(locationM.getLongitude()));
        } else {
            pair = new Pair(dValueOf, dValueOf);
        }
        final String str = accessToken.j;
        final String gMTString = accessToken.b.toGMTString();
        final String str2 = accessToken.f;
        final double dDoubleValue = ((Number) pair.b).doubleValue();
        final double dDoubleValue2 = ((Number) pair.c).doubleValue();
        final boolean zE = this.g.e();
        final String strA = b8j.a();
        final String strC = this.h.c();
        final ba20 ba20Var = this.l;
        ba20Var.getClass();
        byte b = 2;
        vnh vnhVarD0 = ln1.D0(new vf3(new uin() { // from class: v920
            @Override // defpackage.uin
            public final void f(ihn ihnVar) {
                ba20 ba20Var2 = ba20Var;
                if (!ba20Var2.u.k.t()) {
                    y.e("UserWorker", "Attempting to set facebook token when not logged in to AllTrails");
                    ihnVar.a();
                    return;
                }
                IAllTrailsService iAllTrailsService = ba20Var2.t;
                String str3 = str;
                String str4 = str2;
                String str5 = gMTString;
                d6e.y(str3, str4, str5);
                iAllTrailsService.linkFacebook(str3, str4, str5, dDoubleValue, dDoubleValue2, zE, strA, strC).E(tvu.b).w(tvu.c).b(new vnh(new qbz(new t920(ba20Var2, ihnVar, (byte) 2), (byte) 17), new qbz(new pni(ihnVar, HttpConstants.CR), (byte) 18), cn1.e));
            }
        }, b).E(this.o).w(this.p).o(new m00(new h8c(this, (byte) 0), (byte) 17)), "FacebookConnectionViewModel", null, null, new h8c(this, b), 6);
        al5 al5Var = this.x;
        al5Var.getClass();
        al5Var.a(vnhVarD0);
    }

    @Override // defpackage.t8c
    public final void o1(FacebookException facebookException) {
        y.b("FacebookConnectionViewModel", "onFacebookLoginFailed", facebookException);
        this.f.getClass();
        p7c.a("facebook_failure");
        B6(R.string.error_facebook_log_in_issue);
    }
}

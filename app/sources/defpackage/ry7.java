package defpackage;

import android.net.ConnectivityManager;
import androidx.fragment.app.y;
import ch.qos.logback.classic.Level;
import com.alltrails.alltrails.StartActivity;
import com.alltrails.alltrails.apiclient.IAllTrailsAuthenticationService;
import com.alltrails.invalid.localmunity.connections.connectpage.ConnectionsFragment;
import com.alltrails.invalid.localmunity.feedpages.CommunityFeedPagesFragment;
import com.alltrails.invalid.localmunity.feedpages.tabs.a;
import com.alltrails.invalid.localmunity.feedpages.tabs.b;
import com.alltrails.alltrails.ui.authentication.authbottomsheet.AuthBottomSheetFragment;
import com.facebook.AccessToken;
import com.facebook.FacebookException;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ry7 implements p61, t8c {
    public final /* synthetic */ byte b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;
    public final Object i;
    public final Object j;
    public final Object k;
    public final Object l;
    public final Object m;
    public final Object n;

    public ry7(p28 p28Var, qy7 qy7Var, w2l w2lVar, CommunityFeedPagesFragment communityFeedPagesFragment) {
        this.b = (byte) 0;
        this.c = p28Var;
        this.g = qy7Var;
        this.f = communityFeedPagesFragment;
        byte b = 4;
        this.d = gdw.a(new kx7(p28Var, qy7Var, this, 0, b));
        this.e = il9.b(new kx7(p28Var, qy7Var, this, 1, b));
        this.h = gdw.a(new kx7(p28Var, qy7Var, this, 3, b));
        this.i = gdw.a(new kx7(p28Var, qy7Var, this, 4, b));
        this.j = il9.b(new kx7(p28Var, qy7Var, this, 5, b));
        this.k = gdw.a(new kx7(p28Var, qy7Var, this, 6, b));
        this.n = new kx7(p28Var, qy7Var, this, 2, b);
        this.l = gdw.a(new kx7(p28Var, qy7Var, this, 8, b));
        this.m = gdw.a(new kx7(p28Var, qy7Var, this, 7, b));
    }

    @Override // defpackage.t8c
    public void K() {
        String strZ = s39.z("Sign_Up_Failed");
        HashMap map = new HashMap();
        String strK = fbu.k("login_type", map, "FACEBOOK", strZ);
        Continuation continuation = null;
        HashMap map2 = !map.isEmpty() ? new HashMap(map) : null;
        if (map2 == null) {
            map2 = new HashMap();
        }
        map2.put(s39.z("failure_type"), "facebook_insufficient_permissions");
        uq50.e0(new s39(strK, map2));
        ln1.f0(nn1.H((AuthBottomSheetFragment) this.f), null, null, new urk(this, continuation, (byte) 1), 3);
    }

    @Override // defpackage.t8c
    public void P3() {
        String strZ = s39.z("Sign_Up_Failed");
        HashMap map = new HashMap();
        String strK = fbu.k("login_type", map, "FACEBOOK", strZ);
        HashMap map2 = !map.isEmpty() ? new HashMap(map) : null;
        if (map2 == null) {
            map2 = new HashMap();
        }
        map2.put(s39.z("failure_type"), "facebook_canceled");
        uq50.e0(new s39(strK, map2));
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00ee, code lost:
    
        if (defpackage.al6.a0(r0, r11) == r12) goto L38;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object a(java.lang.String r21, boolean r22, defpackage.yk6 r23) {
        /*
            Method dump skipped, instruction units count: 244
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ry7.a(java.lang.String, boolean, yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:32:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x001d  */
    public Object b(to6 to6Var, String str, AccessToken accessToken, String str2, double d, double d2, Boolean bool, boolean z, yk6 yk6Var) {
        wrk wrkVar;
        String str3;
        AccessToken accessToken2;
        String str4;
        Boolean bool2;
        double d3;
        double d4;
        final boolean z2;
        to6 to6Var2;
        final to6 to6Var3;
        final String str5;
        final AccessToken accessToken3;
        final String str6;
        final double d5;
        final Boolean bool3;
        final double d6;
        ggc[] ggcVarArr;
        Function0 function0;
        Function0 function1;
        j6b j6bVar = (j6b) this.d;
        if (yk6Var instanceof wrk) {
            wrkVar = (wrk) yk6Var;
            int i = wrkVar.r;
            if ((i & Level.ALL_INT) != 0) {
                wrkVar.r = i - Level.ALL_INT;
            } else {
                wrkVar = new wrk(this, yk6Var);
            }
        } else {
            wrkVar = new wrk(this, yk6Var);
        }
        wrk wrkVar2 = wrkVar;
        Object obj = wrkVar2.p;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = wrkVar2.r;
        if (i2 == 0) {
            hzg.W(obj);
            ggc ggcVar = ggc.IdentityService;
            wrkVar2.h = to6Var;
            str3 = str;
            wrkVar2.i = str3;
            accessToken2 = accessToken;
            wrkVar2.j = accessToken2;
            str4 = str2;
            wrkVar2.k = str4;
            bool2 = bool;
            wrkVar2.l = bool2;
            d3 = d;
            wrkVar2.m = d3;
            d4 = d2;
            wrkVar2.n = d4;
            z2 = z;
            wrkVar2.o = z2;
            wrkVar2.r = 1;
            if (j6bVar.c(ggcVar, wrkVar2) != vo6Var) {
                to6Var2 = to6Var;
            }
            return vo6Var;
        }
        if (i2 == 1) {
            boolean z3 = wrkVar2.o;
            double d7 = wrkVar2.n;
            double d8 = wrkVar2.m;
            bool2 = wrkVar2.l;
            String str7 = wrkVar2.k;
            AccessToken accessToken4 = wrkVar2.j;
            String str8 = wrkVar2.i;
            to6Var2 = wrkVar2.h;
            hzg.W(obj);
            d4 = d7;
            str3 = str8;
            z2 = z3;
            str4 = str7;
            accessToken2 = accessToken4;
            d3 = d8;
        } else if (i2 == 2) {
            boolean z4 = wrkVar2.o;
            double d9 = wrkVar2.n;
            d5 = wrkVar2.m;
            Boolean bool4 = wrkVar2.l;
            String str9 = wrkVar2.k;
            AccessToken accessToken5 = wrkVar2.j;
            String str10 = wrkVar2.i;
            to6 to6Var4 = wrkVar2.h;
            hzg.W(obj);
            z2 = z4;
            to6Var3 = to6Var4;
            str6 = str9;
            bool3 = bool4;
            d6 = d9;
            accessToken3 = accessToken5;
            str5 = str10;
            ggcVarArr = new ggc[]{ggc.IdentityService, ggc.IdentityServiceLogin};
            function0 = new Function0() { // from class: srk
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    pi9 pi9Var = pi9.a;
                    ln1.f0(to6Var3, boj.a, null, new xrk(this, str5, accessToken3, str6, d5, d6, bool3, z2, null), 2);
                    return Unit.a;
                }
            };
            final to6 to6Var5 = to6Var3;
            final String str11 = str5;
            final AccessToken accessToken6 = accessToken3;
            final double d10 = d5;
            final double d11 = d6;
            final Boolean bool5 = bool3;
            final boolean z5 = z2;
            function1 = new Function0() { // from class: trk
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    ln1.f0(to6Var5, null, null, new yrk(this, str11, accessToken6, d10, d11, bool5, z5, null), 3);
                    return Unit.a;
                }
            };
            wrkVar2.h = null;
            wrkVar2.i = null;
            wrkVar2.j = null;
            wrkVar2.k = null;
            wrkVar2.l = null;
            wrkVar2.m = d5;
            wrkVar2.n = d6;
            wrkVar2.o = z2;
            wrkVar2.r = 3;
            if (j6bVar.k(ggcVarArr, function0, function1, wrkVar2) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 3) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
        }
        return Unit.a;
        ggc ggcVar2 = ggc.IdentityServiceLogin;
        wrkVar2.h = to6Var2;
        wrkVar2.i = str3;
        wrkVar2.j = accessToken2;
        wrkVar2.k = str4;
        wrkVar2.l = bool2;
        wrkVar2.m = d3;
        wrkVar2.n = d4;
        wrkVar2.o = z2;
        wrkVar2.r = 2;
        if (j6bVar.c(ggcVar2, wrkVar2) != vo6Var) {
            to6Var3 = to6Var2;
            double d12 = d4;
            str5 = str3;
            accessToken3 = accessToken2;
            str6 = str4;
            d5 = d3;
            bool3 = bool2;
            d6 = d12;
            ggcVarArr = new ggc[]{ggc.IdentityService, ggc.IdentityServiceLogin};
            function0 = new Function0() { // from class: srk
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    pi9 pi9Var = pi9.a;
                    ln1.f0(to6Var3, boj.a, null, new xrk(this, str5, accessToken3, str6, d5, d6, bool3, z2, null), 2);
                    return Unit.a;
                }
            };
            final to6 to6Var6 = to6Var3;
            final String str12 = str5;
            final AccessToken accessToken7 = accessToken3;
            final double d13 = d5;
            final double d14 = d6;
            final Boolean bool6 = bool3;
            final boolean z6 = z2;
            function1 = new Function0() { // from class: trk
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    ln1.f0(to6Var6, null, null, new yrk(this, str12, accessToken7, d13, d14, bool6, z6, null), 3);
                    return Unit.a;
                }
            };
            wrkVar2.h = null;
            wrkVar2.i = null;
            wrkVar2.j = null;
            wrkVar2.k = null;
            wrkVar2.l = null;
            wrkVar2.m = d5;
            wrkVar2.n = d6;
            wrkVar2.o = z2;
            wrkVar2.r = 3;
            if (j6bVar.k(ggcVarArr, function0, function1, wrkVar2) == vo6Var) {
                return vo6Var;
            }
            return Unit.a;
        }
        return vo6Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public Object c(String str, AccessToken accessToken, String str2, double d, double d2, Boolean bool, boolean z, yk6 yk6Var) {
        zrk zrkVar;
        String str3;
        Double d3;
        Double d4;
        Boolean boolValueOf;
        pxm pxmVar;
        String str4;
        String str5;
        String str6;
        Boolean bool2;
        if (yk6Var instanceof zrk) {
            zrkVar = (zrk) yk6Var;
            int i = zrkVar.s;
            if ((i & Level.ALL_INT) != 0) {
                zrkVar.s = i - Level.ALL_INT;
            } else {
                zrkVar = new zrk(this, yk6Var);
            }
        } else {
            zrkVar = new zrk(this, yk6Var);
        }
        Object obj = zrkVar.q;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = zrkVar.s;
        if (i2 == 0) {
            hzg.W(obj);
            pxm pxmVar2 = (pxm) this.e;
            str3 = accessToken.f;
            d3 = new Double(d);
            d4 = new Double(d2);
            boolValueOf = Boolean.valueOf(z);
            String strA = b8j.a();
            kvf kvfVar = (kvf) this.i;
            zrkVar.h = pxmVar2;
            zrkVar.i = str;
            zrkVar.j = str3;
            zrkVar.k = str2;
            zrkVar.l = d3;
            zrkVar.m = d4;
            zrkVar.n = bool;
            zrkVar.o = boolValueOf;
            zrkVar.p = strA;
            zrkVar.s = 1;
            Object objS = kvfVar.s(zrkVar);
            if (objS == vo6Var) {
                return vo6Var;
            }
            pxmVar = pxmVar2;
            obj = objS;
            str4 = strA;
            str5 = str;
            str6 = str2;
            bool2 = bool;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str4 = zrkVar.p;
            boolValueOf = zrkVar.o;
            bool2 = zrkVar.n;
            d4 = zrkVar.m;
            d3 = zrkVar.l;
            str6 = zrkVar.k;
            str3 = zrkVar.j;
            str5 = zrkVar.i;
            pxmVar = zrkVar.h;
            hzg.W(obj);
        }
        Boolean bool3 = bool2;
        Double d5 = d4;
        Double d6 = d3;
        String str7 = str6;
        String str8 = str3;
        String str9 = str5;
        ba baVar = new ba(str9, str8, str7, d6, d5, bool3, boolValueOf, new pg2(str4, (String) obj), ((sr1) this.c).c());
        final en2 en2Var = (en2) pxmVar.b;
        final String str10 = baVar.a;
        str10.getClass();
        final String str11 = baVar.b;
        str11.getClass();
        final String str12 = baVar.c;
        str12.getClass();
        final Double d7 = baVar.d;
        final Double d8 = baVar.e;
        final Boolean bool4 = baVar.f;
        final Boolean bool5 = baVar.g;
        final pg2 pg2Var = baVar.h;
        final String str13 = baVar.i;
        ((al5) this.j).a(cn1.k0(ln1.R(new vf3(new uin() { // from class: ym2
            @Override // defpackage.uin
            public final void f(ihn ihnVar) {
                hvp hvpVar = new hvp("AuthenticationWorker", "loginWithFacebook");
                pg2 pg2Var2 = pg2Var;
                IAllTrailsAuthenticationService.FacebookLoginRequest facebookLoginRequest = new IAllTrailsAuthenticationService.FacebookLoginRequest(str10, str11, str12, d7, d8, bool4, bool5, pg2Var2.a, str13, pg2Var2.b);
                en2 en2Var2 = en2Var;
                en2Var2.b.b();
                en2Var2.h.a(cn1.k0(ln1.l0(en2Var2.a.loginWithFacebook(facebookLoginRequest)), new wm2(hvpVar, ihnVar, (byte) 3), null, new xm2(hvpVar, en2Var2, ihnVar, (byte) 3), 2));
            }
        }, (byte) 2)), (rrk) this.l, null, (rrk) this.k, 2));
        return Unit.a;
    }

    @Override // defpackage.t8c
    public void k2(AccessToken accessToken, Boolean bool) {
        AuthBottomSheetFragment authBottomSheetFragment = (AuthBottomSheetFragment) this.f;
        vie vieVarU = ((anc) this.m).u();
        double d = vieVarU != null ? vieVarU.b : 0.0d;
        double d2 = vieVarU != null ? vieVarU.c : 0.0d;
        boolean z = ((n030) this.g).k() == vok.Metric;
        l8i viewLifecycleOwner = authBottomSheetFragment.getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        ln1.f0(vbh.B(viewLifecycleOwner.getLifecycle()), null, null, new urk(this, null, (byte) 2), 3);
        ln1.f0(vbh.B(authBottomSheetFragment.getLifecycle()), null, null, new vrk(this, accessToken.j, accessToken, accessToken.b.toGMTString(), d, d2, bool, z, null), 3);
    }

    @Override // defpackage.t8c
    public void o1(FacebookException facebookException) {
        String strZ = s39.z("Sign_Up_Failed");
        HashMap map = new HashMap();
        String strK = fbu.k("login_type", map, "FACEBOOK", strZ);
        Continuation continuation = null;
        HashMap map2 = !map.isEmpty() ? new HashMap(map) : null;
        if (map2 == null) {
            map2 = new HashMap();
        }
        map2.put(s39.z("failure_type"), "facebook_failure");
        uq50.e0(new s39(strK, map2));
        ln1.f0(nn1.H((AuthBottomSheetFragment) this.f), null, null, new urk(this, continuation, (byte) 0), 3);
        y.b("MediaThirdPartyAuthHandler", "Facebook Failed", facebookException);
    }

    @Override // defpackage.p61
    public void t(Object obj) {
        byte b = this.b;
        Object obj2 = this.k;
        Object obj3 = this.j;
        Object obj4 = this.i;
        Object obj5 = this.h;
        Object obj6 = this.l;
        Object obj7 = this.g;
        Object obj8 = this.e;
        Object obj9 = this.n;
        Object obj10 = this.m;
        Object obj11 = this.c;
        switch (b) {
            case 0:
                CommunityFeedPagesFragment communityFeedPagesFragment = (CommunityFeedPagesFragment) obj;
                qy7 qy7Var = (qy7) obj7;
                communityFeedPagesFragment.b = qy7Var.b();
                p28 p28Var = (p28) obj11;
                communityFeedPagesFragment.f = new b();
                communityFeedPagesFragment.g = new a();
                communityFeedPagesFragment.h = il9.a(qy7Var.H1);
                communityFeedPagesFragment.j = il9.a((dor) this.d);
                communityFeedPagesFragment.l = il9.a((dor) obj8);
                communityFeedPagesFragment.m = (io6) p28Var.x8.get();
                pl1 pl1VarA = xfg.a(12);
                pl1VarA.g(g5q.class, qy7Var.L);
                pl1VarA.g(ihs.class, qy7Var.O);
                pl1VarA.g(iet.class, qy7Var.P);
                pl1VarA.g(mgt.class, qy7Var.Q);
                pl1VarA.g(art.class, qy7Var.R);
                pl1VarA.g(net.class, qy7Var.T);
                pl1VarA.g(xcp.class, qy7Var.U);
                pl1VarA.g(b9y.class, qy7Var.i1);
                pl1VarA.g(dms.class, qy7Var.z1);
                pl1VarA.g(c55.class, qy7Var.A1);
                pl1VarA.g(p5j.class, qy7Var.F1);
                pl1VarA.g(i75.class, (kx7) obj9);
                communityFeedPagesFragment.r = new el20(pl1VarA.d(true));
                communityFeedPagesFragment.u = (a5j) p28Var.Ca.get();
                communityFeedPagesFragment.v = il9.a(p28Var.V2);
                communityFeedPagesFragment.w = (s0o) p28Var.N3.get();
                communityFeedPagesFragment.y = (hn) p28Var.P6.get();
                communityFeedPagesFragment.z = (fx7) ((dor) obj10).get();
                break;
            case 1:
                StartActivity startActivity = (StartActivity) obj;
                p28 p28Var2 = (p28) obj11;
                startActivity.h = (ast) p28Var2.n6.get();
                startActivity.k = (ofy) p28Var2.c3.get();
                startActivity.l = (ConnectivityManager) p28Var2.W2.get();
                startActivity.m = (s0o) p28Var2.N3.get();
                startActivity.n = p28Var2.N();
                q0b q0bVar = tvu.a;
                cn3.D(q0bVar);
                startActivity.q = q0bVar;
                startActivity.r = (g0r) p28Var2.A2.get();
                startActivity.s = (s9) p28Var2.V2.get();
                startActivity.t = (hm2) p28Var2.U2.get();
                startActivity.u = new bp1((ozq) p28Var2.u3.get());
                v1k v1kVar = (v1k) p28Var2.s5.get();
                ya30 ya30Var = (ya30) p28Var2.Z4.get();
                qdf qdfVar = new qdf((hz0) p28Var2.T2.get(), (byte) 2);
                un8 un8Var = new un8((j4d) p28Var2.N2.get());
                bdj bdjVar = (bdj) p28Var2.i5.get();
                sfk sfkVar = (sfk) p28Var2.E5.get();
                cn3.D(q0bVar);
                k930 k930Var = new k930(sfkVar, q0bVar);
                qdf qdfVarH1 = p28Var2.h1();
                hz0 hz0Var = (hz0) p28Var2.T2.get();
                ya30 ya30Var2 = (ya30) p28Var2.Z4.get();
                slw slwVar = (slw) p28Var2.K7.get();
                io6 io6Var = (io6) p28Var2.M2.get();
                hz0Var.getClass();
                ya30Var2.getClass();
                slwVar.getClass();
                io6Var.getClass();
                opv opvVar = new opv();
                opvVar.b = hz0Var;
                opvVar.c = ya30Var2;
                opvVar.d = slwVar;
                opvVar.e = io6Var;
                ConnectivityManager connectivityManager = (ConnectivityManager) p28Var2.W2.get();
                cn3.D(q0bVar);
                slw slwVar2 = (slw) p28Var2.K7.get();
                io6 io6Var2 = (io6) p28Var2.M2.get();
                v1kVar.getClass();
                ya30Var.getClass();
                bdjVar.getClass();
                connectivityManager.getClass();
                slwVar2.getClass();
                io6Var2.getClass();
                q6s q6sVar = new q6s();
                q6sVar.a = v1kVar;
                q6sVar.b = ya30Var;
                q6sVar.c = qdfVar;
                q6sVar.d = un8Var;
                q6sVar.e = bdjVar;
                q6sVar.f = k930Var;
                q6sVar.g = qdfVarH1;
                q6sVar.h = opvVar;
                q6sVar.i = connectivityManager;
                q6sVar.j = q0bVar;
                q6sVar.k = slwVar2;
                q6sVar.l = io6Var2;
                startActivity.v = q6sVar;
                startActivity.w = (hz0) p28Var2.T2.get();
                startActivity.x = (vyx) p28Var2.W3.get();
                startActivity.y = (ofy) p28Var2.c3.get();
                startActivity.z = (nj2) p28Var2.S3.get();
                startActivity.A = il9.a(p28Var2.J7);
                startActivity.C = il9.a(p28Var2.R9);
                startActivity.E = il9.a((k28) this.f);
                startActivity.G = il9.a((k28) obj5);
                startActivity.H = il9.a((k28) obj4);
                startActivity.J = (to6) p28Var2.L2.get();
                startActivity.K = il9.a((k28) obj3);
                startActivity.M = il9.a(p28Var2.h4);
                startActivity.O = il9.a((k28) obj2);
                startActivity.Q = il9.a((k28) obj6);
                startActivity.S = il9.a(p28Var2.m4);
                startActivity.U = il9.a((dor) obj8);
                startActivity.W = il9.a(p28Var2.V8);
                startActivity.Y = il9.a(p28Var2.l3);
                startActivity.Z = il9.a((k28) obj10);
                startActivity.y1 = il9.a(p28Var2.T8);
                startActivity.A1 = il9.a(p28Var2.D2);
                startActivity.C1 = il9.a(p28Var2.U8);
                startActivity.E1 = il9.a((k28) obj9);
                break;
            case 2:
                ConnectionsFragment connectionsFragment = (ConnectionsFragment) obj;
                q18 q18Var = (q18) obj7;
                connectionsFragment.b = q18Var.b();
                p28 p28Var3 = (p28) obj11;
                pl1 pl1VarA2 = xfg.a(13);
                pl1VarA2.g(g5q.class, q18Var.P);
                pl1VarA2.g(ihs.class, q18Var.S);
                pl1VarA2.g(iet.class, q18Var.T);
                pl1VarA2.g(mgt.class, q18Var.U);
                pl1VarA2.g(art.class, q18Var.V);
                pl1VarA2.g(net.class, q18Var.X);
                pl1VarA2.g(xcp.class, q18Var.Y);
                pl1VarA2.g(b9y.class, q18Var.B1);
                pl1VarA2.g(dms.class, q18Var.D1);
                pl1VarA2.g(mcr.class, q18Var.E1);
                pl1VarA2.g(w56.class, (kx7) obj6);
                pl1VarA2.g(wuk.class, (kx7) obj10);
                pl1VarA2.g(lls.class, (kx7) obj9);
                connectionsFragment.f = new el20(pl1VarA2.d(true));
                connectionsFragment.g = (f56) q18Var.M1.get();
                p28Var3.k();
                gif gifVar = tvu.e;
                cn3.D(gifVar);
                connectionsFragment.h = gifVar;
                connectionsFragment.i = new xs4(p28Var3.Ia, p28Var3.T2, (dor) obj5, (z85) ((dor) obj4).get(), (hn) p28Var3.P6.get());
                connectionsFragment.j = (knc) ((dor) obj8).get();
                ((y) ((dor) obj3).get()).getClass();
                connectionsFragment.k = (yqh) ((dor) obj2).get();
                break;
            default:
                ConnectionsFragment connectionsFragment2 = (ConnectionsFragment) obj;
                qy7 qy7Var2 = (qy7) obj7;
                connectionsFragment2.b = qy7Var2.b();
                p28 p28Var4 = (p28) obj11;
                pl1 pl1VarA3 = xfg.a(14);
                pl1VarA3.g(g5q.class, qy7Var2.L);
                pl1VarA3.g(ihs.class, qy7Var2.O);
                pl1VarA3.g(iet.class, qy7Var2.P);
                pl1VarA3.g(mgt.class, qy7Var2.Q);
                pl1VarA3.g(art.class, qy7Var2.R);
                pl1VarA3.g(net.class, qy7Var2.T);
                pl1VarA3.g(xcp.class, qy7Var2.U);
                pl1VarA3.g(b9y.class, qy7Var2.i1);
                pl1VarA3.g(dms.class, qy7Var2.z1);
                pl1VarA3.g(c55.class, qy7Var2.A1);
                pl1VarA3.g(p5j.class, qy7Var2.F1);
                pl1VarA3.g(w56.class, (kx7) obj6);
                pl1VarA3.g(wuk.class, (kx7) obj10);
                pl1VarA3.g(lls.class, (kx7) obj9);
                connectionsFragment2.f = new el20(pl1VarA3.d(true));
                connectionsFragment2.g = (f56) qy7Var2.K1.get();
                p28Var4.k();
                gif gifVar2 = tvu.e;
                cn3.D(gifVar2);
                connectionsFragment2.h = gifVar2;
                connectionsFragment2.i = new xs4(p28Var4.Ia, p28Var4.T2, (dor) obj5, (z85) ((dor) obj4).get(), (hn) p28Var4.P6.get());
                connectionsFragment2.j = (knc) ((dor) obj8).get();
                ((y) ((dor) obj3).get()).getClass();
                connectionsFragment2.k = (yqh) ((dor) obj2).get();
                break;
        }
    }

    public ry7(AuthBottomSheetFragment authBottomSheetFragment, sr1 sr1Var, n030 n030Var, j6b j6bVar, n030 n030Var2, mq50 mq50Var, kvf kvfVar, g3i g3iVar, al5 al5Var, rrk rrkVar, rrk rrkVar2, anc ancVar) {
        this.b = (byte) 5;
        this.f = authBottomSheetFragment;
        this.c = sr1Var;
        this.g = n030Var;
        this.d = j6bVar;
        this.e = n030Var2;
        this.h = mq50Var;
        this.i = kvfVar;
        this.j = g3iVar;
        this.k = al5Var;
        this.l = rrkVar;
        this.m = rrkVar2;
        this.n = ancVar;
    }

    public ry7(p28 p28Var) {
        this.b = (byte) 1;
        this.c = p28Var;
        byte b = 4;
        this.f = new k28(p28Var, this, 0, b);
        this.g = new k28(p28Var, this, 2, b);
        this.h = new k28(p28Var, this, 1, b);
        this.d = gdw.a(new k28(p28Var, this, 4, b));
        this.i = new k28(p28Var, this, 3, b);
        this.j = new k28(p28Var, this, 5, b);
        this.k = new k28(p28Var, this, 6, b);
        this.l = new k28(p28Var, this, 7, b);
        this.e = gdw.a(new k28(p28Var, this, 8, b));
        this.m = new k28(p28Var, this, 9, b);
        this.n = new k28(p28Var, this, 10, b);
    }

    public ry7(p28 p28Var, qy7 qy7Var, cv5 cv5Var, ConnectionsFragment connectionsFragment) {
        this.b = (byte) 3;
        this.c = p28Var;
        this.g = qy7Var;
        this.f = connectionsFragment;
        byte b = 18;
        this.d = gdw.a(new kx7(p28Var, qy7Var, this, 1, b));
        this.e = il9.b(new kx7(p28Var, qy7Var, this, 2, b));
        this.l = new kx7(p28Var, qy7Var, this, 0, b);
        this.m = new kx7(p28Var, qy7Var, this, 3, b);
        this.n = new kx7(p28Var, qy7Var, this, 4, b);
        this.h = il9.b(new kx7(p28Var, qy7Var, this, 5, b));
        this.i = il9.b(new kx7(p28Var, qy7Var, this, 6, b));
        this.j = il9.b(new kx7(p28Var, qy7Var, this, 7, b));
        this.k = il9.b(new kx7(p28Var, qy7Var, this, 8, b));
    }

    public ry7(AuthBottomSheetFragment authBottomSheetFragment, sr1 sr1Var, n030 n030Var, j6b j6bVar, pxm pxmVar, ko40 ko40Var, kvf kvfVar, g3i g3iVar, al5 al5Var, rrk rrkVar, rrk rrkVar2, anc ancVar) {
        this.b = (byte) 4;
        this.f = authBottomSheetFragment;
        this.c = sr1Var;
        this.g = n030Var;
        this.d = j6bVar;
        this.e = pxmVar;
        this.h = ko40Var;
        this.i = kvfVar;
        this.j = al5Var;
        this.k = rrkVar;
        this.l = rrkVar2;
        this.m = ancVar;
        this.n = myh.b(new v5j((byte) 29));
    }

    public ry7(p28 p28Var, q18 q18Var, cv5 cv5Var, ConnectionsFragment connectionsFragment) {
        this.b = (byte) 2;
        this.c = p28Var;
        this.g = q18Var;
        this.f = connectionsFragment;
        byte b = 17;
        this.d = gdw.a(new kx7(p28Var, q18Var, this, 1, b));
        this.e = il9.b(new kx7(p28Var, q18Var, this, 2, b));
        this.l = new kx7(p28Var, q18Var, this, 0, b);
        this.m = new kx7(p28Var, q18Var, this, 3, b);
        this.n = new kx7(p28Var, q18Var, this, 4, b);
        this.h = il9.b(new kx7(p28Var, q18Var, this, 5, b));
        this.i = il9.b(new kx7(p28Var, q18Var, this, 6, b));
        this.j = il9.b(new kx7(p28Var, q18Var, this, 7, b));
        this.k = il9.b(new kx7(p28Var, q18Var, this, 8, b));
    }
}

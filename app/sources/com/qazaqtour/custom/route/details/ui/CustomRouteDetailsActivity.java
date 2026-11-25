package com.qazaqtour.custom.route.details.ui;

import android.os.Bundle;
import androidx.compose.ui.platform.ComposeView;
import ch.qos.logback.core.net.SyslogConstants;
import com.qazaqtour.qazaqtour.R;
import defpackage.a9;
import defpackage.aqu;
import defpackage.b77;
import defpackage.baw;
import defpackage.blv;
import defpackage.c77;
import defpackage.ced;
import defpackage.cpy;
import defpackage.d77;
import defpackage.da2;
import defpackage.dfh;
import defpackage.dl5;
import defpackage.dy9;
import defpackage.e77;
import defpackage.ejf;
import defpackage.el20;
import defpackage.f6s;
import defpackage.fk3;
import defpackage.fs6;
import defpackage.ft4;
import defpackage.g7;
import defpackage.gh5;
import defpackage.h4o;
import defpackage.h77;
import defpackage.hk;
import defpackage.i1r;
import defpackage.jpl;
import defpackage.jv1;
import defpackage.jy6;
import defpackage.jy9;
import defpackage.ka7;
import defpackage.l7l;
import defpackage.la7;
import defpackage.lj4;
import defpackage.ma7;
import defpackage.mb;
import defpackage.me;
import defpackage.mk1;
import defpackage.myh;
import defpackage.na7;
import defpackage.nz5;
import defpackage.o41;
import defpackage.oa7;
import defpackage.p61;
import defpackage.pa7;
import defpackage.pk5;
import defpackage.pw5;
import defpackage.q2j;
import defpackage.q810;
import defpackage.qa7;
import defpackage.qi9;
import defpackage.qk5;
import defpackage.qx5;
import defpackage.ra7;
import defpackage.rk5;
import defpackage.s4c;
import defpackage.ss4;
import defpackage.szr;
import defpackage.t77;
import defpackage.tab;
import defpackage.tb60;
import defpackage.tos;
import defpackage.u1o;
import defpackage.uos;
import defpackage.uq50;
import defpackage.ut3;
import defpackage.v2y;
import defpackage.vbh;
import defpackage.vjv;
import defpackage.vlf;
import defpackage.wce;
import defpackage.wj;
import defpackage.x5;
import defpackage.yg8;
import defpackage.yj;
import defpackage.yjx;
import defpackage.ykg;
import defpackage.ys6;
import defpackage.yuf;
import defpackage.zvz;
import io.netty.handler.codec.http.HttpConstants;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class CustomRouteDetailsActivity extends mk1 implements ejf {
    public static final /* synthetic */ int z = 0;
    public aqu c;
    public el20 d;
    public ykg e;
    public da2 f;
    public yuf g;
    public jpl h;
    public baw i;
    public ykg j;
    public tab k;
    public pw5 l;
    public q810 m;
    public qi9 n;
    public lj4 o;
    public final v2y p = myh.b(new x5(this, this, HttpConstants.CR));
    public final g7 q;
    public final g7 r;
    public final g7 s;
    public final g7 t;
    public final yj u;
    public final yj v;
    public final yj w;
    public final yj x;
    public final yj y;

    /* JADX WARN: Multi-variable type inference failed */
    public CustomRouteDetailsActivity() {
        b77 b77Var = new b77(this, (byte) 0);
        uos uosVar = tos.a;
        this.q = new g7(uosVar.b(blv.class), new h77(this, (byte) 2), b77Var, new h77(this, (byte) 3));
        byte b = 4;
        byte b2 = 5;
        this.r = new g7(uosVar.b(vjv.class), new h77(this, b), new b77(this, (byte) 2), new h77(this, b2));
        byte b3 = 6;
        byte b4 = 7;
        this.s = new g7(uosVar.b(nz5.class), new h77(this, b3), new b77(this, (byte) 3), new h77(this, b4));
        this.t = new g7(uosVar.b(fs6.class), new h77(this, (byte) 0), new b77(this, (byte) 4), new h77(this, (byte) 1));
        this.u = q2j.T(this, new c77(this, b));
        this.v = q2j.T(this, new c77(this, b2));
        this.w = q2j.T(this, new c77(this, b3));
        this.x = q2j.T(this, new c77(this, b4));
        yj yjVarRegisterForActivityResult = registerForActivityResult(new wj((boolean) (0 == true ? 1 : 0)), new hk(this, b2));
        yjVarRegisterForActivityResult.getClass();
        this.y = yjVarRegisterForActivityResult;
    }

    @Override // defpackage.ejf
    public final p61 androidInjector() {
        qi9 qi9Var = this.n;
        if (qi9Var != null) {
            return qi9Var;
        }
        Intrinsics.l("dispatchingAndroidInjector");
        throw null;
    }

    @Override // androidx.fragment.app.q, androidx.activity.ComponentActivity, defpackage.lg5, android.app.Activity
    public final void onCreate(Bundle bundle) {
        Continuation continuation = null;
        byte b = 3;
        dy9.b(this, null, 3);
        ut3.w0(this);
        super.onCreate(bundle);
        q810 q810Var = this.m;
        if (q810Var == null) {
            Intrinsics.l("uiAlertEventService");
            throw null;
        }
        byte b2 = 0;
        yg8.s(this, q810Var, new ys6(b), "CustomRouteDetailsActivity-" + s4c.b, new c77(this, b2), new c77(this, (byte) 1));
        getLifecycle().a(v().M);
        ka7 ka7VarV = v();
        String string = getString(R.string.custom_routes_default_route_name);
        string.getClass();
        ka7VarV.getClass();
        ka7VarV.I = string;
        h4o onBackPressedDispatcher = getOnBackPressedDispatcher();
        onBackPressedDispatcher.getClass();
        byte b3 = 2;
        szr.f(onBackPressedDispatcher, this, new c77(this, b3), 2);
        ComposeView composeView = new ComposeView(this, null, 6);
        composeView.setViewCompositionStrategy(vlf.w);
        composeView.setContent(new gh5(true, -1079463478, new d77(this, b2)));
        setContentView(composeView);
        uq50.O(new a9(v().j.e, this, (byte) 21), vbh.B(getLifecycle()));
        uq50.O(new ced(((fs6) this.t.getValue()).i, new qx5((Object) this, continuation, (byte) 16), b3), vbh.B(getLifecycle()));
    }

    public final void s(ra7 ra7Var, t77 t77Var, rk5 rk5Var, int i) {
        boolean z2;
        t77 t77Var2;
        cpy cpyVar;
        boolean z3;
        dfh dfhVar;
        tb60 tb60Var;
        Object jy6Var;
        tb60 tb60Var2;
        Object jy6Var2;
        cpy cpyVar2;
        tb60 tb60Var3;
        Object jy6Var3;
        ss4 ss4Var = ss4.i;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-637666157);
        int i2 = i | (wceVar.h(ra7Var) ? 4 : 2) | (wceVar.j(t77Var) ? 32 : 16);
        if (!wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            wceVar.w0();
        } else {
            if (ra7Var.g) {
                wceVar.F0(-71908382);
                oa7 oa7Var = ra7Var.b;
                if (oa7Var != null) {
                    boolean z4 = oa7Var instanceof ma7;
                    pk5 pk5Var = qk5.a;
                    if (z4) {
                        wceVar.F0(1383156059);
                        ma7 ma7Var = (ma7) oa7Var;
                        cpy title = ma7Var.getTitle();
                        cpy primaryButtonText = ma7Var.getPrimaryButtonText();
                        int i3 = i2 & SyslogConstants.LOG_ALERT;
                        boolean z5 = i3 == 32 || wceVar.j(t77Var);
                        Object objO0 = wceVar.o0();
                        if (z5 || objO0 == pk5Var) {
                            cpyVar2 = primaryButtonText;
                            jy6 jy6Var4 = new jy6(0, t77Var, t77.class, "onDismissDialog", "onDismissDialog()V", 0, (byte) 9);
                            wceVar.R0(jy6Var4);
                            objO0 = jy6Var4;
                        } else {
                            cpyVar2 = primaryButtonText;
                        }
                        tb60 tb60Var4 = new tb60(cpyVar2, (Function0) ((dfh) objO0));
                        boolean z6 = i3 == 32 || wceVar.j(t77Var);
                        Object objO1 = wceVar.o0();
                        if (z6 || objO1 == pk5Var) {
                            tb60Var3 = tb60Var4;
                            jy6Var3 = new jy6(0, t77Var, t77.class, "onDismissDialog", "onDismissDialog()V", 0, (byte) 10);
                            wceVar.R0(jy6Var3);
                        } else {
                            jy6Var3 = objO1;
                            tb60Var3 = tb60Var4;
                        }
                        ss4Var.k(title, tb60Var3, null, null, null, (Function0) ((dfh) jy6Var3), null, null, wceVar, 0, 220);
                        wceVar.w(false);
                        z2 = false;
                    } else if (oa7Var instanceof la7) {
                        wceVar.F0(-71432408);
                        la7 la7Var = (la7) oa7Var;
                        cpy title2 = la7Var.getTitle();
                        cpy description = la7Var.getDescription();
                        cpy primaryButtonText2 = la7Var.getPrimaryButtonText();
                        int i4 = e77.a[la7Var.ordinal()];
                        if (i4 == 1) {
                            t77Var2 = t77Var;
                            cpyVar = primaryButtonText2;
                            z3 = true;
                            wceVar.F0(-71128453);
                            boolean z7 = (i2 & SyslogConstants.LOG_ALERT) == 32 || wceVar.j(t77Var2);
                            Object objO2 = wceVar.o0();
                            if (z7 || objO2 == pk5Var) {
                                objO2 = new jy6(0, t77Var2, t77.class, "onDialogConfirmDeleteRouteButtonClick", "onDialogConfirmDeleteRouteButtonClick()V", 0, (byte) 11);
                                wceVar.R0(objO2);
                            }
                            dfhVar = (dfh) objO2;
                            wceVar.w(false);
                        } else {
                            if (i4 != 2) {
                                throw yjx.p(wceVar, 1383176461, false);
                            }
                            wceVar.F0(-71010188);
                            boolean z8 = (i2 & SyslogConstants.LOG_ALERT) == 32 || wceVar.j(t77Var);
                            Object objO3 = wceVar.o0();
                            if (z8 || objO3 == pk5Var) {
                                z3 = true;
                                t77Var2 = t77Var;
                                cpyVar = primaryButtonText2;
                                jy6Var2 = new jy6(0, t77Var2, t77.class, "onDialogConfirmChangePrivacyLevelButtonClick", "onDialogConfirmChangePrivacyLevelButtonClick()V", 0, (byte) 12);
                                wceVar.R0(jy6Var2);
                            } else {
                                jy6Var2 = objO3;
                                z3 = true;
                                t77Var2 = t77Var;
                                cpyVar = primaryButtonText2;
                            }
                            dfhVar = (dfh) jy6Var2;
                            wceVar.w(false);
                        }
                        tb60 tb60Var5 = new tb60(cpyVar, (Function0) dfhVar);
                        cpy secondaryButtonText = la7Var.getSecondaryButtonText();
                        int i5 = i2 & SyslogConstants.LOG_ALERT;
                        boolean z9 = (i5 == 32 || wceVar.j(t77Var2)) ? z3 : false;
                        Object objO4 = wceVar.o0();
                        if (z9 || objO4 == pk5Var) {
                            tb60Var = tb60Var5;
                            objO4 = new jy6(0, t77Var2, t77.class, "onDismissDialog", "onDismissDialog()V", 0, HttpConstants.CR);
                            wceVar.R0(objO4);
                        } else {
                            tb60Var = tb60Var5;
                        }
                        tb60 tb60Var6 = new tb60(secondaryButtonText, (Function0) ((dfh) objO4));
                        if (i5 != 32 && !wceVar.j(t77Var2)) {
                            z3 = false;
                        }
                        Object objO5 = wceVar.o0();
                        if (z3 || objO5 == pk5Var) {
                            tb60Var2 = tb60Var6;
                            jy6Var = new jy6(0, t77Var2, t77.class, "onDismissDialog", "onDismissDialog()V", 0, (byte) 14);
                            wceVar.R0(jy6Var);
                        } else {
                            jy6Var = objO5;
                            tb60Var2 = tb60Var6;
                        }
                        z2 = false;
                        ss4Var.a(title2, tb60Var, tb60Var2, null, null, description, null, (Function0) ((dfh) jy6Var), null, null, wceVar, 0, 0, 856);
                        wceVar = wceVar;
                        wceVar.w(false);
                    } else {
                        z2 = false;
                        if (oa7Var instanceof na7) {
                            wceVar.F0(1383196311);
                            wceVar.w(false);
                        }
                    }
                    wceVar.w(z2);
                } else {
                    z2 = false;
                }
                throw yjx.p(wceVar, 1383153696, z2);
            }
            wceVar.F0(-70561401);
            wceVar.w(false);
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new me((Object) this, (Object) ra7Var, (Object) t77Var, i, (byte) 28);
        }
    }

    public final void t(qa7 qa7Var, i1r i1rVar, u1o u1oVar, t77 t77Var, rk5 rk5Var, int i) {
        wce wceVar;
        pk5 pk5Var;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-503043269);
        int i2 = i | (wceVar2.f(qa7Var.ordinal()) ? 32 : 16) | (wceVar2.f(i1rVar == null ? -1 : i1rVar.ordinal()) ? 256 : 128) | (wceVar2.j(u1oVar) ? 2048 : 1024) | (wceVar2.j(t77Var) ? 16384 : 8192);
        boolean z2 = true;
        if (wceVar2.t0(i2 & 1, (i2 & 9363) != 9362)) {
            int i3 = i2 & 57344;
            boolean z3 = i3 == 16384 || wceVar2.j(t77Var);
            Object objO0 = wceVar2.o0();
            pk5 pk5Var2 = qk5.a;
            if (z3 || objO0 == pk5Var2) {
                pk5Var = pk5Var2;
                jy6 jy6Var = new jy6(0, t77Var, t77.class, "onRetryConnectionClicked", "onRetryConnectionClicked()V", 0, (byte) 15);
                wceVar2.R0(jy6Var);
                objO0 = jy6Var;
            } else {
                pk5Var = pk5Var2;
            }
            dfh dfhVar = (dfh) objO0;
            boolean z4 = i3 == 16384 || wceVar2.j(t77Var);
            Object objO1 = wceVar2.o0();
            if (z4 || objO1 == pk5Var) {
                jy6 jy6Var2 = new jy6(0, t77Var, t77.class, "onToastDismiss", "onToastDismiss()V", 0, (byte) 16);
                wceVar2.R0(jy6Var2);
                objO1 = jy6Var2;
            }
            dfh dfhVar2 = (dfh) objO1;
            if (i3 != 16384 && !wceVar2.j(t77Var)) {
                z2 = false;
            }
            Object objO2 = wceVar2.o0();
            if (z2 || objO2 == pk5Var) {
                objO2 = new ft4(1, t77Var, t77.class, "onOfflineToastShown", "onOfflineToastShown(Z)V", 0, (byte) 19);
                wceVar2.R0(objO2);
            }
            Function1 function1 = (Function1) ((dfh) objO2);
            int i4 = i2 >> 3;
            wceVar = wceVar2;
            zvz.g(qa7Var, i1rVar, o41.O(fk3.a.a(l7l.b, jy9.j)), u1oVar, (Function0) dfhVar, (Function0) dfhVar2, function1, wceVar, (i4 & SyslogConstants.LOG_ALERT) | (i4 & 14) | 384 | ((i2 << 3) & 57344));
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new mb(this, qa7Var, i1rVar, u1oVar, t77Var, i, (byte) 5);
        }
    }

    public final void u(pa7 pa7Var, t77 t77Var, rk5 rk5Var, int i) {
        wce wceVar;
        boolean z2;
        pk5 pk5Var;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-402709284);
        int i2 = i | (wceVar2.h(pa7Var) ? 4 : 2) | (wceVar2.j(t77Var) ? 32 : 16);
        if (!wceVar2.t0(i2 & 1, (i2 & 19) != 18)) {
            wceVar = wceVar2;
            wceVar.w0();
        } else if (pa7Var != null) {
            wceVar2.F0(-1268425343);
            String str = pa7Var.a;
            String str2 = pa7Var.b;
            boolean z3 = pa7Var.c;
            int i3 = i2 & SyslogConstants.LOG_ALERT;
            boolean z4 = i3 == 32 || wceVar2.j(t77Var);
            Object objO0 = wceVar2.o0();
            pk5 pk5Var2 = qk5.a;
            if (z4 || objO0 == pk5Var2) {
                z2 = z3;
                pk5Var = pk5Var2;
                jv1 jv1Var = new jv1(2, t77Var, t77.class, "onSaveRenameRoute", "onSaveRenameRoute(Ljava/lang/String;Ljava/lang/String;)V", 0, (byte) 15);
                wceVar2.R0(jv1Var);
                objO0 = jv1Var;
            } else {
                z2 = z3;
                pk5Var = pk5Var2;
            }
            Function2 function2 = (Function2) ((dfh) objO0);
            boolean z5 = i3 == 32 || wceVar2.j(t77Var);
            Object objO1 = wceVar2.o0();
            if (z5 || objO1 == pk5Var) {
                objO1 = new jy6(0, t77Var, t77.class, "onDismissRenameRoute", "onDismissRenameRoute()V", 0, (byte) 17);
                wceVar2.R0(objO1);
            }
            wceVar = wceVar2;
            dl5.h(str, str2, z2, function2, (Function0) ((dfh) objO1), null, wceVar, 0);
            wceVar.w(false);
        } else {
            wceVar = wceVar2;
            wceVar.F0(-1268051514);
            wceVar.w(false);
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new me((Object) this, (Object) pa7Var, (Object) t77Var, i, (byte) 27);
        }
    }

    public final ka7 v() {
        return (ka7) this.p.getValue();
    }
}

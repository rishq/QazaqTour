package com.qazaqtour.qazaqtour.ui.user.contentlist;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.compose.ui.platform.ComposeView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.y;
import ch.qos.logback.classic.Level;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.contentlist.ContentListFragment;
import com.qazaqtour.qazaqtour.ui.list.createactivity.collablists.actiondialog.CollabListActionModalDialogFragment;
import com.qazaqtour.qazaqtour.ui.user.contentlist.UserContentListActivity;
import com.qazaqtour.qazaqtour.ui.user.contentlist.collab.ListLoadingFragment;
import com.qazaqtour.cmty.collab.lists.ui.a;
import defpackage.as10;
import defpackage.b020;
import defpackage.baj;
import defpackage.baw;
import defpackage.bs10;
import defpackage.bw4;
import defpackage.d4w;
import defpackage.d810;
import defpackage.da2;
import defpackage.dfh;
import defpackage.dn;
import defpackage.dpu;
import defpackage.dy9;
import defpackage.e020;
import defpackage.ect;
import defpackage.ehb;
import defpackage.el20;
import defpackage.f020;
import defpackage.f6s;
import defpackage.fct;
import defpackage.g7;
import defpackage.gct;
import defpackage.gh5;
import defpackage.gs10;
import defpackage.gw4;
import defpackage.har;
import defpackage.hk;
import defpackage.hy10;
import defpackage.hz0;
import defpackage.hzg;
import defpackage.hzi;
import defpackage.ih10;
import defpackage.is10;
import defpackage.j220;
import defpackage.jq6;
import defpackage.jul;
import defpackage.k28;
import defpackage.k530;
import defpackage.k7i;
import defpackage.ki8;
import defpackage.ks10;
import defpackage.kzi;
import defpackage.l220;
import defpackage.ln1;
import defpackage.m710;
import defpackage.m7i;
import defpackage.nu00;
import defpackage.osy;
import defpackage.ou00;
import defpackage.oul;
import defpackage.ov9;
import defpackage.pk5;
import defpackage.psy;
import defpackage.pw5;
import defpackage.qk5;
import defpackage.qs10;
import defpackage.qzi;
import defpackage.r2j;
import defpackage.rk5;
import defpackage.rr4;
import defpackage.rs00;
import defpackage.s7s;
import defpackage.sji;
import defpackage.ss10;
import defpackage.szr;
import defpackage.tos;
import defpackage.u8h;
import defpackage.un8;
import defpackage.uos;
import defpackage.us00;
import defpackage.vbh;
import defpackage.vlf;
import defpackage.vo6;
import defpackage.wce;
import defpackage.xh;
import defpackage.xp10;
import defpackage.xyb;
import defpackage.ycd;
import defpackage.yj;
import defpackage.yjx;
import defpackage.yk6;
import defpackage.yr10;
import defpackage.ys0;
import defpackage.z13;
import io.netty.handler.codec.http.HttpConstants;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class UserContentListActivity extends z13 implements psy {
    public static final /* synthetic */ int Q = 0;
    public s7s A;
    public hy10 B;
    public ov9 C;
    public hz0 D;
    public k28 E;
    public a F;
    public final g7 G;
    public final g7 H;
    public final g7 I;
    public final yj J;
    public dn K;
    public xh L;
    public xh M;
    public xh N;
    public xh O;
    public d4w P;
    public rs00 q;
    public d810 r;
    public el20 s;
    public xyb t;
    public u8h u;
    public ki8 v;
    public da2 w;
    public har x;
    public baw y;
    public us00 z;

    public UserContentListActivity() {
        byte b = 2;
        bs10 bs10Var = new bs10(this, b);
        uos uosVar = tos.a;
        this.G = new g7(uosVar.b(gw4.class), new ks10(this, (byte) 0), bs10Var, new ks10(this, (byte) 1));
        byte b2 = 3;
        this.H = new g7(uosVar.b(b020.class), new ks10(this, b), new bs10(this, b2), new ks10(this, b2));
        byte b3 = 4;
        this.I = new g7(uosVar.b(bw4.class), new ks10(this, b3), new bs10(this, b3), new ks10(this, (byte) 5));
        this.J = registerForActivityResult(new com.qazaqtour.qazaqtour.ui.list.createactivity.collablists.result.a(), new hk(this, (byte) 11));
    }

    public final void H(final f020 f020Var, rk5 rk5Var, final int i) {
        f6s f6sVarE;
        Function2 function2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-476467555);
        int i2 = (wceVar.h(f020Var) ? 4 : 2) | i | (wceVar.j(this) ? 32 : 16);
        final byte b = 0;
        final byte b2 = 1;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            e020 e020Var = f020Var instanceof e020 ? (e020) f020Var : null;
            if (e020Var == null || !e020Var.d()) {
                f6sVarE = wceVar.E();
                if (f6sVarE == null) {
                    return;
                } else {
                    function2 = new Function2(this, f020Var, i, b) { // from class: cs10
                        public final /* synthetic */ byte b;
                        public final /* synthetic */ UserContentListActivity c;
                        public final /* synthetic */ f020 d;

                        {
                            this.b = b;
                            this.c = this;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            byte b3 = this.b;
                            f020 f020Var2 = this.d;
                            UserContentListActivity userContentListActivity = this.c;
                            rk5 rk5Var2 = (rk5) obj;
                            ((Integer) obj2).getClass();
                            int i3 = UserContentListActivity.Q;
                            switch (b3) {
                                case 0:
                                    userContentListActivity.H(f020Var2, rk5Var2, p45.i0(1));
                                    break;
                                default:
                                    userContentListActivity.H(f020Var2, rk5Var2, p45.i0(1));
                                    break;
                            }
                            return Unit.a;
                        }
                    };
                }
            } else {
                boolean zJ = wceVar.j(this);
                Object objO0 = wceVar.o0();
                pk5 pk5Var = qk5.a;
                if (zJ || objO0 == pk5Var) {
                    objO0 = new as10(this, b2);
                    wceVar.R0(objO0);
                }
                Function2 function3 = (Function2) objO0;
                b020 b020VarK = K();
                boolean zJ2 = wceVar.j(b020VarK);
                Object objO1 = wceVar.o0();
                if (zJ2 || objO1 == pk5Var) {
                    objO1 = new ou00(b020VarK);
                    wceVar.R0(objO1);
                }
                r2j.v(function3, (Function0) ((dfh) objO1), wceVar, 0);
            }
            f6sVarE.d = function2;
        }
        wceVar.w0();
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            function2 = new Function2(this, f020Var, i, b2) { // from class: cs10
                public final /* synthetic */ byte b;
                public final /* synthetic */ UserContentListActivity c;
                public final /* synthetic */ f020 d;

                {
                    this.b = b2;
                    this.c = this;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    byte b3 = this.b;
                    f020 f020Var2 = this.d;
                    UserContentListActivity userContentListActivity = this.c;
                    rk5 rk5Var2 = (rk5) obj;
                    ((Integer) obj2).getClass();
                    int i3 = UserContentListActivity.Q;
                    switch (b3) {
                        case 0:
                            userContentListActivity.H(f020Var2, rk5Var2, p45.i0(1));
                            break;
                        default:
                            userContentListActivity.H(f020Var2, rk5Var2, p45.i0(1));
                            break;
                    }
                    return Unit.a;
                }
            };
            f6sVarE.d = function2;
        }
    }

    public final sji I() {
        sji sjiVarB = ((f020) K().G6().b.getValue()).b();
        if (sjiVarB == null || !sjiVarB.c()) {
            return null;
        }
        l220 l220VarB = sjiVarB.b();
        if (l220VarB == null || l220VarB.e() != 1000) {
            return sjiVarB;
        }
        return null;
    }

    public final bw4 J() {
        return (bw4) this.I.getValue();
    }

    public final b020 K() {
        return (b020) this.H.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object L(qzi qziVar, Function0 function0, yk6 yk6Var) {
        is10 is10Var;
        Function0 function1;
        Object objA;
        sji sjiVar;
        qzi qziVar2 = qziVar;
        if (yk6Var instanceof is10) {
            is10Var = (is10) yk6Var;
            int i = is10Var.l;
            if ((i & Level.ALL_INT) != 0) {
                is10Var.l = i - Level.ALL_INT;
            } else {
                is10Var = new is10(this, yk6Var);
            }
        } else {
            is10Var = new is10(this, yk6Var);
        }
        Object obj = is10Var.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = is10Var.l;
        if (i2 == 0) {
            hzg.W(obj);
            is10Var.h = qziVar2;
            function1 = function0;
            is10Var.i = function1;
            is10Var.l = 1;
            if ((qziVar2 instanceof kzi) || (qziVar2 instanceof hzi)) {
                ki8 ki8Var = this.v;
                if (ki8Var == null) {
                    Intrinsics.l("savedListDetailsRewriteEnabledUseCase");
                    throw null;
                }
                objA = ki8Var.a(is10Var);
            } else {
                objA = Boolean.FALSE;
            }
            if (objA == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Function0 function2 = is10Var.i;
            qzi qziVar3 = is10Var.h;
            hzg.W(obj);
            function1 = function2;
            qziVar2 = qziVar3;
            objA = obj;
        }
        if (((Boolean) objA).booleanValue()) {
            int iY = yjx.y(qziVar2);
            if (iY == 0) {
                sjiVar = new sji(true, null, null, l220.a(1000L), null, null, 238);
            } else if (iY != 1) {
                sjiVar = null;
            } else {
                long jF = ((kzi) qziVar2).f();
                boolean zA = qziVar2.a();
                kzi kziVar = (kzi) qziVar2;
                long jC = kziVar.c();
                Long lA0 = hzg.a0(kziVar.d());
                sjiVar = new sji(zA, Long.valueOf(jF), j220.a(jC), lA0 != null ? l220.a(lA0.longValue()) : null, kziVar.b(), kziVar.e(), 36);
            }
            if (sjiVar != null) {
                K().M6(sjiVar);
            }
            kzi kziVar2 = qziVar2 instanceof kzi ? (kzi) qziVar2 : null;
            if (kziVar2 != null) {
                hy10 hy10Var = this.B;
                if (hy10Var == null) {
                    Intrinsics.l("userListCache");
                    throw null;
                }
                ov9 ov9Var = this.C;
                if (ov9Var == null) {
                    Intrinsics.l("loadListFlowUseCaseFactory");
                    throw null;
                }
                hy10Var.a(ov9Var.s(kziVar2));
                J().C6(kziVar2.d());
                rs00 rs00Var = this.q;
                if (rs00Var == null) {
                    Intrinsics.l("triggerCollabListAlert");
                    throw null;
                }
                rs00Var.b(kziVar2.d());
            }
            Fragment fragmentF = getSupportFragmentManager().F("UserContentListActivity");
            if (fragmentF != null) {
                y supportFragmentManager = getSupportFragmentManager();
                supportFragmentManager.getClass();
                androidx.fragment.app.a aVar = new androidx.fragment.app.a(supportFragmentManager);
                aVar.m(fragmentF);
                aVar.g();
            }
            dn dnVar = this.K;
            if (dnVar == null) {
                Intrinsics.l("binding");
                throw null;
            }
            ComposeView composeView = dnVar.t;
            composeView.setVisibility(0);
            composeView.setViewCompositionStrategy(vlf.w);
            composeView.setContent(new gh5(true, 1006060403, new as10(this, (byte) 0)));
        } else {
            dn dnVar2 = this.K;
            if (dnVar2 == null) {
                Intrinsics.l("binding");
                throw null;
            }
            dnVar2.t.setVisibility(8);
            y supportFragmentManager2 = getSupportFragmentManager();
            supportFragmentManager2.getClass();
            androidx.fragment.app.a aVar2 = new androidx.fragment.app.a(supportFragmentManager2);
            aVar2.n(R.id.full_screen_layout, (Fragment) function1.invoke(), "UserContentListActivity");
            aVar2.g();
        }
        return Unit.a;
    }

    @Override // defpackage.psy
    public final ehb a() {
        xyb xybVar = this.t;
        if (xybVar != null) {
            return xybVar.a();
        }
        Intrinsics.l("tileResourceProvider");
        throw null;
    }

    @Override // defpackage.psy
    public final osy e() {
        xyb xybVar = this.t;
        if (xybVar != null) {
            return xybVar.e();
        }
        Intrinsics.l("tileResourceProvider");
        throw null;
    }

    @Override // defpackage.z13, androidx.fragment.app.q, androidx.activity.ComponentActivity, defpackage.lg5, android.app.Activity
    public final void onCreate(Bundle bundle) {
        Object fctVar;
        oul oulVar;
        super.onCreate(bundle);
        boolean z = false;
        byte b = 3;
        dy9.b(this, null, 3);
        byte b2 = 2;
        szr.f(getOnBackPressedDispatcher(), this, new yr10(this, b2), 2);
        dn dnVarU = dn.u(getLayoutInflater());
        dnVarU.getClass();
        this.K = dnVarU;
        setContentView(dnVarU.d);
        m7i lifecycle = getLifecycle();
        xyb xybVar = this.t;
        if (xybVar == null) {
            Intrinsics.l("tileResourceProvider");
            throw null;
        }
        lifecycle.a(xybVar);
        this.L = CollabListActionModalDialogFragment.w.a(this, new ou00(this));
        this.M = new xh("InviteInformationModalDialog", this, new ih10(b2), new nu00(this, HttpConstants.CR), new yr10(this, (byte) 0));
        byte b3 = 4;
        this.N = new xh("PrivateContentsInListModalDialog", this, new ih10(b), new nu00(), new yr10(this, b3));
        this.O = new xh("CollaboratorActionModalDialogFragment", this, new ih10(b3), new nu00(this, (byte) 11), new nu00(this, (byte) 12));
        hz0 hz0Var = this.D;
        if (hz0Var == null) {
            Intrinsics.l("listShareAnalyticsLogger");
            throw null;
        }
        this.P = new d4w(this, hz0Var, ys0.List);
        un8 un8Var = new un8(this);
        g7 g7Var = this.G;
        ycd ycdVarC6 = ((gw4) g7Var.getValue()).C6();
        k7i k7iVar = k7i.CREATED;
        Continuation continuation = null;
        ln1.f0(vbh.B(getLifecycle()), null, null, new gs10(un8Var, k7iVar, ycdVarC6, continuation, this, (byte) 0), 3);
        ln1.f0(vbh.B(getLifecycle()), null, null, new gs10(un8Var, k7iVar, K().D6(), continuation, this, (byte) 1), 3);
        ln1.f0(vbh.B(getLifecycle()), null, null, new gs10(un8Var, k7i.RESUMED, J().D6(), continuation, this, (byte) 2), 3);
        d810 d810Var = this.r;
        if (d810Var == null) {
            Intrinsics.l("uiAlertConnection");
            throw null;
        }
        baj.b0(this, d810Var, new m710((byte) 20), "UserContentListActivity-ui-alerts");
        if (getIntent().hasExtra("UserContentListActivity.Args.InviteCode") && getIntent().hasExtra("UserContentListActivity.Args.ListSlug")) {
            String stringExtra = getIntent().getStringExtra("UserContentListActivity.Args.ListSlug");
            String stringExtra2 = getIntent().getStringExtra("UserContentListActivity.Args.InviteCode");
            String str = stringExtra2 != null ? stringExtra2 : null;
            if (str == null || stringExtra == null) {
                return;
            }
            if (getSupportFragmentManager().F("UserContentListActivity") == null) {
                y supportFragmentManager = getSupportFragmentManager();
                androidx.fragment.app.a aVarD = rr4.d(supportFragmentManager, supportFragmentManager);
                aVarD.n(R.id.full_screen_layout, new ListLoadingFragment(), "UserContentListActivity");
                aVarD.g();
            }
            ((gw4) g7Var.getValue()).B6(stringExtra, str);
            return;
        }
        byte b4 = 1;
        if (!getIntent().hasExtra("CURRENT_NAVIGATION_ENTRY_KEY")) {
            defpackage.y.c("UserContentListActivity", "No invite code OR load config provided to user list activity, finishing", true);
            finish();
            return;
        }
        Intent intent = getIntent();
        intent.getClass();
        u8h u8hVar = this.u;
        if (u8hVar == null) {
            Intrinsics.l("json");
            throw null;
        }
        String stringExtra3 = intent.getStringExtra("CURRENT_NAVIGATION_ENTRY_KEY");
        if (stringExtra3 != null) {
            try {
                ect ectVar = gct.c;
                Object objB = u8hVar.b(jq6.i0(u8hVar.b, tos.b(oul.class)), stringExtra3);
                if (!(objB instanceof jul)) {
                    objB = null;
                }
                fctVar = (jul) objB;
            } catch (Throwable th) {
                ect ectVar2 = gct.c;
                fctVar = new fct(th);
            }
            boolean z2 = fctVar instanceof fct;
            Object obj = fctVar;
            if (z2) {
                obj = null;
            }
            oulVar = (oul) obj;
        } else {
            oulVar = null;
        }
        jul julVar = (jul) oulVar;
        ss10 ss10VarA = julVar != null ? julVar.a() : null;
        qs10 qs10Var = ss10VarA instanceof qs10 ? (qs10) ss10VarA : null;
        qzi qziVarA = qs10Var != null ? qs10Var.a() : null;
        if (qziVarA == null) {
            defpackage.y.c("UserContentListActivity", "Couldn't parse load config", true);
            finish();
            return;
        }
        pw5 pw5Var = ContentListFragment.i1;
        Context baseContext = getBaseContext();
        baseContext.getClass();
        pw5Var.getClass();
        ln1.f0(vbh.B(getLifecycle()), null, null, new dpu((Object) this, (Object) qziVarA, (Object) new xp10(qziVarA, pw5.o(baseContext, qziVarA), b4), (Continuation) (z ? 1 : 0), (byte) 14), 3);
    }

    @Override // defpackage.z13, androidx.fragment.app.q, android.app.Activity
    public final void onResume() {
        super.onResume();
        K().K6();
    }

    @Override // defpackage.z13
    public final boolean u() {
        return false;
    }
}

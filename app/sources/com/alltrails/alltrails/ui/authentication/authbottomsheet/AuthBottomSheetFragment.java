package com.alltrails.alltrails.ui.authentication.authbottomsheet;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.activity.result.ActivityResult;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.alltrails.alltrails.apiclient.ApiClientUtil;
import com.alltrails.alltrails.ui.authentication.authbottomsheet.AuthBottomSheetFragment;
import com.alltrails.infra.auth.alltrails.usecase.AuthRepositoryUseCase$AuthRequestNotSuccessful;
import com.alltrails.infra.ui.compose.fragment.ComposeFragment;
import com.alltrails.model.rpc.Error;
import com.alltrails.model.rpc.ErrorCollection;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.ApiException;
import defpackage.a930;
import defpackage.aa9;
import defpackage.an2;
import defpackage.b39;
import defpackage.b6x;
import defpackage.bn2;
import defpackage.cn2;
import defpackage.cp0;
import defpackage.dm2;
import defpackage.e6x;
import defpackage.ebw;
import defpackage.ect;
import defpackage.f2i;
import defpackage.f6s;
import defpackage.fct;
import defpackage.fg2;
import defpackage.g3i;
import defpackage.g7;
import defpackage.gct;
import defpackage.hg2;
import defpackage.hw;
import defpackage.hz0;
import defpackage.ig2;
import defpackage.im2;
import defpackage.iw;
import defpackage.jm2;
import defpackage.k530;
import defpackage.k9h;
import defpackage.kg2;
import defpackage.km2;
import defpackage.ky2;
import defpackage.l0;
import defpackage.l9h;
import defpackage.lg2;
import defpackage.lm2;
import defpackage.ln1;
import defpackage.m4w;
import defpackage.myh;
import defpackage.n030;
import defpackage.nm2;
import defpackage.o9h;
import defpackage.odj;
import defpackage.pk2;
import defpackage.pm2;
import defpackage.qg2;
import defpackage.qk5;
import defpackage.qm2;
import defpackage.rg2;
import defpackage.rk5;
import defpackage.rm2;
import defpackage.sao;
import defpackage.sg2;
import defpackage.sy0;
import defpackage.szr;
import defpackage.t8h;
import defpackage.tab;
import defpackage.tb60;
import defpackage.tfj;
import defpackage.tg2;
import defpackage.tos;
import defpackage.u8h;
import defpackage.ug2;
import defpackage.uhl;
import defpackage.uj;
import defpackage.uos;
import defpackage.ut3;
import defpackage.vbh;
import defpackage.wce;
import defpackage.wvh;
import defpackage.x1f;
import defpackage.xj;
import defpackage.xvh;
import defpackage.yg2;
import defpackage.yj;
import defpackage.yu1;
import defpackage.z0;
import defpackage.zl2;
import defpackage.zpk;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\n²\u0006\f\u0010\u0005\u001a\u00020\u00048\nX\u008a\u0084\u0002²\u0006\f\u0010\u0007\u001a\u00020\u00068\nX\u008a\u0084\u0002²\u0006\f\u0010\t\u001a\u00020\b8\nX\u008a\u0084\u0002"}, d2 = {"Lcom/alltrails/alltrails/ui/authentication/authbottomsheet/AuthBottomSheetFragment;", "Lcom/alltrails/infra/ui/compose/fragment/ComposeFragment;", "<init>", "()V", "Ldk2;", "authSheetState", "Lxsk;", "mediaState", "Lzl2;", "authState", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class AuthBottomSheetFragment extends ComposeFragment {
    public x1f b;
    public wvh c;
    public aa9 d;
    public final g7 e;
    public final g7 f;
    public final g7 g;
    public yj h;

    public AuthBottomSheetFragment() {
        final byte b = 0;
        Function0 function0 = new Function0(this) { // from class: gg2
            public final /* synthetic */ AuthBottomSheetFragment c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b2 = b;
                AuthBottomSheetFragment authBottomSheetFragment = this.c;
                switch (b2) {
                    case 0:
                        break;
                    case 1:
                        break;
                }
                return authBottomSheetFragment.getViewModelFactory();
            }
        };
        final byte b2 = 2;
        lg2 lg2Var = new lg2(this, b2);
        f2i f2iVar = f2i.NONE;
        xvh xvhVarA = myh.a(f2iVar, new hw(lg2Var, (byte) 8));
        uos uosVar = tos.a;
        this.e = new g7(uosVar.b(zpk.class), new iw(xvhVarA, (byte) 6), function0, new iw(xvhVarA, (byte) 7));
        final byte b3 = 1;
        Function0 function1 = new Function0(this) { // from class: gg2
            public final /* synthetic */ AuthBottomSheetFragment c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b4 = b3;
                AuthBottomSheetFragment authBottomSheetFragment = this.c;
                switch (b4) {
                    case 0:
                        break;
                    case 1:
                        break;
                }
                return authBottomSheetFragment.getViewModelFactory();
            }
        };
        xvh xvhVarA2 = myh.a(f2iVar, new hw(new lg2(this, (byte) 3), (byte) 9));
        this.f = new g7(uosVar.b(pk2.class), new iw(xvhVarA2, (byte) 8), function1, new iw(xvhVarA2, (byte) 9));
        this.g = new g7(uosVar.b(dm2.class), new lg2(this, b), new Function0(this) { // from class: gg2
            public final /* synthetic */ AuthBottomSheetFragment c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b4 = b2;
                AuthBottomSheetFragment authBottomSheetFragment = this.c;
                switch (b4) {
                    case 0:
                        break;
                    case 1:
                        break;
                }
                return authBottomSheetFragment.getViewModelFactory();
            }
        }, new lg2(this, b3));
    }

    @Override // com.alltrails.infra.ui.compose.fragment.ComposeFragment
    public final void Content(rk5 rk5Var, int i) {
        wce wceVar;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(274573272);
        int i2 = (wceVar2.j(this) ? 4 : 2) | i;
        if (wceVar2.t0(i2 & 1, (i2 & 3) != 2)) {
            g7 g7Var = this.f;
            pk2 pk2Var = (pk2) g7Var.getValue();
            boolean zJ = wceVar2.j(pk2Var);
            Object objO0 = wceVar2.o0();
            if (zJ || objO0 == qk5.a) {
                z0 z0Var = new z0(1, pk2Var, pk2.class, "dispatch", "dispatch(Lcom/alltrails/infra/mvi/redux/BaseAction;)V", 0, (byte) 18);
                wceVar2.R0(z0Var);
                objO0 = z0Var;
            }
            m4w m4wVar = ((pk2) g7Var.getValue()).w;
            uhl uhlVarD0 = ut3.d0(((pk2) g7Var.getValue()).E6(), wceVar2, 0);
            uhl uhlVarD1 = ut3.d0(((zpk) this.e.getValue()).d.d, wceVar2, 0);
            uhl uhlVarD2 = ut3.d0(T().c.d, wceVar2, 0);
            wceVar = wceVar2;
            b39.a(sao.z((Context) wceVar2.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(-792894110, wceVar2, new hg2((byte) 0, (Object) this, objO0, (Object) m4wVar, (Object) uhlVarD1, (Object) uhlVarD0, (Object) uhlVarD2, ((zl2) uhlVarD2.getValue()).c)), wceVar, 3072, 6);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ig2(this, i);
        }
    }

    public final dm2 T() {
        return (dm2) this.g.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:76:0x014d  */
    public final void U(Boolean bool, nm2 nm2Var, Throwable th) {
        Object fctVar;
        yg2 yg2Var;
        k9h k9hVar;
        k9h k9hVar2;
        k9h k9hVar3;
        String str;
        String str2;
        dm2 dm2VarT = T();
        tfj.b(dm2VarT.e, "AuthViewModel", "Authentication Error: " + th, null, 12);
        boolean z = th instanceof cn2;
        sg2 sg2Var = sg2.a;
        tg2 tg2Var = tg2.a;
        rg2 rg2Var = rg2.a;
        ug2 ug2Var = ug2.a;
        yg2 yg2Var2 = qg2.a;
        if (z) {
            tab tabVar = dm2VarT.j;
            cn2 cn2Var = (cn2) th;
            g3i g3iVar = (g3i) tabVar.b;
            boolean z2 = cn2Var instanceof an2;
            if (z2) {
                str = "alltrails_failure";
            } else {
                if (!(cn2Var instanceof bn2)) {
                    k530.a();
                    return;
                }
                str = "ERROR_CODE_GET_ME_ERROR";
            }
            ((tb60) tabVar.c).J(bool, str, nm2Var);
            if (z2) {
                ErrorCollection errorCollection = ((an2) cn2Var).b;
                Error firstError = ApiClientUtil.getFirstError(errorCollection);
                String code = firstError != null ? firstError.getCode() : null;
                if (code != null) {
                    switch (code) {
                        case "registration_already_registered":
                            yg2Var = sg2Var;
                            break;
                        case "registration_wrong_length_password":
                            yg2Var = tg2Var;
                            break;
                        case "login_failed":
                            yg2Var = rg2Var;
                            break;
                        case "fb_email_missing":
                            yg2Var = ug2Var;
                            break;
                        default:
                            yg2Var = yg2Var2;
                            break;
                    }
                } else {
                    yg2Var = yg2Var2;
                }
                boolean zF = Intrinsics.f(bool, Boolean.TRUE);
                if (nm2Var.equals(jm2.a)) {
                    str2 = zF ? "ERROR_CODE_EMAIL_REGISTRATION_FAILED" : "ERROR_CODE_EMAIL_LOGIN_FAILED";
                } else if (nm2Var.equals(km2.a)) {
                    str2 = "ERROR_CODE_FACEBOOK_LOGIN_FAILED";
                } else {
                    if (!nm2Var.equals(lm2.a)) {
                        k530.a();
                        return;
                    }
                    str2 = "google_password_mismatch";
                }
                g3iVar.a(errorCollection, str2);
                yg2Var2 = yg2Var;
            } else {
                if (!(cn2Var instanceof bn2)) {
                    k530.a();
                    return;
                }
                g3iVar.a(((bn2) cn2Var).b, "ERROR_CODE_GET_ME_ERROR");
            }
        } else {
            n030 n030Var = dm2VarT.k;
            n030Var.getClass();
            ((tb60) n030Var.b).J(bool, "Other", nm2Var);
            if (th instanceof AuthRepositoryUseCase$AuthRequestNotSuccessful) {
                String str3 = ((AuthRepositoryUseCase$AuthRequestNotSuccessful) th).c;
                try {
                    ect ectVar = gct.c;
                    if (str3 != null) {
                        t8h t8hVar = u8h.d;
                        t8hVar.getClass();
                        k9h k9hVar4 = (k9h) t8hVar.b(o9h.a, str3);
                        if (k9hVar4 == null || (k9hVar = (k9h) l9h.g(k9hVar4).get("errors")) == null || (k9hVar2 = (k9h) CollectionsKt.firstOrNull(l9h.f(k9hVar))) == null || (k9hVar3 = (k9h) l9h.g(k9hVar2).get("code")) == null) {
                            fctVar = null;
                        } else {
                            fctVar = l9h.h(k9hVar3).k();
                        }
                    } else {
                        fctVar = null;
                    }
                } catch (Throwable th2) {
                    ect ectVar2 = gct.c;
                    fctVar = new fct(th2);
                }
                String str4 = (String) (fctVar instanceof fct ? null : fctVar);
                if (str4 != null) {
                    switch (str4) {
                        case "registration_already_registered":
                            yg2Var = sg2Var;
                            break;
                        case "registration_wrong_length_password":
                            yg2Var = tg2Var;
                            break;
                        case "login_failed":
                            yg2Var = rg2Var;
                            break;
                        case "fb_email_missing":
                            yg2Var = ug2Var;
                            break;
                        default:
                            yg2Var = yg2Var2;
                            break;
                    }
                } else {
                    yg2Var = yg2Var2;
                }
                yg2Var2 = yg2Var;
            }
        }
        dm2VarT.G6(yg2Var2);
    }

    public final void V(nm2 nm2Var, rm2 rm2Var) {
        Object value;
        pm2 pm2Var;
        sy0 odjVar;
        dm2 dm2VarT = T();
        tfj tfjVar = dm2VarT.e;
        Continuation continuation = null;
        tfj.b(tfjVar, "AuthViewModel", "Authentication Process: " + rm2Var + ", Authentication Method: " + nm2Var, null, 12);
        if (rm2Var instanceof qm2) {
            ln1.f0(a930.G(dm2VarT), null, null, new yu1((Object) rm2Var, (Object) dm2VarT, continuation, (byte) 26), 3);
            tfj.b(tfjVar, "AuthViewModel", "Successfully authenticated [" + dm2VarT.U4().b + "]", null, 12);
            ln1.f0(a930.G(dm2VarT), null, null, new l0(dm2VarT, continuation, (byte) 18), 3);
            return;
        }
        if (!(rm2Var instanceof pm2)) {
            k530.a();
            return;
        }
        b6x b6xVar = dm2VarT.c;
        b6xVar.getClass();
        e6x e6xVar = b6xVar.c;
        do {
            value = e6xVar.getValue();
            ((zl2) b6xVar.U4()).getClass();
            pm2Var = (pm2) rm2Var;
        } while (!e6xVar.k(value, zl2.c(dm2VarT.U4(), null, false, pm2Var.a, null, null, 27)));
        tb60 tb60Var = dm2VarT.h;
        boolean z = pm2Var.a;
        hz0 hz0Var = (hz0) tb60Var.c;
        if (z) {
            odjVar = nm2Var.equals(jm2.a) ? new ky2((byte) 3) : new ky2((byte) 4);
        } else {
            nm2.Companion.getClass();
            odjVar = new odj(im2.b(nm2Var), cp0.Manual);
        }
        hz0Var.b(odjVar);
        if (z) {
            nm2.Companion.getClass();
            hz0Var.b(new ebw(im2.b(nm2Var)));
        }
    }

    @Override // com.alltrails.infra.ui.compose.fragment.ComposeFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        final x1f x1fVar = this.b;
        Continuation continuation = null;
        if (x1fVar == null) {
            Intrinsics.l("googleSignInManager");
            throw null;
        }
        final fg2 fg2Var = new fg2(this, (byte) 0);
        byte b = 1;
        yj yjVarRegisterForActivityResult = registerForActivityResult(new xj(b), new uj(x1fVar, fg2Var) { // from class: r1f
            public final /* synthetic */ fg2 b;

            {
                this.b = fg2Var;
            }

            @Override // defpackage.uj
            public final void a(Object obj) {
                Object t1fVar;
                ActivityResult activityResult = (ActivityResult) obj;
                activityResult.getClass();
                Intent intent = activityResult.c;
                if (intent == null) {
                    y.c("GoogleSignInManager", "Received null data on result for Google Sign In", true);
                    t1fVar = new t1f("activity result data intent was null");
                } else {
                    w470 w470VarE = zi3.E(intent);
                    if (w470VarE.isSuccessful()) {
                        try {
                            Object result = w470VarE.getResult(ApiException.class);
                            result.getClass();
                            t1fVar = x1f.a((GoogleSignInAccount) result);
                        } catch (ApiException e) {
                            y.a("GoogleSignInManager", "Task for Google Sign In was not successful");
                            int i = e.b.b;
                            t1fVar = i == 12501 ? s1f.a : new t1f(fbu.f(i, "GoogleSignInStatusCode: "));
                        }
                    } else {
                        y.a("GoogleSignInManager", "Google Sign In Task was not successful");
                        t1fVar = new t1f("GoogleSignIn Task was not successful");
                    }
                }
                this.b.invoke(t1fVar);
            }
        });
        yjVarRegisterForActivityResult.getClass();
        this.h = yjVarRegisterForActivityResult;
        super.onCreate(bundle);
        ln1.f0(vbh.B(getLifecycle()), null, null, new kg2(this, continuation, b), 3);
    }
}

package defpackage;

import com.qazaqtour.model.rpc.response.LoginResponse;
import com.qazaqtour.model.rpc.response.ThirdPartyAuthResponse;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class xm2 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ hvp c;
    public final /* synthetic */ en2 d;
    public final /* synthetic */ ihn e;

    public /* synthetic */ xm2(hvp hvpVar, en2 en2Var, ihn ihnVar, byte b) {
        this.b = b;
        this.c = hvpVar;
        this.d = en2Var;
        this.e = ihnVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Boolean isReferralCompletion;
        Boolean boolIsSignUp;
        Boolean isReferralCompletion2;
        Boolean boolIsSignUp2;
        byte b = this.b;
        jm2 jm2Var = jm2.a;
        boolean zBooleanValue = false;
        ihn ihnVar = this.e;
        en2 en2Var = this.d;
        hvp hvpVar = this.c;
        lbt lbtVar = (lbt) obj;
        switch (b) {
            case 0:
                lbtVar.getClass();
                hvpVar.e("Network response complete");
                boolean zA = en2Var.a(lbtVar, lm2.a);
                Object obj2 = lbtVar.b;
                if (zA) {
                    ThirdPartyAuthResponse thirdPartyAuthResponse = (ThirdPartyAuthResponse) obj2;
                    ihnVar.c(new pm2((thirdPartyAuthResponse == null || (boolIsSignUp = thirdPartyAuthResponse.isSignUp()) == null) ? false : boolIsSignUp.booleanValue()));
                    if (thirdPartyAuthResponse != null && (isReferralCompletion = thirdPartyAuthResponse.getIsReferralCompletion()) != null) {
                        zBooleanValue = isReferralCompletion.booleanValue();
                    }
                    en2Var.c(hvpVar, ihnVar, zBooleanValue);
                } else {
                    ihnVar.b(new an2(eo1.L(lbtVar, "AuthenticationWorker", en2Var.f)));
                }
                break;
            case 1:
                lbtVar.getClass();
                hvpVar.e("Network response complete");
                if (en2Var.a(lbtVar, jm2Var)) {
                    ihnVar.c(new pm2(true));
                    en2Var.c(hvpVar, ihnVar, false);
                } else {
                    hvpVar.b("Error authenticating");
                    ihnVar.b(new an2(eo1.L(lbtVar, "AuthenticationWorker", en2Var.f)));
                }
                break;
            case 2:
                lbtVar.getClass();
                hvpVar.e("Network response complete");
                if (en2Var.a(lbtVar, jm2Var)) {
                    ihnVar.c(new pm2(false));
                    LoginResponse loginResponse = (LoginResponse) lbtVar.b;
                    if (loginResponse != null && (isReferralCompletion2 = loginResponse.getIsReferralCompletion()) != null) {
                        zBooleanValue = isReferralCompletion2.booleanValue();
                    }
                    en2Var.c(hvpVar, ihnVar, zBooleanValue);
                } else {
                    ihnVar.b(new an2(eo1.L(lbtVar, "AuthenticationWorker", en2Var.f)));
                }
                break;
            default:
                lbtVar.getClass();
                hvpVar.e("Network response complete");
                if (en2Var.a(lbtVar, km2.a)) {
                    ThirdPartyAuthResponse thirdPartyAuthResponse2 = (ThirdPartyAuthResponse) lbtVar.b;
                    ihnVar.c(new pm2((thirdPartyAuthResponse2 == null || (boolIsSignUp2 = thirdPartyAuthResponse2.isSignUp()) == null) ? false : boolIsSignUp2.booleanValue()));
                    en2Var.c(hvpVar, ihnVar, false);
                } else {
                    hvpVar.b("Error authenticating");
                    ihnVar.b(new an2(eo1.L(lbtVar, "AuthenticationWorker", en2Var.f)));
                }
                break;
        }
        return Unit.a;
    }
}

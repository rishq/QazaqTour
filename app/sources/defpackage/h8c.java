package defpackage;

import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.model.rpc.Error;
import com.qazaqtour.model.rpc.ErrorCollection;
import com.qazaqtour.model.rpc.response.ThirdPartyAuthResponse;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class h8c implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ n8c c;

    public /* synthetic */ h8c(n8c n8cVar, byte b) {
        this.b = b;
        this.c = n8cVar;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0109  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        List<Error> errors;
        byte b = this.b;
        byte b2 = 0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        n8c n8cVar = this.c;
        switch (b) {
            case 0:
                y.b("FacebookConnectionViewModel", "error putting facebook token", (Throwable) obj);
                n8cVar.B6(R.string.error_facebook_failed_link);
                return Unit.a;
            case 1:
                y.b("FacebookConnectionViewModel", "error putting facebook token", (Throwable) obj);
                cl20 cl20Var = n8cVar.s;
                n8cVar.d.getClass();
                cl20Var.b(new a8c(objArr == true ? 1 : 0));
                return Unit.a;
            case 2:
                ThirdPartyAuthResponse thirdPartyAuthResponse = (ThirdPartyAuthResponse) obj;
                if (thirdPartyAuthResponse != null) {
                    if (thirdPartyAuthResponse.getUser() != null) {
                        n8cVar.f.getClass();
                        FirebaseAnalytics firebaseAnalytics = r01.a;
                        HashMap map = new HashMap();
                        map.put("login_type", "FACEBOOK");
                        r01.d("Facebook_Connect_Success", map);
                        z420 z420Var = n8cVar.m;
                        z420Var.getClass();
                        cj9 cj9VarC0 = ln1.C0(new zd5(new de5(new f2b((boolean) (objArr2 == true ? 1 : 0), z420Var), (byte) 1), cn1.h, (byte) 1).k(n8cVar.o).g(n8cVar.p), "FacebookConnectionViewModel", new j8c(n8cVar, (byte) 1), 2);
                        al5 al5Var = n8cVar.x;
                        al5Var.getClass();
                        al5Var.a(cj9VarC0);
                    } else {
                        p7c p7cVar = n8cVar.j.a;
                        ErrorCollection errors2 = thirdPartyAuthResponse.getErrors();
                        int i = R.string.error_facebook_log_in_issue;
                        if (errors2 == null || (errors = errors2.getErrors()) == null || !(!errors.isEmpty())) {
                            y.h("FacebookConnectionWorker", "Third Party login/auth error, user and or permissions returned NULL");
                            p7c.b("ERROR_CODE_OBJ_NULL", p8c.a(thirdPartyAuthResponse.getErrors()));
                        } else {
                            y.h("FacebookConnectionWorker", "Third party auth login/auth error:" + thirdPartyAuthResponse.getErrors());
                            p7c.b("qazaqtour_failure", p8c.a(thirdPartyAuthResponse.getErrors()));
                            ErrorCollection errors3 = thirdPartyAuthResponse.getErrors();
                            Object obj2 = null;
                            List<Error> errors4 = errors3 != null ? errors3.getErrors() : null;
                            if (errors4 == null) {
                                errors4 = y9a.b;
                            }
                            for (Object obj3 : errors4) {
                                if (Intrinsics.f(((Error) obj3).getCode(), "fb_email_missing")) {
                                    obj2 = obj3;
                                    if (((Error) obj2) != null) {
                                        i = R.string.error_facebook_log_in_issue_no_email;
                                    }
                                }
                            }
                            if (((Error) obj2) != null) {
                                i = R.string.error_facebook_log_in_issue_no_email;
                            }
                        }
                        n8cVar.B6(i);
                    }
                }
                return Unit.a;
            case 3:
                y.b("FacebookConnectionViewModel", "error putting facebook token", (Throwable) obj);
                cl20 cl20Var2 = n8cVar.s;
                n8cVar.d.getClass();
                cl20Var2.b(new a8c(b2));
                return Unit.a;
            case 4:
                n8cVar.v = true;
                n8cVar.u.g();
                return Unit.a;
            default:
                String str = (String) obj;
                str.getClass();
                return n8cVar.n.d(str);
        }
    }
}

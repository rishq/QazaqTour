package defpackage;

import com.alltrails.model.rpc.Error;
import com.alltrails.model.rpc.ErrorCollection;
import com.alltrails.model.rpc.response.ThirdPartyAuthResponse;
import com.alltrails.model.rpc.response.UserCollectionResponse;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class t920 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ihn c;
    public final /* synthetic */ ba20 d;

    public /* synthetic */ t920(ihn ihnVar, ba20 ba20Var) {
        this.b = (byte) 1;
        this.c = ihnVar;
        this.d = ba20Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        ihn ihnVar = this.c;
        ba20 ba20Var = this.d;
        switch (b) {
            case 0:
                wq10 wq10VarA = ba20Var.E.A((UserCollectionResponse) obj);
                if (wq10VarA != null) {
                    ihnVar.c(wq10VarA);
                }
                ihnVar.a();
                break;
            case 1:
                wq10 wq10Var = (wq10) obj;
                if (wq10Var == null) {
                    ihnVar.b(new Throwable("user is null"));
                } else {
                    wq10Var.setMarkedForSync(true);
                    ba20Var.i0(wq10Var).E(tvu.a).b(new vnh(new sni(new pu10((byte) 10), (byte) 2), new pnk("UserWorker", "Error saving updated user for subscription preference", (byte) 1), new noi(ihnVar, (byte) 2)));
                }
                break;
            default:
                ThirdPartyAuthResponse thirdPartyAuthResponse = (ThirdPartyAuthResponse) obj;
                if (thirdPartyAuthResponse != null && thirdPartyAuthResponse.getUser() != null) {
                    y.e("UserWorker", "Posting ApiClientThirdPartyAuthResponseEvent");
                    elv elvVar = ba20Var.I;
                    ErrorCollection errors = thirdPartyAuthResponse.getErrors();
                    elvVar.getClass();
                    if (errors != null) {
                        try {
                            if (errors.getErrors() != null) {
                                List<Error> errors2 = errors.getErrors();
                                errors2.getClass();
                                if (!errors2.isEmpty()) {
                                    for (Error error : errors.getErrors()) {
                                        if (error != null) {
                                            if (c.n(error.getCode(), "-1", true)) {
                                                String[] strArr = elv.c;
                                                int i = 0;
                                                while (true) {
                                                    if (i < 5) {
                                                        String str = strArr[i];
                                                        String message = error.getMessage();
                                                        message.getClass();
                                                        if (!StringsKt.L(message, str, false)) {
                                                            i++;
                                                        }
                                                    }
                                                }
                                            }
                                            HashMap map = new HashMap();
                                            if (error.getCode() != null) {
                                                map.put("error_code", error.getCode());
                                            }
                                            if (error.getMessage() != null) {
                                                map.put("error_text", error.getMessage());
                                            }
                                            if (error.getTarget() != null) {
                                                map.put("error_target", error.getTarget());
                                            }
                                            r01.d("Errors", map);
                                            y.b("GlobalErrorHandler", "API Errors", new Exception(errors.toString()));
                                        }
                                    }
                                }
                            }
                        } catch (Exception e) {
                            y.b("GlobalErrorHandler", e.getMessage(), e);
                        }
                    }
                }
                thirdPartyAuthResponse.getClass();
                ihnVar.c(thirdPartyAuthResponse);
                ihnVar.a();
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ t920(ba20 ba20Var, ihn ihnVar, byte b) {
        this.b = b;
        this.d = ba20Var;
        this.c = ihnVar;
    }
}

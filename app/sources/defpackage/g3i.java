package defpackage;

import com.alltrails.model.rpc.Error;
import com.alltrails.model.rpc.ErrorCollection;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class g3i {
    public final ofy a;

    public g3i(ofy ofyVar, byte b) {
        ofyVar.getClass();
        switch (b) {
            case 1:
                this.a = ofyVar;
                break;
            default:
                this.a = ofyVar;
                break;
        }
    }

    public void a(ErrorCollection errorCollection, String str) {
        HashMap map = new HashMap();
        StringBuilder sb = new StringBuilder();
        List<Error> errors = errorCollection.getErrors();
        ofy ofyVar = this.a;
        if (errors == null || !(!errors.isEmpty())) {
            map.put("error_code", str);
            sb.append(str);
            tfj.k(ofyVar.a(), "LegacyAuthAnalyticsLogger", "Error logging into AT services", new Exception(sb.toString()), null, null, 24);
        } else {
            Error error = errorCollection.getErrors().get(0);
            if (error.getCode() != null) {
                map.put("error_code", error.getCode());
                sb.append(error.getCode());
                sb.append(": ");
            }
            if (error.getMessage() != null) {
                map.put("error_text", error.getMessage());
                sb.append(error.getMessage());
            }
            if (error.getTarget() != null) {
                map.put("error_target", error.getTarget());
            }
            if ("login_failed".equalsIgnoreCase(error.getCode())) {
                tfj.h(ofyVar.a(), "LegacyAuthAnalyticsLogger", "Error logging into AT services", new Exception(errorCollection.toString()), null, null, 24);
            } else {
                tfj.k(ofyVar.a(), "LegacyAuthAnalyticsLogger", "Error logging into AT services", new Exception(errorCollection.toString()), null, null, 24);
            }
        }
        r01.d("Errors", map);
    }

    public void b(String str, boolean z) {
        str.getClass();
        ofy ofyVar = this.a;
        tfj.b(ofyVar.a(), "PurchasesManagerImpl", "startPurchase with productId - ".concat(str), null, 12);
        if (z) {
            tfj.h(ofyVar.a(), "PurchasesManagerImpl", "Purchase already ongoing", null, null, null, 28);
            return;
        }
        wqr wqrVar = wqr.PurchaseFlow;
        ofyVar.f(wqrVar);
        ofyVar.m(new dvp("product_id", str), wqrVar);
    }
}

package defpackage;

import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.appset.AppSetIdInfo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class ew30 implements iz50 {
    public final /* synthetic */ byte a;

    public /* synthetic */ ew30(byte b) {
        this.a = b;
    }

    @Override // defpackage.iz50
    public final Object apply(Object obj) {
        byte b = 4;
        switch (this.a) {
            case 0:
                return (tw30) obj;
            case 1:
                return (tw30) obj;
            case 2:
                ArrayList arrayList = r340.I;
                return ((JSONObject) obj).optString("nas");
            case 3:
                ArrayList arrayList2 = r340.I;
                zvz.U("", (Exception) obj);
                return null;
            case 4:
                Throwable th = (Throwable) obj;
                ze40 ze40Var = if40.a;
                if (((Boolean) bc40.i.e()).booleanValue()) {
                    g470.A.g.h("prepareClickUrl.attestation1", th);
                }
                return "failure_click_attok";
            case 5:
                List list = do40.l;
                return null;
            case 6:
                return "failure_click_attok";
            case 7:
                return new gz40((List) obj);
            case 8:
                return new gz40((cz40) obj);
            case 9:
                ArrayList arrayList3 = new ArrayList();
                for (yc40 yc40Var : (List) obj) {
                    if (yc40Var != null) {
                        arrayList3.add(yc40Var);
                    }
                }
                return arrayList3;
            case 10:
                ArrayList arrayList4 = new ArrayList();
                for (w750 w750Var : (List) obj) {
                    if (w750Var != null) {
                        arrayList4.add(w750Var);
                    }
                }
                return arrayList4;
            case 11:
                return Collections.singletonList(ha50.e((x550) obj));
            case 12:
                ArrayList arrayList5 = (ArrayList) obj;
                return new jk50(true != arrayList5.isEmpty() ? arrayList5 : null, (byte) 1);
            case 13:
                AppSetIdInfo appSetIdInfo = (AppSetIdInfo) obj;
                return new sk50(appSetIdInfo.getId(), appSetIdInfo.b, (byte) 0);
            case 14:
                return new gk50((String) obj, b);
            case 15:
                return new kk50((Bundle) obj, (byte) 4);
            case 16:
                return new gk50((String) obj, (byte) 5);
            case 17:
                return null;
            case 18:
                return (ho50) obj;
            case 19:
                String str = ((aq50) obj).a;
                if (TextUtils.isEmpty(str)) {
                    return "";
                }
                return mt60.c() ? "fakeForAdDebugLog" : str;
            case 20:
                String str2 = ((aq50) obj).b;
                if (TextUtils.isEmpty(str2)) {
                    return "";
                }
                return mt60.c() ? "fakeForAdDebugLog" : str2;
            case 21:
                return new ow60((we50) obj);
            case 22:
                cs30 cs30Var = (cs30) obj;
                cs30Var.getClass();
                return cs30Var.getClass().getSimpleName();
            case 23:
                return o160.t(ym40.c(((y270) obj).f().b, new ew30((byte) 25)));
            case 24:
                mr30 mr30Var = (mr30) obj;
                int i = r670.L;
                return d6e.o(mr30Var.a, ": ", mr30Var.b);
            default:
                e570 e570Var = e570.d;
                return Integer.valueOf(((ri40) obj).c);
        }
    }
}

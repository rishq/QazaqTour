package defpackage;

import android.content.Context;
import android.content.Intent;
import android.util.Size;
import androidx.media3.common.a;
import com.appsflyer.internal.AFa1ySDK;
import com.appsflyer.internal.AFd1wSDK;
import com.appsflyer.internal.AFi1aSDK;
import com.appsflyer.internal.AFj1sSDK;
import com.userleap.EventPayload;
import com.userleap.SprigSurveyResult;
import com.userleap.SurveyState;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class vtx implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ vtx(Object obj, Object obj2, Object obj3, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x004c  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        Object fctVar;
        boolean z;
        Function0<Boolean> shouldShowSurveyCallback;
        byte b = this.b;
        Object[] objArr = 0;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                ((hys) obj3).h((otx) obj2, (Map.Entry) obj);
                break;
            case 1:
                cux cuxVar = (cux) obj2;
                v90 v90Var = (v90) obj;
                qvx qvxVar = ((rvx) obj3).f;
                qvxVar.a();
                if (!qvxVar.h) {
                    qvxVar.c = cuxVar;
                    qvxVar.e = v90Var;
                    Size size = cuxVar.b;
                    qvxVar.b = size;
                    qvxVar.g = false;
                    if (!qvxVar.b()) {
                        chj.D("SurfaceViewImpl", "Wait for new Surface creation.");
                        qvxVar.i.e.getHolder().setFixedSize(size.getWidth(), size.getHeight());
                    }
                } else {
                    qvxVar.h = false;
                    cuxVar.c();
                    cuxVar.i.a(null);
                }
                break;
            case 2:
                rup rupVarY = sup.y();
                rupVarY.k();
                ((sup) rupVarY.c).A((tge) obj2);
                ((ar00) obj3).d(rupVarY, (aq1) obj);
                break;
            case 3:
                g2b g2bVar = ((vd2) obj3).b;
                String str = va20.a;
                cl8 cl8Var = g2bVar.b.s;
                fz0 fz0VarN = cl8Var.N();
                cl8Var.O(fz0VarN, 1017, new zk8(fz0VarN, (a) obj2, (ci8) obj, objArr == true ? 1 : 0));
                break;
            case 4:
                ((AFa1ySDK) obj3).e_((Context) obj2, (Intent) obj);
                break;
            case 5:
                AFd1wSDK.getCurrencyIso4217Code((AFd1wSDK) obj3, (Throwable) obj2, (String) obj);
                break;
            case 6:
                ((AFj1sSDK) obj3).getMediationNetwork((AFi1aSDK) obj2, (Runnable) obj);
                break;
            default:
                EventPayload eventPayload = (EventPayload) obj3;
                SurveyState surveyState = (SurveyState) obj2;
                String str2 = (String) obj;
                zk30 zk30Var = zk30.b;
                try {
                    ect ectVar = gct.c;
                    fctVar = Integer.valueOf(new JSONObject(str2).getInt("survey.id"));
                } catch (Throwable th) {
                    ect ectVar2 = gct.c;
                    fctVar = new fct(th);
                }
                Integer num = (Integer) (fctVar instanceof fct ? null : fctVar);
                if (num != null) {
                    z = zk30.A(zk30Var, Integer.valueOf(num.intValue()), 2);
                }
                if (!z && ((shouldShowSurveyCallback = eventPayload.getShouldShowSurveyCallback()) == null || ((Boolean) shouldShowSurveyCallback.invoke()).booleanValue())) {
                    Function1<SprigSurveyResult, Unit> resultCallback = eventPayload.getResultCallback();
                    if (resultCallback == null) {
                        Function1<SurveyState, Unit> callback = eventPayload.getCallback();
                        if (callback != null) {
                            callback.invoke(surveyState);
                        }
                    } else {
                        resultCallback.invoke(new SprigSurveyResult(surveyState, num != null ? num.intValue() : 0));
                    }
                } else {
                    String str3 = z ? "Conversational survey blocked due to orientation" : "Blocked by should show survey callback";
                    zk30Var.getClass();
                    zk30.c(num, str3);
                    zk30Var.dismissActiveSurvey();
                }
                break;
        }
    }
}

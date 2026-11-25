package defpackage;

import android.app.Activity;
import com.userleap.SurveyState;
import io.netty.handler.codec.http.HttpConstants;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class mc0 extends unh implements Function1 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ WeakReference i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mc0(WeakReference weakReference, byte b) {
        super(1);
        this.h = b;
        this.i = weakReference;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:12:0x002f  */
    /* JADX WARN: Code duplicated, block: B:14:0x0037  */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        zk30 zk30Var;
        byte b = this.h;
        WeakReference weakReference = this.i;
        switch (b) {
            case 0:
                ry0 ry0Var = (ry0) obj;
                ry0Var.getClass();
                LinkedHashMap linkedHashMap = ry0Var.a;
                va0 va0Var = (va0) weakReference.get();
                if (va0Var != null) {
                    d33 d33Var = new d33();
                    d33Var.N = "$exposure";
                    d33Var.O = new LinkedHashMap(linkedHashMap);
                    d33Var.P = null;
                    va0.q(va0Var, d33Var, null, 6);
                }
                break;
            default:
                SurveyState surveyState = (SurveyState) obj;
                surveyState.getClass();
                Activity activity = (Activity) weakReference.get();
                if (activity != null) {
                    SurveyState surveyState2 = SurveyState.READY;
                    if (surveyState == surveyState2) {
                        zk30.b.getClass();
                        if (!zk30.h(activity)) {
                            zk30.c(zk30.s, "Survey presentation precondition not met");
                        } else if (surveyState == surveyState2) {
                            zk30Var = zk30.b;
                            if (zk30.A(zk30Var, null, 3)) {
                                zk30.c(zk30.s, "Conversational survey blocked due to orientation");
                                zk30Var.dismissActiveSurvey();
                            }
                        }
                    } else if (surveyState == surveyState2) {
                        zk30Var = zk30.b;
                        if (zk30.A(zk30Var, null, 3)) {
                            zk30.c(zk30.s, "Conversational survey blocked due to orientation");
                            zk30Var.dismissActiveSurvey();
                        }
                    }
                    zk30 zk30Var2 = zk30.b;
                    zk30Var2.getClass();
                    if (zk30.h(activity) && surveyState == surveyState2 && !zk30.A(zk30Var2, null, 3)) {
                        activity.runOnUiThread(new ovx(activity, HttpConstants.CR));
                    }
                }
                break;
        }
        return Unit.a;
    }
}

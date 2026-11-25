package defpackage;

import android.app.Activity;
import com.alltrails.alltrails.R;
import com.alltrails.infra.plus.upsell.domain.UpsellTrigger;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ige {
    public static final /* synthetic */ int e = 0;
    public final czj a;
    public final g830 b;
    public final baw c;
    public final s0o d;

    static {
        dgh[] dghVarArr = czj.c;
    }

    public ige(czj czjVar, g830 g830Var, baw bawVar, s0o s0oVar) {
        g830Var.getClass();
        bawVar.getClass();
        s0oVar.getClass();
        this.a = czjVar;
        this.b = g830Var;
        this.c = bawVar;
        this.d = s0oVar;
    }

    public final Object a(cm9 cm9Var, Activity activity, UpsellTrigger upsellTrigger, boolean z, Function1 function1, lwx lwxVar) {
        s0o s0oVar = this.d;
        boolean zA = s0oVar.a();
        czj czjVar = this.a;
        boolean zF = Intrinsics.f((String) czjVar.b.getValue(czjVar, czj.c[0]), "wifi");
        boolean zIsConnected = s0oVar.isConnected();
        g830 g830Var = this.b;
        Continuation continuation = null;
        if (!z) {
            afe afeVar = afe.b;
            gge ggeVar = new gge((byte) 0, null, function1);
            hge hgeVar = new hge(this, activity, upsellTrigger, continuation, (byte) 0);
            g830Var.getClass();
            Object objI = g830.i(g830Var, afeVar, ggeVar, hgeVar, lwxVar);
            return objI == vo6.COROUTINE_SUSPENDED ? objI : Unit.a;
        }
        if (!zIsConnected) {
            String string = activity.getString(R.string.network_connection_required_title);
            string.getClass();
            String string2 = activity.getString(R.string.network_connection_required_text);
            string2.getClass();
            cm9Var.L(string, string2);
        } else {
            if (!zF || zA) {
                if (z) {
                    Object objInvoke = function1.invoke(lwxVar);
                    return objInvoke == vo6.COROUTINE_SUSPENDED ? objInvoke : Unit.a;
                }
                afe afeVar2 = afe.b;
                gge ggeVar2 = new gge((byte) 1, null, function1);
                hge hgeVar2 = new hge(this, activity, upsellTrigger, continuation, (byte) 1);
                g830Var.getClass();
                Object objI2 = g830.i(g830Var, afeVar2, ggeVar2, hgeVar2, lwxVar);
                return objI2 == vo6.COROUTINE_SUSPENDED ? objI2 : Unit.a;
            }
            String string3 = activity.getString(R.string.network_wifi_connection_required_title);
            string3.getClass();
            String string4 = activity.getString(R.string.network_wifi_connection_required_message);
            string4.getClass();
            cm9Var.L(string3, string4);
        }
        return Unit.a;
    }
}

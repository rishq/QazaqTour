package defpackage;

import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.os.Build;
import ch.qos.logback.core.joran.action.Action;
import io.ktor.http.ContentType;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class vit extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public /* synthetic */ Object i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object o;
    public final /* synthetic */ Object p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vit(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = obj;
        this.k = obj2;
        this.l = obj3;
        this.m = obj4;
        this.n = obj5;
        this.o = obj6;
        this.p = obj7;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.p;
        Object obj3 = this.o;
        Object obj4 = this.n;
        Object obj5 = this.m;
        Object obj6 = this.l;
        Object obj7 = this.k;
        Object obj8 = this.j;
        switch (b) {
            case 0:
                vit vitVar = new vit((nrt) obj8, (Function0) obj7, (Function0) obj6, (Activity) obj5, (a8q) obj4, (w5x) obj3, (uhl) obj2, continuation, (byte) 0);
                vitVar.i = obj;
                return vitVar;
            default:
                vit vitVar2 = new vit((dl30) obj8, (String) obj7, (String) obj6, (String) obj5, (String) obj4, (String) obj3, (String) obj2, continuation, (byte) 1);
                vitVar2.i = obj;
                return vitVar2;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((vit) create((not) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((vit) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) throws JSONException {
        Object fctVar;
        byte b = this.h;
        Object obj2 = this.o;
        Object obj3 = this.m;
        Object obj4 = this.l;
        Object obj5 = this.k;
        Object obj6 = this.j;
        switch (b) {
            case 0:
                not notVar = (not) this.i;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (notVar != null) {
                    if (notVar instanceof lot) {
                        ((nrt) obj6).C6();
                        ((Function0) obj5).invoke();
                        if (((lot) notVar).a && ((prt) ((w5x) obj2).getValue()).d()) {
                            ((Function0) obj4).invoke();
                        }
                    } else if (notVar instanceof mot) {
                        ComponentCallbacks2 componentCallbacks2 = (Activity) obj3;
                        yqt yqtVar = componentCallbacks2 instanceof yqt ? (yqt) componentCallbacks2 : null;
                        if (yqtVar != null) {
                            yqtVar.b();
                        }
                    }
                    return Unit.a;
                }
                k530.a();
                return null;
            default:
                String str = (String) this.p;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                JSONObject jSONObject = new JSONObject();
                dl30 dl30Var = (dl30) obj6;
                jSONObject.put(ContentType.Message.TYPE, (String) obj5);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("device.name", Build.MODEL);
                jSONObject2.put("device.OSVersion", Build.VERSION.RELEASE);
                String str2 = (String) obj4;
                if (str2 == null) {
                    str2 = "";
                }
                String str3 = str2 + "\n" + dl30.b;
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("additional.details", str3);
                jSONObject3.put("method", (String) obj3);
                jSONObject3.put(Action.FILE_ATTRIBUTE, (String) this.n);
                jSONObject3.put("tags", jSONObject2);
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("action", (String) obj2);
                jSONObject4.put("level", str);
                jSONObject4.put("err", jSONObject);
                jSONObject4.put("meta", jSONObject3);
                zk30.b.getClass();
                String str4 = zk30.C;
                if (str4 == null) {
                    str4 = "(no vid)";
                }
                jSONObject4.put("vid", str4);
                jSONObject4.put("envId", zk30.E);
                Map mapW = d6e.w("x-ul-error", d6e.j(System.currentTimeMillis(), "userleap-", "-error"));
                try {
                    ect ectVar = gct.c;
                    tnt tntVar = dl30Var.a;
                    String string = jSONObject4.toString();
                    string.getClass();
                    tntVar.c("/sdk/1/errors", string, mapW);
                    if (str.equals("error")) {
                        si30 si30Var = si30.a;
                        si30.c("Error logged: " + jSONObject4, ezw.ERROR, 0, 4);
                    }
                    fctVar = Unit.a;
                    break;
                } catch (Throwable th) {
                    ect ectVar2 = gct.c;
                    fctVar = new fct(th);
                }
                Throwable thB = gct.b(fctVar);
                if (thB != null) {
                    thB.getMessage();
                }
                return Unit.a;
        }
    }
}

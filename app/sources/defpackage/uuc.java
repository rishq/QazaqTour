package defpackage;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import java.util.Arrays;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class uuc implements Runnable {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ Context c;
    public final /* synthetic */ String d;
    public final /* synthetic */ String e;

    public /* synthetic */ uuc(Context context, String str, String str2) {
        this.c = context;
        this.d = str;
        this.e = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        JSONObject jSONObject;
        byte b = this.b;
        String str = this.e;
        String str2 = this.d;
        Context context = this.c;
        byte b2 = 0;
        switch (b) {
            case 0:
                JSONObject jSONObjectA = vuc.a();
                if (jSONObjectA.length() != 0) {
                    vuc.d(str2, jSONObjectA);
                    context.getSharedPreferences("com.facebook.internal.preferences.APP_GATEKEEPERS", 0).edit().putString(str, jSONObjectA.toString()).apply();
                    vuc.d = Long.valueOf(System.currentTimeMillis());
                }
                vuc.e();
                vuc.a.set(false);
                break;
            default:
                avc avcVar = avc.a;
                SharedPreferences sharedPreferences = context.getSharedPreferences("com.facebook.internal.preferences.APP_SETTINGS", 0);
                xuc xucVarD = null;
                String string = sharedPreferences.getString(str2, null);
                if (!bb20.c0(string)) {
                    if (string == null) {
                        k530.f("Required value was null.");
                    } else {
                        try {
                            jSONObject = new JSONObject(string);
                        } catch (JSONException unused) {
                            y8c y8cVar = y8c.a;
                            jSONObject = null;
                        }
                        if (jSONObject != null) {
                            xucVarD = avc.d(str, jSONObject);
                        }
                    }
                }
                JSONObject jSONObjectA2 = avc.a();
                avc.d(str, jSONObjectA2);
                sharedPreferences.edit().putString(str2, jSONObjectA2.toString()).apply();
                if (xucVarD != null) {
                    String str3 = xucVarD.i;
                    if (!avc.f && str3 != null && str3.length() > 0) {
                        avc.f = true;
                        Log.w("avc", str3);
                    }
                }
                JSONObject jSONObjectA3 = vuc.a();
                y8c.a().getSharedPreferences("com.facebook.internal.preferences.APP_GATEKEEPERS", 0).edit().putString(String.format("com.facebook.internal.APP_GATEKEEPERS.%s", Arrays.copyOf(new Object[]{str}, 1)), jSONObjectA3.toString()).apply();
                vuc.d(str, jSONObjectA3);
                un8 un8Var = hw2.a;
                Context contextA = y8c.a();
                String strB = y8c.b();
                if (s620.b()) {
                    if (contextA instanceof Application) {
                        Application application = (Application) contextA;
                        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = ao1.c;
                        if (!y8c.o.get()) {
                            lr6.k("The Facebook sdk must be initialized before calling activateApp");
                        } else {
                            q01.b();
                            gt10.c();
                            if (!qp6.a.contains(y8c.class)) {
                                try {
                                    y8c.c().execute(new x8c(application.getApplicationContext(), strB, b2));
                                    ehc ehcVar = ehc.a;
                                    if (ehc.b(bhc.OnDeviceEventProcessing) && w4o.a()) {
                                        w4o.c(strB);
                                    }
                                } catch (Throwable th) {
                                    qp6.a(y8c.class, th);
                                }
                            }
                            oi.d(application, strB);
                        }
                    } else {
                        Log.w("hw2", "Automatic logging of basic events will not happen, because FacebookSdk.getApplicationContext() returns object that is not instance of android.app.Application. Make sure you call FacebookSdk.sdkInitialize() from Application class and pass application context.");
                    }
                }
                avc.d.set(avc.c.containsKey(str) ? zuc.SUCCESS : zuc.ERROR);
                avcVar.e();
                break;
        }
    }

    public /* synthetic */ uuc(String str, Context context, String str2) {
        this.d = str;
        this.c = context;
        this.e = str2;
    }
}

package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import com.facebook.FacebookException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class x8c implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ String d;

    public /* synthetic */ x8c(Context context, String str, byte b) {
        this.b = b;
        this.c = context;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        String str = this.d;
        Context context = this.c;
        switch (b) {
            case 0:
                y8c y8cVar = y8c.a;
                context.getClass();
                if (qp6.a.contains(y8cVar)) {
                    return;
                }
                try {
                    fc2 fc2VarL = k4q.L(context);
                    SharedPreferences sharedPreferences = context.getSharedPreferences("com.facebook.sdk.attributionTracking", 0);
                    String strJ = Intrinsics.j("ping", str);
                    long j = sharedPreferences.getLong(strJ, 0L);
                    try {
                        HashMap map = co1.a;
                        JSONObject jSONObjectA = co1.a(bo1.MOBILE_INSTALL_EVENT, fc2VarL, ln1.T(context), y8c.f(context), context);
                        String str2 = String.format("%s/activities", Arrays.copyOf(new Object[]{str}, 1));
                        y8c.r.getClass();
                        String str3 = e4f.j;
                        e4f e4fVarO = jq6.O(null, str2, jSONObjectA, null);
                        if (j == 0 && e4fVarO.c().c == null) {
                            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                            editorEdit.putLong(strJ, System.currentTimeMillis());
                            editorEdit.apply();
                            return;
                        }
                        return;
                    } catch (JSONException e) {
                        throw new FacebookException("An error occurred while publishing install.", e);
                    }
                } catch (Exception unused) {
                    return;
                } catch (Throwable th) {
                    qp6.a(y8cVar, th);
                    return;
                }
            default:
                Set set = qp6.a;
                if (set.contains(w4o.class)) {
                    return;
                }
                try {
                    SharedPreferences sharedPreferences2 = context.getSharedPreferences("com.facebook.sdk.attributionTracking", 0);
                    String strJ2 = Intrinsics.j("pingForOnDevice", str);
                    if (sharedPreferences2.getLong(strJ2, 0L) == 0) {
                        e0t e0tVar = e0t.b;
                        if (!set.contains(e0t.class)) {
                            try {
                                e0t.b.O(b0t.MOBILE_APP_INSTALL, str, y9a.b);
                            } catch (Throwable th2) {
                                qp6.a(e0t.class, th2);
                            }
                            break;
                        }
                        SharedPreferences.Editor editorEdit2 = sharedPreferences2.edit();
                        editorEdit2.putLong(strJ2, System.currentTimeMillis());
                        editorEdit2.apply();
                        return;
                    }
                    return;
                } catch (Throwable th3) {
                    qp6.a(w4o.class, th3);
                    return;
                }
        }
    }
}

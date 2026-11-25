package defpackage;

import android.content.SharedPreferences;
import com.facebook.FacebookRequestError;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import kotlin.collections.CollectionsKt;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class mn1 implements b4f {
    public final /* synthetic */ byte a;

    public /* synthetic */ mn1(byte b) {
        this.a = b;
    }

    @Override // defpackage.b4f
    public final void a(h4f h4fVar) {
        switch (this.a) {
            case 0:
                h4fVar.getClass();
                FacebookRequestError facebookRequestError = h4fVar.c;
                boolean zBooleanValue = false;
                Object obj = null;
                linkedHashMap = null;
                linkedHashMap = null;
                linkedHashMap = null;
                linkedHashMap = null;
                linkedHashMap = null;
                linkedHashMap = null;
                linkedHashMap = null;
                linkedHashMap = null;
                LinkedHashMap linkedHashMap = null;
                if (facebookRequestError != null) {
                    ug5 ug5Var = ahj.d;
                    ug5.q(ohj.APP_EVENTS, "nn1", " \n\nGraph Response Error: \n================\nResponse Error: %s\nResponse Error Exception: %s\n\n ", facebookRequestError.toString(), String.valueOf(facebookRequestError.j));
                    if (!qp6.a.contains(nn1.class)) {
                        try {
                            SharedPreferences sharedPreferences = y8c.a().getSharedPreferences("com.facebook.sdk.CloudBridgeSavedCredentials", 0);
                            if (sharedPreferences != null) {
                                uuv uuvVar = uuv.DATASETID;
                                String string = sharedPreferences.getString(uuvVar.getRawValue(), null);
                                uuv uuvVar2 = uuv.URL;
                                String string2 = sharedPreferences.getString(uuvVar2.getRawValue(), null);
                                uuv uuvVar3 = uuv.ACCESSKEY;
                                String string3 = sharedPreferences.getString(uuvVar3.getRawValue(), null);
                                if (string != null && !StringsKt.T(string) && string2 != null && !StringsKt.T(string2) && string3 != null && !StringsKt.T(string3)) {
                                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                                    linkedHashMap2.put(uuvVar2.getRawValue(), string2);
                                    linkedHashMap2.put(uuvVar.getRawValue(), string);
                                    linkedHashMap2.put(uuvVar3.getRawValue(), string3);
                                    synchronized (y8c.b) {
                                        break;
                                    }
                                    linkedHashMap = linkedHashMap2;
                                }
                            }
                        } catch (Throwable th) {
                            qp6.a(nn1.class, th);
                        }
                    }
                    if (linkedHashMap != null) {
                        URL url = new URL(String.valueOf(linkedHashMap.get(uuv.URL.getRawValue())));
                        HashSet hashSet = yn1.a;
                        yn1.a(String.valueOf(linkedHashMap.get(uuv.DATASETID.getRawValue())), url.getProtocol() + "://" + ((Object) url.getHost()), String.valueOf(linkedHashMap.get(uuv.ACCESSKEY.getRawValue())));
                        nn1.a = true;
                        return;
                    }
                    return;
                }
                ug5 ug5Var2 = ahj.d;
                ohj ohjVar = ohj.APP_EVENTS;
                ug5.q(ohjVar, "nn1", " \n\nGraph Response Received: \n================\n%s\n\n ", h4fVar);
                JSONObject jSONObject = h4fVar.b;
                if (jSONObject != null) {
                    try {
                        obj = jSONObject.get("data");
                    } catch (NullPointerException e) {
                        ug5 ug5Var3 = ahj.d;
                        ug5.q(ohj.APP_EVENTS, "nn1", "CloudBridge Settings API response is not a valid json: \n%s ", lza.b(e));
                        return;
                    } catch (JSONException e2) {
                        ug5 ug5Var4 = ahj.d;
                        ug5.q(ohj.APP_EVENTS, "nn1", "CloudBridge Settings API response is not a valid json: \n%s ", lza.b(e2));
                        return;
                    }
                }
                if (obj == null) {
                    throw new NullPointerException("null cannot be cast to non-null type org.json.JSONArray");
                }
                HashMap mapX = bb20.x(new JSONObject((String) CollectionsKt.firstOrNull(bb20.w((JSONArray) obj))));
                String str = (String) mapX.get(uuv.URL.getRawValue());
                String str2 = (String) mapX.get(uuv.DATASETID.getRawValue());
                String str3 = (String) mapX.get(uuv.ACCESSKEY.getRawValue());
                if (str == null || str2 == null || str3 == null) {
                    ug5.r(ohjVar, "nn1", "CloudBridge Settings API response doesn't have valid data");
                    return;
                }
                try {
                    yn1.a(str2, str, str3);
                    nn1.E(mapX);
                    uuv uuvVar4 = uuv.ENABLED;
                    if (mapX.get(uuvVar4.getRawValue()) != null) {
                        Object obj2 = mapX.get(uuvVar4.getRawValue());
                        if (obj2 == null) {
                            k530.j("null cannot be cast to non-null type kotlin.Boolean");
                            return;
                        }
                        zBooleanValue = ((Boolean) obj2).booleanValue();
                    }
                    nn1.a = zBooleanValue;
                    return;
                } catch (MalformedURLException e3) {
                    ug5 ug5Var5 = ahj.d;
                    ug5.q(ohj.APP_EVENTS, "nn1", "CloudBridge Settings API response doesn't have valid url\n %s ", lza.b(e3));
                    return;
                }
            case 1:
                h4fVar.getClass();
                return;
            default:
                h4fVar.getClass();
                ug5 ug5Var6 = ahj.d;
                ug5.p(ohj.APP_EVENTS, pk20.a(), "App index sent to FB!");
                return;
        }
    }
}

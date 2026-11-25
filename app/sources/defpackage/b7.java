package defpackage;

import android.util.Log;
import java.io.Serializable;
import java.util.HashSet;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class b7 implements b4f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Serializable b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ b7(byte b, Serializable serializable, Object obj, Object obj2, Object obj3) {
        this.a = b;
        this.b = serializable;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00b9  */
    @Override // defpackage.b4f
    public final void a(h4f h4fVar) {
        JSONArray jSONArrayOptJSONArray;
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Serializable serializable = this.b;
        switch (b) {
            case 0:
                AtomicBoolean atomicBoolean = (AtomicBoolean) serializable;
                HashSet hashSet = (HashSet) obj3;
                HashSet hashSet2 = (HashSet) obj2;
                HashSet hashSet3 = (HashSet) obj;
                h4fVar.getClass();
                JSONObject jSONObject = h4fVar.d;
                if (jSONObject != null && (jSONArrayOptJSONArray = jSONObject.optJSONArray("data")) != null) {
                    atomicBoolean.set(true);
                    int length = jSONArrayOptJSONArray.length();
                    if (length > 0) {
                        int i = 0;
                        while (true) {
                            int i2 = i + 1;
                            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                            if (jSONObjectOptJSONObject != null) {
                                String strOptString = jSONObjectOptJSONObject.optString("permission");
                                String strOptString2 = jSONObjectOptJSONObject.optString("status");
                                if (!bb20.c0(strOptString) && !bb20.c0(strOptString2)) {
                                    strOptString2.getClass();
                                    Locale locale = Locale.US;
                                    locale.getClass();
                                    String lowerCase = strOptString2.toLowerCase(locale);
                                    lowerCase.getClass();
                                    int iHashCode = lowerCase.hashCode();
                                    if (iHashCode != -1309235419) {
                                        if (iHashCode != 280295099) {
                                            if (iHashCode == 568196142 && lowerCase.equals("declined")) {
                                                hashSet2.add(strOptString);
                                            } else {
                                                Log.w("AccessTokenManager", Intrinsics.j(lowerCase, "Unexpected status: "));
                                            }
                                        } else if (lowerCase.equals("granted")) {
                                            hashSet.add(strOptString);
                                        } else {
                                            Log.w("AccessTokenManager", Intrinsics.j(lowerCase, "Unexpected status: "));
                                        }
                                    } else if (lowerCase.equals("expired")) {
                                        hashSet3.add(strOptString);
                                    } else {
                                        Log.w("AccessTokenManager", Intrinsics.j(lowerCase, "Unexpected status: "));
                                    }
                                }
                            }
                            if (i2 < length) {
                                i = i2;
                            }
                        }
                    }
                }
                break;
            default:
                y6 y6Var = (y6) serializable;
                e4f e4fVar = (e4f) obj3;
                srv srvVar = (srv) obj2;
                ih3 ih3Var = (ih3) obj;
                if (!qp6.a.contains(fn1.class)) {
                    try {
                        h4fVar.getClass();
                        fn1.e(y6Var, e4fVar, h4fVar, srvVar, ih3Var);
                    } catch (Throwable th) {
                        qp6.a(fn1.class, th);
                    }
                    break;
                }
                break;
        }
    }
}

package defpackage;

import android.content.SharedPreferences;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class to40 implements SharedPreferences.OnSharedPreferenceChangeListener {
    public final /* synthetic */ byte a;
    public final Object b;
    public Object c;

    public to40() {
        this.a = (byte) 3;
        this.b = new JSONObject();
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        switch (this.a) {
            case 0:
                synchronized (((uo40) this.c)) {
                    try {
                        for (so40 so40Var : ((uo40) this.c).b) {
                            String str2 = (String) this.b;
                            uo40 uo40Var = so40Var.a;
                            HashMap map = so40Var.b;
                            if (map.containsKey(str2) && ((Set) map.get(str2)).contains(str)) {
                                m330 m330Var = uo40Var.d;
                                ((vl8) m330Var.c).getClass();
                                ((io40) m330Var.d).a(-1, System.currentTimeMillis());
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return;
            case 1:
                synchronized (((qr40) this.c)) {
                    try {
                        for (wp40 wp40Var : ((qr40) this.c).b) {
                            String str3 = (String) this.b;
                            HashMap map2 = wp40Var.a;
                            if (map2.containsKey(str3) && ((Set) map2.get(str3)).contains(str)) {
                                g470.A.g.d().d(false);
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                return;
            case 2:
                sa50 sa50Var = (sa50) this.c;
                String str4 = (String) this.b;
                sa50Var.j.set(x2j.r0(sa50Var.b, str4));
                return;
            default:
                if (str != null && ((List) this.c).contains(str)) {
                    try {
                        Object obj = sharedPreferences.getAll().get(str);
                        JSONObject jSONObject = (JSONObject) this.b;
                        if (obj == null) {
                            jSONObject.remove(str);
                        } else {
                            jSONObject.put(str, obj);
                        }
                        return;
                    } catch (JSONException e) {
                        g470.A.g.g("InspectorSharedPreferenceCollector.onSharedPreferenceChanged", e);
                        return;
                    }
                }
                return;
        }
    }

    public /* synthetic */ to40(byte b, Object obj, String str) {
        this.a = b;
        this.c = obj;
        this.b = str;
    }
}

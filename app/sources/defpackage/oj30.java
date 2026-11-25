package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.os.BatteryManager;
import android.os.SystemClock;
import android.text.TextUtils;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class oj30 implements qm30 {
    public final /* synthetic */ byte a;
    public final Object b;

    public oj30(Context context, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                Object systemService = context.getApplicationContext().getSystemService("connectivity");
                systemService.getClass();
                this.b = (ConnectivityManager) systemService;
                break;
            default:
                Object systemService2 = context.getApplicationContext().getSystemService("batterymanager");
                systemService2.getClass();
                this.b = (BatteryManager) systemService2;
                break;
        }
    }

    @Override // defpackage.qm30
    public final Map a() {
        String strF;
        Unit unit;
        String str;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                BatteryManager batteryManager = (BatteryManager) obj;
                linkedHashMap.put("d_b_ttfc", Long.valueOf(batteryManager.computeChargeTimeRemaining()));
                int intProperty = batteryManager.getIntProperty(6);
                if (intProperty == 2) {
                    strF = "charging";
                } else if (intProperty == 3) {
                    strF = "discharging";
                } else if (intProperty != 4) {
                    strF = intProperty != 5 ? fbu.f(intProperty, "n:") : "full";
                } else {
                    strF = "not_charging";
                }
                linkedHashMap.put("d_b_state", strF);
                linkedHashMap.put("d_b_c", Integer.valueOf(batteryManager.getIntProperty(1)));
                linkedHashMap.put("d_b_lvl", Integer.valueOf(batteryManager.getIntProperty(4)));
                linkedHashMap.put("d_b_e", Integer.valueOf(batteryManager.getIntProperty(5)));
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    Object value = entry.getValue();
                    if (value != null && !TextUtils.isEmpty(value.toString())) {
                        linkedHashMap2.put(entry.getKey(), entry.getValue());
                    }
                }
                return linkedHashMap2;
            case 1:
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                ConnectivityManager connectivityManager = (ConnectivityManager) obj;
                NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
                if (networkCapabilities != null) {
                    if (networkCapabilities.hasTransport(1)) {
                        str = "w";
                    } else if (networkCapabilities.hasTransport(0)) {
                        str = "c";
                    } else {
                        str = networkCapabilities.hasTransport(3) ? "e" : "none";
                    }
                    linkedHashMap3.put("d_n_type", str);
                    unit = Unit.a;
                } else {
                    unit = null;
                }
                if (unit == null) {
                    linkedHashMap3.put("d.n.type", "none");
                }
                LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                for (Map.Entry entry2 : linkedHashMap3.entrySet()) {
                    Object value2 = entry2.getValue();
                    if (value2 != null && !TextUtils.isEmpty(value2.toString())) {
                        linkedHashMap4.put(entry2.getKey(), entry2.getValue());
                    }
                }
                return linkedHashMap4;
            default:
                return sjk.e(new Pair("r_up", Long.valueOf(SystemClock.uptimeMillis())), new Pair("r_lc", Integer.valueOf(((SharedPreferences) ((w030) obj).c).getInt("launch_count", 1))));
        }
    }

    public oj30(w030 w030Var) {
        this.a = (byte) 2;
        w030Var.getClass();
        this.b = w030Var;
    }
}

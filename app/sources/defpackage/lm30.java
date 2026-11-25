package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.PowerManager;
import android.text.TextUtils;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class lm30 implements qm30 {
    public final PowerManager a;

    public lm30(Context context) {
        Object systemService = context.getApplicationContext().getSystemService("power");
        systemService.getClass();
        this.a = (PowerManager) systemService;
    }

    @Override // defpackage.qm30
    public final Map a() {
        String strF;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int i = Build.VERSION.SDK_INT;
        PowerManager powerManager = this.a;
        if (i >= 29) {
            int currentThermalStatus = powerManager.getCurrentThermalStatus();
            switch (currentThermalStatus) {
                case 1:
                    strF = "light";
                    break;
                case 2:
                    strF = "moderate";
                    break;
                case 3:
                    strF = "severe";
                    break;
                case 4:
                    strF = "critical";
                    break;
                case 5:
                    strF = "emergency";
                    break;
                case 6:
                    strF = "shutdown";
                    break;
                default:
                    strF = fbu.f(currentThermalStatus, "n:");
                    break;
            }
            linkedHashMap.put("d_p_thermal", strF);
        }
        linkedHashMap.put("d_p_idle", Boolean.valueOf(powerManager.isDeviceIdleMode()));
        if (i >= 33) {
            linkedHashMap.put("d_p_lidle", Boolean.valueOf(powerManager.isDeviceLightIdleMode()));
            linkedHashMap.put("d_p_low", Boolean.valueOf(powerManager.isLowPowerStandbyEnabled()));
        }
        linkedHashMap.put("d_p_save", Boolean.valueOf(powerManager.isPowerSaveMode()));
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object value = entry.getValue();
            if (value != null && !TextUtils.isEmpty(value.toString())) {
                linkedHashMap2.put(entry.getKey(), entry.getValue());
            }
        }
        return linkedHashMap2;
    }
}

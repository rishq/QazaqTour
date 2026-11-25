package defpackage;

import android.app.UiModeManager;
import android.content.Context;
import android.os.Build;
import android.provider.Settings;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ul30 implements qm30 {
    public final Context a;
    public final UiModeManager b;
    public final String c;

    public ul30(Context context) {
        context.getClass();
        this.a = context;
        Object systemService = context.getSystemService("uimode");
        systemService.getClass();
        this.b = (UiModeManager) systemService;
        String string = Settings.Secure.getString(context.getContentResolver(), "android_id");
        string.getClass();
        this.c = string;
    }

    @Override // defpackage.qm30
    public final Map a() {
        String strF;
        String string;
        Context context = this.a;
        String string2 = Settings.Global.getString(context.getContentResolver(), "device_name");
        if (string2 == null && (string = Settings.Secure.getString(context.getContentResolver(), "bluetooth_name")) != null) {
            string2 = string;
        }
        Pair pair = new Pair("d_name", string2);
        Pair pair2 = new Pair("mnf", Build.MANUFACTURER);
        Pair pair3 = new Pair("mdl", Build.MODEL);
        int currentModeType = this.b.getCurrentModeType();
        if (currentModeType == 3) {
            strF = "car";
        } else if (currentModeType == 4) {
            strF = "tv";
        } else if (currentModeType == 6) {
            strF = "watch";
        } else if (currentModeType != 7) {
            int i = context.getResources().getConfiguration().screenLayout & 15;
            strF = (i == 1 || i == 2) ? "phone" : (i == 3 || i == 4) ? "tablet" : fbu.f(currentModeType, "n:");
        } else {
            strF = "headset";
        }
        Map mapE = sjk.e(pair, pair2, pair3, new Pair("d_uii", strF), new Pair("dev", Build.DEVICE), new Pair("d_board", Build.BOARD), new Pair("fgp", Build.FINGERPRINT), new Pair("hrd", Build.HARDWARE), new Pair("prd", Build.PRODUCT), new Pair("camera", syi.z(context)), new Pair("d_ifv", this.c));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : mapE.entrySet()) {
            linkedHashMap.put(entry.getKey(), entry.getValue());
        }
        return linkedHashMap;
    }
}

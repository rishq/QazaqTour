package defpackage;

import android.text.TextUtils;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class kf40 implements jf40 {
    public final /* synthetic */ byte b;
    public final Object c;

    public /* synthetic */ kf40(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    @Override // defpackage.jf40
    public final void f(Object obj, Map map) {
        switch (this.b) {
            case 0:
                if (map == null || !map.containsKey("persistentData") || TextUtils.isEmpty((CharSequence) map.get("persistentData"))) {
                    return;
                }
                ((ec50) this.c).e((String) map.get("persistentData"));
                return;
            case 1:
                gt40 gt40Var = (gt40) obj;
                boolean zEquals = "1".equals(map.get("transparentBackground"));
                boolean zEquals2 = "1".equals(map.get("blur"));
                float f = 0.0f;
                try {
                    if (map.get("blurRadius") != null) {
                        f = Float.parseFloat((String) map.get("blurRadius"));
                    }
                    break;
                } catch (NumberFormatException e) {
                    zvz.U("Fail to parse float", e);
                }
                lf40 lf40Var = (lf40) this.c;
                synchronized (lf40Var) {
                    lf40Var.a = zEquals;
                    lf40Var.d.set(true);
                }
                lf40 lf40Var2 = (lf40) this.c;
                synchronized (lf40Var2) {
                    lf40Var2.b = zEquals2;
                    lf40Var2.c = f;
                }
                gt40Var.j0(zEquals);
                return;
            default:
                oc50 oc50Var = (oc50) this.c;
                if (((Boolean) qb40.a().a(xa40.a9)).booleanValue()) {
                    String str = (String) map.get("action");
                    String str2 = (String) map.get("adUnitId");
                    String str3 = (String) map.get("redirectUrl");
                    if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
                        return;
                    }
                    String str4 = (String) map.get("format");
                    if (str.equals("load") && !TextUtils.isEmpty(str4)) {
                        oc50Var.c4(str2, str4, str3);
                        return;
                    } else {
                        if (str.equals("show")) {
                            oc50Var.d4(str2, str3);
                            return;
                        }
                        return;
                    }
                }
                return;
        }
    }
}

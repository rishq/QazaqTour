package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class g {
    public static final gq8 a;

    static {
        pi9 pi9Var = pi9.a;
        zhf zhfVar = boj.a.e;
        yn8 yn8Var = yn8.b;
        cyq cyqVar = cyq.AUTOMATIC;
        Bitmap.Config config = i.b;
        eu3 eu3Var = eu3.ENABLED;
        a = new gq8(zhfVar, yn8Var, yn8Var, yn8Var, dp00.a, cyqVar, config, true, false, null, null, null, eu3Var, eu3Var, eu3Var);
    }

    public static final boolean a(rcg rcgVar) {
        int i = f.a[rcgVar.h.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    k530.a();
                    return false;
                }
                if (rcgVar.C.a != null || !(rcgVar.w instanceof aj9)) {
                }
            }
            return true;
        }
        return false;
    }

    public static final Drawable b(rcg rcgVar, Integer num, Drawable drawable) {
        if (num == null) {
            return drawable;
        }
        if (num.intValue() == 0) {
            return null;
        }
        Context context = rcgVar.a;
        int iIntValue = num.intValue();
        Drawable drawableQ = cn1.Q(context, iIntValue);
        if (drawableQ != null) {
            return drawableQ;
        }
        k530.d(fbu.f(iIntValue, "Invalid resource ID: "));
        return null;
    }
}

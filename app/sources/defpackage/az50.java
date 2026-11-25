package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.a;
import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class az50 {
    public static final x860 c = new x860("OverlayDisplayService", (byte) 6);
    public static final Intent d = new Intent("com.google.android.play.core.lmd.BIND_OVERLAY_DISPLAY_SERVICE").setPackage(a.GOOGLE_PLAY_STORE_PACKAGE);
    public final cf7 a;
    public final String b;

    public az50(Context context) {
        if (cz50.a(context)) {
            this.a = new cf7(context.getApplicationContext(), c, d);
        } else {
            this.a = null;
        }
        this.b = context.getPackageName();
    }

    public static void b(String str, Consumer consumer) {
        if ((str == null ? "" : str).trim().isEmpty()) {
            return;
        }
        str.getClass();
        consumer.accept(str.trim());
    }

    public static boolean c(iq60 iq60Var, String str, List list) {
        if (list.stream().anyMatch(new yy50())) {
            return true;
        }
        c.a(str, new Object[0]);
        iq60Var.a(new ay50(8160, null));
        return false;
    }

    public final void a(final by50 by50Var, final iq60 iq60Var, final int i) {
        cf7 cf7Var = this.a;
        if (cf7Var == null) {
            c.a("error: %s", "Play Store not found.");
        } else if (c(iq60Var, "Failed to apply OverlayDisplayUpdateRequest: missing appId and sessionToken.", Arrays.asList(by50Var.a, by50Var.b))) {
            cf7Var.q(new z250(cf7Var, new Runnable() { // from class: dy50
                @Override // java.lang.Runnable
                public final void run() {
                    az50 az50Var = this.b;
                    String str = az50Var.b;
                    by50 by50Var2 = by50Var;
                    byte b = i;
                    iq60 iq60Var2 = iq60Var;
                    try {
                        cf7 cf7Var2 = az50Var.a;
                        if (cf7Var2 == null) {
                            throw null;
                        }
                        ux50 ux50Var = (ux50) cf7Var2.j;
                        if (ux50Var == null) {
                            return;
                        }
                        Bundle bundle = new Bundle();
                        bundle.putString("callerPackage", str);
                        bundle.putInt("displayMode", b);
                        az50.b(by50Var2.a, new cy50(bundle, (byte) 0));
                        az50.b(by50Var2.b, new cy50(bundle, (byte) 5));
                        zy50 zy50Var = new zy50(az50Var, iq60Var2);
                        sx50 sx50Var = (sx50) ux50Var;
                        Parcel parcelL0 = sx50Var.l0();
                        m540.c(parcelL0, bundle);
                        m540.e(parcelL0, zy50Var);
                        sx50Var.d2(3, parcelL0);
                    } catch (RemoteException e) {
                        az50.c.b(e, "switchDisplayMode overlay display to %d from: %s", Integer.valueOf(b), str);
                    }
                }
            }, (byte) 11));
        }
    }
}

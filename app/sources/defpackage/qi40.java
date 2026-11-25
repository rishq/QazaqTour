package defpackage;

import android.content.Context;
import com.google.android.gms.internal.ads.zzanx;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class qi40 {
    public static i60 a;
    public static final Object b = new Object();

    public qi40(Context context) {
        i60 i60Var;
        context = context.getApplicationContext() != null ? context.getApplicationContext() : context;
        synchronized (b) {
            try {
                if (a == null) {
                    xa40.a(context);
                    if (((Boolean) qb40.d.c.a(xa40.o4)).booleanValue()) {
                        i60Var = j640.o(context);
                    } else {
                        i60Var = new i60(new w040(new f000(context.getApplicationContext(), (byte) 9)), new gfz(new xpu((byte) 12)));
                        i60Var.q();
                    }
                    a = i60Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static ag40 a(int i, String str, HashMap map, byte[] bArr) {
        ag40 ag40Var = new ag40();
        g620 g620Var = new g620((Object) str, (Object) ag40Var, (byte) 10);
        mt60 mt60Var = new mt60();
        rf40 rf40Var = new rf40(i, str, ag40Var, g620Var, bArr, map, mt60Var);
        if (mt60.c()) {
            try {
                Map mapC = rf40Var.c();
                byte[] bArr2 = bArr == null ? null : bArr;
                if (mt60.c()) {
                    mt60Var.d("onNetworkRequest", new gi40(str, "GET", mapC, false, bArr2, (byte) 21));
                }
            } catch (zzanx e) {
                zvz.W(e.getMessage());
            }
        }
        a.o(rf40Var);
        return ag40Var;
    }
}

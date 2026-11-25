package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import okhttp3.OkHttpClient;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class vil {
    public static final OkHttpClient b;
    public static final v2y c = myh.b(new guk(12));
    public static final us5 a = new us5(21, false);

    static {
        t2o t2oVar = new t2o();
        t4g t4gVar = new t4g(new rqk((byte) 24));
        r4g r4gVar = r4g.HEADERS;
        r4gVar.getClass();
        t4gVar.c = r4gVar;
        t2oVar.c.add(t4gVar);
        TimeUnit timeUnit = TimeUnit.MINUTES;
        t2oVar.c(10L, timeUnit);
        t2oVar.A = ua20.c(RtspHeaders.Values.TIMEOUT, 1L, timeUnit);
        t2oVar.h = false;
        t2oVar.i = false;
        b = t2oVar.b();
    }

    public static void a(Context context) {
        context.getClass();
        Context applicationContext = context.getApplicationContext();
        til.e = applicationContext;
        applicationContext.getClass();
        SharedPreferences sharedPreferences = applicationContext.getApplicationContext().getSharedPreferences("mux_upload", 0);
        sharedPreferences.getClass();
        gjk.v = sharedPreferences;
        w7.s(applicationContext);
        LinkedHashMap linkedHashMapW0 = gjk.u.W0();
        ArrayList<yg10> arrayList = new ArrayList(linkedHashMapW0.size());
        Iterator it = linkedHashMapW0.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add((yg10) ((Map.Entry) it.next()).getValue());
        }
        ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
        for (yg10 yg10Var : arrayList) {
            Uri uri = Uri.parse(yg10Var.b);
            uri.getClass();
            arrayList2.add(new ch10(uri, yg10Var.a, yg10Var.c, yg10Var.d, yg10Var.e));
        }
        ArrayList<ch10> arrayList3 = new ArrayList();
        for (Object obj : arrayList2) {
            ch10 ch10Var = (ch10) obj;
            boolean zExists = ch10Var.c.exists();
            if (!zExists) {
                lwi.V(ch10Var);
            }
            if (zExists) {
                arrayList3.add(obj);
            }
        }
        for (ch10 ch10Var2 : arrayList3) {
            mj6 mj6Var = til.a;
            til.c(ch10Var2);
        }
        ArrayList arrayList4 = new ArrayList(jz4.q(10, arrayList3));
        for (ch10 ch10Var3 : arrayList3) {
            ch10Var3.getClass();
            arrayList4.add(new zt9(ch10Var3));
        }
    }
}

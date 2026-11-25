package defpackage;

import android.app.Application;
import android.content.Context;
import android.os.Build;
import co.datadome.sdk.DataDomeEvent;
import co.datadome.sdk.DataDomeSDKListener;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class sl30 {
    public final DataDomeSDKListener a;
    public final WeakReference b;
    public final ftg c;
    public final ol30 d;
    public final w030 e;

    static {
        String str = Build.VERSION.RELEASE;
        Build.VERSION_CODES.class.getFields()[Build.VERSION.SDK_INT].getName();
        String str2 = Build.MODEL;
        String str3 = Build.PRODUCT;
        String str4 = Build.MANUFACTURER;
        String str5 = Build.DEVICE;
        String str6 = Build.HARDWARE;
        String str7 = Build.FINGERPRINT;
        String str8 = Build.TAGS;
    }

    public sl30(DataDomeSDKListener dataDomeSDKListener, WeakReference weakReference, ftg ftgVar, ol30 ol30Var, w030 w030Var) {
        this.b = weakReference;
        this.a = dataDomeSDKListener;
        this.c = ftgVar;
        this.d = ol30Var;
        this.e = w030Var;
    }

    public final iud a() {
        String string;
        List listSingletonList;
        ftg ftgVar = this.c;
        String str = (String) ftgVar.e;
        List list = (List) ftgVar.g;
        String str2 = (String) ftgVar.f;
        if (str2 == null) {
            str2 = "";
        }
        String str3 = (String) ftgVar.h;
        String str4 = str3 != null ? str3 : "";
        if (list == null) {
            string = "[]";
        } else {
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((DataDomeEvent) it.next()).customJsonString());
            }
            string = arrayList.toString();
        }
        String str5 = this.d == ol30.b ? "android-java-manual" : "android-java-okhttp";
        z930 z930Var = new z930((byte) 8);
        z930Var.g("cid", (String) ftgVar.c);
        z930Var.g("ddk", (String) ftgVar.d);
        z930Var.g("request", str2);
        z930Var.g("ua", str4);
        z930Var.g("events", string);
        z930Var.g("inte", str5);
        WeakReference weakReference = this.b;
        if (weakReference == null || weakReference.get() == null) {
            DataDomeSDKListener dataDomeSDKListener = this.a;
            if (dataDomeSDKListener != null) {
                dataDomeSDKListener.onError(504, "Empty application context.");
            }
        } else {
            Context applicationContext = ((Application) weakReference.get()).getApplicationContext();
            LinkedHashMap linkedHashMap = yl30.a;
            wl30 wl30Var = wl30.b;
            wl30Var.getClass();
            if (Intrinsics.f(yl30.a.get(wl30Var), Boolean.TRUE)) {
                ArrayList arrayList2 = new ArrayList(Arrays.asList(new ul30(applicationContext), new im30(), new oj30(applicationContext, (byte) 1), new lm30(applicationContext), new pm30(applicationContext), new jj30(applicationContext, str, (byte) 0), new oj30(this.e)));
                arrayList2.add(new oj30(applicationContext, (byte) 0));
                listSingletonList = arrayList2;
            } else {
                listSingletonList = Collections.singletonList(new jj30(applicationContext, str, (byte) 1));
            }
            Iterator it2 = listSingletonList.iterator();
            while (it2.hasNext()) {
                for (Map.Entry entry : ((qm30) it2.next()).a().entrySet()) {
                    z930Var.g((String) entry.getKey(), entry.getValue().toString());
                }
            }
        }
        return new iud((ArrayList) z930Var.c, (ArrayList) z930Var.d);
    }
}

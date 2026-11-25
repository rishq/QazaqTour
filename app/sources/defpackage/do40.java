package defpackage;

import android.content.Context;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.common.a;
import com.google.android.gms.internal.ads.zzbwk;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class do40 {
    public static final List l = Collections.synchronizedList(new ArrayList());
    public final yj60 a;
    public final LinkedHashMap b;
    public final Context e;
    public boolean f;
    public final zzbwk g;
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public final Object h = new Object();
    public final HashSet i = new HashSet();
    public boolean j = false;
    public boolean k = false;

    public do40(Context context, VersionInfoParcel versionInfoParcel, zzbwk zzbwkVar, String str) {
        this.e = context.getApplicationContext() != null ? context.getApplicationContext() : context;
        this.b = new LinkedHashMap();
        this.g = zzbwkVar;
        Iterator it = zzbwkVar.f.iterator();
        while (it.hasNext()) {
            this.i.add(((String) it.next()).toLowerCase(Locale.ENGLISH));
        }
        this.i.remove("cookie".toLowerCase(Locale.ENGLISH));
        yj60 yj60VarZ = fl60.z();
        yj60VarZ.d();
        fl60.N((fl60) yj60VarZ.c, 9);
        yj60VarZ.d();
        fl60.M((fl60) yj60VarZ.c, str);
        yj60VarZ.d();
        fl60.K((fl60) yj60VarZ.c, str);
        zj60 zj60VarZ = ak60.z();
        String str2 = this.g.b;
        if (str2 != null) {
            zj60VarZ.d();
            ak60.A((ak60) zj60VarZ.c, str2);
        }
        ak60 ak60Var = (ak60) zj60VarZ.c();
        yj60VarZ.d();
        fl60.J((fl60) yj60VarZ.c, ak60Var);
        xk60 xk60VarZ = yk60.z();
        boolean zD = va30.a(this.e).d();
        xk60VarZ.d();
        yk60.C((yk60) xk60VarZ.c, zD);
        String str3 = versionInfoParcel.b;
        if (str3 != null) {
            xk60VarZ.d();
            yk60.A((yk60) xk60VarZ.c, str3);
        }
        long apkVersion = a.getInstance().getApkVersion(this.e);
        if (apkVersion > 0) {
            xk60VarZ.d();
            yk60.B((yk60) xk60VarZ.c, apkVersion);
        }
        yk60 yk60Var = (yk60) xk60VarZ.c();
        yj60VarZ.d();
        fl60.I((fl60) yj60VarZ.c, yk60Var);
        this.a = yj60VarZ;
    }

    public final void a(String str, Map map, int i) {
        synchronized (this.h) {
            int i2 = 1;
            if (i == 3) {
                try {
                    this.k = true;
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (this.b.containsKey(str)) {
                if (i == 3) {
                    vk60 vk60Var = (vk60) this.b.get(str);
                    vk60Var.d();
                    wk60.G((wk60) vk60Var.c, 4);
                }
                return;
            }
            vk60 vk60VarA = wk60.A();
            if (i != 0) {
                if (i == 1) {
                    i2 = 2;
                } else if (i != 2) {
                    i2 = i != 3 ? 0 : 4;
                } else {
                    i2 = 3;
                }
            }
            if (i2 != 0) {
                vk60VarA.d();
                wk60.G((wk60) vk60VarA.c, i2);
            }
            int size = this.b.size();
            vk60VarA.d();
            wk60.D((wk60) vk60VarA.c, size);
            vk60VarA.d();
            wk60.F((wk60) vk60VarA.c, str);
            gk60 gk60VarZ = ik60.z();
            if (!this.i.isEmpty() && map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    String str2 = entry.getKey() != null ? (String) entry.getKey() : "";
                    String str3 = entry.getValue() != null ? (String) entry.getValue() : "";
                    if (this.i.contains(str2.toLowerCase(Locale.ENGLISH))) {
                        ek60 ek60VarZ = fk60.z();
                        Charset charset = ai60.a;
                        xg60 xg60Var = new xg60(str2.getBytes(charset));
                        ek60VarZ.d();
                        fk60.A((fk60) ek60VarZ.c, xg60Var);
                        xg60 xg60Var2 = new xg60(str3.getBytes(charset));
                        ek60VarZ.d();
                        fk60.B((fk60) ek60VarZ.c, xg60Var2);
                        fk60 fk60Var = (fk60) ek60VarZ.c();
                        gk60VarZ.d();
                        ik60.A((ik60) gk60VarZ.c, fk60Var);
                    }
                }
            }
            ik60 ik60Var = (ik60) gk60VarZ.c();
            vk60VarA.d();
            wk60.E((wk60) vk60VarA.c, ik60Var);
            this.b.put(str, vk60VarA);
        }
    }

    public final void b(String str) {
        synchronized (this.h) {
            yj60 yj60Var = this.a;
            try {
                if (str == null) {
                    yj60Var.d();
                    fl60.G((fl60) yj60Var.c);
                } else {
                    yj60Var.d();
                    fl60.H((fl60) yj60Var.c, str);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}

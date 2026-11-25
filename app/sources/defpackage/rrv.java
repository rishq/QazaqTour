package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.os.Process;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class rrv {
    public static final rrv a = new rrv();
    public static final un8 b;

    static {
        g9h g9hVar = new g9h();
        g9hVar.a(qrv.class, lq2.a);
        g9hVar.a(bsv.class, mq2.a);
        g9hVar.a(g78.class, jq2.a);
        g9hVar.a(wp1.class, iq2.a);
        g9hVar.a(q21.class, hq2.a);
        g9hVar.a(nar.class, kq2.a);
        g9hVar.e = true;
        b = new un8((Object) g9hVar, (byte) 26);
    }

    public static wp1 a(a3d a3dVar) {
        Object next;
        a3dVar.getClass();
        a3dVar.a();
        Context context = a3dVar.a;
        context.getClass();
        String packageName = context.getPackageName();
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
        String strValueOf = String.valueOf(packageInfo.getLongVersionCode());
        a3dVar.a();
        String str = a3dVar.c.b;
        str.getClass();
        Build.MODEL.getClass();
        Build.VERSION.RELEASE.getClass();
        cdj cdjVar = cdj.LOG_ENVIRONMENT_PROD;
        packageName.getClass();
        String str2 = packageInfo.versionName;
        if (str2 == null) {
            str2 = strValueOf;
        }
        Build.MANUFACTURER.getClass();
        a3dVar.a();
        int iMyPid = Process.myPid();
        Iterator it = q6c.d(context).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((nar) next).b != iMyPid);
        nar narVar = (nar) next;
        if (narVar == null) {
            narVar = new nar(q6c.i(), iMyPid, 0, false);
        }
        a3dVar.a();
        return new wp1(str, cdjVar, new q21(packageName, str2, strValueOf, narVar, q6c.d(context)));
    }
}

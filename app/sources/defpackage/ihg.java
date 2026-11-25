package defpackage;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ihg {
    public static final ihg a = new ihg();
    public static final AtomicBoolean b = new AtomicBoolean(false);

    public static final void a() {
        if (qp6.a.contains(ihg.class)) {
            return;
        }
        try {
            b.set(true);
            b();
        } catch (Throwable th) {
            qp6.a(ihg.class, th);
        }
    }

    public static final void b() {
        if (qp6.a.contains(ihg.class)) {
            return;
        }
        try {
            if (b.get()) {
                if (a.c()) {
                    ehc ehcVar = ehc.a;
                    if (ehc.b(bhc.IapLoggingLib2)) {
                        chg.I(y8c.a());
                        return;
                    }
                }
                bhg.b();
            }
        } catch (Throwable th) {
            qp6.a(ihg.class, th);
        }
    }

    public final boolean c() {
        String string;
        if (!qp6.a.contains(this)) {
            try {
                Context contextA = y8c.a();
                ApplicationInfo applicationInfo = contextA.getPackageManager().getApplicationInfo(contextA.getPackageName(), 128);
                if (applicationInfo != null && (string = applicationInfo.metaData.getString("com.google.android.play.billingclient.version")) != null && Integer.parseInt((String) StringsKt__StringsKt.split$default(string, new String[]{"."}, false, 3, 2, null).get(0)) >= 2) {
                    return true;
                }
            } catch (Exception unused) {
            } catch (Throwable th) {
                qp6.a(this, th);
            }
        }
        return false;
    }
}

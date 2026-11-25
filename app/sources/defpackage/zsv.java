package defpackage;

import android.app.ActivityManager;
import android.os.Build;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Unit;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class zsv implements ysv {
    public final v2y a;
    public final xxg b;
    public final CopyOnWriteArraySet c = new CopyOnWriteArraySet();
    public final CopyOnWriteArraySet d = new CopyOnWriteArraySet();
    public volatile xsv e;

    public zsv(v2y v2yVar, xxg xxgVar) {
        this.a = v2yVar;
        this.b = xxgVar;
    }

    public final xsv a(qks qksVar, psv psvVar, lbr lbrVar) throws Exception {
        lbrVar.getClass();
        xsv xsvVar = this.e;
        if (xsvVar != null) {
            try {
                ect ectVar = gct.c;
                Iterator it = this.d.iterator();
                while (it.hasNext()) {
                    ((ssv) it.next()).d();
                }
                Unit unit = Unit.a;
            } catch (Throwable unused) {
                ect ectVar2 = gct.c;
            }
            qksVar.invoke(xsvVar);
        }
        this.e = (xsv) psvVar.invoke();
        try {
            ect ectVar3 = gct.c;
            Iterator it2 = this.c.iterator();
            while (it2.hasNext()) {
                ((rsv) it2.next()).a();
            }
            Unit unit2 = Unit.a;
        } catch (Throwable unused2) {
            ect ectVar4 = gct.c;
        }
        return this.e;
    }

    public final void b(String str, String str2) {
        str2.getClass();
        if (Build.VERSION.SDK_INT >= 30) {
            try {
                ActivityManager activityManager = (ActivityManager) this.a.getValue();
                if (activityManager != null) {
                    byte[] bytes = (str + "_" + str2).getBytes(Charsets.UTF_8);
                    bytes.getClass();
                    activityManager.setProcessStateSummary(bytes);
                }
            } catch (Throwable th) {
                ((zxg) this.b).c(jxg.d, th);
            }
        }
    }
}

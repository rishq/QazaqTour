package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ltp implements rp6 {
    public final yug b;
    public final cr4 c;
    public final yv8 d;
    public final swf e;
    public final ui7 f;

    public ltp(yug yugVar, cr4 cr4Var, yv8 yv8Var, swf swfVar, ui7 ui7Var) {
        this.b = yugVar;
        this.c = cr4Var;
        this.d = yv8Var;
        this.e = swfVar;
        this.f = ui7Var;
    }

    public static ebx a(ltp ltpVar, vsx vsxVar, otp otpVar, String str, int i) {
        boolean z = (i & 2) != 0;
        String value = (i & 8) != 0 ? otpVar.getValue() : str;
        asv asvVar = (asv) ltpVar.f.invoke();
        return new ebx(ltpVar.c.d(), ltpVar.e.A(), (String) ltpVar.d.invoke(), vsxVar, z, otpVar, value, asvVar.a, asvVar.b);
    }

    public final void b(isa isaVar) {
        this.b.c(isaVar, a(this, vsx.ATTACHMENT, otp.ATTACHMENT, null, 10), null);
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00bc  */
    public final void c(isa isaVar) {
        vsx vsxVar;
        String strB0;
        rcj rcjVar;
        List list;
        rcj rcjVar2;
        List list2;
        isaVar.getClass();
        Object obj = isaVar.e;
        List list3 = ((uej) obj).a;
        String strA = (list3 == null || (rcjVar2 = (rcj) CollectionsKt.firstOrNull(list3)) == null || (list2 = rcjVar2.e) == null) ? null : v6a.a("emb.type", list2);
        if (Intrinsics.f(strA, n4a.d.a) || Intrinsics.f(strA, t4a.d.a) || Intrinsics.f(strA, x4a.d.a)) {
            vsxVar = vsx.CRASH;
        } else {
            vsxVar = Intrinsics.f(strA, u4a.d.a) ? vsx.BLOB : vsx.LOG;
        }
        ntp ntpVar = otp.Companion;
        uej uejVar = (uej) obj;
        List list4 = uejVar.a;
        String strA2 = (list4 == null || (rcjVar = (rcj) CollectionsKt.firstOrNull(list4)) == null || (list = rcjVar.e) == null) ? null : v6a.a("emb.type", list);
        ntpVar.getClass();
        otp otpVarA = ntp.a(strA2);
        List list5 = uejVar.a;
        if (list5 != null) {
            ArrayList arrayList = new ArrayList();
            Iterator it = list5.iterator();
            while (it.hasNext()) {
                List list6 = ((rcj) it.next()).e;
                String strA3 = list6 != null ? v6a.a("emb.type", list6) : null;
                if (strA3 != null) {
                    arrayList.add(strA3);
                }
            }
            List listM0 = CollectionsKt.M0(CollectionsKt.P0(arrayList));
            if (listM0 != null) {
                strB0 = CollectionsKt.b0(listM0, ",", null, null, null, 62);
            } else {
                strB0 = "";
            }
        } else {
            strB0 = "";
        }
        this.b.c(isaVar, a(this, vsxVar, otpVarA, strB0, 2), null);
    }

    @Override // defpackage.rp6
    public final void d(String str) {
        w5r w5rVar = this.b.f;
        try {
            ect ectVar = gct.c;
            ExecutorService executorService = w5rVar.a;
            executorService.shutdown();
            executorService.awaitTermination(3000L, TimeUnit.MILLISECONDS);
        } catch (Throwable unused) {
            ect ectVar2 = gct.c;
        }
    }
}

package defpackage;

import com.appsflyer.deeplink.DeepLinkListener;
import com.appsflyer.deeplink.DeepLinkResult;
import kotlin.coroutines.Continuation;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class rr1 implements DeepLinkListener {
    public final ui8 b;
    public final nj8 c;
    public final to6 d;
    public final fi8 e;
    public final tfj f;
    public final hz0 g;
    public final zdk h;

    public rr1(ui8 ui8Var, nj8 nj8Var, to6 to6Var, fi8 fi8Var, tfj tfjVar, hz0 hz0Var, zdk zdkVar) {
        ui8Var.getClass();
        nj8Var.getClass();
        to6Var.getClass();
        fi8Var.getClass();
        tfjVar.getClass();
        hz0Var.getClass();
        this.b = ui8Var;
        this.c = nj8Var;
        this.d = to6Var;
        this.e = fi8Var;
        this.f = tfjVar;
        this.g = hz0Var;
        this.h = zdkVar;
    }

    public static String a(String str, JSONObject jSONObject) {
        Object objOpt = jSONObject.opt(str);
        if (objOpt instanceof String) {
            return (String) objOpt;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x01fc, code lost:
    
        if ((r1 instanceof defpackage.sj8) != false) goto L80;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(com.appsflyer.deeplink.DeepLink r25, defpackage.yk6 r26) {
        /*
            Method dump skipped, instruction units count: 518
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rr1.b(com.appsflyer.deeplink.DeepLink, yk6):java.lang.Object");
    }

    @Override // com.appsflyer.deeplink.DeepLinkListener
    public final void onDeepLinking(DeepLinkResult deepLinkResult) {
        deepLinkResult.getClass();
        int i = pr1.a[deepLinkResult.getStatus().ordinal()];
        tfj tfjVar = this.f;
        Continuation continuation = null;
        if (i == 1) {
            tfj.i(tfjVar, "AppsFlyerDeepLinkListener", rr4.l("AppsFlyer Deep Link detected: ", deepLinkResult.getDeepLink().getDeepLinkValue()), null, 12);
            if (deepLinkResult.getDeepLink().getDeepLinkValue() != null) {
                ln1.f0(this.d, null, null, new e0((Object) this, (Object) deepLinkResult, continuation, (byte) 29), 3);
                return;
            }
            return;
        }
        if (i == 2) {
            tfj.i(tfjVar, "AppsFlyerDeepLinkListener", "No AppsFlyer Deep Link data found", null, 12);
            return;
        }
        if (i != 3) {
            k530.a();
            return;
        }
        tfj.k(this.f, "AppsFlyerDeepLinkListener", "Error getting AppsFlyer Deep Link data: " + deepLinkResult.getError(), null, null, null, 28);
    }
}

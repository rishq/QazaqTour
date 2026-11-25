package defpackage;

import io.netty.handler.codec.http.HttpHeaders;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class q4g {
    static {
        cs3 cs3Var = cs3.e;
        hct.s("\"\\");
        hct.s("\t ,=");
    }

    public static final boolean a(kbt kbtVar) {
        if (Intrinsics.f(kbtVar.b.b, "HEAD")) {
            return false;
        }
        int i = kbtVar.e;
        if (((i < 100 || i >= 200) && i != 204 && i != 304) || ua20.k(kbtVar) != -1) {
            return true;
        }
        String strF = kbtVar.g.f(HttpHeaders.Names.TRANSFER_ENCODING);
        if (strF == null) {
            strF = null;
        }
        return HttpHeaders.Values.CHUNKED.equalsIgnoreCase(strF);
    }

    public static final void b(vl6 vl6Var, n5g n5gVar, vkf vkfVar) {
        vl6Var.getClass();
        n5gVar.getClass();
        vkfVar.getClass();
        if (vl6Var == vl6.l0) {
            return;
        }
        Pattern pattern = ul6.j;
        List listN = pjf.N(n5gVar, vkfVar);
        if (listN.isEmpty()) {
            return;
        }
        vl6Var.g(n5gVar, listN);
    }
}

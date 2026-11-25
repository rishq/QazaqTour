package defpackage;

import android.net.Uri;
import ch.qos.logback.core.CoreConstants;
import io.netty.handler.codec.http.HttpHeaders;
import kotlin.collections.CollectionsKt;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class jh10 implements nvg {
    @Override // defpackage.nvg
    public final kbt intercept(mvg mvgVar) {
        mvgVar.getClass();
        w1s w1sVar = (w1s) mvgVar;
        kbt kbtVarB = w1sVar.b(w1sVar.e);
        int i = kbtVarB.e;
        n6t n6tVar = kbtVarB.b;
        if ((301 > i || i >= 303) && (307 > i || i >= 309)) {
            return kbtVarB;
        }
        String str = (String) CollectionsKt.firstOrNull(kbtVarB.g.q(HttpHeaders.Names.LOCATION));
        Uri uri = str != null ? Uri.parse(str) : null;
        if (uri == null) {
            vil.a.getClass();
            return kbtVarB;
        }
        kbtVarB.close();
        m6t m6tVarB = n6tVar.b();
        if (uri.isRelative()) {
            n5g n5gVar = n6tVar.a;
            String string = uri.toString();
            string.getClass();
            m6tVarB.h(n5gVar.a + "//" + n5gVar.d + CoreConstants.COLON_CHAR + n5gVar.e + (c.t(string, "/", false) ? "" : "/") + uri);
        } else {
            String string2 = uri.toString();
            string2.getClass();
            m6tVarB.h(string2);
        }
        return w1sVar.b(m6tVarB.b());
    }
}

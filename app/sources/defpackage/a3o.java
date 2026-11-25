package defpackage;

import java.io.EOFException;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class a3o extends e98 {
    public static final String[] k = {"Response Headers", "Request Headers", "Query Parameters", "Request Body", "Response Body"};
    public final cr4 i;
    public final ConcurrentHashMap j;

    public a3o(qtg qtgVar) {
        int i = c3o.b;
        int i2 = d3o.b;
        w2o w2oVar = new w2o();
        super(qtgVar, s2l.o, "okhttp_data_source");
        this.i = w2oVar;
        this.j = new ConcurrentHashMap();
    }

    public static c7t g(n6t n6tVar, kbt kbtVar, x2o x2oVar, long j) {
        String str = x2oVar.a;
        String strA = w6a.a(new xi50(n6tVar));
        long j2 = kbtVar.l;
        long j3 = x2oVar.b;
        long j4 = j2 + j3;
        long j5 = kbtVar.m + j3;
        t6t t6tVar = n6tVar.d;
        long jContentLength = t6tVar != null ? t6tVar.contentLength() : 0L;
        return new c7t(str, strA, j4, j5, Integer.valueOf(kbtVar.e), Long.valueOf(jContentLength), Long.valueOf(j), null, null, n6tVar.c.f("x-emb-trace-id"), 384);
    }

    public static kbt h(pbt pbtVar, kbt kbtVar, n6t n6tVar) {
        vkf vkfVar = kbtVar.g;
        lb1 lb1VarL = vkfVar.l();
        lb1VarL.o("Content-Encoding");
        lb1VarL.o("Content-Length");
        vkf vkfVarK = lb1VarL.k();
        String strF = vkfVar.f("Content-Type");
        if (strF == null) {
            strF = null;
        }
        z1s z1sVar = new z1s(strF, -1L, new j1s(new rgf(pbtVar.source())), (byte) 0);
        jbt jbtVarC = kbtVar.c();
        jbtVarC.a = n6tVar;
        jbtVarC.f = vkfVarK.l();
        jbtVarC.g = z1sVar;
        return jbtVarC.a();
    }

    public static HashMap k(TreeMap treeMap) {
        HashMap map = new HashMap();
        for (Map.Entry entry : treeMap.entrySet()) {
            String str = (String) entry.getKey();
            List list = (List) entry.getValue();
            StringBuilder sb = new StringBuilder();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                sb.append((String) it.next());
            }
            map.put(str, sb.toString());
        }
        return map;
    }

    public final Long i(kbt kbtVar) {
        if (((zs5) this.f).q.a.getEnabledFeatures().isOkHttpResponseBodySizeCaptureEnabled()) {
            String strF = kbtVar.g.f("Content-Type");
            if (strF == null) {
                strF = null;
            }
            if (strF == null || !c.t(strF, "text/event-stream", false)) {
                try {
                    pbt pbtVar = kbtVar.h;
                    if (pbtVar != null) {
                        ym3 ym3VarSource = pbtVar.source();
                        ym3VarSource.request(Long.MAX_VALUE);
                        return Long.valueOf(ym3VarSource.getBuffer().c);
                    }
                } catch (Exception unused) {
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:41:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b7 A[SYNTHETIC] */
    public final ftg j(n6t n6tVar, kbt kbtVar) throws EOFException {
        HashMap map;
        HashMap mapK;
        String strG;
        byte[] bArrM;
        StringBuilder sb;
        HashMap map2;
        String str;
        byte[] bArrQ;
        pbt pbtVar;
        xxg xxgVar = this.e;
        int i = 0;
        try {
            HashMap mapK2 = k(kbtVar.g.n());
            try {
                mapK = k(n6tVar.c.n());
                try {
                    strG = n6tVar.a.g();
                    try {
                        try {
                            t6t t6tVar = n6tVar.b().b().d;
                            if (t6tVar != null) {
                                fm3 fm3Var = new fm3();
                                t6tVar.writeTo(fm3Var);
                                bArrM = fm3Var.m(fm3Var.c);
                            } else {
                                bArrM = null;
                            }
                        } catch (IOException e) {
                            ((zxg) xxgVar).c(qwg.d, e);
                        }
                        try {
                            if (!q4g.a(kbtVar) || (pbtVar = kbtVar.h) == null) {
                                bArrQ = null;
                                str = null;
                            } else {
                                ym3 ym3VarSource = pbtVar.source();
                                ym3VarSource.request(2147483647L);
                                bArrQ = ym3VarSource.getBuffer().z().q();
                                str = null;
                            }
                            map2 = mapK2;
                        } catch (Exception e2) {
                            e = e2;
                            map = mapK2;
                            i = 4;
                            sb = new StringBuilder();
                            while (i < 5) {
                                sb.append("'");
                                sb.append(k[i]);
                                sb.append("'");
                                if (i != 4) {
                                    sb.append(", ");
                                }
                                i++;
                            }
                            String strO = rr4.o("There were errors in capturing the following part(s) of the network call: %s", sb);
                            ((zxg) xxgVar).c(qwg.d, new RuntimeException("Failure during the building of NetworkCaptureData. ".concat(strO), e));
                            map2 = map;
                            str = strO;
                            bArrQ = null;
                        }
                    } catch (Exception e3) {
                        e = e3;
                        i = 3;
                        map = mapK2;
                        bArrM = null;
                        sb = new StringBuilder();
                        while (i < 5) {
                            sb.append("'");
                            sb.append(k[i]);
                            sb.append("'");
                            if (i != 4) {
                                sb.append(", ");
                            }
                            i++;
                        }
                        String strO2 = rr4.o("There were errors in capturing the following part(s) of the network call: %s", sb);
                        ((zxg) xxgVar).c(qwg.d, new RuntimeException("Failure during the building of NetworkCaptureData. ".concat(strO2), e));
                        map2 = map;
                        str = strO2;
                        bArrQ = null;
                        return new ftg(mapK, strG, bArrM, map2, bArrQ, str);
                    }
                } catch (Exception e4) {
                    e = e4;
                    bArrM = null;
                    map = mapK2;
                    i = 2;
                    strG = null;
                }
            } catch (Exception e5) {
                e = e5;
                strG = null;
                bArrM = null;
                map = mapK2;
                i = 1;
                mapK = null;
            }
        } catch (Exception e6) {
            e = e6;
            map = null;
            mapK = null;
            strG = null;
            bArrM = null;
        }
        return new ftg(mapK, strG, bArrM, map2, bArrQ, str);
    }

    public final void l(x2o x2oVar, n1s n1sVar, String str, n6t n6tVar, Exception exc) {
        ConcurrentHashMap concurrentHashMap = this.j;
        try {
            int i = c3o.b;
            hym hymVar = iym.a;
            if (hymVar != null) {
                String str2 = x2oVar.a;
                long j = x2oVar.c;
                long jD = this.d.d();
                String canonicalName = exc.getClass().getCanonicalName();
                if (canonicalName == null) {
                    canonicalName = "Unknown";
                }
                String str3 = canonicalName;
                String message = exc.getMessage();
                if (message == null) {
                    message = "An error occurred during the execution of this network request";
                }
                n6tVar.getClass();
                hymVar.g(new c7t(str2, str, j, jD, null, null, null, str3, message, n6tVar.c.f("x-emb-trace-id"), 96));
            }
        } finally {
            concurrentHashMap.remove(n1sVar);
        }
    }
}

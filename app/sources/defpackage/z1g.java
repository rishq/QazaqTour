package defpackage;

import com.mapbox.common.HttpHeaders;
import java.io.IOException;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class z1g {
    public static final rjf[] a;
    public static final Map b;

    static {
        rjf rjfVar = new rjf(rjf.i, "");
        cs3 cs3Var = rjf.f;
        rjf rjfVar2 = new rjf(cs3Var, "GET");
        rjf rjfVar3 = new rjf(cs3Var, "POST");
        cs3 cs3Var2 = rjf.g;
        rjf rjfVar4 = new rjf(cs3Var2, "/");
        rjf rjfVar5 = new rjf(cs3Var2, "/index.html");
        cs3 cs3Var3 = rjf.h;
        rjf rjfVar6 = new rjf(cs3Var3, "http");
        rjf rjfVar7 = new rjf(cs3Var3, "https");
        cs3 cs3Var4 = rjf.e;
        rjf[] rjfVarArr = {rjfVar, rjfVar2, rjfVar3, rjfVar4, rjfVar5, rjfVar6, rjfVar7, new rjf(cs3Var4, "200"), new rjf(cs3Var4, "204"), new rjf(cs3Var4, "206"), new rjf(cs3Var4, "304"), new rjf(cs3Var4, "400"), new rjf(cs3Var4, "404"), new rjf(cs3Var4, "500"), new rjf("accept-charset", ""), new rjf("accept-encoding", "gzip, deflate"), new rjf("accept-language", ""), new rjf("accept-ranges", ""), new rjf(HttpHeaders.ACCEPT, ""), new rjf("access-control-allow-origin", ""), new rjf(HttpHeaders.AGE, ""), new rjf("allow", ""), new rjf("authorization", ""), new rjf(HttpHeaders.CACHE_CONTROL, ""), new rjf("content-disposition", ""), new rjf(HttpHeaders.CONTENT_ENCODING, ""), new rjf("content-language", ""), new rjf(HttpHeaders.CONTENT_LENGTH, ""), new rjf("content-location", ""), new rjf("content-range", ""), new rjf(HttpHeaders.CONTENT_TYPE, ""), new rjf("cookie", ""), new rjf(HttpHeaders.DATE, ""), new rjf(HttpHeaders.ETAG, ""), new rjf("expect", ""), new rjf("expires", ""), new rjf("from", ""), new rjf("host", ""), new rjf("if-match", ""), new rjf("if-modified-since", ""), new rjf(HttpHeaders.IF_NONE_MATCH, ""), new rjf("if-range", ""), new rjf("if-unmodified-since", ""), new rjf(HttpHeaders.LAST_MODIFIED, ""), new rjf("link", ""), new rjf("location", ""), new rjf("max-forwards", ""), new rjf("proxy-authenticate", ""), new rjf("proxy-authorization", ""), new rjf("range", ""), new rjf("referer", ""), new rjf("refresh", ""), new rjf(HttpHeaders.RETRY_AFTER, ""), new rjf("server", ""), new rjf("set-cookie", ""), new rjf("strict-transport-security", ""), new rjf("transfer-encoding", ""), new rjf(HttpHeaders.USER_AGENT, ""), new rjf("vary", ""), new rjf("via", ""), new rjf("www-authenticate", "")};
        a = rjfVarArr;
        LinkedHashMap linkedHashMap = new LinkedHashMap(61);
        for (int i = 0; i < 61; i++) {
            if (!linkedHashMap.containsKey(rjfVarArr[i].a)) {
                linkedHashMap.put(rjfVarArr[i].a, Integer.valueOf(i));
            }
        }
        Map mapUnmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        mapUnmodifiableMap.getClass();
        b = mapUnmodifiableMap;
    }

    public static void a(cs3 cs3Var) throws IOException {
        cs3Var.getClass();
        int iD = cs3Var.d();
        for (int i = 0; i < iD; i++) {
            byte bI = cs3Var.i(i);
            if (65 <= bI && bI < 91) {
                k530.n("PROTOCOL_ERROR response malformed: mixed case name: ".concat(cs3Var.r()));
                return;
            }
        }
    }
}

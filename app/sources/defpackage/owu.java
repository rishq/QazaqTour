package defpackage;

import io.netty.handler.codec.rtsp.RtspHeaders;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class owu extends axu {
    public final /* synthetic */ byte c;
    public final LinkedHashMap d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public owu(Long l, Long l2, String str, String str2, String str3, String str4, Integer num, String str5, Map map, Integer num2, String str6, Integer num3, Map map2, Integer num4, Integer num5, Long l3, String str7, String str8, String str9) {
        super(u4a.d);
        this.c = (byte) 4;
        str3.getClass();
        this.d = chj.U(sjk.e(new Pair("duration", String.valueOf(l)), new Pair("end-time", String.valueOf(l2)), new Pair("http.request.method", str), new Pair("url.full", str2), new Pair("network-id", str3), new Pair("request-body", str4), new Pair("http.request.body.size", String.valueOf(num)), new Pair("request-query", str5), new Pair("http.request.header", String.valueOf(map)), new Pair("request-size", String.valueOf(num2)), new Pair("response-body", str6), new Pair("http.response.body.size", String.valueOf(num3)), new Pair("http.response.header", String.valueOf(map2)), new Pair("response-size", String.valueOf(num4)), new Pair("http.response.status_code", String.valueOf(num5)), new Pair("start-time", String.valueOf(l3)), new Pair(RtspHeaders.Values.URL, str7), new Pair("exception.message", str8), new Pair("encrypted-payload", str9)));
    }

    @Override // defpackage.axu
    public final Map b() {
        byte b = this.c;
        return this.d;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public owu(String str, String str2, String str3) {
        super(a5a.c, "ui-tap");
        this.c = (byte) 6;
        str2.getClass();
        this.d = chj.U(sjk.e(new Pair("view.name", str), new Pair("tap.type", str2), new Pair("tap.coords", str3)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public owu(String str, String str2, Integer num, Long l, Integer num2, Long l2, Integer num3, Long l3, String str3, String str4, Integer num4, Integer num5, String str5) {
        super(p4a.d);
        this.c = (byte) 1;
        this.d = chj.U(sjk.e(new Pair("aei_session_part_id", str), new Pair("aei_user_session_id", str5), new Pair("emb.session_part_id", ""), new Pair("emb.user_session_id", ""), new Pair("session_id_error", str2), new Pair("process_importance", String.valueOf(num)), new Pair("pss", String.valueOf(l)), new Pair("reason", String.valueOf(num2)), new Pair("rss", String.valueOf(l2)), new Pair("exit_status", String.valueOf(num3)), new Pair("timestamp", String.valueOf(l3)), new Pair("description", str3), new Pair("trace_status", str4), new Pair("emb.android.crash_number", String.valueOf(num4)), new Pair("emb.android.aei_crash_number", String.valueOf(num5))));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public owu(pfy pfyVar, byte b) {
        super(o4a.d);
        this.c = b;
        switch (b) {
            case 3:
                super(n4a.d);
                this.d = pfyVar.b();
                break;
            default:
                this.d = pfyVar.b();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public owu(String str, boolean z) {
        super(b5a.c, "screen-view");
        this.c = (byte) 7;
        LinkedHashMap linkedHashMapF = sjk.f(new Pair("view.name", str));
        if (z) {
            linkedHashMapF.put("emb.manual_instrumentation", "true");
        }
        this.d = linkedHashMapF;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public owu(String str) {
        super(v4a.d, "network-status");
        this.c = (byte) 5;
        str.getClass();
        this.d = chj.U(rjk.b(new Pair("network", str)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public owu(String str, String str2, pfy pfyVar, ajv ajvVar) {
        super(new c4a(str, str2, ajvVar));
        this.c = (byte) 2;
        str.getClass();
        str2.getClass();
        ajvVar.getClass();
        this.d = pfyVar.b();
    }
}

package defpackage;

import io.ktor.sse.ServerSentEventKt;
import java.net.URL;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class hym extends e98 implements ssv {
    public static final Regex l = new Regex("[0-9a-f]{2}-[0-9a-f]{32}-([0-9a-f]{16})-[0-9a-f]{2}");
    public final ConcurrentHashMap i;
    public final u6a j;
    public final z4g k;

    public hym(qtg qtgVar) {
        super(qtgVar, s2l.o, "network_request_data_source");
        this.i = new ConcurrentHashMap();
        this.j = (u6a) ((zs5) qtgVar.a).q.e.getValue();
        this.k = qtgVar.u;
    }

    public static String h(String str, String str2) {
        String path;
        try {
            path = new URL(q0n.c(str2)).getPath();
        } catch (Exception unused) {
            path = "";
        }
        return d6e.o(str, ServerSentEventKt.SPACE, path);
    }

    @Override // defpackage.ssv
    public final void d() {
        oz4.z(this.i.values(), new i1m((byte) 22));
    }

    public final void g(c7t c7tVar) {
        String str = c7tVar.a;
        Integer num = c7tVar.e;
        gym gymVar = (gym) this.i.remove(str);
        if (gymVar == null) {
            return;
        }
        String str2 = gymVar.b;
        String str3 = c7tVar.b;
        str2.getClass();
        str3.getClass();
        z4g z4gVar = this.k;
        z4gVar.getClass();
        Iterator it = z4gVar.b.iterator();
        while (true) {
            if (!it.hasNext()) {
                sfy sfyVar = gymVar.a;
                gta gtaVar = (num == null || num.intValue() <= 0 || num.intValue() >= 400) ? gta.c : null;
                bqj bqjVar = new bqj();
                bqjVar.put("url.full", q0n.c(str3));
                String strL = num != null ? a3j.L(num.intValue()) : null;
                if (strL != null) {
                    bqjVar.put("http.response.status_code", strL);
                }
                Long l2 = c7tVar.f;
                String strValueOf = l2 != null ? String.valueOf(l2.longValue()) : null;
                if (strValueOf != null) {
                    bqjVar.put("http.request.body.size", strValueOf);
                }
                Long l3 = c7tVar.g;
                String strValueOf2 = l3 != null ? String.valueOf(l3.longValue()) : null;
                if (strValueOf2 != null) {
                    bqjVar.put("http.response.body.size", strValueOf2);
                }
                String str4 = c7tVar.h;
                if (str4 != null) {
                    bqjVar.put("error.type", str4);
                }
                String str5 = c7tVar.i;
                if (str5 != null) {
                    bqjVar.put("exception.message", str5);
                }
                bqjVar.put("user_agent.name", "okhttp");
                bqjVar.put("user_agent.version", "4.12.0");
                String strB = q0n.b(c7tVar.j);
                if (strB != null) {
                    bqjVar.put("emb.trace_id", strB);
                }
                for (Map.Entry entry : (cqj) bqjVar.b().entrySet()) {
                    sfyVar.a((String) entry.getKey(), (String) entry.getValue());
                }
                sfyVar.b(gtaVar, Long.valueOf(c7tVar.d));
                return;
            }
            fbu.u(it.next());
            try {
                throw null;
            } catch (Exception e) {
                if (z4gVar.c.compareAndSet(false, true)) {
                    ((zxg) z4gVar.a).c(swg.d, e);
                }
            }
        }
    }

    public final void i(w4g w4gVar) {
        String strA;
        String str = (String) w4gVar.d;
        String str2 = (String) w4gVar.c;
        str.getClass();
        str2.getClass();
        z4g z4gVar = this.k;
        z4gVar.getClass();
        Iterator it = z4gVar.b.iterator();
        while (it.hasNext()) {
            fbu.u(it.next());
            try {
                throw null;
            } catch (Exception e) {
                if (z4gVar.c.compareAndSet(false, true)) {
                    ((zxg) z4gVar.a).c(swg.d, e);
                }
            }
        }
        if (((zs5) this.f).q.d(str2) && (strA = q0n.a(q0n.c(str2))) != null) {
            e(new eym(this, strA, (byte) 1), new fym(this, (byte) 1), new voi(this, w4gVar, str2, str));
        }
    }
}

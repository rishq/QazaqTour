package defpackage;

import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import io.netty.handler.codec.http.HttpHeaders;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import okhttp3.OkHttpClient;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class f3o {
    public final xvh a;
    public final t7a b;
    public final mq50 c;
    public String d;

    public f3o(xvh xvhVar, t7a t7aVar, mq50 mq50Var) {
        xvhVar.getClass();
        t7aVar.getClass();
        this.a = xvhVar;
        this.b = t7aVar;
        this.c = mq50Var;
    }

    public final gr5 a() throws IOException {
        ym3 ym3VarSource;
        mq50 mq50Var = this.c;
        String str = (String) mq50Var.e;
        LinkedHashMap linkedHashMapF = sjk.f(new Pair("Accept", HttpHeaders.Values.APPLICATION_JSON), new Pair("User-Agent", "Embrace/a/9.2.0"), new Pair("Content-Type", HttpHeaders.Values.APPLICATION_JSON), new Pair("X-EM-AID", (String) mq50Var.d), new Pair("X-EM-DID", (String) mq50Var.c), new Pair("Accept-Encoding", "gzip"));
        String str2 = this.d;
        if (str2 != null) {
            linkedHashMapF.put(HttpHeaders.Names.IF_NONE_MATCH, str2);
        }
        m6t m6tVar = new m6t();
        m6tVar.h(str);
        for (Map.Entry entry : linkedHashMapF.entrySet()) {
            m6tVar.e((String) entry.getKey(), (String) entry.getValue());
        }
        kbt kbtVarExecute = FirebasePerfOkHttpClient.execute(((OkHttpClient) this.a.getValue()).newCall(m6tVar.b()));
        try {
            String strF = kbtVarExecute.g.f(com.mapbox.common.HttpHeaders.ETAG);
            mys mysVar = null;
            if (strF == null) {
                strF = null;
            }
            if (strF != null) {
                this.d = strF;
            }
            if (!kbtVarExecute.b()) {
                kbtVarExecute.close();
                return null;
            }
            pbt pbtVar = kbtVarExecute.h;
            if (pbtVar != null && (ym3VarSource = pbtVar.source()) != null) {
                try {
                    cm3 cm3Var = new cm3(new j1s(new rgf(ym3VarSource)), (byte) 1);
                    try {
                        mysVar = (mys) this.b.a(cm3Var, mys.Companion.serializer());
                        cm3Var.close();
                        ym3VarSource.close();
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            vbh.o(cm3Var, th);
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        vbh.o(ym3VarSource, th3);
                        throw th4;
                    }
                }
            }
            gr5 gr5Var = new gr5(mysVar, this.d);
            kbtVarExecute.close();
            return gr5Var;
        } catch (Throwable th5) {
            try {
                throw th5;
            } catch (Throwable th6) {
                vbh.o(kbtVarExecute, th5);
                throw th6;
            }
        }
    }
}

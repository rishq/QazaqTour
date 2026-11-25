package defpackage;

import ch.qos.logback.core.joran.action.Action;
import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import io.netty.handler.codec.http.HttpHeaders;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.regex.Pattern;
import java.util.zip.GZIPInputStream;
import kotlin.Pair;
import kotlin.ranges.IntRange;
import okhttp3.OkHttpClient;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class h3o {
    public static final usk f;
    public final xvh a;
    public final String b;
    public final v2y c;
    public final String d;
    public final xxg e;

    static {
        Pattern pattern = usk.e;
        f = eo1.s(HttpHeaders.Values.APPLICATION_JSON);
    }

    public h3o(xvh xvhVar, String str, v2y v2yVar, String str2, xxg xxgVar) {
        this.a = xvhVar;
        this.b = str;
        this.c = v2yVar;
        this.d = str2;
        this.e = xxgVar;
    }

    public final i0b a(lju ljuVar, vsx vsxVar, String str) throws IOException {
        n6t n6tVarB;
        kbt kbtVarExecute;
        vsxVar.getClass();
        str.getClass();
        boolean z = vsxVar.getEndpoint() == lba.ATTACHMENTS;
        String strL = rr4.l(this.b, vsxVar.getEndpoint().getPath());
        String str2 = (String) this.c.getValue();
        String str3 = z ? null : "gzip";
        String str4 = z ? HttpHeaders.Values.MULTIPART_FORM_DATA : HttpHeaders.Values.APPLICATION_JSON;
        String str5 = this.d;
        if (z) {
            GZIPInputStream gZIPInputStream = new GZIPInputStream((BufferedInputStream) ljuVar.c);
            try {
                Pair pairJ = iym.J(gZIPInputStream);
                tuc tucVar = new tuc(0);
                tucVar.R(zfl.f);
                tucVar.t("app_id", str5);
                tucVar.t("attachment_id", (String) pairJ.c);
                ((ArrayList) tucVar.d).add(x9j.z(Action.FILE_ATTRIBUTE, Action.FILE_ATTRIBUTE, s6t.c(t6t.Companion, (byte[]) pairJ.b, null, 0, 7)));
                m6t m6tVar = new m6t();
                m6tVar.h(strL);
                m6tVar.f("POST", tucVar.w());
                n6tVarB = m6tVar.b();
                gZIPInputStream.close();
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    vbh.o(gZIPInputStream, th);
                    throw th2;
                }
            }
        } else {
            m6t m6tVar2 = new m6t();
            m6tVar2.h(strL);
            LinkedHashMap linkedHashMapF = sjk.f(new Pair("Accept", HttpHeaders.Values.APPLICATION_JSON), new Pair("User-Agent", "Embrace/a/9.2.0"), new Pair("Content-Type", str4));
            if (str3 != null) {
                linkedHashMapF.put("Content-Encoding", str3);
            }
            linkedHashMapF.put("X-EM-AID", str5);
            if (str2 != null) {
                linkedHashMapF.put("X-EM-DID", str2);
            }
            m6tVar2.c = vbh.X(sjk.i(linkedHashMapF, new Pair("X-EM-PAYLOAD-TYPES", str))).l();
            m6tVar2.f("POST", new g3o(ljuVar));
            n6tVarB = m6tVar2.b();
        }
        try {
            kbtVarExecute = FirebasePerfOkHttpClient.execute(((OkHttpClient) this.a.getValue()).newCall(n6tVarB));
            th = null;
        } catch (Throwable th3) {
            th = th3;
            if (!(th instanceof IOException)) {
                ((zxg) this.e).c(dxg.d, th);
            }
            kbtVarExecute = null;
        }
        try {
            IntRange intRange = i0b.b;
            i0b i0bVarE = p9q.E(vsxVar.getEndpoint(), kbtVarExecute != null ? Integer.valueOf(kbtVarExecute.e) : null, new qyn(kbtVarExecute, (byte) 2), th);
            vbh.o(kbtVarExecute, null);
            return i0bVarE;
        } catch (Throwable th4) {
            try {
                throw th4;
            } catch (Throwable th5) {
                vbh.o(kbtVarExecute, th4);
                throw th5;
            }
        }
    }
}

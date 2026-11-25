package defpackage;

import com.github.scribejava.core.exceptions.OAuthException;
import com.github.scribejava.core.exceptions.OAuthParametersMissingException;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import io.ktor.http.auth.HttpAuthHeader;
import java.io.Closeable;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.net.UnknownHostException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.TreeMap;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class dfn implements Closeable {
    public final String b;
    public final String c;
    public final p740 d = new p740(new vo5());
    public final kr2 e;

    public dfn(kr2 kr2Var, String str, String str2) {
        this.b = str;
        this.c = str2;
        this.e = kr2Var;
    }

    public final void a(sb60 sb60Var, String str) {
        new Random();
        sb60Var.d(HttpAuthHeader.Parameters.OAuthTimestamp, String.valueOf(Long.valueOf(System.currentTimeMillis() / 1000)));
        HashMap map = (HashMap) sb60Var.h;
        sb60Var.d(HttpAuthHeader.Parameters.OAuthNonce, String.valueOf((System.currentTimeMillis() / 1000) + ((long) new Random().nextInt())));
        sb60Var.d(HttpAuthHeader.Parameters.OAuthConsumerKey, this.b);
        sb60Var.d(HttpAuthHeader.Parameters.OAuthSignatureMethod, "HMAC-SHA1");
        sb60Var.d(HttpAuthHeader.Parameters.OAuthVersion, "1.0");
        String str2 = (String) sb60Var.c;
        if (map.size() <= 0) {
            throw new OAuthParametersMissingException(sb60Var);
        }
        String strB = qfn.b(((ye20) sb60Var.d).name());
        String strSubstring = "";
        String strB2 = qfn.b((str2.startsWith("http://") && (str2.endsWith(":80") || str2.contains(":80/"))) ? str2.replaceAll("\\?.*", "").replaceAll(":80", "") : (str2.startsWith("https://") && (str2.endsWith(":443") || str2.contains(":443/"))) ? str2.replaceAll("\\?.*", "").replaceAll(":443", "") : str2.replaceAll("\\?.*", ""));
        ArrayList arrayList = new ArrayList();
        try {
            ArrayList arrayList2 = new ArrayList();
            String query = new URL(str2).getQuery();
            if (query != null && !query.isEmpty()) {
                String[] strArrSplit = query.split("&");
                int length = strArrSplit.length;
                char c = 0;
                int i = 0;
                while (i < length) {
                    String[] strArrSplit2 = strArrSplit[i].split("=");
                    HashMap map2 = map;
                    arrayList2.add(new s2p(qfn.a(strArrSplit2[c]), strArrSplit2.length > 1 ? qfn.a(strArrSplit2[1]) : ""));
                    i++;
                    map = map2;
                    c = 0;
                }
            }
            HashMap map3 = map;
            arrayList2.addAll(((jkh) sb60Var.e).a);
            arrayList.addAll(arrayList2);
            arrayList.addAll(((jkh) sb60Var.f).a);
            ArrayList arrayList3 = new ArrayList();
            if (!map3.isEmpty()) {
                for (Map.Entry entry : map3.entrySet()) {
                    arrayList3.add(new s2p((String) entry.getKey(), (String) entry.getValue()));
                }
            }
            arrayList.addAll(arrayList3);
            ArrayList<s2p> arrayList4 = new ArrayList(arrayList);
            Collections.sort(arrayList4);
            if (!arrayList4.isEmpty()) {
                StringBuilder sb = new StringBuilder();
                for (s2p s2pVar : arrayList4) {
                    sb.append("&");
                    sb.append(qfn.b(s2pVar.b).concat("=").concat(qfn.b(s2pVar.c)));
                }
                strSubstring = sb.substring(1);
            }
            String str3 = strB + "&" + strB2 + "&" + qfn.b(strSubstring);
            rfn rfnVar = new rfn();
            rfnVar.a = this.c;
            rfnVar.b = str;
            StringBuilder sb2 = new StringBuilder();
            String str4 = rfnVar.a;
            if (str4 != null) {
                sb2.append(rfn.a(str4));
            }
            sb2.append('&');
            String str5 = rfnVar.b;
            if (str5 != null) {
                sb2.append(rfn.a(str5));
            }
            String string = sb2.toString();
            Charset charset = StandardCharsets.UTF_8;
            SecretKeySpec secretKeySpec = new SecretKeySpec(string.getBytes(charset), "HmacSHA1");
            Mac mac = Mac.getInstance("HmacSHA1");
            mac.init(secretKeySpec);
            String strEncodeToString = Base64.getEncoder().encodeToString(mac.doFinal(str3.getBytes(charset)));
            strEncodeToString.getClass();
            sb60Var.d(HttpAuthHeader.Parameters.OAuthSignature, strEncodeToString);
        } catch (MalformedURLException e) {
            throw new OAuthException("Malformed URL", e);
        }
    }

    public final void b(sb60 sb60Var) {
        HashMap map = (HashMap) sb60Var.h;
        jfn jfnVar = jfn.HEADER;
        int i = cfn.a[jfnVar.ordinal()];
        if (i != 1) {
            if (i != 2) {
                lr6.l("Unknown new Signature Type '", jfnVar, "'.");
                return;
            }
            for (Map.Entry entry : map.entrySet()) {
                ((jkh) sb60Var.e).a.add(new s2p((String) entry.getKey(), (String) entry.getValue()));
            }
            return;
        }
        if (map.size() <= 0) {
            throw new OAuthParametersMissingException(sb60Var);
        }
        StringBuilder sb = new StringBuilder("OAuth ");
        for (Map.Entry entry2 : map.entrySet()) {
            if (sb.length() > 6) {
                sb.append(", ");
            }
            sb.append((String) entry2.getKey());
            sb.append("=\"");
            sb.append(qfn.b((String) entry2.getValue()));
            sb.append('\"');
        }
        ((TreeMap) sb60Var.g).put("Authorization", sb.toString());
    }

    public final mbt c(sb60 sb60Var) {
        TreeMap treeMap = (TreeMap) sb60Var.g;
        ye20 ye20Var = (ye20) sb60Var.d;
        String strA = ((jkh) sb60Var.e).a((String) sb60Var.c);
        try {
            byte[] bytes = ((jkh) sb60Var.f).b().getBytes(Charset.defaultCharset().name());
            u4h u4hVar = u4h.BYTE_ARRAY;
            this.d.getClass();
            HttpURLConnection httpURLConnection = (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(new URL(strA).openConnection()));
            httpURLConnection.setInstanceFollowRedirects(true);
            httpURLConnection.setRequestMethod(ye20Var.name());
            for (Map.Entry entry : treeMap.entrySet()) {
                httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
            }
            if (ye20Var.isPermitBody()) {
                u4hVar.a(httpURLConnection, bytes, ye20Var.isRequiresBody());
            }
            try {
                httpURLConnection.connect();
                int responseCode = httpURLConnection.getResponseCode();
                return new mbt(responseCode, httpURLConnection.getResponseMessage(), p740.c(httpURLConnection), (responseCode < 200 || responseCode >= 400) ? httpURLConnection.getErrorStream() : httpURLConnection.getInputStream(), new Closeable[0]);
            } catch (UnknownHostException e) {
                throw new OAuthException("The IP address of a host could not be determined.", e);
            }
        } catch (UnsupportedEncodingException e2) {
            throw new OAuthException("Unsupported Charset: " + Charset.defaultCharset().name(), e2);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.d.getClass();
    }

    public final efn e(hfn hfnVar, String str) {
        sb60 sb60Var = new sb60(ye20.GET, this.e.b);
        sb60Var.d(HttpAuthHeader.Parameters.OAuthToken, hfnVar.b);
        sb60Var.d(HttpAuthHeader.Parameters.OAuthVerifier, str);
        a(sb60Var, hfnVar.c);
        b(sb60Var);
        mbt mbtVarC = c(sb60Var);
        try {
            int i = gfn.d;
            gfn gfnVar = ffn.a;
            gfnVar.getClass();
            String strA = mbtVarC.a();
            String str2 = "Response body is incorrect. Can't extract a token from an empty string";
            if (scj.B(strA)) {
                efn efnVar = (efn) gfnVar.a(gfn.b(strA, gfn.b), gfn.b(strA, gfn.c), strA);
                mbtVarC.close();
                return efnVar;
            }
            if (!scj.B("Response body is incorrect. Can't extract a token from an empty string")) {
                str2 = "Received an invalid parameter";
            }
            throw new IllegalArgumentException(str2);
        } catch (Throwable th) {
            try {
                mbtVarC.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }
}

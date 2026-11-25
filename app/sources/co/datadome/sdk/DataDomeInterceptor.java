package co.datadome.sdk;

import android.app.Application;
import android.content.Context;
import android.util.Log;
import defpackage.cm3;
import defpackage.fm3;
import defpackage.iyi;
import defpackage.j1s;
import defpackage.kbt;
import defpackage.lb1;
import defpackage.m6t;
import defpackage.mvg;
import defpackage.n1s;
import defpackage.n5g;
import defpackage.n6t;
import defpackage.nvg;
import defpackage.pbt;
import defpackage.qi30;
import defpackage.rgf;
import defpackage.rj30;
import defpackage.t3o;
import defpackage.ul6;
import defpackage.usk;
import defpackage.vkf;
import defpackage.vl6;
import defpackage.w1s;
import io.netty.handler.codec.http.HttpHeaders;
import java.io.EOFException;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.List;
import org.brotli.dec.BrotliInputStream;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class DataDomeInterceptor implements nvg {
    public static DataDomeSDK.Builder b;
    public static final Charset c = Charset.forName("UTF-8");
    public static vl6 d;
    public final Application a;

    @Deprecated
    public DataDomeInterceptor(Application application, DataDomeSDKListener dataDomeSDKListener, String str, String str2, Boolean bool) {
        if (b == null) {
            b = DataDomeSDK.with(application, str, str2).bypassAcceptHeader(bool).listener(dataDomeSDKListener);
        }
        this.a = application;
    }

    public Context getContext() {
        return this.a;
    }

    public vl6 getDataDomeCookieJar(vl6 vl6Var) {
        d = vl6Var;
        return new b(vl6Var, b);
    }

    public DataDomeSDK.Builder getDataDomeSDK() {
        return b;
    }

    @Override // defpackage.nvg
    public kbt intercept(mvg mvgVar) throws EOFException {
        n6t n6tVar = ((w1s) mvgVar).e;
        n6tVar.getClass();
        n5g n5gVar = n6tVar.a;
        vkf vkfVar = n6tVar.c;
        List listQ = vkfVar.q(HttpHeaders.Names.COOKIE);
        m6t m6tVarB = n6tVar.b();
        lb1 lb1Var = new lb1((byte) 4);
        int size = vkfVar.size();
        for (int i = 0; i < size; i++) {
            lb1Var.f(vkfVar.k(i), vkfVar.p(i));
        }
        lb1Var.o(HttpHeaders.Names.COOKIE);
        String strA = DataDomeUtils.a(b.getCookie(), listQ);
        if (!strA.equals("datadome=")) {
            lb1Var.h(HttpHeaders.Names.COOKIE, strA);
        }
        vkf vkfVarK = lb1Var.k();
        m6tVarB.c = vkfVarK.l();
        rj30.a("Request cookie: " + vkfVarK.f("cookie") + "\nFor request " + n5gVar);
        w1s w1sVar = (w1s) mvgVar;
        kbt kbtVarB = w1sVar.b(m6tVarB.b());
        n6t n6tVar2 = kbtVarB.b;
        vkf vkfVar2 = kbtVarB.g;
        if (!vkfVar2.q(HttpHeaders.Names.SET_COOKIE).isEmpty()) {
            List<String> listQ2 = vkfVar2.q(HttpHeaders.Names.SET_COOKIE);
            if (!listQ2.isEmpty()) {
                for (String str : listQ2) {
                    if (DataDomeUtils.isValidCookie(str).booleanValue()) {
                        b.setCookie(str);
                        iyi.l(n5gVar.i, str);
                        rj30.a("Response set-cookie: " + str + "\nFor request " + n6tVar2.a);
                        break;
                    }
                }
            }
        }
        n1s n1sVar = w1sVar.a;
        n1s n1sVar2 = new n1s(n1sVar.b, n1sVar.c, n1sVar.d);
        pbt pbtVar = kbtVarB.h;
        if (pbtVar == null) {
            return kbtVarB;
        }
        boolean z = (DataDomeUtils.isNullOrEmpty(vkfVar2.f("X-DD-B")).booleanValue() && DataDomeUtils.isNullOrEmpty(vkfVar2.f("X-SF-CC-X-dd-b")).booleanValue()) ? false : true;
        n6tVar2.getClass();
        n5g n5gVar2 = n6tVar2.a;
        String strF = n6tVar2.c.f("User-Agent");
        HashMap map = new HashMap();
        for (String str2 : vkfVar2.names()) {
            String strF2 = vkfVar2.f(str2);
            if (strF2 != null) {
                map.put(str2, strF2);
            }
        }
        b.getClass();
        if (d.c(kbtVarB).booleanValue()) {
            vl6 vl6Var = d;
            if (vl6Var == null) {
                Log.e("DataDome", "Implement the \"CookieJar\" interface to handle SFCC cookies, otherwise DataDome might not work correctly.\n Refer to https://docs.datadome.co/docs/sdk-android#cookiejar-interface-implementation.");
            } else {
                for (ul6 ul6Var : vl6Var.k(n5gVar2)) {
                    if (ul6Var.a().equalsIgnoreCase("dwsid")) {
                        map.put(ul6Var.a(), ul6Var.b());
                    }
                }
            }
        }
        if (z) {
            if (!qi30.a()) {
                Log.i("DataDome", "Blocked response while app in background, skipping challenge, returning response.");
                return kbtVarB;
            }
            fm3 fm3Var = new fm3();
            while (pbtVar.source().read(fm3Var, 8192L) != -1) {
            }
            fm3 fm3VarC = fm3Var.c();
            String strF3 = vkfVar2.f("Content-Encoding");
            if (strF3 != null) {
                if (strF3.equalsIgnoreCase("gzip")) {
                    rgf rgfVar = new rgf(fm3VarC.c());
                    try {
                        fm3 fm3Var2 = new fm3();
                        fm3Var2.f1(rgfVar);
                        fm3VarC = fm3Var2.c();
                        rgfVar.close();
                    } catch (Throwable th) {
                        try {
                            rgfVar.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                } else if (strF3.equalsIgnoreCase("br")) {
                    j1s j1sVar = new j1s(t3o.b(new BrotliInputStream(new cm3(fm3VarC.c(), (byte) 0))));
                    try {
                        fm3 fm3Var3 = new fm3();
                        fm3Var3.f1(j1sVar);
                        fm3VarC = fm3Var3.c();
                        j1sVar.close();
                    } catch (Throwable th3) {
                        try {
                            j1sVar.close();
                        } catch (Throwable th4) {
                            th3.addSuppressed(th4);
                        }
                        throw th3;
                    }
                }
            }
            usk uskVarContentType = pbtVar.contentType();
            Charset charset = c;
            Charset charsetA = uskVarContentType != null ? uskVarContentType.a(charset) : charset;
            if (charsetA != null) {
                charset = charsetA;
            }
            if (charset != null) {
                String strR = fm3VarC.r(fm3VarC.c, charset);
                DataDomeSDK.Builder builderAgent = b.agent(strF);
                builderAgent.j = n5gVar2.i;
                return builderAgent.process(kbtVarB, map, strR, n1sVar2);
            }
            kbtVarB.close();
        }
        DataDomeSDK.Builder builderAgent2 = b.agent(strF);
        builderAgent2.j = n5gVar2.i;
        return builderAgent2.process(kbtVarB, map, "", n1sVar2);
    }

    @Deprecated
    public DataDomeInterceptor(Application application, DataDomeSDKListener dataDomeSDKListener, String str, String str2) {
        if (b == null) {
            b = DataDomeSDK.with(application, str, str2).listener(dataDomeSDKListener);
        }
        this.a = application;
    }

    public DataDomeInterceptor(Application application, DataDomeSDK.Builder builder) {
        b = builder;
        this.a = application;
    }
}

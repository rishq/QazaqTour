package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.net.TrafficStats;
import android.net.Uri;
import android.os.Looper;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Toolbar;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.net.SyslogConstants;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import com.google.android.gms.ads.internal.overlay.zzc;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.google.android.gms.internal.ads.zzaud;
import com.google.android.gms.internal.ads.zzazt;
import com.google.android.gms.internal.ads.zzazw;
import io.embrace.android.embracesdk.internal.instrumentation.bytecode.WebViewClientBytecodeEntrypoint;
import io.netty.handler.codec.http.HttpHeaders;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class wt40 extends WebViewClient implements pq30, o450 {
    public static final /* synthetic */ int I = 0;
    public pa50 A;
    public boolean B;
    public boolean C;
    public int D;
    public boolean E;
    public final cg50 G;
    public d3y H;
    public final pt40 b;
    public final i840 c;
    public pq30 f;
    public y070 g;
    public zt40 h;
    public au40 i;
    public xe40 j;
    public ye40 k;
    public o450 l;
    public boolean m;
    public boolean n;
    public boolean r;
    public boolean s;
    public boolean t;
    public boolean u;
    public vr30 v;
    public rk40 w;
    public v740 x;
    public do40 z;
    public final HashMap d = new HashMap();
    public final Object e = new Object();
    public int o = 0;
    public String p = "";
    public String q = "";
    public pk40 y = null;
    public final HashSet F = new HashSet(Arrays.asList(((String) qb40.d.c.a(xa40.r5)).split(",")));

    public wt40(pt40 pt40Var, i840 i840Var, boolean z, rk40 rk40Var, cg50 cg50Var) {
        this.c = i840Var;
        this.b = pt40Var;
        this.r = z;
        this.w = rk40Var;
        this.G = cg50Var;
    }

    public static final boolean G(boolean z, pt40 pt40Var) {
        st40 st40Var = pt40Var.b;
        return (!z || st40Var.Y().b() || st40Var.X().equals("interstitial_mb")) ? false : true;
    }

    public static WebResourceResponse n() {
        if (((Boolean) qb40.d.c.a(xa40.L0)).booleanValue()) {
            return new WebResourceResponse("", "", new ByteArrayInputStream(new byte[0]));
        }
        return null;
    }

    public static final boolean y(pt40 pt40Var) {
        fp50 fp50Var = pt40Var.b.k;
        return fp50Var != null && fp50Var.b();
    }

    @Override // defpackage.o450
    public final void C() {
        o450 o450Var = this.l;
        if (o450Var != null) {
            o450Var.C();
        }
    }

    /* JADX WARN: Code duplicated, block: B:106:0x0219 A[Catch: all -> 0x0221, TryCatch #0 {all -> 0x0221, blocks: (B:104:0x0207, B:106:0x0219, B:109:0x0223), top: B:157:0x0207 }] */
    /* JADX WARN: Code duplicated, block: B:143:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:149:0x02ee A[Catch: Exception | NoClassDefFoundError -> 0x0302, Exception | NoClassDefFoundError -> 0x0302, TryCatch #17 {Exception | NoClassDefFoundError -> 0x0302, blocks: (B:3:0x0016, B:4:0x001b, B:6:0x0021, B:6:0x0021, B:7:0x0023, B:7:0x0023, B:9:0x0033, B:9:0x0033, B:11:0x003a, B:11:0x003a, B:13:0x0048, B:13:0x0048, B:16:0x0067, B:17:0x006e, B:17:0x006e, B:19:0x0081, B:19:0x0081, B:21:0x0099, B:21:0x0099, B:23:0x00a1, B:23:0x00a1, B:27:0x00aa, B:27:0x00aa, B:28:0x00ac, B:29:0x00b0, B:29:0x00b0, B:31:0x00bc, B:34:0x00c6, B:34:0x00c6, B:35:0x00c8, B:36:0x00ce, B:36:0x00ce, B:38:0x00d4, B:38:0x00d4, B:40:0x00e9, B:40:0x00e9, B:41:0x00ed, B:42:0x00f2, B:42:0x00f2, B:61:0x014f, B:61:0x014f, B:112:0x024e, B:112:0x024e, B:144:0x02d8, B:144:0x02d8, B:147:0x02e8, B:147:0x02e8, B:149:0x02ee, B:149:0x02ee, B:151:0x02fc, B:151:0x02fc, B:110:0x0226, B:111:0x022b, B:111:0x022b, B:114:0x0253, B:115:0x0258, B:115:0x0258, B:116:0x027d, B:116:0x027d, B:95:0x01d2, B:96:0x01d7, B:96:0x01d7, B:39:0x00df, B:39:0x00df, B:117:0x027e, B:118:0x0282, B:118:0x0282, B:120:0x0288, B:120:0x0288, B:122:0x028e, B:124:0x0291, B:125:0x0292, B:125:0x0292, B:126:0x02af, B:128:0x02b2, B:129:0x02b3, B:129:0x02b3, B:133:0x02c2, B:137:0x02ce, B:140:0x02d1), top: B:165:0x0016 }] */
    /* JADX WARN: Code duplicated, block: B:24:0x00a4  */
    public final WebResourceResponse H(String str, Map map) {
        WebResourceResponse webResourceResponse;
        int i;
        InputStream nr3Var;
        boolean z;
        long j;
        InputStream inputStreamZ;
        Long l;
        Throwable th;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        String str2;
        pt40 pt40Var = this.b;
        try {
            HashMap map2 = new HashMap();
            try {
                fp50 fp50Var = pt40Var.b.k;
                if (fp50Var != null) {
                    map2 = fp50Var.w0;
                }
                String strD = ro40.d(str, pt40Var.getContext(), this.E, map2);
                if (!strD.equals(str)) {
                    return p(strD, map);
                }
                Parcelable.Creator<zzazw> creator = zzazw.CREATOR;
                zzazw zzazwVarZ = zzazw.Z(Uri.parse(str));
                if (zzazwVarZ != null) {
                    HashMap map3 = new HashMap();
                    webResourceResponse = null;
                    map3.put(HttpHeaders.Names.ACCESS_CONTROL_ALLOW_ORIGIN, "*");
                    Uri uri = Uri.parse(str);
                    String str3 = "AdWebViewClient.interceptRequest.gcache";
                    if (uri.getQueryParameterNames().contains("range")) {
                        List listF = fe20.e(new hz50(CoreConstants.DASH_CHAR)).f(uri.getQueryParameter("range"));
                        if (listF.size() == 2) {
                            int i2 = Integer.parseInt((String) listF.get(0));
                            int i3 = Integer.parseInt((String) listF.get(1)) + 1;
                            if (i2 > 0) {
                                zzazwVarZ.i = i2;
                            }
                            i = i3 - i2;
                        } else {
                            i = -1;
                        }
                    } else {
                        i = -1;
                    }
                    qa40 qa40Var = xa40.i4;
                    qb40 qb40Var = qb40.d;
                    if (((Boolean) qb40Var.c.a(qa40Var)).booleanValue()) {
                        String strE = pt40Var.b.E();
                        if (strE == null) {
                            strE = "";
                        }
                        zzazwVarZ.j = strE;
                        zzazwVarZ.k = pt40Var.b.d();
                        if (zzazwVarZ.h) {
                            l = (Long) qb40Var.c.a(xa40.k4);
                        } else {
                            l = (Long) qb40Var.c.a(xa40.j4);
                        }
                        long jLongValue = l.longValue();
                        g470.A.getClass();
                        long jElapsedRealtime = SystemClock.elapsedRealtime();
                        e840 e840VarG = usu.g(pt40Var.getContext(), zzazwVarZ);
                        try {
                            try {
                                try {
                                    try {
                                        g840 g840Var = (g840) e840VarG.b.get(jLongValue, TimeUnit.MILLISECONDS);
                                        try {
                                            try {
                                                map3.put("X-Afma-Gcache-HasAdditionalMetadataFromReadV2", Boolean.toString(g840Var.b));
                                                map3.put("X-Afma-Gcache-IsGcacheHit", Boolean.toString(g840Var.c));
                                                map3.put("X-Afma-Gcache-IsDownloaded", Boolean.toString(g840Var.e));
                                                map3.put("X-Afma-Gcache-CachedBytes", Long.toString(g840Var.d));
                                                f840 f840Var = g840Var.a;
                                                if (i != -1) {
                                                    long j2 = i;
                                                    try {
                                                        int i4 = a460.a;
                                                        inputStreamZ = new nr3(f840Var, j2);
                                                    } catch (InterruptedException e) {
                                                        e = e;
                                                        inputStreamZ = f840Var;
                                                        z4 = true;
                                                        z3 = true;
                                                        try {
                                                            if (((Boolean) qb40.d.c.a(xa40.n4)).booleanValue()) {
                                                                g470.A.g.h(str3, e);
                                                            }
                                                            e840VarG.cancel(z3);
                                                            Thread.currentThread().interrupt();
                                                            g470.A.getClass();
                                                            long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                                                            m170.l.post(new pr40(this, z4, jElapsedRealtime2, (byte) 2));
                                                            str2 = "Cache connection took " + jElapsedRealtime2 + "ms";
                                                        } catch (Throwable th2) {
                                                            th = th2;
                                                            z2 = z4;
                                                            th = th;
                                                            g470.A.getClass();
                                                            long jElapsedRealtime3 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                                                            m170.l.post(new pr40(this, z2, jElapsedRealtime3, (byte) 2));
                                                            zvz.N("Cache connection took " + jElapsedRealtime3 + "ms");
                                                            throw th;
                                                        }
                                                    } catch (ExecutionException e2) {
                                                        e = e2;
                                                        inputStreamZ = f840Var;
                                                        str3 = str3;
                                                        z4 = true;
                                                        z5 = true;
                                                        try {
                                                            if (((Boolean) qb40.d.c.a(xa40.n4)).booleanValue()) {
                                                                g470.A.g.h(str3, e);
                                                            }
                                                            e840VarG.cancel(z5);
                                                            g470.A.getClass();
                                                            long jElapsedRealtime4 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                                                            m170.l.post(new pr40(this, z4, jElapsedRealtime4, (byte) 2));
                                                            str2 = "Cache connection took " + jElapsedRealtime4 + "ms";
                                                        } catch (Throwable th3) {
                                                            th = th3;
                                                            z2 = z4;
                                                            th = th;
                                                            g470.A.getClass();
                                                            long jElapsedRealtime5 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                                                            m170.l.post(new pr40(this, z2, jElapsedRealtime5, (byte) 2));
                                                            zvz.N("Cache connection took " + jElapsedRealtime5 + "ms");
                                                            throw th;
                                                        }
                                                    } catch (TimeoutException e3) {
                                                        e = e3;
                                                        inputStreamZ = f840Var;
                                                        str3 = str3;
                                                        z4 = true;
                                                        z5 = true;
                                                        if (((Boolean) qb40.d.c.a(xa40.n4)).booleanValue()) {
                                                            g470.A.g.h(str3, e);
                                                        }
                                                        e840VarG.cancel(z5);
                                                        g470.A.getClass();
                                                        long jElapsedRealtime6 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                                                        m170.l.post(new pr40(this, z4, jElapsedRealtime6, (byte) 2));
                                                        str2 = "Cache connection took " + jElapsedRealtime6 + "ms";
                                                    }
                                                } else {
                                                    inputStreamZ = f840Var;
                                                }
                                                long jElapsedRealtime7 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                                                m170.l.post(new pr40(this, true, jElapsedRealtime7, (byte) 2));
                                                str2 = "Cache connection took " + jElapsedRealtime7 + "ms";
                                            } catch (Throwable th4) {
                                                th = th4;
                                                z2 = true;
                                                g470.A.getClass();
                                                long jElapsedRealtime8 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                                                m170.l.post(new pr40(this, z2, jElapsedRealtime8, (byte) 2));
                                                zvz.N("Cache connection took " + jElapsedRealtime8 + "ms");
                                                throw th;
                                            }
                                        } catch (InterruptedException e4) {
                                            e = e4;
                                            z3 = true;
                                            z4 = true;
                                            inputStreamZ = null;
                                        } catch (ExecutionException e5) {
                                            e = e5;
                                            z5 = true;
                                            z4 = true;
                                            inputStreamZ = null;
                                            str3 = str3;
                                            if (((Boolean) qb40.d.c.a(xa40.n4)).booleanValue()) {
                                                g470.A.g.h(str3, e);
                                            }
                                            e840VarG.cancel(z5);
                                            g470.A.getClass();
                                            long jElapsedRealtime9 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                                            m170.l.post(new pr40(this, z4, jElapsedRealtime9, (byte) 2));
                                            str2 = "Cache connection took " + jElapsedRealtime9 + "ms";
                                            zvz.N(str2);
                                            nr3Var = inputStreamZ;
                                            if (nr3Var != null) {
                                                return new WebResourceResponse("", "", 200, "OK", map3, nr3Var);
                                            }
                                            if (mt60.c()) {
                                            }
                                        } catch (TimeoutException e6) {
                                            e = e6;
                                            z5 = true;
                                            z4 = true;
                                            inputStreamZ = null;
                                            str3 = str3;
                                            if (((Boolean) qb40.d.c.a(xa40.n4)).booleanValue()) {
                                                g470.A.g.h(str3, e);
                                            }
                                            e840VarG.cancel(z5);
                                            g470.A.getClass();
                                            long jElapsedRealtime10 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                                            m170.l.post(new pr40(this, z4, jElapsedRealtime10, (byte) 2));
                                            str2 = "Cache connection took " + jElapsedRealtime10 + "ms";
                                            zvz.N(str2);
                                            nr3Var = inputStreamZ;
                                            if (nr3Var != null) {
                                                return new WebResourceResponse("", "", 200, "OK", map3, nr3Var);
                                            }
                                            if (mt60.c()) {
                                            }
                                        }
                                    } catch (ExecutionException e7) {
                                        e = e7;
                                        z5 = true;
                                        inputStreamZ = null;
                                        z4 = false;
                                        if (((Boolean) qb40.d.c.a(xa40.n4)).booleanValue()) {
                                            g470.A.g.h(str3, e);
                                        }
                                        e840VarG.cancel(z5);
                                        g470.A.getClass();
                                        long jElapsedRealtime11 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                                        m170.l.post(new pr40(this, z4, jElapsedRealtime11, (byte) 2));
                                        str2 = "Cache connection took " + jElapsedRealtime11 + "ms";
                                        zvz.N(str2);
                                        nr3Var = inputStreamZ;
                                        if (nr3Var != null) {
                                            return new WebResourceResponse("", "", 200, "OK", map3, nr3Var);
                                        }
                                        if (mt60.c()) {
                                        }
                                    } catch (TimeoutException e8) {
                                        e = e8;
                                        z5 = true;
                                        inputStreamZ = null;
                                        z4 = false;
                                        if (((Boolean) qb40.d.c.a(xa40.n4)).booleanValue()) {
                                            g470.A.g.h(str3, e);
                                        }
                                        e840VarG.cancel(z5);
                                        g470.A.getClass();
                                        long jElapsedRealtime12 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                                        m170.l.post(new pr40(this, z4, jElapsedRealtime12, (byte) 2));
                                        str2 = "Cache connection took " + jElapsedRealtime12 + "ms";
                                        zvz.N(str2);
                                        nr3Var = inputStreamZ;
                                        if (nr3Var != null) {
                                            return new WebResourceResponse("", "", 200, "OK", map3, nr3Var);
                                        }
                                        if (mt60.c()) {
                                        }
                                    }
                                } catch (ExecutionException e9) {
                                    e = e9;
                                } catch (TimeoutException e10) {
                                    e = e10;
                                }
                            } catch (ExecutionException | TimeoutException e11) {
                                e = e11;
                                z5 = true;
                            }
                        } catch (InterruptedException e12) {
                            e = e12;
                            z3 = true;
                            inputStreamZ = null;
                            z4 = false;
                        } catch (Throwable th5) {
                            th = th5;
                            z2 = false;
                        }
                        zvz.N(str2);
                    } else {
                        zzazt zzaztVarE = g470.A.i.E(zzazwVarZ);
                        if (zzaztVarE == null || !zzaztVarE.e0()) {
                            nr3Var = null;
                        } else {
                            synchronized (zzaztVarE) {
                                z = zzaztVarE.c;
                            }
                            map3.put("X-Afma-Gcache-HasAdditionalMetadataFromReadV2", Boolean.toString(z));
                            map3.put("X-Afma-Gcache-IsGcacheHit", Boolean.toString(zzaztVarE.p0()));
                            map3.put("X-Afma-Gcache-IsDownloaded", Boolean.toString(zzaztVarE.n0()));
                            synchronized (zzaztVarE) {
                                j = zzaztVarE.e;
                            }
                            map3.put("X-Afma-Gcache-CachedBytes", Long.toString(j));
                            inputStreamZ = zzaztVarE.Z();
                            if (i != -1) {
                                long j3 = i;
                                int i5 = a460.a;
                                nr3Var = new nr3(inputStreamZ, j3);
                            }
                        }
                        if (nr3Var != null) {
                            return new WebResourceResponse("", "", 200, "OK", map3, nr3Var);
                        }
                    }
                    nr3Var = inputStreamZ;
                    if (nr3Var != null) {
                        return new WebResourceResponse("", "", 200, "OK", map3, nr3Var);
                    }
                } else {
                    webResourceResponse = null;
                }
                return (mt60.c() || !((Boolean) zb40.b.e()).booleanValue()) ? webResourceResponse : p(str, map);
            } catch (NoClassDefFoundError e13) {
                e = e13;
                g470.A.g.h("AdWebViewClient.interceptRequest", e);
                return n();
            }
        } catch (Exception | NoClassDefFoundError e14) {
            e = e14;
        }
    }

    public final void L() {
        st40 st40Var;
        f000 f000Var;
        zt40 zt40Var = this.h;
        pt40 pt40Var = this.b;
        if (zt40Var != null && ((this.B && this.D <= 0) || this.C || this.n)) {
            if (((Boolean) qb40.d.c.a(xa40.P1)).booleanValue() && (f000Var = (st40Var = pt40Var.b).M) != null) {
                shj.b0((cb40) f000Var.d, st40Var.K, "awfllc");
            }
            zt40 zt40Var2 = this.h;
            boolean z = false;
            if (!this.C && !this.n) {
                z = true;
            }
            zt40Var2.o(this.o, z, this.p, this.q);
            this.h = null;
        }
        st40 st40Var2 = pt40Var.b;
        f000 f000Var2 = st40Var2.M;
        if (st40Var2.L == null) {
            Object obj = f000Var2.d;
            za40 za40VarD = cb40.d();
            st40Var2.L = za40VarD;
            ((HashMap) f000Var2.c).put("native:view_load", za40VarD);
        }
    }

    public final void Q() {
        do40 do40Var = this.z;
        byte b = 0;
        if (do40Var != null) {
            synchronized (do40Var.h) {
                do40Var.b.keySet();
                f660 f660VarE = ha50.e(Collections.EMPTY_MAP);
                jg40 jg40Var = new jg40((Object) do40Var, (byte) 2);
                pp40 pp40Var = qp40.g;
                y460 y460VarH = ha50.h(f660VarE, jg40Var, pp40Var);
                lpi lpiVarI = ha50.i(y460VarH, 10L, TimeUnit.SECONDS, qp40.d);
                y460VarH.k(new d660(y460VarH, new vo30((Object) lpiVarI, (byte) 8), b), pp40Var);
                do40.l.add(lpiVarI);
            }
            this.z = null;
        }
        d3y d3yVar = this.H;
        if (d3yVar != null) {
            this.b.removeOnAttachStateChangeListener(d3yVar);
        }
        synchronized (this.e) {
            try {
                this.d.clear();
                this.f = null;
                this.g = null;
                this.h = null;
                this.i = null;
                this.j = null;
                this.k = null;
                this.m = false;
                this.r = false;
                this.s = false;
                this.t = false;
                this.v = null;
                this.x = null;
                this.w = null;
                pk40 pk40Var = this.y;
                if (pk40Var != null) {
                    pk40Var.Y(true);
                    this.y = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void T(Uri uri) {
        zvz.N("Received GMSG: ".concat(String.valueOf(uri)));
        String path = uri.getPath();
        List list = (List) this.d.get(path);
        if (path == null || list == null) {
            zvz.N("No GMSG handler found for GMSG: ".concat(String.valueOf(uri)));
            if (!((Boolean) qb40.d.c.a(xa40.q6)).booleanValue() || g470.A.g.c() == null) {
                return;
            }
            qp40.a.execute(new o340((path == null || path.length() < 2) ? "null" : path.substring(1), (byte) 15));
            return;
        }
        String encodedQuery = uri.getEncodedQuery();
        qa40 qa40Var = xa40.q5;
        qb40 qb40Var = qb40.d;
        if (((Boolean) qb40Var.c.a(qa40Var)).booleanValue() && this.F.contains(path) && encodedQuery != null) {
            if (encodedQuery.length() >= ((Integer) qb40Var.c.a(xa40.s5)).intValue()) {
                zvz.N("Parsing gmsg query params on BG thread: ".concat(path));
                m170 m170Var = g470.A.c;
                im50 im50Var = new im50(uri, (byte) 12);
                ExecutorService executorService = m170Var.k;
                r660 r660Var = new r660(im50Var);
                executorService.execute(r660Var);
                r660Var.k(new d660(r660Var, new gi40(this, list, path, uri, (byte) 2), (byte) 0), qp40.f);
                return;
            }
        }
        m170 m170Var2 = g470.A.c;
        s(list, path, m170.l(uri));
    }

    public final void a(WebView webView, String str, Bitmap bitmap) {
        super.onPageStarted(webView, str, bitmap);
        WebViewClientBytecodeEntrypoint.onPageStarted(str);
    }

    public final void b(String str, jf40 jf40Var) {
        synchronized (this.e) {
            try {
                List copyOnWriteArrayList = (List) this.d.get(str);
                if (copyOnWriteArrayList == null) {
                    copyOnWriteArrayList = new CopyOnWriteArrayList();
                    this.d.put(str, copyOnWriteArrayList);
                }
                copyOnWriteArrayList.add(jf40Var);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c(yw40 yw40Var, cf50 cf50Var, it50 it50Var) {
        i("/click");
        if (cf50Var != null && it50Var != null) {
            b("/click", new s850(this.l, yw40Var, it50Var, cf50Var));
            return;
        }
        o450 o450Var = this.l;
        ze40 ze40Var = if40.a;
        b("/click", new bf40(o450Var, yw40Var, (byte) 0));
    }

    public final void e0(int i, int i2) {
        rk40 rk40Var = this.w;
        if (rk40Var != null) {
            rk40Var.Y(i, i2);
        }
        pk40 pk40Var = this.y;
        if (pk40Var != null) {
            synchronized (pk40Var.n) {
                pk40Var.h = i;
                pk40Var.i = i2;
            }
        }
    }

    @Override // defpackage.pq30
    public final void f0() {
        pq30 pq30Var = this.f;
        if (pq30Var != null) {
            pq30Var.f0();
        }
    }

    public final void g(yw40 yw40Var, cf50 cf50Var, pa50 pa50Var) {
        i("/open");
        b("/open", new vf40(this.x, this.y, cf50Var, pa50Var, yw40Var));
    }

    public final void g0() {
        do40 do40Var = this.z;
        if (do40Var != null) {
            pt40 pt40Var = this.b;
            st40 st40Var = pt40Var.b;
            WeakHashMap weakHashMap = tj20.a;
            if (st40Var.isAttachedToWindow()) {
                t(st40Var, do40Var, 10);
                return;
            }
            d3y d3yVar = this.H;
            if (d3yVar != null) {
                pt40Var.removeOnAttachStateChangeListener(d3yVar);
            }
            d3y d3yVar2 = new d3y(this, do40Var);
            this.H = d3yVar2;
            pt40Var.addOnAttachStateChangeListener(d3yVar2);
        }
    }

    public final void i(String str) {
        synchronized (this.e) {
            try {
                List list = (List) this.d.get(str);
                if (list == null) {
                    return;
                }
                list.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean k() {
        boolean z;
        synchronized (this.e) {
            z = this.s;
        }
        return z;
    }

    public final void l(pq30 pq30Var, xe40 xe40Var, y070 y070Var, ye40 ye40Var, vr30 vr30Var, boolean z, lf40 lf40Var, v740 v740Var, vp40 vp40Var, do40 do40Var, cf50 cf50Var, it50 it50Var, pa50 pa50Var, we40 we40Var, o450 o450Var, we40 we40Var2, kf40 kf40Var, kf40 kf40Var2, yw40 yw40Var) {
        fp50 fp50Var;
        pt40 pt40Var = this.b;
        st40 st40Var = pt40Var.b;
        v740 v740Var2 = v740Var == null ? new v740(pt40Var.getContext(), do40Var) : v740Var;
        this.y = new pk40(pt40Var, vp40Var);
        this.z = do40Var;
        qa40 qa40Var = xa40.S0;
        qb40 qb40Var = qb40.d;
        wa40 wa40Var = qb40Var.c;
        wa40 wa40Var2 = qb40Var.c;
        boolean zBooleanValue = ((Boolean) wa40Var.a(qa40Var)).booleanValue();
        byte b = 0;
        if (zBooleanValue) {
            b("/adMetadata", new we40(xe40Var, b));
        }
        byte b2 = 1;
        if (ye40Var != null) {
            b("/appEvent", new we40(ye40Var, b2));
        }
        b("/backButton", if40.j);
        b("/refresh", if40.k);
        b("/canOpenApp", if40.b);
        b("/canOpenURLs", if40.a);
        b("/canOpenIntents", if40.c);
        b("/close", if40.d);
        b("/customClose", if40.e);
        b("/instrument", if40.n);
        b("/delayPageLoaded", if40.p);
        b("/delayPageClosed", if40.q);
        b("/getLocationInfo", if40.r);
        b("/log", if40.g);
        b("/mraid", new nf40(v740Var2, this.y, vp40Var));
        rk40 rk40Var = this.w;
        if (rk40Var != null) {
            b("/mraidLoaded", rk40Var);
        }
        v740 v740Var3 = v740Var2;
        byte b3 = 0;
        b("/open", new vf40(v740Var3, this.y, cf50Var, pa50Var, yw40Var));
        b("/precache", new ze40((byte) 27));
        b("/touch", if40.i);
        b("/video", if40.l);
        b("/videoMeta", if40.m);
        if (cf50Var == null || it50Var == null) {
            b("/click", new bf40(o450Var, yw40Var, b3));
            b("/httpTrack", if40.f);
        } else {
            b("/click", new s850(o450Var, yw40Var, it50Var, cf50Var));
            b("/httpTrack", new bf40(it50Var, cf50Var, (byte) 4));
        }
        if (g470.A.w.h(pt40Var.getContext())) {
            HashMap map = new HashMap();
            fp50 fp50Var2 = st40Var.k;
            if (fp50Var2 != null) {
                map = fp50Var2.w0;
            }
            b("/logScionEvent", new mf40(pt40Var.getContext(), map));
        }
        if (lf40Var != null) {
            b("/setInterstitialProperties", new kf40(lf40Var, (byte) 1));
        }
        if (we40Var != null && ((Boolean) wa40Var2.a(xa40.C8)).booleanValue()) {
            b("/inspectorNetworkExtras", we40Var);
        }
        if (((Boolean) wa40Var2.a(xa40.V8)).booleanValue() && we40Var2 != null) {
            b("/shareSheet", we40Var2);
        }
        if (((Boolean) wa40Var2.a(xa40.a9)).booleanValue() && kf40Var != null) {
            b("/inspectorOutOfContextTest", kf40Var);
        }
        if (((Boolean) wa40Var2.a(xa40.e9)).booleanValue() && kf40Var2 != null) {
            b("/inspectorStorage", kf40Var2);
        }
        if (((Boolean) wa40Var2.a(xa40.fb)).booleanValue()) {
            b("/bindPlayStoreOverlay", if40.u);
            b("/presentPlayStoreOverlay", if40.v);
            b("/expandPlayStoreOverlay", if40.w);
            b("/collapsePlayStoreOverlay", if40.x);
            b("/closePlayStoreOverlay", if40.y);
        }
        if (((Boolean) wa40Var2.a(xa40.j3)).booleanValue()) {
            b("/setPAIDPersonalizationEnabled", if40.A);
            b("/resetPAID", if40.z);
        }
        if (((Boolean) wa40Var2.a(xa40.zb)).booleanValue() && (fp50Var = st40Var.k) != null && fp50Var.r0) {
            b("/writeToLocalStorage", if40.B);
            b("/clearLocalStorageKeys", if40.C);
        }
        this.f = pq30Var;
        this.g = y070Var;
        this.j = xe40Var;
        this.k = ye40Var;
        this.v = vr30Var;
        this.x = v740Var3;
        this.l = o450Var;
        this.A = pa50Var;
        this.m = z;
    }

    public final void l0(zzc zzcVar, boolean z, boolean z2, String str) {
        pt40 pt40Var = this.b;
        st40 st40Var = pt40Var.b;
        boolean zJ = st40Var.J();
        boolean z3 = false;
        boolean z4 = G(zJ, pt40Var) || z2;
        if (z4 || !z) {
            z3 = true;
        }
        q0(new AdOverlayInfoParcel(zzcVar, z4 ? null : this.f, zJ ? null : this.g, this.v, st40Var.f, pt40Var, z3 ? null : this.l, str));
    }

    @Override // android.webkit.WebViewClient
    public final void onLoadResource(WebView webView, String str) {
        zvz.N("Loading resource: ".concat(String.valueOf(str)));
        Uri uri = Uri.parse(str);
        if ("gmsg".equalsIgnoreCase(uri.getScheme()) && "mobileads.google.com".equalsIgnoreCase(uri.getHost())) {
            T(uri);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        Toolbar toolbar;
        synchronized (this.e) {
            try {
                if (this.b.b.z()) {
                    zvz.N("Blank page loaded, 1...");
                    this.b.s();
                    return;
                }
                this.B = true;
                au40 au40Var = this.i;
                if (au40Var != null) {
                    au40Var.mo667b();
                    this.i = null;
                }
                L();
                if (this.b.b.a0() != null) {
                    if (!((Boolean) qb40.d.c.a(xa40.Ab)).booleanValue() || (toolbar = this.b.b.a0().w) == null) {
                        return;
                    }
                    toolbar.setSubtitle(str);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        a(webView, str, bitmap);
        WebViewClientBytecodeEntrypoint.onPageStarted(str);
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, int i, String str, String str2) {
        this.n = true;
        this.o = i;
        this.p = str;
        this.q = str2;
    }

    @Override // android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        final boolean zDidCrash = renderProcessGoneDetail.didCrash();
        final int iRendererPriorityAtExit = renderProcessGoneDetail.rendererPriorityAtExit();
        pt40 pt40Var = this.b;
        st40 st40Var = pt40Var.b;
        if (pt40Var.d.compareAndSet(false, true)) {
            if (((Boolean) qb40.d.c.a(xa40.N0)).booleanValue()) {
                return false;
            }
            if (st40Var.getParent() instanceof ViewGroup) {
                ((ViewGroup) st40Var.getParent()).removeView(st40Var);
            }
            st40Var.destroy();
            h840 h840Var = new h840() { // from class: rt40
                @Override // defpackage.h840
                public final void b(ja40 ja40Var) {
                    int i = st40.z1;
                    w940 w940VarB = x940.B();
                    boolean zC = ((x940) w940VarB.c).C();
                    boolean z = zDidCrash;
                    if (zC != z) {
                        w940VarB.d();
                        ((x940) w940VarB.c).z(z);
                    }
                    w940VarB.d();
                    ((x940) w940VarB.c).A(iRendererPriorityAtExit);
                    x940 x940Var = (x940) w940VarB.c();
                    ja40Var.d();
                    ((ka40) ja40Var.c).D(x940Var);
                }
            };
            i840 i840Var = st40Var.i1;
            i840Var.a(h840Var);
            i840Var.b(fta.PERMISSION_NOT_DECLARED);
        }
        return true;
    }

    public final WebResourceResponse p(String str, Map map) throws IOException {
        pt40 pt40Var = this.b;
        URL url = new URL(str);
        try {
            TrafficStats.setThreadStatsTag(264);
            int i = 0;
            while (true) {
                i++;
                WebResourceResponse webResourceResponse = null;
                if (i > 20) {
                    TrafficStats.clearThreadStatsTag();
                    k530.n("Too many redirects (20)");
                    return null;
                }
                URLConnection uRLConnectionOpenConnection = url.openConnection();
                uRLConnectionOpenConnection.setConnectTimeout(10000);
                uRLConnectionOpenConnection.setReadTimeout(10000);
                for (Map.Entry entry : map.entrySet()) {
                    uRLConnectionOpenConnection.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
                }
                if (!(uRLConnectionOpenConnection instanceof HttpURLConnection)) {
                    throw new IOException("Invalid protocol.");
                }
                HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
                g470.A.c.z(pt40Var.getContext(), pt40Var.b.f.b, httpURLConnection, 60000);
                mt60 mt60Var = new mt60();
                mt60Var.a(httpURLConnection, null);
                int responseCode = httpURLConnection.getResponseCode();
                mt60Var.b(httpURLConnection, responseCode);
                if (responseCode < 300 || responseCode >= 400) {
                    String contentType = httpURLConnection.getContentType();
                    String strTrim = "";
                    String strTrim2 = TextUtils.isEmpty(contentType) ? "" : contentType.split(";")[0].trim();
                    String contentType2 = httpURLConnection.getContentType();
                    if (!TextUtils.isEmpty(contentType2)) {
                        String[] strArrSplit = contentType2.split(";");
                        if (strArrSplit.length != 1) {
                            for (int i2 = 1; i2 < strArrSplit.length; i2++) {
                                if (strArrSplit[i2].trim().startsWith("charset")) {
                                    String[] strArrSplit2 = strArrSplit[i2].trim().split("=");
                                    if (strArrSplit2.length > 1) {
                                        strTrim = strArrSplit2[1].trim();
                                        break;
                                    }
                                }
                            }
                        }
                    }
                    String str2 = strTrim;
                    Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
                    HashMap map2 = new HashMap(headerFields.size());
                    for (Map.Entry<String, List<String>> entry2 : headerFields.entrySet()) {
                        if (entry2.getKey() != null && entry2.getValue() != null && !entry2.getValue().isEmpty()) {
                            map2.put(entry2.getKey(), entry2.getValue().get(0));
                        }
                    }
                    o570 o570Var = g470.A.e;
                    webResourceResponse = new WebResourceResponse(strTrim2, str2, httpURLConnection.getResponseCode(), httpURLConnection.getResponseMessage(), map2, httpURLConnection.getInputStream());
                } else {
                    String headerField = httpURLConnection.getHeaderField(HttpHeaders.Names.LOCATION);
                    if (headerField == null) {
                        throw new IOException("Missing Location header in redirect");
                    }
                    if (!headerField.startsWith("tel:")) {
                        URL url2 = new URL(url, headerField);
                        String protocol = url2.getProtocol();
                        if (protocol == null) {
                            zvz.W("Protocol is null");
                            webResourceResponse = n();
                        } else if (protocol.equals("http") || protocol.equals("https")) {
                            zvz.R("Redirecting to " + headerField);
                            httpURLConnection.disconnect();
                            url = url2;
                        } else {
                            zvz.W("Unsupported scheme: " + protocol);
                            webResourceResponse = n();
                        }
                    }
                }
                TrafficStats.clearThreadStatsTag();
                return webResourceResponse;
            }
        } catch (Throwable th) {
            TrafficStats.clearThreadStatsTag();
            throw th;
        }
    }

    @Override // defpackage.o450
    public final void p0() {
        o450 o450Var = this.l;
        if (o450Var != null) {
            o450Var.p0();
        }
    }

    public final void q0(AdOverlayInfoParcel adOverlayInfoParcel) {
        zzc zzcVar;
        pk40 pk40Var = this.y;
        boolean z = false;
        if (pk40Var != null) {
            synchronized (pk40Var.n) {
                z = pk40Var.u != null;
            }
        }
        r760 r760Var = g470.A.b;
        r760.c(this.b.getContext(), adOverlayInfoParcel, !z, this.A);
        do40 do40Var = this.z;
        if (do40Var != null) {
            String str = adOverlayInfoParcel.m;
            if (str == null && (zzcVar = adOverlayInfoParcel.b) != null) {
                str = zzcVar.c;
            }
            do40Var.b(str);
        }
    }

    public final void s(List list, String str, Map map) {
        if (zvz.P()) {
            zvz.N("Received GMSG: ".concat(str));
            for (String str2 : map.keySet()) {
                zvz.N("  " + str2 + ": " + ((String) map.get(str2)));
            }
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((jf40) it.next()).f(this.b, map);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        String str;
        if (webResourceRequest != null && webResourceRequest.getUrl() != null) {
            String string = webResourceRequest.getUrl().toString();
            Map<String, String> requestHeaders = webResourceRequest.getRequestHeaders();
            if (!(webView instanceof gt40)) {
                zvz.W("Tried to intercept request from a WebView that wasn't an AdWebView.");
                return null;
            }
            gt40 gt40Var = (gt40) webView;
            do40 do40Var = this.z;
            if (do40Var != null) {
                do40Var.a(string, requestHeaders, 1);
            }
            if (!"mraid.js".equalsIgnoreCase(new File(string).getName())) {
                if (requestHeaders == null) {
                    requestHeaders = Collections.EMPTY_MAP;
                }
                return H(string, requestHeaders);
            }
            if (gt40Var.W() != null) {
                wt40 wt40VarW = gt40Var.W();
                synchronized (wt40VarW.e) {
                    wt40VarW.m = false;
                    wt40VarW.r = true;
                    qp40.f.execute(new o340(wt40VarW, (byte) 14));
                }
            }
            if (gt40Var.Y().b()) {
                str = (String) qb40.d.c.a(xa40.R);
            } else if (gt40Var.J()) {
                str = (String) qb40.d.c.a(xa40.Q);
            } else {
                str = (String) qb40.d.c.a(xa40.P);
            }
            g470 g470Var = g470.A;
            m170 m170Var = g470Var.c;
            Context context = gt40Var.getContext();
            String str2 = gt40Var.o().b;
            try {
                HashMap map = new HashMap();
                map.put("User-Agent", g470Var.c.x(context, str2));
                map.put("Cache-Control", "max-stale=3600");
                new qi40(context);
                ag40 ag40VarA = qi40.a(0, str, map, null);
                String str3 = (String) ag40VarA.b.get(60L, TimeUnit.SECONDS);
                if (str3 != null) {
                    return new WebResourceResponse("application/javascript", "UTF-8", new ByteArrayInputStream(str3.getBytes("UTF-8")));
                }
            } catch (IOException | InterruptedException | ExecutionException | TimeoutException e) {
                zvz.X("Could not fetch MRAID JS.", e);
            }
        }
        return null;
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideKeyEvent(WebView webView, KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        if (keyCode == 79 || keyCode == 222) {
            return true;
        }
        switch (keyCode) {
            case 85:
            case 86:
            case 87:
            case SyslogConstants.LOG_FTP /* 88 */:
            case 89:
            case 90:
            case 91:
                return true;
            default:
                switch (keyCode) {
                    case 126:
                    case ModuleDescriptor.MODULE_VERSION /* 127 */:
                    case 128:
                    case 129:
                    case 130:
                        return true;
                    default:
                        return false;
                }
        }
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        pt40 pt40Var = this.b;
        st40 st40Var = pt40Var.b;
        zvz.N("AdWebView shouldOverrideUrlLoading: ".concat(String.valueOf(str)));
        Uri uriA = Uri.parse(str);
        if ("gmsg".equalsIgnoreCase(uriA.getScheme()) && "mobileads.google.com".equalsIgnoreCase(uriA.getHost())) {
            T(uriA);
            return true;
        }
        if (this.m && webView == st40Var) {
            String scheme = uriA.getScheme();
            if ("http".equalsIgnoreCase(scheme) || "https".equalsIgnoreCase(scheme)) {
                pq30 pq30Var = this.f;
                if (pq30Var != null) {
                    pq30Var.f0();
                    do40 do40Var = this.z;
                    if (do40Var != null) {
                        do40Var.b(str);
                    }
                    this.f = null;
                }
                o450 o450Var = this.l;
                if (o450Var != null) {
                    o450Var.p0();
                    this.l = null;
                }
                return super.shouldOverrideUrlLoading(webView, str);
            }
        }
        if (st40Var.willNotDraw()) {
            zvz.W("AdWebView unable to handle URL: ".concat(String.valueOf(str)));
            return true;
        }
        try {
            x340 x340Var = st40Var.c;
            eq50 eq50Var = st40Var.d;
            if (!((Boolean) qb40.d.c.a(xa40.Eb)).booleanValue() || eq50Var == null) {
                if (x340Var != null && x340Var.c(uriA)) {
                    uriA = x340Var.a(uriA, pt40Var.getContext(), pt40Var, pt40Var.e());
                }
            } else if (x340Var != null && x340Var.c(uriA)) {
                uriA = eq50Var.a(uriA, pt40Var.getContext(), pt40Var, pt40Var.e());
            }
        } catch (zzaud unused) {
            zvz.W("Unable to append parameter to URL: ".concat(String.valueOf(str)));
        }
        v740 v740Var = this.x;
        if (v740Var == null || v740Var.b()) {
            l0(new zzc("android.intent.action.VIEW", uriA.toString(), null, null, null, null, null, null), true, false, st40Var.E());
        } else {
            v740Var.a(str);
        }
        return true;
    }

    public final void t(View view, do40 do40Var, int i) {
        boolean z;
        Bitmap bitmapCreateBitmap;
        boolean z2 = do40Var.g.d;
        if (!z2 || (z = do40Var.j) || i <= 0) {
            return;
        }
        if (z2 && !z) {
            m170 m170Var = g470.A.c;
            Bitmap bitmap = null;
            if (view != null) {
                try {
                    boolean zIsDrawingCacheEnabled = view.isDrawingCacheEnabled();
                    view.setDrawingCacheEnabled(true);
                    Bitmap drawingCache = view.getDrawingCache();
                    bitmapCreateBitmap = drawingCache != null ? Bitmap.createBitmap(drawingCache) : null;
                    try {
                        view.setDrawingCacheEnabled(zIsDrawingCacheEnabled);
                    } catch (RuntimeException e) {
                        e = e;
                        zvz.U("Fail to capture the web view", e);
                    }
                } catch (RuntimeException e2) {
                    e = e2;
                    bitmapCreateBitmap = null;
                }
                if (bitmapCreateBitmap == null) {
                    try {
                        int width = view.getWidth();
                        int height = view.getHeight();
                        if (width == 0 || height == 0) {
                            zvz.W("Width or height of view is zero");
                        } else {
                            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.RGB_565);
                            Canvas canvas = new Canvas(bitmapCreateBitmap2);
                            view.layout(0, 0, width, height);
                            view.draw(canvas);
                            bitmap = bitmapCreateBitmap2;
                        }
                    } catch (RuntimeException e3) {
                        zvz.U("Fail to capture the webview", e3);
                    }
                } else {
                    bitmap = bitmapCreateBitmap;
                }
            }
            if (bitmap == null) {
                fo40.a("Failed to capture the webview bitmap.");
            } else {
                do40Var.j = true;
                b6e b6eVar = new b6e(do40Var, bitmap, (byte) 23);
                if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
                    b6eVar.run();
                } else {
                    qp40.a.execute(b6eVar);
                }
            }
        }
        if (!do40Var.g.d || do40Var.j) {
            return;
        }
        m170.l.postDelayed(new s72(this, view, do40Var, i), 100L);
    }

    @Override // android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        return H(str, Collections.EMPTY_MAP);
    }
}

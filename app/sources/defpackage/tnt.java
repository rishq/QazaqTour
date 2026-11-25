package defpackage;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.TrafficStats;
import android.os.Build;
import android.os.LocaleList;
import android.util.SparseArray;
import androidx.media3.common.a;
import ch.qos.logback.classic.Level;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.util.network.NetworkDisconnectedException;
import com.google.android.gms.internal.ads.zzbqr;
import com.google.android.gms.internal.ads.zzdwr;
import com.google.android.gms.internal.ads.zzebk;
import com.google.android.gms.internal.ads.zzeez;
import com.google.android.gms.internal.ads.zzfcj;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import io.ktor.sse.ServerSentEventKt;
import io.netty.handler.codec.http.HttpConstants;
import io.netty.handler.codec.http.HttpHeaders;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class tnt implements t5e, OnCompleteListener, es30, nz30, up40, zt40, lo50 {
    public Object b;
    public Object c;
    public Object d;

    public tnt(List list) {
        this.b = list;
        this.c = new jbz[list.size()];
        this.d = new uy2(new bis(this, (byte) 15));
    }

    public hp50 A() {
        return (hp50) ((zp50) this.b).b.d;
    }

    @Override // defpackage.up40, defpackage.a350
    /* JADX INFO: renamed from: a */
    public /* bridge */ /* synthetic */ void mo404a(Object obj) {
        is50 is50Var;
        zvz.N("loadNewJavascriptEngine (success): Trying to acquire lock");
        synchronized (((wh40) this.d).a) {
            try {
                zvz.N("loadNewJavascriptEngine (success): Lock acquired");
                wh40 wh40Var = (wh40) this.d;
                wh40Var.g = (byte) 0;
                vh40 vh40Var = wh40Var.f;
                if (vh40Var != null && ((vh40) this.b) != vh40Var) {
                    zvz.N("New JS engine is loaded, marking previous one as destroyable.");
                    ((wh40) this.d).f.F();
                }
                ((wh40) this.d).f = (vh40) this.b;
                if (((Boolean) xb40.d.e()).booleanValue() && (is50Var = ((wh40) this.d).e) != null) {
                    ds50 ds50Var = (ds50) this.c;
                    ds50Var.d(true);
                    is50Var.b(ds50Var.o());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        zvz.N("loadNewJavascriptEngine (success): Lock released");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:100:0x0256  */
    /* JADX WARN: Code duplicated, block: B:103:0x029b  */
    /* JADX WARN: Code duplicated, block: B:119:0x00d5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:25:0x00b9 A[LOOP:0: B:23:0x00af->B:25:0x00b9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:29:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:32:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:33:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:36:0x0106  */
    /* JADX WARN: Code duplicated, block: B:39:0x0111  */
    /* JADX WARN: Code duplicated, block: B:48:0x0147  */
    /* JADX WARN: Code duplicated, block: B:50:0x0151 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x0153  */
    /* JADX WARN: Code duplicated, block: B:54:0x016d  */
    /* JADX WARN: Code duplicated, block: B:62:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:65:0x01c4 A[Catch: IOException -> 0x0073, TRY_ENTER, TryCatch #2 {IOException -> 0x0073, blocks: (B:65:0x01c4, B:67:0x01c8, B:71:0x01d2, B:72:0x01d5, B:16:0x006e), top: B:111:0x006e }] */
    /* JADX WARN: Code duplicated, block: B:67:0x01c8 A[Catch: IOException -> 0x0073, TryCatch #2 {IOException -> 0x0073, blocks: (B:65:0x01c4, B:67:0x01c8, B:71:0x01d2, B:72:0x01d5, B:16:0x006e), top: B:111:0x006e }] */
    /* JADX WARN: Code duplicated, block: B:69:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:71:0x01d2 A[Catch: IOException -> 0x0073, TryCatch #2 {IOException -> 0x0073, blocks: (B:65:0x01c4, B:67:0x01c8, B:71:0x01d2, B:72:0x01d5, B:16:0x006e), top: B:111:0x006e }] */
    /* JADX WARN: Code duplicated, block: B:74:0x01d8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:75:0x01da A[Catch: IOException -> 0x01f8, TRY_ENTER, TRY_LEAVE, TryCatch #1 {IOException -> 0x01f8, blocks: (B:63:0x01bc, B:75:0x01da), top: B:109:0x01bc }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:87:0x01fc A[PHI: r2 r3 r4 r5 r6 r8 r10 r11 r12 r13 r14 r15
  0x01fc: PHI (r2v9 ai30) = (r2v10 ai30), (r2v13 ai30) binds: [B:94:0x0225, B:74:0x01d8] A[DONT_GENERATE, DONT_INLINE]
  0x01fc: PHI (r3v4 vo6) = (r3v5 vo6), (r3v7 vo6) binds: [B:94:0x0225, B:74:0x01d8] A[DONT_GENERATE, DONT_INLINE]
  0x01fc: PHI (r4v9 int) = (r4v10 int), (r4v12 int) binds: [B:94:0x0225, B:74:0x01d8] A[DONT_GENERATE, DONT_INLINE]
  0x01fc: PHI (r5v5 tnt) = (r5v6 tnt), (r5v8 tnt) binds: [B:94:0x0225, B:74:0x01d8] A[DONT_GENERATE, DONT_INLINE]
  0x01fc: PHI (r6v16 long) = (r6v17 long), (r6v19 long) binds: [B:94:0x0225, B:74:0x01d8] A[DONT_GENERATE, DONT_INLINE]
  0x01fc: PHI (r8v3 long) = (r8v4 long), (r8v6 long) binds: [B:94:0x0225, B:74:0x01d8] A[DONT_GENERATE, DONT_INLINE]
  0x01fc: PHI (r10v7 int) = (r10v8 int), (r10v10 int) binds: [B:94:0x0225, B:74:0x01d8] A[DONT_GENERATE, DONT_INLINE]
  0x01fc: PHI (r11v3 vkf) = (r11v4 vkf), (r11v6 vkf) binds: [B:94:0x0225, B:74:0x01d8] A[DONT_GENERATE, DONT_INLINE]
  0x01fc: PHI (r12v2 java.lang.String) = (r12v3 java.lang.String), (r12v5 java.lang.String) binds: [B:94:0x0225, B:74:0x01d8] A[DONT_GENERATE, DONT_INLINE]
  0x01fc: PHI (r13v4 m330) = (r13v5 m330), (r13v7 m330) binds: [B:94:0x0225, B:74:0x01d8] A[DONT_GENERATE, DONT_INLINE]
  0x01fc: PHI (r14v3 t6t) = (r14v4 t6t), (r14v6 t6t) binds: [B:94:0x0225, B:74:0x01d8] A[DONT_GENERATE, DONT_INLINE]
  0x01fc: PHI (r15v1 java.lang.String) = (r15v2 java.lang.String), (r15v4 java.lang.String) binds: [B:94:0x0225, B:74:0x01d8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:98:0x023a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:99:0x023c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:103:0x029b -> B:104:0x02a6). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:75:0x01da
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public java.lang.Object b(java.lang.String r22, java.lang.String r23, defpackage.r6t r24, java.util.Map r25, java.lang.String r26, defpackage.m330 r27, defpackage.yk6 r28) {
        /*
            Method dump skipped, instruction units count: 708
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tnt.b(java.lang.String, java.lang.String, r6t, java.util.Map, java.lang.String, m330, yk6):java.lang.Object");
    }

    public String c(String str, String str2, Map map) throws IOException {
        String strString;
        str2.getClass();
        map.getClass();
        TrafficStats.setThreadStatsTag((int) Thread.currentThread().getId());
        m6t m6tVar = new m6t();
        m6tVar.h(((String) this.c).concat(str));
        m6tVar.c = vbh.X(f(null, map)).l();
        t6t.Companion.getClass();
        m6tVar.f("POST", s6t.b(str2, null));
        kbt kbtVarExecute = FirebasePerfOkHttpClient.execute(((OkHttpClient) this.d).newCall(m6tVar.b()));
        try {
            if (kbtVarExecute.b()) {
                pbt pbtVar = kbtVarExecute.h;
                if (pbtVar == null || (strString = pbtVar.string()) == null) {
                    strString = "";
                }
                kbtVarExecute.close();
                return strString;
            }
            throw new Exception("Failed to post to " + str + ": " + kbtVarExecute.e + ServerSentEventKt.SPACE + kbtVarExecute.d);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                vbh.o(kbtVarExecute, th);
                throw th2;
            }
        }
    }

    @Override // defpackage.nz30
    public void d(rd50 rd50Var) {
        long jD;
        long j;
        i150.c((uh50) this.c);
        int i = vi50.a;
        uh50 uh50Var = (uh50) this.c;
        synchronized (uh50Var) {
            try {
                long j2 = uh50Var.c;
                jD = j2 != -9223372036854775807L ? j2 + uh50Var.b : uh50Var.d();
            } catch (Throwable th) {
                throw th;
            }
        }
        uh50 uh50Var2 = (uh50) this.c;
        synchronized (uh50Var2) {
            j = uh50Var2.b;
        }
        if (jD == -9223372036854775807L || j == -9223372036854775807L) {
            return;
        }
        r670 r670Var = (r670) this.b;
        if (j != r670Var.r) {
            r570 r570Var = new r570(r670Var);
            r570Var.q = j;
            r670 r670Var2 = new r670(r570Var);
            this.b = r670Var2;
            ((xs30) this.d).f(r670Var2);
        }
        int iN = rd50Var.n();
        ((xs30) this.d).b(iN, rd50Var);
        ((xs30) this.d).c(jD, 1, iN, 0, null);
    }

    @Override // defpackage.nz30
    public void e(uh50 uh50Var, es30 es30Var, a010 a010Var) {
        this.c = uh50Var;
        a010Var.c();
        a010Var.d();
        xs30 xs30VarV = es30Var.v(a010Var.d, 5);
        this.d = xs30VarV;
        xs30VarV.f((r670) this.b);
    }

    public LinkedHashMap f(String str, Map map) {
        String str2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("userleap-platform", "android");
        linkedHashMap.put("Content-Type", HttpHeaders.Values.APPLICATION_JSON);
        linkedHashMap.put("Accept", HttpHeaders.Values.APPLICATION_JSON);
        linkedHashMap.put("x-ul-mobile-user-agent", g());
        linkedHashMap.put("x-ul-mobile-sdk-version", "2.30.2");
        zk30.b.getClass();
        linkedHashMap.put("x-ul-sdk-version", "2.55.3");
        Context context = (Context) this.b;
        if (context != null) {
            try {
                str2 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
            } catch (Exception unused) {
                str2 = "unknown";
            }
        } else {
            str2 = null;
        }
        if (str2 == null) {
            str2 = "unknown";
        }
        linkedHashMap.put("x-ul-app-version", str2);
        linkedHashMap.put("x-ul-os-api-level", String.valueOf(Build.VERSION.SDK_INT));
        String str3 = Build.VERSION.RELEASE;
        linkedHashMap.put("x-ul-os-version", str3 != null ? str3 : "unknown");
        linkedHashMap.put("x-ul-environment-id", zk30.E);
        x7j x7jVar = x7j.b;
        String languageTags = LocaleList.getDefault().toLanguageTags();
        languageTags.getClass();
        linkedHashMap.put("accept-language", languageTags);
        if (str != null) {
            linkedHashMap.put("x-ul-visitor-id", str);
        }
        for (Map.Entry entry : map.entrySet()) {
            linkedHashMap.put((String) entry.getKey(), (String) entry.getValue());
        }
        return linkedHashMap;
    }

    public String g() {
        String str;
        Context context = (Context) this.b;
        if (context != null) {
            try {
                str = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
            } catch (Exception unused) {
                str = "unknown";
            }
        } else {
            str = null;
        }
        if (str == null) {
            str = "unknown";
        }
        String str2 = Build.VERSION.RELEASE;
        StringBuilder sb = new StringBuilder(u.k("UserLeap/android;Version=2.30.2;OSVersion=", str2 != null ? str2 : "unknown", ";OSAPILevel=", String.valueOf(Build.VERSION.SDK_INT), ";"));
        if (context != null) {
            sb.append("AppVersion=" + str + ";");
        }
        return sb.toString();
    }

    public void h(e7c e7cVar, a010 a010Var) {
        jbz[] jbzVarArr = (jbz[]) this.c;
        for (int i = 0; i < jbzVarArr.length; i++) {
            a010Var.a();
            a010Var.b();
            jbz jbzVarI = e7cVar.I(a010Var.d, 3);
            a aVar = (a) ((List) this.b).get(i);
            String str = aVar.p;
            ln1.u("Invalid closed caption MIME type provided: %s", str, "application/cea-608".equals(str) || "application/cea-708".equals(str));
            String str2 = aVar.a;
            if (str2 == null) {
                a010Var.b();
                str2 = a010Var.e;
            }
            nud nudVar = new nud();
            nudVar.a = str2;
            nudVar.n = b4l.n("video/mp2t");
            nudVar.o = b4l.n(str);
            nudVar.e = aVar.e;
            nudVar.d = aVar.d;
            nudVar.O = aVar.P;
            nudVar.r = aVar.s;
            yjx.s(nudVar, jbzVarI);
            jbzVarArr[i] = jbzVarI;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object i(vie vieVar, yk6 yk6Var) {
        ph00 ph00Var;
        Object objA;
        if (yk6Var instanceof ph00) {
            ph00Var = (ph00) yk6Var;
            int i = ph00Var.j;
            if ((i & Level.ALL_INT) != 0) {
                ph00Var.j = i - Level.ALL_INT;
            } else {
                ph00Var = new ph00(this, yk6Var);
            }
        } else {
            ph00Var = new ph00(this, yk6Var);
        }
        Object obj = ph00Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = ph00Var.j;
        Continuation continuation = null;
        if (i2 == 0) {
            hzg.W(obj);
            yza yzaVar = (yza) this.c;
            f4k f4kVar = new f4k((Object) this, (Object) vieVar, continuation, (byte) 20);
            h7x h7xVar = new h7x((Object) this, continuation, (byte) 24);
            ph00Var.j = 1;
            objA = yzaVar.a(f4kVar, h7xVar, ph00Var);
            if (objA == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
            objA = ((gct) obj).b;
        }
        Throwable thB = gct.b(objA);
        if (thB == null) {
            return new mh00((wh00) objA);
        }
        if (thB instanceof NetworkDisconnectedException) {
            return lh00.a;
        }
        return c5q.A(thB) ? nh00.a : new kh00(thB);
    }

    @Override // defpackage.lo50
    public /* bridge */ /* synthetic */ lpi j(ne20 ne20Var, ko50 ko50Var) {
        return z(ne20Var, ko50Var, null);
    }

    @Override // defpackage.lo50
    public /* bridge */ /* synthetic */ Object k() {
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:60:0x014b  */
    /* JADX WARN: Code duplicated, block: B:61:0x014e  */
    /* JADX WARN: Code duplicated, block: B:64:0x016c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object l(List list, yk6 yk6Var) {
        rou rouVar;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        List list2;
        List list3;
        Set set;
        if (yk6Var instanceof rou) {
            rouVar = (rou) yk6Var;
            int i = rouVar.m;
            if ((i & Level.ALL_INT) != 0) {
                rouVar.m = i - Level.ALL_INT;
            } else {
                rouVar = new rou(this, yk6Var);
            }
        } else {
            rouVar = new rou(this, yk6Var);
        }
        Object objK0 = rouVar.k;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = rouVar.m;
        Continuation continuation = null;
        if (i2 != 0) {
            if (i2 == 1) {
                arrayList2 = rouVar.i;
                arrayList3 = rouVar.h;
                hzg.W(objK0);
            } else {
                if (i2 != 2) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                list3 = (List) rouVar.j;
                hzg.W(objK0);
            }
            list2 = list3;
            set = (Set) objK0;
            return CollectionsKt.Q0(CollectionsKt.s0(list2, set));
        }
        hzg.W(objK0);
        List list4 = list;
        ArrayList arrayList4 = new ArrayList(jz4.q(10, list4));
        Iterator it = list4.iterator();
        while (it.hasNext()) {
            arrayList4.add(((vou) it.next()).a);
        }
        ArrayList arrayList5 = new ArrayList();
        for (Object obj : arrayList4) {
            if (obj instanceof nou) {
                arrayList5.add(obj);
            }
        }
        ArrayList arrayList6 = new ArrayList(jz4.q(10, arrayList5));
        Iterator it2 = arrayList5.iterator();
        while (it2.hasNext()) {
            phd.g(((nou) it2.next()).a, arrayList6);
        }
        ArrayList arrayList7 = new ArrayList();
        for (Object obj2 : arrayList4) {
            if (obj2 instanceof kou) {
                arrayList7.add(obj2);
            }
        }
        arrayList = new ArrayList(jz4.q(10, arrayList7));
        Iterator it3 = arrayList7.iterator();
        while (it3.hasNext()) {
            phd.g(((kou) it3.next()).a, arrayList);
        }
        if (arrayList6.isEmpty()) {
            list2 = y9a.b;
            if (!arrayList.isEmpty()) {
                set = jaa.b;
            } else {
                vhi vhiVar = (vhi) this.d;
                rouVar.h = null;
                rouVar.i = null;
                rouVar.j = list2;
                rouVar.m = 2;
                objK0 = ln1.K0((io6) vhiVar.f, new yu1((Object) vhiVar, (Object) arrayList, continuation, (byte) 11), rouVar);
                if (objK0 != vo6Var) {
                    list3 = list2;
                    list2 = list3;
                    set = (Set) objK0;
                }
            }
            return CollectionsKt.Q0(CollectionsKt.s0(list2, set));
        }
        nfd nfdVarF = ((ybp) this.c).f();
        rouVar.h = arrayList6;
        rouVar.i = arrayList;
        rouVar.m = 1;
        Object objM = cn3.M(nfdVarF, rouVar);
        if (objM != vo6Var) {
            objK0 = objM;
            arrayList2 = arrayList;
            arrayList3 = arrayList6;
        }
        return vo6Var;
        ArrayList arrayList8 = new ArrayList();
        for (Object obj3 : (Iterable) objK0) {
            if (arrayList3.contains(new Long(((d60) obj3).a.a))) {
                arrayList8.add(obj3);
            }
        }
        ArrayList arrayList9 = new ArrayList();
        Iterator it4 = arrayList8.iterator();
        while (it4.hasNext()) {
            oz4.w(arrayList9, ((d60) it4.next()).b);
        }
        arrayList = arrayList2;
        list2 = arrayList9;
        if (!arrayList.isEmpty()) {
            vhi vhiVar2 = (vhi) this.d;
            rouVar.h = null;
            rouVar.i = null;
            rouVar.j = list2;
            rouVar.m = 2;
            objK0 = ln1.K0((io6) vhiVar2.f, new yu1((Object) vhiVar2, (Object) arrayList, continuation, (byte) 11), rouVar);
            if (objK0 != vo6Var) {
                list3 = list2;
                list2 = list3;
                set = (Set) objK0;
            }
            return vo6Var;
        }
        set = jaa.b;
        return CollectionsKt.Q0(CollectionsKt.s0(list2, set));
    }

    /* JADX WARN: Code duplicated, block: B:31:0x009b  */
    /* JADX WARN: Code duplicated, block: B:59:0x0128  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Serializable m(yk6 yk6Var) {
        sou souVar;
        qou kouVar;
        qou qouVarU;
        xty xtyVar;
        vou vouVar;
        if (yk6Var instanceof sou) {
            souVar = (sou) yk6Var;
            int i = souVar.j;
            if ((i & Level.ALL_INT) != 0) {
                souVar.j = i - Level.ALL_INT;
            } else {
                souVar = new sou(this, yk6Var);
            }
        } else {
            souVar = new sou(this, yk6Var);
        }
        Object objM = souVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = souVar.j;
        if (i2 == 0) {
            hzg.W(objM);
            ycd ycdVarC = ((fmu) this.b).c();
            souVar.j = 1;
            objM = cn3.M(ycdVarC, souVar);
            if (objM == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objM);
        }
        ArrayList arrayList = new ArrayList();
        for (klu kluVar : (Iterable) objM) {
            if (kluVar != null) {
                if (kluVar instanceof ilu) {
                    t60 t60Var = ((ilu) kluVar).a;
                    long j = t60Var.f.b;
                    String str = t60Var.c.c;
                    k60 k60Var = t60Var.b;
                    String str2 = k60Var != null ? k60Var.e : null;
                    h70 h70Var = t60Var.g.a;
                    qouVarU = new oou(j, str, CollectionsKt.b0(w52.v(new String[]{str2, h70Var.b, h70Var.f, h70Var.d}), ServerSentEventKt.SPACE, null, null, null, 62));
                } else if (kluVar instanceof hlu) {
                    qouVarU = null;
                } else if (kluVar instanceof flu) {
                    qouVarU = d8j.U(((flu) kluVar).a);
                } else if (kluVar instanceof jlu) {
                    qouVarU = d8j.U(((jlu) kluVar).a);
                } else {
                    boolean z = kluVar instanceof glu;
                    fn9 fn9Var = fn9.a;
                    if (z) {
                        e60 e60Var = ((glu) kluVar).a;
                        i9p i9pVar = e60Var.b;
                        d00 d00Var = e60Var.a;
                        if (Intrinsics.f(i9pVar.b, fn9Var)) {
                            kouVar = new nou(d00Var.a, kluVar.b(), d00Var.d);
                            qouVarU = kouVar;
                        } else {
                            qouVarU = null;
                        }
                    } else if (kluVar instanceof elu) {
                        l22 l22Var = ((elu) kluVar).a;
                        if (l22Var.b.equals(fn9Var)) {
                            kouVar = new kou(l22Var.a.a, kluVar.b());
                            qouVarU = kouVar;
                        } else {
                            qouVarU = null;
                        }
                    }
                }
                if (qouVarU == null) {
                    vouVar = null;
                } else {
                    Long lA = kluVar.a();
                    if (lA == null) {
                        xtyVar = null;
                    } else {
                        if (lA.longValue() <= 0) {
                            lA = null;
                        }
                        if (lA != null) {
                            vu9 vu9Var = wu9.c;
                            xtyVar = new xty(bb20.H0(lA.longValue(), cv9.SECONDS));
                        } else {
                            xtyVar = null;
                        }
                    }
                    vouVar = new vou(qouVarU, xtyVar, true);
                }
                if (vouVar != null) {
                    arrayList.add(vouVar);
                }
            }
            k530.a();
            return null;
        }
        return arrayList;
    }

    public String n(long j) {
        ri1 ri1Var = ri1.a;
        Application application = (Application) this.d;
        ri1Var.getClass();
        return new oeg(ri1.a(application), d6e.j(j, "v3/profile_photos/", "/image"), feg.c, null, null, false, null, true, false, null, null, null, null, null, null, 65400).p;
    }

    @Override // defpackage.zt40
    public void o(int i, boolean z, String str, String str2) {
        a850 a850Var = (a850) this.b;
        gt40 gt40Var = (gt40) this.c;
        e840 e840Var = (e840) this.d;
        if (!z) {
            StringBuilder sbM = yjx.m(i, "Html video Web View failed to load. Error code: ", ", Description: ", str, ", Failing URL: ");
            sbM.append(str2);
            e840Var.b(new zzeez(1, sbM.toString()));
        } else {
            if (a850Var.a.a != null && gt40Var.q() != null) {
                gt40Var.q().d4(a850Var.a.a);
            }
            e840Var.c();
        }
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task task) {
        ((jq30) this.b).removeCallbacksAndMessages(null);
        hey heyVar = (hey) this.c;
        if (task.isSuccessful()) {
            heyVar.d(task.getResult());
        } else {
            if (task.isCanceled()) {
                ((s740) this.d).a.b(null);
                return;
            }
            Exception exception = task.getException();
            Objects.requireNonNull(exception);
            heyVar.c(exception);
        }
    }

    @Override // defpackage.t5e
    public void onFailure(Throwable th) {
        boolean z = th instanceof CancellationException;
        tw3 tw3Var = (tw3) this.c;
        if (z) {
            oo3.D(null, tw3Var.b(new aux(((String) this.d).concat(" cancelled."), th)));
        } else {
            tw3Var.a(null);
        }
    }

    @Override // defpackage.t5e
    public void onSuccess(Object obj) {
        k4q.V((lpi) this.b, (tw3) this.c);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object p(String str, String str2, yk6 yk6Var) {
        zew zewVar;
        Object objA;
        if (yk6Var instanceof zew) {
            zewVar = (zew) yk6Var;
            int i = zewVar.j;
            if ((i & Level.ALL_INT) != 0) {
                zewVar.j = i - Level.ALL_INT;
            } else {
                zewVar = new zew(this, yk6Var);
            }
        } else {
            zewVar = new zew(this, yk6Var);
        }
        Object obj = zewVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = zewVar.j;
        Continuation continuation = null;
        if (i2 == 0) {
            hzg.W(obj);
            yza yzaVar = (yza) this.c;
            afw afwVar = new afw(this, str, str2, null);
            lpn lpnVar = new lpn(2, continuation, HttpConstants.CR);
            zewVar.j = 1;
            objA = yzaVar.a(afwVar, lpnVar, zewVar);
            if (objA == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
            objA = ((gct) obj).b;
        }
        Throwable thB = gct.b(objA);
        if (thB == null) {
            return new xew((com.alltrails.alltrails.community.service.feed.models.a) objA);
        }
        y.i("SingleFeedPostRepository", "Problem loading single feed post", thB);
        return wew.a;
    }

    public void q(vyv vyvVar, Bitmap bitmap, gyv gyvVar, boolean z, Function0 function0) {
        e3w e3wVar;
        Object f3wVar;
        vyvVar.getClass();
        gyvVar.getClass();
        Continuation continuation = null;
        if (vyvVar.equals(nyv.e)) {
            f3wVar = new a3w(bitmap, gyvVar);
        } else if (vyvVar.equals(qyv.e)) {
            f3wVar = new d3w(bitmap, gyvVar);
        } else if (vyvVar.equals(ryv.e)) {
            if (z) {
                f3wVar = new f3w(bitmap, "", gyvVar);
            } else {
                e3wVar = new e3w(vyvVar, bitmap, gyvVar, "");
                f3wVar = e3wVar;
            }
        } else if (vyvVar.equals(uyv.e) || vyvVar.equals(syv.e) || vyvVar.equals(pyv.e) || vyvVar.equals(tyv.e)) {
            e3wVar = new e3w(vyvVar, bitmap, gyvVar, "");
            f3wVar = e3wVar;
        } else {
            if (!vyvVar.equals(oyv.e)) {
                k530.a();
                return;
            }
            f3wVar = null;
        }
        ln1.f0((mr4) this.b, null, null, new k3v(f3wVar, function0, this, continuation, (byte) 9), 3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object r(yk6 yk6Var) {
        vwy vwyVar;
        if (yk6Var instanceof vwy) {
            vwyVar = (vwy) yk6Var;
            int i = vwyVar.j;
            if ((i & Level.ALL_INT) != 0) {
                vwyVar.j = i - Level.ALL_INT;
            } else {
                vwyVar = new vwy(this, yk6Var);
            }
        } else {
            vwyVar = new vwy(this, yk6Var);
        }
        Object objB = vwyVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = vwyVar.j;
        if (i2 == 0) {
            hzg.W(objB);
            qf4 qf4Var = (qf4) this.c;
            vwyVar.j = 1;
            objB = qf4Var.a.b(ggc.NavigatorNetworkTrafficReduced, vwyVar);
            if (objB == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objB);
        }
        boolean zBooleanValue = ((Boolean) objB).booleanValue();
        if (zBooleanValue) {
            ((lz0) ((wvh) this.b).get()).a();
            tfj.b(((ofy) this.d).a(), "ToggleThirdPartyAnalyticsUseCaseImpl", "Paused analytics.", null, 12);
        } else if (zBooleanValue) {
            k530.a();
            return null;
        }
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object s(yk6 yk6Var) {
        wwy wwyVar;
        if (yk6Var instanceof wwy) {
            wwyVar = (wwy) yk6Var;
            int i = wwyVar.j;
            if ((i & Level.ALL_INT) != 0) {
                wwyVar.j = i - Level.ALL_INT;
            } else {
                wwyVar = new wwy(this, yk6Var);
            }
        } else {
            wwyVar = new wwy(this, yk6Var);
        }
        Object objB = wwyVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = wwyVar.j;
        if (i2 == 0) {
            hzg.W(objB);
            qf4 qf4Var = (qf4) this.c;
            wwyVar.j = 1;
            objB = qf4Var.a.b(ggc.NavigatorNetworkTrafficReduced, wwyVar);
            if (objB == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objB);
        }
        boolean zBooleanValue = ((Boolean) objB).booleanValue();
        if (zBooleanValue) {
            ((lz0) ((wvh) this.b).get()).b();
            tfj.b(((ofy) this.d).a(), "ToggleThirdPartyAnalyticsUseCaseImpl", "Resumed analytics.", null, 12);
        } else if (zBooleanValue) {
            k530.a();
            return null;
        }
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x00a8  */
    public b7y t(w7y w7yVar, b7y b7yVar) {
        boolean z;
        int i;
        int i2;
        v8y v8yVar = w7yVar.b;
        b7yVar.getClass();
        boolean z2 = w7yVar.a != z8y.None;
        long j = v8yVar.a;
        a7y a7yVar = new a7y(0, v8yVar.a, n(j), v8yVar.c, v8yVar.d, true, false);
        s9 s9Var = (s9) this.b;
        hm2 hm2Var = s9Var.a;
        hm2 hm2Var2 = s9Var.a;
        ws10 ws10Var = hm2Var.k;
        ws10Var.getClass();
        boolean zR = ws10Var.r(v8yVar.a);
        List<w8y> list = w7yVar.c;
        ArrayList arrayList = new ArrayList(jz4.q(10, list));
        for (w8y w8yVar : list) {
            tfj tfjVarA = ((ofy) this.c).a();
            StringBuilder sbP = fbu.p(w8yVar.a, "trace taggedUser ", " owner ");
            sbP.append(j);
            tfj.b(tfjVarA, "TagalongViewStateFactory", sbP.toString(), null, 12);
            long j2 = w8yVar.a;
            String strN = n(j2);
            String str = w8yVar.c;
            String str2 = w8yVar.d;
            ws10 ws10Var2 = hm2Var2.k;
            ws10Var2.getClass();
            if (ws10Var2.p() != j) {
                ws10 ws10Var3 = hm2Var2.k;
                ws10Var3.getClass();
                if (ws10Var3.p() == j2) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = true;
            }
            long j3 = w8yVar.a;
            ws10 ws10Var4 = hm2Var2.k;
            ws10Var4.getClass();
            boolean zR2 = ws10Var4.r(j);
            ws10 ws10Var5 = hm2Var2.k;
            ws10Var5.getClass();
            boolean zR3 = ws10Var5.r(j3);
            if (zR2) {
                i2 = R.string.tagalong_drawer_cta_remove;
            } else {
                if (zR3) {
                    i2 = R.string.tagalong_drawer_cta_leave;
                } else {
                    i = 0;
                }
                arrayList.add(new a7y(i, j3, strN, str, str2, false, z));
            }
            i = i2;
            arrayList.add(new a7y(i, j3, strN, str, str2, false, z));
        }
        return b7y.a(b7yVar, false, z2, false, zR, a7yVar, arrayList, 1);
    }

    @Override // defpackage.es30
    public void u() {
        ((es30) this.b).u();
    }

    @Override // defpackage.es30
    public xs30 v(int i, int i2) {
        SparseArray sparseArray = (SparseArray) this.d;
        es30 es30Var = (es30) this.b;
        if (i2 != 3) {
            return es30Var.v(i, i2);
        }
        lx30 lx30Var = (lx30) sparseArray.get(i);
        if (lx30Var != null) {
            return lx30Var;
        }
        lx30 lx30Var2 = new lx30(es30Var.v(i, 3), (jx30) this.c);
        sparseArray.put(i, lx30Var2);
        return lx30Var2;
    }

    @Override // defpackage.es30
    public void w(rs30 rs30Var) {
        ((es30) this.b).w(rs30Var);
    }

    public i8y x(w7y w7yVar, i8y i8yVar) {
        w7yVar.getClass();
        i8yVar.getClass();
        vei veiVarB = kotlin.collections.a.b();
        veiVarB.add(w7yVar.b);
        for (w8y w8yVar : w7yVar.c) {
            w8yVar.getClass();
            veiVarB.add(w8yVar);
        }
        vei veiVarA = kotlin.collections.a.a(veiVarB);
        ArrayList arrayList = new ArrayList(jz4.q(10, veiVarA));
        ListIterator listIterator = veiVarA.listIterator(0);
        while (true) {
            uei ueiVar = (uei) listIterator;
            if (!ueiVar.hasNext()) {
                break;
            }
            x8y x8yVar = (x8y) ueiVar.next();
            arrayList.add(new h8y(x8yVar.a(), x8yVar.b(), n(x8yVar.b()), x8yVar.c()));
        }
        return i8y.c(i8yVar, arrayList, w7yVar.a != z8y.None, false, 4);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0059  */
    public void y(hp50 hp50Var, fp50 fp50Var, int i, zzebk zzebkVar, long j) {
        String strGroup;
        f000 f000VarA = ((pa50) this.d).a();
        f000VarA.B("gqi", hp50Var.b);
        f000VarA.H(fp50Var);
        f000VarA.B("action", "adapter_status");
        f000VarA.B("adapter_l", String.valueOf(j));
        f000VarA.B("sc", Integer.toString(i));
        m950 m950Var = null;
        if (zzebkVar != null) {
            f000VarA.B("arec", Integer.toString(zzebkVar.c.b));
            kq50 kq50Var = (kq50) this.b;
            String message = zzebkVar.getMessage();
            Pattern pattern = kq50Var.a;
            if (pattern == null || message == null) {
                strGroup = null;
            } else {
                Matcher matcher = pattern.matcher(message);
                if (matcher.find()) {
                    strGroup = matcher.group();
                } else {
                    strGroup = null;
                }
            }
            if (strGroup != null) {
                f000VarA.B("areec", strGroup);
            }
        }
        n950 n950Var = (n950) this.c;
        Iterator it = fp50Var.t.iterator();
        while (it.hasNext()) {
            m950 m950VarA = n950Var.a((String) it.next());
            if (m950VarA != null) {
                m950Var = m950VarA;
                break;
            }
        }
        if (m950Var != null) {
            f000VarA.B("ancn", m950Var.a);
            zzbqr zzbqrVar = m950Var.b;
            if (zzbqrVar != null) {
                f000VarA.B("adapter_v", zzbqrVar.toString());
            }
            zzbqr zzbqrVar2 = m950Var.c;
            if (zzbqrVar2 != null) {
                f000VarA.B("adapter_sv", zzbqrVar2.toString());
            }
        }
        f000VarA.Q();
    }

    public lpi z(ne20 ne20Var, ko50 ko50Var, l050 l050Var) {
        lpi lpiVarE;
        lpi lpiVarB;
        xq50 xq50Var = (xq50) this.b;
        Executor executor = (Executor) this.c;
        gi40 gi40Var = new gi40(xq50Var, l050Var, executor);
        ho50 ho50Var = (ho50) gi40Var.f;
        if (ho50Var == null) {
            if (((Boolean) jc40.a.e()).booleanValue()) {
                nz40 nz40VarG = l050Var.g();
                zzfcj zzfcjVar = (zzfcj) xq50Var.d;
                gbl gblVar = nz40VarG.i;
                qr50 qr50VarC = nz40VarG.c.a(gblVar.r(), ur50.GET_CACHE_KEY).G(new df40(nz40VarG, zzfcjVar, (byte) 3)).C();
                ug10 ug10Var = new ug10(nz40VarG, (byte) 10);
                byte b = 0;
                qr50VarC.k(new d660(qr50VarC, ug10Var, b), nz40VarG.j);
                lpiVarB = ha50.b(ha50.g(a660.r(qr50VarC), new go50(gi40Var, (byte) 1), executor), zzdwr.class, new go50(gi40Var, b), executor);
            } else {
                ho50 ho50Var2 = new ho50(null, gi40Var.G());
                gi40Var.f = ho50Var2;
                lpiVarB = ha50.e(ho50Var2);
            }
            lpiVarE = ha50.g(lpiVarB, new ew30((byte) 18), executor);
        } else {
            lpiVarE = ha50.e(ho50Var);
        }
        return ha50.b(ha50.h(a660.r(lpiVarE), new df40(this, l050Var, (byte) 12), executor), Exception.class, new ew30((byte) 17), executor);
    }

    public tnt(cj40 cj40Var, bj40 bj40Var, ej40 ej40Var) {
        this.c = cj40Var;
        this.d = bj40Var;
        this.b = ej40Var;
    }

    public tnt(zp50 zp50Var, fp50 fp50Var, String str) {
        this.b = zp50Var;
        this.c = fp50Var;
        this.d = str == null ? "com.google.ads.mediation.admob.AdMobAdapter" : str;
    }

    public tnt(xq50 xq50Var, pp40 pp40Var) {
        this.d = new iyu((byte) 27);
        this.b = xq50Var;
        this.c = pp40Var;
    }

    public tnt(Context context, int i) {
        this.b = (i & 1) != 0 ? null : context;
        this.c = "https://api.sprig.com";
        this.d = new OkHttpClient();
    }

    public tnt(String str) {
        r570 r570Var = new r570();
        r570Var.a("video/mp2t");
        r570Var.c(str);
        this.b = new r670(r570Var);
    }

    public tnt(es30 es30Var, jx30 jx30Var) {
        this.b = es30Var;
        this.c = jx30Var;
        this.d = new SparseArray();
    }

    public tnt(coc cocVar, rlc rlcVar, yza yzaVar) {
        cocVar.getClass();
        yzaVar.getClass();
        this.b = cocVar;
        this.c = yzaVar;
        this.d = rlcVar;
    }

    public tnt(g830 g830Var, fvn fvnVar, ynn ynnVar) {
        g830Var.getClass();
        this.b = g830Var;
        this.c = fvnVar;
        this.d = ynnVar;
    }

    public tnt(mr4 mr4Var) {
        this.b = mr4Var;
        m4w m4wVarC = cn1.c(0, 0, null, 7);
        this.c = m4wVarC;
        this.d = oo3.r(m4wVarC);
    }

    public tnt(s9 s9Var, ofy ofyVar, Application application) {
        s9Var.getClass();
        ofyVar.getClass();
        this.b = s9Var;
        this.c = ofyVar;
        this.d = application;
    }

    public tnt(fmu fmuVar, ybp ybpVar, vhi vhiVar) {
        ybpVar.getClass();
        this.b = fmuVar;
        this.c = ybpVar;
        this.d = vhiVar;
    }

    public tnt(nq00 nq00Var, s0o s0oVar, io6 io6Var) {
        nq00Var.getClass();
        s0oVar.getClass();
        io6Var.getClass();
        this.b = nq00Var;
        this.c = s0oVar;
        this.d = io6Var;
    }

    public /* synthetic */ tnt(Object obj, Object obj2, Object obj3) {
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public /* synthetic */ tnt(Intent intent, Intent[] intentArr, int i) {
        this(intent, (i & 2) != 0 ? null : intentArr, (Object) null);
    }
}

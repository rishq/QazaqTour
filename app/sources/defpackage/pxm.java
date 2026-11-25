package defpackage;

import android.app.ActivityOptions;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Bundle;
import android.os.RemoteException;
import android.view.View;
import android.view.Window;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.media3.exoplayer.drm.DrmSession$DrmSessionException;
import ch.qos.logback.classic.Level;
import coil.memory.MemoryCache$Key;
import com.android.installreferrer.api.InstallReferrerClient;
import com.android.installreferrer.api.InstallReferrerStateListener;
import com.android.installreferrer.api.ReferrerDetails;
import com.mapbox.bindgen.Expected;
import com.mapbox.geojson.Feature;
import com.mapbox.maps.QueriedRenderedFeature;
import com.mapbox.maps.QueryRenderedFeaturesCallback;
import io.netty.handler.codec.http.HttpHeaders;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.zip.GZIPInputStream;
import java.util.zip.ZipInputStream;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import retrofit2.HttpException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class pxm implements e0l, x88, t5e, a74, iw3, ugg, t8, wdx, QueryRenderedFeaturesCallback, InstallReferrerStateListener {
    public static final ghe c = new ghe(1);
    public Object b;

    public pxm(byte b) {
        n1l n1lVar;
        switch (b) {
            case 21:
                this.b = al6.O(xtd.d);
                break;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                this.b = new skd(this);
                break;
            case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                this.b = new HashSet();
                break;
            default:
                try {
                    n1lVar = (n1l) Class.forName("androidx.health.platform.client.proto.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused) {
                    n1lVar = c;
                }
                n1l[] n1lVarArr = {ghe.b, n1lVar};
                joj jojVar = new joj();
                jojVar.a = n1lVarArr;
                Charset charset = cwg.a;
                this.b = jojVar;
                break;
        }
    }

    public static void n(List list) {
        Iterator it = list.iterator();
        if (it.hasNext()) {
            throw u.e(it);
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public Object B(uve uveVar, pau pauVar, List list, yk6 yk6Var) {
        sve sveVar;
        if (yk6Var instanceof sve) {
            sveVar = (sve) yk6Var;
            int i = sveVar.l;
            if ((i & Level.ALL_INT) != 0) {
                sveVar.l = i - Level.ALL_INT;
            } else {
                sveVar = new sve(this, yk6Var);
            }
        } else {
            sveVar = new sve(this, yk6Var);
        }
        sve sveVar2 = sveVar;
        Object objN = sveVar2.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = sveVar2.l;
        if (i2 == 0) {
            hzg.W(objN);
            if (uveVar.b.isEmpty()) {
                return new wdt(y9a.b, uveVar.a);
            }
            i550 i550Var = (i550) this.b;
            ArrayList arrayList = uveVar.b;
            tve tveVar = tve.b;
            sveVar2.h = uveVar;
            sveVar2.i = list;
            sveVar2.l = 1;
            objN = i550Var.n(arrayList, pauVar, true, tveVar, sveVar2);
            if (objN == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            list = sveVar2.i;
            uveVar = sveVar2.h;
            hzg.W(objN);
        }
        un3 un3Var = (un3) objN;
        if (un3Var != null) {
            if (un3Var instanceof sn3) {
                return null;
            }
            if (un3Var instanceof tn3) {
                tn3 tn3Var = (tn3) un3Var;
                list.addAll(tn3Var.b);
                return new wdt(tn3Var.a, uveVar.a);
            }
        }
        k530.a();
        return null;
    }

    public Bundle C() {
        return ((ActivityOptions) this.b).toBundle();
    }

    @Override // defpackage.x88
    public Object a() {
        ByteBuffer byteBuffer = (ByteBuffer) this.b;
        byteBuffer.position(0);
        return byteBuffer;
    }

    @Override // defpackage.iw3
    public void d(wv3 wv3Var, lbt lbtVar) {
        boolean zB = lbtVar.a.b();
        je5 je5Var = (je5) this.b;
        if (zB) {
            je5Var.complete(lbtVar.b);
        } else {
            je5Var.completeExceptionally(new HttpException(lbtVar));
        }
    }

    @Override // defpackage.wdx
    public fyk e(MemoryCache$Key memoryCache$Key) {
        return null;
    }

    @Override // defpackage.e0l
    public void f(dzk dzkVar, boolean z) {
        ((il1) this.b).s(dzkVar);
    }

    @Override // defpackage.a74
    public void g(Typeface typeface) {
        az4 az4Var = (az4) this.b;
        if (az4Var.n(typeface)) {
            az4Var.j(false);
        }
    }

    @Override // defpackage.wdx
    public void h(MemoryCache$Key memoryCache$Key, Bitmap bitmap, Map map) {
        ((uv20) this.b).c(memoryCache$Key, bitmap, map, eo1.t(bitmap));
    }

    @Override // defpackage.ugg
    public qi6 i() {
        return (qi6) ((v2y) this.b).getValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object j(String str, String str2, yk6 yk6Var) {
        lhf lhfVar;
        if (yk6Var instanceof lhf) {
            lhfVar = (lhf) yk6Var;
            int i = lhfVar.j;
            if ((i & Level.ALL_INT) != 0) {
                lhfVar.j = i - Level.ALL_INT;
            } else {
                lhfVar = new lhf(this, yk6Var);
            }
        } else {
            lhfVar = new lhf(this, yk6Var);
        }
        Object objA = lhfVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = lhfVar.j;
        if (i2 == 0) {
            hzg.W(objA);
            m0h m0hVar = (m0h) this.b;
            lhfVar.j = 1;
            objA = m0hVar.a(str, str2, lhfVar);
            if (objA == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objA);
        }
        f0h f0hVar = (f0h) objA;
        if (f0hVar instanceof e0h) {
            e0h e0hVar = (e0h) f0hVar;
            return new jhf(e0hVar.a, e0hVar.b);
        }
        if (Intrinsics.f(f0hVar, d0h.a)) {
            return ihf.a;
        }
        k530.a();
        return null;
    }

    @Override // defpackage.e0l
    public boolean l(dzk dzkVar) {
        Window.Callback callback = ((il1) this.b).m.getCallback();
        if (callback == null) {
            return true;
        }
        callback.onMenuOpened(108, dzkVar);
        return true;
    }

    public zof m(h40 h40Var, int i) {
        gn3 gn3Var = (gn3) this.b;
        long j = h40Var.a;
        ri1 ri1Var = ri1.a;
        Context context = gn3Var.b;
        ri1Var.getClass();
        String strA = ri1.a(context);
        beg begVar = beg.c;
        return new zof(i, ml6.C(j, strA, z7v.a("VSVyEmxVWhNSCAQKbj1aG3k0ZlRQJWEbbzV0EX85XAs="), i), null);
    }

    public boolean o(cmj cmjVar, boolean z) {
        HashSet hashSet = (HashSet) this.b;
        if (!z) {
            return hashSet.remove(cmjVar);
        }
        if (Build.VERSION.SDK_INT >= cmjVar.minRequiredSdkVersion) {
            return hashSet.add(cmjVar);
        }
        ygj.b(String.format("%s is not supported pre SDK %d", cmjVar.name(), Integer.valueOf(cmjVar.minRequiredSdkVersion)));
        return false;
    }

    @Override // defpackage.t5e
    public void onFailure(Throwable th) {
        synchronized (((o84) this.b).b) {
            try {
                ((u2y) ((o84) this.b).e).q();
                int iOrdinal = ((m84) ((o84) this.b).l).ordinal();
                if ((iOrdinal == 4 || iOrdinal == 5 || iOrdinal == 6) && !(th instanceof CancellationException)) {
                    chj.d0("CaptureSession", "Opening session with fail " + ((m84) ((o84) this.b).l), th);
                    ((o84) this.b).h();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.android.installreferrer.api.InstallReferrerStateListener
    public void onInstallReferrerSetupFinished(int i) {
        if (qp6.a.contains(this)) {
            return;
        }
        try {
            if (i != 0) {
                if (i != 2) {
                    return;
                }
                y8c.a().getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).edit().putBoolean("is_referrer_updated", true).apply();
                return;
            }
            try {
                ReferrerDetails installReferrer = ((InstallReferrerClient) this.b).getInstallReferrer();
                installReferrer.getClass();
                String installReferrer2 = installReferrer.getInstallReferrer();
                if (installReferrer2 != null && (StringsKt.L(installReferrer2, "fb", false) || StringsKt.L(installReferrer2, "facebook", false))) {
                    ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = ao1.c;
                    y8c.a().getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).edit().putString("install_referrer", installReferrer2).apply();
                }
                y8c.a().getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).edit().putBoolean("is_referrer_updated", true).apply();
            } catch (RemoteException unused) {
            }
        } catch (Throwable th) {
            qp6.a(this, th);
        }
    }

    @Override // defpackage.t5e
    public void onSuccess(Object obj) {
    }

    @Override // defpackage.t8
    public boolean p(View view) {
        DrawerLayout drawerLayout = (DrawerLayout) this.b;
        if (!DrawerLayout.i(view) || drawerLayout.f(view) == 2) {
            return false;
        }
        drawerLayout.b(view);
        return true;
    }

    public void q(h1j h1jVar, bo20 bo20Var) {
        h1jVar.getClass();
        bo20Var.getClass();
        if (h1jVar != h1j.PREPEND && h1jVar != h1j.APPEND) {
            bwm.s(h1jVar, "invalid load type for reset: ");
            return;
        }
        skd skdVar = (skd) this.b;
        synchronized (((iyu) skdVar.e)) {
            ouf oufVar = (ouf) skdVar.b;
            ouf oufVar2 = (ouf) skdVar.c;
            if (h1jVar == h1j.PREPEND) {
                oufVar.a(bo20Var);
            } else {
                oufVar2.a(bo20Var);
            }
            Unit unit = Unit.a;
            Unit unit2 = Unit.a;
        }
    }

    public hmj r(Context context, String str, InputStream inputStream, String str2, String str3) {
        hmj hmjVarH;
        iwc iwcVar;
        owm owmVar = (owm) this.b;
        if (str2 == null) {
            str2 = HttpHeaders.Values.APPLICATION_JSON;
        }
        if (str2.contains("application/zip") || str2.contains("application/x-zip") || str2.contains("application/x-zip-compressed") || str.split("\\?")[0].endsWith(".lottie")) {
            ygj.a();
            iwc iwcVar2 = iwc.ZIP;
            hmjVarH = str3 != null ? jlj.h(context, new ZipInputStream(new FileInputStream(owmVar.m0(str, inputStream, iwcVar2))), str) : jlj.h(context, new ZipInputStream(inputStream), null);
            iwcVar = iwcVar2;
        } else if (str2.contains("application/gzip") || str2.contains("application/x-gzip") || str.split("\\?")[0].endsWith(".tgs")) {
            ygj.a();
            iwcVar = iwc.GZIP;
            if (str3 != null) {
                GZIPInputStream gZIPInputStream = new GZIPInputStream(new FileInputStream(owmVar.m0(str, inputStream, iwcVar)));
                HashMap map = jlj.a;
                hmjVarH = jlj.e(t3o.b(gZIPInputStream), str);
            } else {
                GZIPInputStream gZIPInputStream2 = new GZIPInputStream(inputStream);
                HashMap map2 = jlj.a;
                hmjVarH = jlj.e(t3o.b(gZIPInputStream2), null);
            }
        } else {
            ygj.a();
            iwcVar = iwc.JSON;
            if (str3 != null) {
                FileInputStream fileInputStream = new FileInputStream(owmVar.m0(str, inputStream, iwcVar).getAbsolutePath());
                HashMap map3 = jlj.a;
                hmjVarH = jlj.e(t3o.b(fileInputStream), str);
            } else {
                HashMap map4 = jlj.a;
                hmjVarH = jlj.e(t3o.b(inputStream), null);
            }
        }
        if (str3 != null && hmjVarH.a != null) {
            File file = new File(owmVar.j0(), owm.a0(str, iwcVar, true));
            File file2 = new File(file.getAbsolutePath().replace(".temp", ""));
            boolean zRenameTo = file.renameTo(file2);
            file2.toString();
            ygj.a();
            if (!zRenameTo) {
                ygj.b("Unable to rename cache file " + file.getAbsolutePath() + " to " + file2.getAbsolutePath() + ".");
            }
        }
        return hmjVarH;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [y9a] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.ArrayList] */
    @Override // com.mapbox.maps.QueryRenderedFeaturesCallback
    public void run(Expected expected) {
        Object arrayList;
        expected.getClass();
        List list = (List) expected.getValue();
        if (list != null) {
            arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Feature feature = ((QueriedRenderedFeature) it.next()).getQueriedFeature().getFeature();
                if (feature != null) {
                    arrayList.add(feature);
                }
            }
        } else {
            arrayList = y9a.b;
        }
        bgu bguVar = (bgu) this.b;
        ect ectVar = gct.c;
        bguVar.resumeWith(arrayList);
    }

    public o0e s() {
        return null;
    }

    public DrmSession$DrmSessionException t() {
        return (DrmSession$DrmSessionException) this.b;
    }

    @Override // defpackage.iw3
    public void u(wv3 wv3Var, Throwable th) {
        ((je5) this.b).completeExceptionally(th);
    }

    public UUID v() {
        return gs3.a;
    }

    public int w() {
        return 1;
    }

    public rj00 x(b40 b40Var, Integer num) {
        List<xwt> routes;
        b40Var.getClass();
        if (num != null) {
            xwt xwtVar = (xwt) CollectionsKt.W(num.intValue(), b40Var.getRoutes());
            if (xwtVar == null || (routes = a.c(xwtVar)) == null) {
                tfj.h((tfj) this.b, "CreateTrailSessionFromMapUseCase", "focusedSegmentIndex " + num + " out of bounds for map " + b40Var.getRemoteId(), null, null, null, 28);
                routes = b40Var.getRoutes();
            }
        } else {
            routes = b40Var.getRoutes();
        }
        List<xwt> list = routes;
        ArrayList arrayList = new ArrayList(jz4.q(10, list));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            List<bci> lineSegments = ((xwt) it.next()).getLineSegments();
            lineSegments.getClass();
            ArrayList arrayList2 = new ArrayList();
            for (bci bciVar : lineSegments) {
                vtq polyline = bciVar.getPolyline();
                String pointsData = polyline != null ? polyline.getPointsData() : null;
                vtq polyline2 = bciVar.getPolyline();
                String indexedElevationData = polyline2 != null ? polyline2.getIndexedElevationData() : null;
                Pair pair = (pointsData == null || indexedElevationData == null) ? null : new Pair(pointsData, indexedElevationData);
                if (pair != null) {
                    arrayList2.add(pair);
                }
            }
            Pair pairS = jz4.s(arrayList2);
            arrayList.add(new sj00((List) pairS.b, (List) pairS.c));
        }
        try {
            if (arrayList.isEmpty()) {
                return null;
            }
            return new rj00(arrayList);
        } catch (Exception e) {
            tfj.k((tfj) this.b, "CreateTrailSessionFromMapUseCase", d6e.i(b40Var.getRemoteId(), "Failed to create TrailSession for map "), e, null, null, 24);
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0054  */
    /* JADX WARN: Code duplicated, block: B:19:0x0075 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x0076  */
    /* JADX WARN: Code duplicated, block: B:23:0x007d  */
    /* JADX WARN: Code duplicated, block: B:25:0x0080  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0076 -> B:21:0x0079). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public java.lang.Object y(defpackage.yk6 r9, defpackage.pau r10, java.util.ArrayList r11) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof defpackage.rve
            if (r0 == 0) goto L13
            r0 = r9
            rve r0 = (defpackage.rve) r0
            int r1 = r0.o
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.o = r1
            goto L18
        L13:
            rve r0 = new rve
            r0.<init>(r8, r9)
        L18:
            java.lang.Object r9 = r0.m
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.o
            r3 = 1
            if (r2 == 0) goto L3e
            if (r2 != r3) goto L37
            java.util.Iterator r10 = r0.l
            java.util.List r11 = r0.k
            java.util.List r11 = (java.util.List) r11
            java.util.List r2 = r0.j
            java.util.List r2 = (java.util.List) r2
            java.util.List r4 = r0.i
            java.util.List r4 = (java.util.List) r4
            pau r5 = r0.h
            defpackage.hzg.W(r9)
            goto L79
        L37:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r8)
            r8 = 0
            return r8
        L3e:
            java.util.ArrayList r9 = defpackage.rr4.y(r9)
            vei r2 = kotlin.collections.a.b()
            java.util.Iterator r11 = r11.iterator()
            r4 = r9
            r9 = r10
            r10 = r11
            r11 = r2
        L4e:
            boolean r5 = r10.hasNext()
            if (r5 == 0) goto L85
            java.lang.Object r5 = r10.next()
            uve r5 = (defpackage.uve) r5
            r0.h = r9
            r6 = r4
            java.util.List r6 = (java.util.List) r6
            r0.i = r6
            r6 = r2
            java.util.List r6 = (java.util.List) r6
            r0.j = r6
            r6 = r11
            java.util.List r6 = (java.util.List) r6
            r0.k = r6
            r0.l = r10
            r0.o = r3
            java.lang.Object r5 = r8.B(r5, r9, r4, r0)
            if (r5 != r1) goto L76
            return r1
        L76:
            r7 = r5
            r5 = r9
            r9 = r7
        L79:
            wdt r9 = (defpackage.wdt) r9
            if (r9 != 0) goto L80
            vdt r8 = defpackage.vdt.a
            return r8
        L80:
            r11.add(r9)
            r9 = r5
            goto L4e
        L85:
            vei r8 = kotlin.collections.a.a(r2)
            xdt r9 = new xdt
            r9.<init>(r8, r4)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pxm.y(yk6, pau, java.util.ArrayList):java.lang.Object");
    }

    public boolean z(cmj cmjVar) {
        return ((HashSet) this.b).contains(cmjVar);
    }

    @Override // defpackage.x88
    public void c() {
    }

    @Override // com.android.installreferrer.api.InstallReferrerStateListener
    public void onInstallReferrerServiceDisconnected() {
    }

    public void A(kt9 kt9Var) {
    }

    @Override // defpackage.wdx
    public void b(int i) {
    }

    public void k(kt9 kt9Var) {
    }

    public /* synthetic */ pxm(Object obj, Object obj2) {
        this.b = obj;
    }

    public pxm(tfj tfjVar) {
        tfjVar.getClass();
        this.b = tfjVar;
    }

    public /* synthetic */ pxm(Object obj) {
        this.b = obj;
    }
}

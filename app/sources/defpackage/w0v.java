package defpackage;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.media.ImageWriter;
import android.net.Uri;
import android.os.PowerManager;
import android.text.Layout;
import android.util.Log;
import android.view.Surface;
import android.view.View;
import android.widget.TextView;
import androidx.camera.core.ImageCaptureException;
import androidx.viewpager2.widget.ViewPager2;
import com.qazaqtour.seemoreview.SeeMoreView;
import com.qazaqtour.tagcloud.TagCloud;
import com.facebook.AccessToken;
import com.userleap.internal.ui.SprigNestedScrollView;
import io.netty.util.internal.shaded.org.jctools.util.Pow2;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;
import java.util.Timer;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function0;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class w0v implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ w0v(Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        int lineCount;
        Uri uriBuild;
        PowerManager.WakeLock wakeLock;
        int maxHeight;
        int i;
        int i2 = 4;
        String string = null;
        int i3 = 0;
        switch (this.b) {
            case 0:
                bal balVar = (bal) this.c;
                stg stgVar = (stg) this.d;
                fxm fxmVar = ((rua) balVar.h()).c;
                uos uosVar = tos.a;
                azm azmVar = (azm) stgVar.b(uosVar.b(azm.class));
                if (azmVar != null) {
                    fxmVar.N(azmVar);
                }
                wym wymVar = (wym) stgVar.b(uosVar.b(wym.class));
                if (wymVar != null) {
                    fxmVar.N(wymVar);
                }
                fxmVar.J0();
                return;
            case 1:
                TextView textView = (TextView) this.c;
                TextView textView2 = (TextView) this.d;
                int i4 = SeeMoreView.C;
                Layout layout = textView.getLayout();
                if (layout == null || (lineCount = layout.getLineCount()) <= 0) {
                    return;
                }
                if (layout.getEllipsisCount(lineCount - 1) > 0) {
                    textView2.setVisibility(0);
                    return;
                } else {
                    textView2.setVisibility(8);
                    return;
                }
            case 2:
                axw axwVar = (axw) this.c;
                SurfaceTexture surfaceTexture = (SurfaceTexture) this.d;
                int i5 = axw.m;
                SurfaceTexture surfaceTexture2 = axwVar.h;
                Surface surface = axwVar.i;
                Surface surface2 = new Surface(surfaceTexture);
                axwVar.h = surfaceTexture;
                axwVar.i = surface2;
                Iterator it = axwVar.b.iterator();
                while (it.hasNext()) {
                    ((g2b) it.next()).b.P(surface2);
                }
                if (surfaceTexture2 != null) {
                    surfaceTexture2.release();
                }
                if (surface != null) {
                    surface.release();
                    return;
                }
                return;
            case 3:
                j3h j3hVar = (j3h) this.c;
                k9x k9xVar = (k9x) this.d;
                xp30 xp30Var = (xp30) ((vl40) j3hVar.c).g;
                xp30Var.getClass();
                ivf ivfVar = (ivf) xp30Var.b;
                ln1.F(ivfVar.c);
                sfg sfgVar = k9xVar.e;
                HashSet hashSet = (HashSet) ivfVar.l;
                ofg ofgVarListIterator = sfgVar.listIterator(0);
                while (ofgVarListIterator.hasNext()) {
                    i9x i9xVar = (i9x) ofgVarListIterator.next();
                    Object obj = i9xVar.a;
                    j9x j9xVar = i9xVar.c;
                    String str = i9xVar.b;
                    if (hashSet.contains(obj) && !hashSet.contains(str)) {
                        nfg nfgVar = new nfg(i2);
                        nfg nfgVar2 = new nfg(i2);
                        sfg<ewf> sfgVar2 = (sfg) ivfVar.g;
                        xfg xfgVar = j9xVar.c;
                        for (ewf ewfVar : sfgVar2) {
                            Uri uri = (Uri) ewfVar.b.get(obj);
                            String str2 = ewfVar.a.b;
                            uri.getClass();
                            if (xfgVar.containsKey(str2)) {
                                uriBuild = (Uri) xfgVar.get(str2);
                                uriBuild.getClass();
                            } else {
                                uriBuild = ivf.g(uri, j9xVar).build();
                            }
                            if (uriBuild != null) {
                                nfgVar.b(uriBuild);
                                nfgVar2.b(uri);
                            }
                        }
                        ivf.j(i9xVar, (sfg) ivfVar.h, nfgVar, nfgVar2);
                        ivf.j(i9xVar, (sfg) ivfVar.i, nfgVar, nfgVar2);
                        ivf.j(i9xVar, (sfg) ivfVar.j, nfgVar, nfgVar2);
                        hashSet.add(str);
                        ox50 ox50Var = (ox50) ivfVar.e;
                        cqs cqsVarG = nfgVar.g();
                        cqs cqsVarG2 = nfgVar2.g();
                        HashMap map = ((mn8) ox50Var.c).e;
                        ln1.F(cqsVarG.e == cqsVarG2.e);
                        for (int i6 = 0; i6 < cqsVarG.e; i6++) {
                            ln8 ln8Var = (ln8) map.get(cqsVarG2.get(i6));
                            ln8Var.getClass();
                            Uri uri2 = (Uri) cqsVarG.get(i6);
                            ln8Var.a.b.put(str, uri2);
                            HashMap map2 = ln8Var.b;
                            kn8 kn8Var = (kn8) map2.get(uri2);
                            if (kn8Var == null) {
                                map2.put(uri2, new kn8(ln8Var.d, uri2, str));
                            } else {
                                kn8Var.c.add(str);
                            }
                            map.put(uri2, ln8Var);
                        }
                        i2 = 4;
                    }
                }
                ivfVar.k = k9xVar.d;
                ivfVar.k(-9223372036854775807L);
                return;
            case 4:
                ((s96) ((AtomicReference) this.d).get()).accept(new iv2((ttx) this.c));
                return;
            case 5:
                TagCloud.e((TagCloud) this.c, (View) this.d);
                return;
            case 6:
                ((oay) this.c).f.remove((y7t) this.d);
                return;
            case 7:
                nv2 nv2Var = (nv2) this.c;
                ImageCaptureException imageCaptureException = (ImageCaptureException) this.d;
                bbg bbgVar = nv2Var.d;
                if (bbgVar != null) {
                    bbgVar.d(imageCaptureException);
                    return;
                } else {
                    k530.f("One and only one callback is allowed.");
                    return;
                }
            case 8:
                nv2 nv2Var2 = (nv2) this.c;
                icg icgVar = (icg) this.d;
                bbg bbgVar2 = nv2Var2.d;
                Objects.requireNonNull(bbgVar2);
                Objects.requireNonNull(icgVar);
                bbgVar2.c(icgVar);
                return;
            case 9:
                nv2 nv2Var3 = (nv2) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                bbg bbgVar3 = nv2Var3.d;
                if (bbgVar3 != null) {
                    bbgVar3.e(bitmap);
                    return;
                }
                return;
            case 10:
                tpy tpyVar = (tpy) this.c;
                cux cuxVar = (cux) this.d;
                cux cuxVar2 = tpyVar.h;
                if (cuxVar2 != null && cuxVar2 == cuxVar) {
                    tpyVar.h = null;
                    tpyVar.g = null;
                }
                v90 v90Var = tpyVar.l;
                if (v90Var != null) {
                    v90Var.h();
                    tpyVar.l = null;
                    return;
                }
                return;
            case 11:
                vke vkeVar = (vke) this.c;
                CountDownLatch countDownLatch = (CountDownLatch) this.d;
                try {
                    vkeVar.run();
                    return;
                } finally {
                    countDownLatch.countDown();
                }
            case 12:
                View view = (View) this.c;
                ViewPager2 viewPager2 = (ViewPager2) this.d;
                view.measure(View.MeasureSpec.makeMeasureSpec(viewPager2.getWidth(), Pow2.MAX_POW2), View.MeasureSpec.makeMeasureSpec(0, 0));
                y.a("TopContent", "measured child: w: " + view.getMeasuredWidth() + " h: " + view.getMeasuredHeight());
                viewPager2.getLayoutParams().height = view.getMeasuredHeight();
                viewPager2.requestLayout();
                return;
            case 13:
                Runnable runnable = (Runnable) this.c;
                imv imvVar = (imv) this.d;
                try {
                    runnable.run();
                    return;
                } finally {
                    imvVar.a();
                }
            case 14:
                vd2 vd2Var = (vd2) this.c;
                String str3 = (String) this.d;
                g2b g2bVar = vd2Var.b;
                String str4 = va20.a;
                cl8 cl8Var = g2bVar.b.s;
                fz0 fz0VarN = cl8Var.N();
                cl8Var.O(fz0VarN, 1019, new ok8(fz0VarN, str3, (byte) 2));
                return;
            case 15:
                vd2 vd2Var2 = (vd2) this.c;
                pi20 pi20Var = (pi20) this.d;
                g2b g2bVar2 = vd2Var2.b;
                String str5 = va20.a;
                m2b m2bVar = g2bVar2.b;
                m2bVar.i0 = pi20Var;
                m2bVar.m.f(25, new au6(pi20Var, (byte) 26));
                return;
            case 16:
                vd2 vd2Var3 = (vd2) this.c;
                es4 es4Var = (es4) this.d;
                g2b g2bVar3 = vd2Var3.b;
                String str6 = va20.a;
                g2bVar3.b.G.u(es4Var);
                return;
            case 17:
                pk20 pk20Var = (pk20) this.c;
                ok20 ok20Var = (ok20) this.d;
                try {
                    if (qp6.a.contains(pk20.class)) {
                        return;
                    }
                    try {
                        Timer timer = pk20Var.c;
                        if (timer != null) {
                            timer.cancel();
                        }
                        pk20Var.d = null;
                        Timer timer2 = new Timer();
                        timer2.scheduleAtFixedRate(ok20Var, 0L, 1000L);
                        pk20Var.c = timer2;
                        return;
                    } catch (Exception e) {
                        Log.e(pk20.e, "Error scheduling indexing job", e);
                        return;
                    }
                } catch (Throwable th) {
                    qp6.a(pk20.class, th);
                    return;
                }
            case 18:
                String str7 = (String) this.c;
                pk20 pk20Var2 = (pk20) this.d;
                if (qp6.a.contains(pk20.class)) {
                    return;
                }
                try {
                    str7.getClass();
                    byte[] bytes = str7.getBytes(Charsets.UTF_8);
                    bytes.getClass();
                    try {
                        MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                        messageDigest.getClass();
                        messageDigest.update(bytes);
                        byte[] bArrDigest = messageDigest.digest();
                        StringBuilder sb = new StringBuilder();
                        bArrDigest.getClass();
                        int length = bArrDigest.length;
                        while (i3 < length) {
                            byte b = bArrDigest[i3];
                            i3++;
                            sb.append(Integer.toHexString((b >> 4) & 15));
                            sb.append(Integer.toHexString(b & 15));
                        }
                        string = sb.toString();
                    } catch (NoSuchAlgorithmException unused) {
                    }
                    Date date = AccessToken.m;
                    AccessToken accessTokenW = hzg.w();
                    if (string == null || !string.equals(pk20Var2.d)) {
                        String str8 = pk20.e;
                        pk20Var2.b(r9j.G(str7, accessTokenW, y8c.b()), string);
                        return;
                    }
                    return;
                } catch (Throwable th2) {
                    qp6.a(pk20.class, th2);
                    return;
                }
            case 19:
                String str9 = (String) this.c;
                String str10 = (String) this.d;
                str10.getClass();
                HashSet hashSet2 = tl20.f;
                mcj.b0(str9, str10, new float[0]);
                return;
            case 20:
                on20 on20Var = (on20) this.c;
                View[] viewArr = (View[]) this.d;
                if (on20Var.p != -1) {
                    for (View view2 : viewArr) {
                        view2.setTag(on20Var.p, Long.valueOf(System.nanoTime()));
                    }
                }
                if (on20Var.q != -1) {
                    int length2 = viewArr.length;
                    while (i3 < length2) {
                        viewArr[i3].setTag(on20Var.q, null);
                        i3++;
                    }
                    return;
                }
                return;
            case 21:
                mq20 mq20Var = (mq20) this.c;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.d;
                g620 g620Var = (g620) mq20Var.d;
                if (atomicBoolean.get()) {
                    new Thread(new w0v(g620Var, atomicBoolean, (byte) 22), "ExoPlayer:WakeLockManager").start();
                    return;
                }
                return;
            case 22:
                g620 g620Var2 = (g620) this.c;
                AtomicBoolean atomicBoolean2 = (AtomicBoolean) this.d;
                synchronized (g620Var2) {
                    if (atomicBoolean2.get() && (wakeLock = (PowerManager.WakeLock) g620Var2.d) != null) {
                        wakeLock.release();
                    }
                    break;
                }
                return;
            case 23:
                qa30 qa30Var = (qa30) this.c;
                m7i m7iVar = (m7i) this.d;
                if (qa30Var.d) {
                    return;
                }
                qa30Var.e = m7iVar;
                m7iVar.a(qa30Var);
                return;
            case 24:
                wfu wfuVar = (wfu) this.c;
                hys hysVar = (hys) this.d;
                wfuVar.a();
                ((AtomicBoolean) hysVar.d).set(false);
                ImageWriter imageWriter = (ImageWriter) hysVar.c;
                if (imageWriter != null) {
                    imageWriter.close();
                    return;
                }
                return;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                bg30 bg30Var = (bg30) this.c;
                Function0 function0 = (Function0) this.d;
                bg30Var.getClass();
                long jNanoTime = System.nanoTime();
                try {
                    function0.invoke();
                    return;
                } finally {
                    bg30Var.a = (System.nanoTime() - jNanoTime) + bg30Var.a;
                }
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                View view3 = (View) this.c;
                oi30 oi30Var = (oi30) this.d;
                SprigNestedScrollView sprigNestedScrollView = view3 instanceof SprigNestedScrollView ? (SprigNestedScrollView) view3 : null;
                if (sprigNestedScrollView != null) {
                    sprigNestedScrollView.scrollTo(0, 0);
                }
                oi30Var.b(0);
                view3.requestLayout();
                return;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                Activity activity = (Activity) this.c;
                oi30 oi30Var2 = (oi30) this.d;
                try {
                    zk30.b.getClass();
                    int contentHeight = zk30.u().getContentHeight();
                    if (contentHeight <= 0) {
                        return;
                    }
                    float f = activity.getResources().getDisplayMetrics().density;
                    SprigNestedScrollView sprigNestedScrollView2 = oi30Var2.f;
                    if (sprigNestedScrollView2 == null || contentHeight <= (maxHeight = (int) (sprigNestedScrollView2.getMaxHeight() / f)) || (i = oi30Var2.r) <= 0) {
                        return;
                    }
                    int i7 = contentHeight - i;
                    if (i7 < 0) {
                        i7 = 0;
                    }
                    int i8 = maxHeight - i7;
                    if (i8 >= 0) {
                        i3 = i8;
                    }
                    oi30Var2.r = i3;
                    oi30.d(Integer.valueOf(maxHeight));
                    zk30.u().c(i3);
                    return;
                } catch (Exception unused2) {
                    return;
                }
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                ((oi30) this.c).k((Rect) this.d);
                return;
            default:
                AtomicBoolean atomicBoolean3 = (AtomicBoolean) this.c;
                aiv aivVar = (aiv) this.d;
                if (atomicBoolean3.compareAndSet(false, true)) {
                    si30 si30Var = si30.a;
                    si30.c("getDismissOnPageChange timed out, proceeding with default (true)", ezw.WARNING, 0, 4);
                    zk30.b.getClass();
                    zk30.u().setDismissOnPageChangeListener(null);
                    aivVar.invoke(Boolean.TRUE);
                    return;
                }
                return;
        }
    }
}

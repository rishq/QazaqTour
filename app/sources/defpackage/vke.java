package defpackage;

import android.app.ActivityManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.SurfaceTexture;
import android.os.Parcel;
import android.os.PowerManager;
import android.os.RemoteException;
import android.os.StatFs;
import android.os.SystemClock;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Log;
import android.view.Surface;
import androidx.media3.ui.PlayerView;
import com.airbnb.lottie.LottieAnimationView;
import com.qazaqtour.qazaqtour.ui.map.MapDownloadIndicatorView;
import com.qazaqtour.qazaqtour.ui.util.HackyViewPager;
import com.qazaqtour.informativealertdialog.InformativeAlertDialogFragment;
import com.mapbox.maps.NativeMapImpl;
import io.github.crow_misia.libyuv.Yuv;
import io.ktor.server.netty.cio.NettyHttpResponsePipeline;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class vke implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ vke(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    /* JADX WARN: Code duplicated, block: B:132:0x0253 A[Catch: all -> 0x0219, TryCatch #3 {, blocks: (B:104:0x020e, B:106:0x0212, B:113:0x021e, B:117:0x0225, B:123:0x0230, B:125:0x0234, B:127:0x023a, B:129:0x0244, B:131:0x024e, B:133:0x025f, B:132:0x0253, B:134:0x0261, B:136:0x0274, B:138:0x027c), top: B:227:0x020e }] */
    @Override // java.lang.Runnable
    public final void run() {
        String strH;
        TelephonyManager telephonyManager;
        byte b = this.b;
        long length = 0;
        Continuation continuation = null;
        byte b2 = 0;
        Object obj = this.c;
        switch (b) {
            case 0:
                fle fleVar = (fle) obj;
                fleVar.T.removeCallbacksAndMessages(null);
                fleVar.Q.clear();
                fleVar.o(fleVar.O);
                fleVar.o(fleVar.P);
                return;
            case 1:
                int i = HackyViewPager.z1;
                ((HackyViewPager) obj).requestLayout();
                return;
            case 2:
                r6g r6gVar = (r6g) obj;
                try {
                    ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
                    ActivityManager.getMyMemoryState(runningAppProcessInfo);
                    int i2 = runningAppProcessInfo.importance;
                    b2 = (i2 == 100 || i2 == 125 || i2 == 200) ? (byte) 1 : (byte) 0;
                    r6gVar.getClass();
                    Parcel parcelObtain = Parcel.obtain();
                    try {
                        parcelObtain.writeInterfaceToken("androidx.health.platform.client.impl.sdkservice.IGetIsInForegroundCallback");
                        parcelObtain.writeInt(b2);
                        r6gVar.b.transact(1, parcelObtain, null, 1);
                        return;
                    } finally {
                        parcelObtain.recycle();
                    }
                } catch (RemoteException e) {
                    Log.e("tlf", "HealthDataSdkService#getIsInForeground failed: " + e.getMessage());
                    return;
                }
            case 3:
                ((kvf) obj).v();
                return;
            case 4:
                ((ckg) obj).b();
                return;
            case 5:
                ((InformativeAlertDialogFragment) obj).requireView().performHapticFeedback(1);
                return;
            case 6:
                zt9 zt9Var = (zt9) obj;
                long availableBytes = ((StatFs) ((a5x) zt9Var.e).a.getValue()).getAvailableBytes();
                b8a b8aVar = new b8a(b2);
                File[] fileArrListFiles = ((File) ((v2y) zt9Var.g).getValue()).listFiles(b8aVar);
                if (fileArrListFiles == null) {
                    fileArrListFiles = new File[0];
                }
                Object value = ((v2y) zt9Var.f).getValue();
                value.getClass();
                File[] fileArrListFiles2 = ((File) value).listFiles(b8aVar);
                if (fileArrListFiles2 == null) {
                    fileArrListFiles2 = new File[0];
                }
                ArrayList arrayListS0 = CollectionsKt.s0(w52.X(fileArrListFiles), w52.X(fileArrListFiles2));
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : arrayListS0) {
                    if (((File) obj2).isFile()) {
                        arrayList.add(obj2);
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    length += ((File) it.next()).length();
                }
                Map mapE = sjk.e(new Pair("emb.storage.used", String.valueOf(length)), new Pair("emb.storage.available", String.valueOf(availableBytes)));
                g8a g8aVar = (g8a) zt9Var.d;
                g8aVar.getClass();
                g8aVar.c.putAll(mapE);
                return;
            case 7:
                m45 m45Var = (m45) obj;
                m45Var.y();
                xs4 xs4Var = (xs4) m45Var.e;
                Set<wt2> setKeySet = (HashSet) m45Var.i;
                synchronized (xs4Var.d) {
                    if (setKeySet == null) {
                        try {
                            setKeySet = ((HashMap) xs4Var.c).keySet();
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    for (wt2 wt2Var : setKeySet) {
                        if (((HashMap) xs4Var.c).containsKey(wt2Var)) {
                            xs4Var.O((r7i) ((HashMap) xs4Var.c).get(wt2Var));
                        }
                    }
                    break;
                }
                return;
            case 8:
                eri eriVar = (eri) obj;
                if (eriVar.f) {
                    eriVar.d.j(eriVar);
                    eriVar.f = false;
                }
                eriVar.h = null;
                return;
            case 9:
                ib20.b((ByteArrayInputStream) obj);
                return;
            case 10:
                MapDownloadIndicatorView.h((MapDownloadIndicatorView) obj);
                return;
            case 11:
                LottieAnimationView lottieAnimationView = (LottieAnimationView) obj;
                int i3 = MapDownloadIndicatorView.n;
                lottieAnimationView.o.add(zkj.PLAY_OPTION);
                lottieAnimationView.i.o();
                return;
            case 12:
                NativeMapImpl._set_sizeSet_$lambda$1((NativeMapImpl) obj);
                return;
            case 13:
                ((NettyHttpResponsePipeline) obj).flushIfNeeded$ktor_server_netty();
                return;
            case 14:
                n0n n0nVar = (n0n) obj;
                ml8 ml8Var = (ml8) n0nVar.a.get();
                if (ml8Var != null) {
                    int iC = n0nVar.c.c();
                    nl8 nl8Var = ml8Var.a;
                    synchronized (nl8Var) {
                        int i4 = nl8Var.n;
                        if (i4 == 0 || nl8Var.e) {
                            if (i4 != iC || nl8Var.o == null) {
                                nl8Var.n = iC;
                                if (iC != 1 && iC != 0 && iC != 8) {
                                    if (nl8Var.o == null) {
                                        Context context = nl8Var.a;
                                        String str = va20.a;
                                        if (context == null || (telephonyManager = (TelephonyManager) context.getSystemService("phone")) == null) {
                                            strH = yqk.H(Locale.getDefault().getCountry());
                                        } else {
                                            String networkCountryIso = telephonyManager.getNetworkCountryIso();
                                            if (TextUtils.isEmpty(networkCountryIso)) {
                                                strH = yqk.H(Locale.getDefault().getCountry());
                                            } else {
                                                strH = yqk.H(networkCountryIso);
                                            }
                                        }
                                        nl8Var.o = strH;
                                    }
                                    nl8Var.l = nl8Var.c(iC);
                                    nl8Var.d.getClass();
                                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                                    nl8Var.d(nl8Var.i, nl8Var.g > 0 ? (int) (jElapsedRealtime - nl8Var.h) : 0, nl8Var.l);
                                    nl8Var.h = jElapsedRealtime;
                                    nl8Var.i = 0L;
                                    nl8Var.k = 0L;
                                    nl8Var.j = 0L;
                                    ujw ujwVar = nl8Var.f;
                                    ((ArrayList) ujwVar.a).clear();
                                    ujwVar.b = -1;
                                    ujwVar.c = 0;
                                    ujwVar.d = 0;
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    }
                }
                return;
            case 15:
                Yuv.INSTANCE.freeNativeBuffer((ByteBuffer) obj);
                return;
            case 16:
                ((thq) obj).m--;
                return;
            case 17:
                ((kiq) obj).s();
                return;
            case 18:
                ((PlayerView) obj).invalidate();
                return;
            case 19:
                dxq dxqVar = (dxq) obj;
                PowerManager powerManager = (PowerManager) dxqVar.q.invoke();
                if (powerManager != null) {
                    dxqVar.k(powerManager.isPowerSaveMode());
                    return;
                }
                return;
            case 20:
                ((h4r) obj).p();
                return;
            case 21:
                uut uutVar = (uut) obj;
                boolean z = uutVar.c > 0;
                if (uutVar.o.compareAndSet(false, true) && z) {
                    ln1.f0(uutVar.l.j(), uutVar.r, null, new jvt(uutVar, continuation, b2), 2);
                    return;
                }
                return;
            case 22:
                zt9 zt9Var2 = (zt9) obj;
                zt9Var2.g = null;
                zt9Var2.f = null;
                ((fru) zt9Var2.d).invoke();
                return;
            case 23:
                ((qz3) obj).a();
                return;
            case 24:
                rxu rxuVar = (rxu) obj;
                if (rxuVar.h != pxu.SETTLING) {
                    rxuVar.b();
                    return;
                }
                long j = rxuVar.m;
                if (j == 0) {
                    j = rxuVar.n;
                }
                rxuVar.a(j, mxu.TIMED_OUT);
                return;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                w4x w4xVar = (w4x) obj;
                Long l = w4xVar.c;
                if (l != null) {
                    long jLongValue = l.longValue();
                    Long l2 = w4xVar.d;
                    if (l2 != null) {
                        long jLongValue2 = l2.longValue();
                        if (w4xVar.j.compareAndSet(false, true)) {
                            bqj bqjVar = new bqj();
                            bqjVar.put("ended-in-foreground", String.valueOf(w4xVar.g));
                            bqjVar.put("thread-name", w4xVar.e);
                            Integer num = (Integer) w4xVar.b.getValue();
                            if (num != null) {
                            }
                            bqjVar.putAll(w4xVar.a());
                            zti.K(w4xVar.a, "sdk-init", jLongValue, jLongValue2, null, null, null, bqjVar.b(), null, 632);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                pvv pvvVar = (pvv) obj;
                if (pvvVar.b) {
                    if (SystemClock.uptimeMillis() - pvvVar.a < ((ovv) pvvVar.d).a()) {
                        pvvVar.e();
                        return;
                    }
                    pvvVar.b = false;
                    nld nldVar = (nld) pvvVar.e;
                    long j2 = pvvVar.a;
                    switch (nldVar.b) {
                        case 0:
                            old oldVar = (old) nldVar.c;
                            if (oldVar.l) {
                                oldVar.q = TimeUnit.MILLISECONDS.toNanos(j2);
                                oldVar.l = false;
                                oldVar.m = true;
                                pvv pvvVar2 = oldVar.k;
                                pvvVar2.b = false;
                                pvvVar2.a = 0L;
                                ((xp30) pvvVar2.c).y().removeCallbacks((vke) pvvVar2.f);
                                return;
                            }
                            return;
                        default:
                            rxu rxuVar2 = (rxu) nldVar.c;
                            if (rxuVar2.h != pxu.SETTLING) {
                                return;
                            }
                            rxuVar2.a(j2, mxu.SETTLED);
                            return;
                    }
                }
                return;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                c9j c9jVar = (c9j) obj;
                synchronized (((ArrayDeque) c9jVar.d)) {
                    SharedPreferences.Editor editorEdit = ((SharedPreferences) c9jVar.c).edit();
                    StringBuilder sb = new StringBuilder();
                    Iterator it2 = ((ArrayDeque) c9jVar.d).iterator();
                    while (it2.hasNext()) {
                        sb.append((String) it2.next());
                        sb.append(",");
                    }
                    editorEdit.putString("topic_operation_queue", sb.toString()).commit();
                    break;
                }
                return;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                axw axwVar = (axw) obj;
                int i5 = axw.m;
                Surface surface = axwVar.i;
                if (surface != null) {
                    Iterator it3 = axwVar.b.iterator();
                    while (it3.hasNext()) {
                        ((g2b) it3.next()).b.P(null);
                    }
                }
                SurfaceTexture surfaceTexture = axwVar.h;
                if (surfaceTexture != null) {
                    surfaceTexture.release();
                }
                if (surface != null) {
                    surface.release();
                }
                axwVar.h = null;
                axwVar.i = null;
                return;
            default:
                tu9 tu9Var = (tu9) ((hys) obj).e;
                if (tu9Var != null) {
                    Iterator it4 = tu9Var.values().iterator();
                    while (it4.hasNext()) {
                        ((otx) it4.next()).b();
                    }
                    return;
                }
                return;
        }
    }
}

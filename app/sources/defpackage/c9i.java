package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.graphics.Bitmap;
import android.media.metrics.NetworkEvent;
import android.media.metrics.PlaybackErrorEvent;
import android.media.metrics.PlaybackMetrics;
import android.media.metrics.PlaybackStateEvent;
import android.media.metrics.TrackChangeEvent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import androidx.camera.core.ImageCaptureException;
import androidx.compose.ui.platform.ComposeView;
import androidx.media3.ui.PlayerView;
import com.airbnb.lottie.LottieAnimationView;
import com.qazaqtour.qazaqtour.ui.map.MapDownloadIndicatorView;
import com.mapbox.common.LifecycleState;
import com.mapbox.common.LifecycleUtils;
import com.mapbox.maps.renderer.MapboxRenderThread;
import com.mapbox.maps.renderer.RenderEvent;
import io.ktor.server.netty.http2.NettyHttp2ApplicationResponse;
import io.ktor.server.response.ResponsePushBuilder;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.a;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class c9i implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ c9i(Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:61:0x015f  */
    /* JADX WARN: Code duplicated, block: B:77:0x0185  */
    /* JADX WARN: Code duplicated, block: B:78:0x0187  */
    /* JADX WARN: Code duplicated, block: B:79:0x0189  */
    /* JADX WARN: Code duplicated, block: B:81:0x0190  */
    /* JADX WARN: Code duplicated, block: B:82:0x0192  */
    /* JADX WARN: Code duplicated, block: B:84:0x0198  */
    /* JADX WARN: Code duplicated, block: B:85:0x019a  */
    /* JADX WARN: Code duplicated, block: B:86:0x019c  */
    @Override // java.lang.Runnable
    public final void run() throws Exception {
        byte b = 5;
        byte b2 = 8;
        byte b3 = 9;
        byte b4 = 7;
        switch (this.b) {
            case 0:
                LifecycleUtils.getLifecycleState$lambda$24$lambda$20$lambda$19$lambda$18((Function1) this.c, (LifecycleState) this.d);
                return;
            case 1:
                xme xmeVar = (xme) this.c;
                n4r n4rVar = (n4r) this.d;
                dri driVar = (dri) ((mgl) xmeVar.b).d();
                if (driVar == null) {
                    return;
                }
                n4rVar.a(driVar.a);
                return;
            case 2:
                Map.Entry entry = (Map.Entry) this.c;
                dri driVar2 = (dri) this.d;
                pgn pgnVar = (pgn) entry.getKey();
                driVar2.getClass();
                pgnVar.a(driVar2.a);
                return;
            case 3:
                vhj vhjVar = (vhj) this.c;
                Bundle bundle = (Bundle) this.d;
                if (qp6.a.contains(vhj.class)) {
                    return;
                }
                try {
                    vhjVar.b.C(bundle, "fb_mobile_login_heartbeat");
                    return;
                } catch (Throwable th) {
                    qp6.a(vhj.class, th);
                    return;
                }
            case 4:
                MapDownloadIndicatorView mapDownloadIndicatorView = (MapDownloadIndicatorView) this.c;
                kyj kyjVar = (kyj) this.d;
                int i = MapDownloadIndicatorView.n;
                LottieAnimationView lottieAnimationViewE = mapDownloadIndicatorView.e(kyjVar);
                if (lottieAnimationViewE != null) {
                    lottieAnimationViewE.o.add(zkj.PLAY_OPTION);
                    lottieAnimationViewE.i.m();
                    return;
                }
                return;
            case 5:
                MapboxRenderThread.postNonRenderEvent$lambda$23((MapboxRenderThread) this.c, (RenderEvent) this.d);
                return;
            case 6:
                vks.m((vks) this.c, (mgl) this.d);
                return;
            case 7:
                ((sqk) this.c).Z((TrackChangeEvent) this.d);
                return;
            case 8:
                ((sqk) this.c).W((NetworkEvent) this.d);
                return;
            case 9:
                ((sqk) this.c).X((PlaybackErrorEvent) this.d);
                return;
            case 10:
                ((sqk) this.c).V((PlaybackMetrics) this.d);
                return;
            case 11:
                ((sqk) this.c).Y((PlaybackStateEvent) this.d);
                return;
            case 12:
                ((q96) this.c).accept((erk) this.d);
                return;
            case 13:
                ((kcg) this.d).i((r2l) this.c);
                return;
            case 14:
                View view = (View) this.c;
                c3l c3lVar = (c3l) this.d;
                if (qp6.a.contains(c3l.class)) {
                    return;
                }
                try {
                    if (view instanceof EditText) {
                        c3lVar.b(view);
                        return;
                    }
                    return;
                } catch (Throwable th2) {
                    qp6.a(c3l.class, th2);
                    return;
                }
            case 15:
                NettyHttp2ApplicationResponse.push$lambda$3((NettyHttp2ApplicationResponse) this.c, (ResponsePushBuilder) this.d);
                return;
            case 16:
                o0n o0nVar = (o0n) this.c;
                Context context = (Context) this.d;
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
                context.registerReceiver(new fl1(o0nVar, b), intentFilter);
                return;
            case 17:
                fl1 fl1Var = (fl1) this.c;
                Context context2 = (Context) this.d;
                o0n o0nVar2 = (o0n) fl1Var.b;
                ConnectivityManager connectivityManager = (ConnectivityManager) context2.getSystemService("connectivity");
                if (connectivityManager == null) {
                    b2 = 0;
                } else {
                    try {
                        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                            b2 = 1;
                        } else {
                            int type = activeNetworkInfo.getType();
                            if (type == 0) {
                                switch (activeNetworkInfo.getSubtype()) {
                                    case 1:
                                    case 2:
                                        b2 = 3;
                                        break;
                                    case 3:
                                    case 4:
                                    case 5:
                                    case 6:
                                    case 7:
                                    case 8:
                                    case 9:
                                    case 10:
                                    case 11:
                                    case 12:
                                    case 14:
                                    case 15:
                                    case 17:
                                        b2 = 4;
                                        break;
                                    case 13:
                                        b2 = 5;
                                        break;
                                    case 16:
                                    case 19:
                                    default:
                                        b2 = 6;
                                        break;
                                    case 18:
                                        b2 = 2;
                                        break;
                                    case 20:
                                        if (Build.VERSION.SDK_INT >= 29) {
                                            b2 = 0;
                                        } else {
                                            b2 = 9;
                                        }
                                        break;
                                }
                            } else if (type == 1) {
                                b2 = 2;
                            } else if (type == 4 || type == 5) {
                                switch (activeNetworkInfo.getSubtype()) {
                                    case 1:
                                    case 2:
                                        b2 = 3;
                                        break;
                                    case 3:
                                    case 4:
                                    case 5:
                                    case 6:
                                    case 7:
                                    case 8:
                                    case 9:
                                    case 10:
                                    case 11:
                                    case 12:
                                    case 14:
                                    case 15:
                                    case 17:
                                        b2 = 4;
                                        break;
                                    case 13:
                                        b2 = 5;
                                        break;
                                    case 16:
                                    case 19:
                                    default:
                                        b2 = 6;
                                        break;
                                    case 18:
                                        b2 = 2;
                                        break;
                                    case 20:
                                        if (Build.VERSION.SDK_INT >= 29) {
                                            b2 = 0;
                                        } else {
                                            b2 = 9;
                                        }
                                        break;
                                }
                            } else if (type == 6) {
                                b2 = 5;
                            } else if (type == 9) {
                                b2 = 7;
                            }
                        }
                    } catch (SecurityException unused) {
                    }
                }
                if (Build.VERSION.SDK_INT < 31 || b2 != 5) {
                    o0nVar2.g(b2);
                    return;
                } else {
                    t41.b(context2, o0nVar2);
                    return;
                }
            case 18:
                String str = (String) this.c;
                zm1 zm1Var = (zm1) this.d;
                Set set = qp6.a;
                if (set.contains(w4o.class)) {
                    return;
                }
                try {
                    e0t e0tVar = e0t.b;
                    List listC = a.c(zm1Var);
                    if (!set.contains(e0t.class)) {
                        try {
                            listC.getClass();
                            e0t.b.O(b0t.CUSTOM_APP_EVENTS, str, listC);
                        } catch (Throwable th3) {
                            qp6.a(e0t.class, th3);
                        }
                        break;
                    }
                    return;
                } catch (Throwable th4) {
                    qp6.a(w4o.class, th4);
                    return;
                }
            case 19:
                tvp.a((tvp) this.c, (f32) this.d);
                return;
            case 20:
                PlayerView playerView = (PlayerView) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                int i2 = PlayerView.H;
                playerView.d(bitmap);
                return;
            case 21:
                bxq.a((bxq) this.c, (Context) this.d);
                return;
            case 22:
                ((g4r) this.c).f((cux) this.d);
                return;
            case 23:
                ((u4r) ((ymg) this.c).c).m.f((cux) this.d);
                return;
            case 24:
                ubr ubrVar = (ubr) this.c;
                icg icgVar = (icg) this.d;
                y7t y7tVar = ubrVar.g;
                egj.R();
                if (y7tVar.g) {
                    icgVar.close();
                    return;
                }
                oo3.D("onImageCaptured() must be called before onFinalResult()", y7tVar.c.c.isDone());
                y7tVar.a();
                nv2 nv2Var = y7tVar.a;
                nv2Var.c.execute(new w0v(nv2Var, icgVar, b2));
                return;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                ubr ubrVar2 = (ubr) this.c;
                Bitmap bitmap2 = (Bitmap) this.d;
                y7t y7tVar2 = ubrVar2.g;
                egj.R();
                if (y7tVar2.g) {
                    return;
                }
                nv2 nv2Var2 = y7tVar2.a;
                nv2Var2.c.execute(new w0v(nv2Var2, bitmap2, b3));
                return;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                ubr ubrVar3 = (ubr) this.c;
                ImageCaptureException imageCaptureException = (ImageCaptureException) this.d;
                y7t y7tVar3 = ubrVar3.g;
                egj.R();
                if (y7tVar3.g) {
                    return;
                }
                oo3.D("onImageCaptured() must be called before onFinalResult()", y7tVar3.c.c.isDone());
                y7tVar3.a();
                egj.R();
                nv2 nv2Var3 = y7tVar3.a;
                nv2Var3.c.execute(new w0v(nv2Var3, imageCaptureException, b4));
                return;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                wbr wbrVar = (wbr) this.c;
                r830 r830Var = (r830) this.d;
                synchronized (wbrVar.k) {
                    try {
                        Iterator it = wbrVar.j.iterator();
                        while (it.hasNext()) {
                            ((a0b) it.next()).a(r830Var, false);
                        }
                    } catch (Throwable th5) {
                        throw th5;
                    }
                    break;
                }
                return;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                ((tir) this.c).D((vav) this.d);
                return;
            default:
                ((ViewGroup) this.c).removeView((ComposeView) this.d);
                return;
        }
    }
}

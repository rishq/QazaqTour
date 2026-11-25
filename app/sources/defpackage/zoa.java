package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import androidx.health.platform.client.permission.Permission;
import androidx.health.platform.client.proto.p;
import com.mapbox.bindgen.Value;
import com.mapbox.maps.CameraState;
import com.mapbox.maps.MapboxLogger;
import com.mapbox.maps.StyleObjectInfo;
import com.mapbox.maps.extension.compose.MapState$Holder;
import com.mapbox.maps.extension.compose.style.sources.SourceState$Holder;
import com.mapbox.maps.plugin.gestures.generated.GesturesSettings;
import io.netty.handler.codec.http.HttpConstants;
import io.netty.handler.codec.http.multipart.DiskFileUpload;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.text.c;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class zoa extends unh implements Function1 {
    public static final zoa A;
    public static final zoa B;
    public static final zoa C;
    public static final zoa D;
    public static final zoa E;
    public static final zoa F;
    public static final zoa G;
    public static final zoa H;
    public static final zoa I;
    public static final zoa J;
    public static final zoa K;
    public static final zoa L;
    public static final zoa i;
    public static final zoa j;
    public static final zoa k;
    public static final zoa l;
    public static final zoa m;
    public static final zoa n;
    public static final zoa o;
    public static final zoa p;
    public static final zoa q;
    public static final zoa r;
    public static final zoa s;
    public static final zoa t;
    public static final zoa u;
    public static final zoa v;
    public static final zoa w;
    public static final zoa x;
    public static final zoa y;
    public static final zoa z;
    public final /* synthetic */ byte h;

    static {
        int i2 = 1;
        i = new zoa(i2, (byte) 0);
        j = new zoa(i2, (byte) 1);
        k = new zoa(i2, (byte) 2);
        l = new zoa(i2, (byte) 3);
        m = new zoa(i2, (byte) 4);
        n = new zoa(i2, (byte) 5);
        o = new zoa(i2, (byte) 6);
        p = new zoa(i2, (byte) 7);
        q = new zoa(i2, (byte) 8);
        r = new zoa(i2, (byte) 9);
        s = new zoa(i2, (byte) 10);
        t = new zoa(i2, (byte) 11);
        u = new zoa(i2, (byte) 12);
        v = new zoa(i2, HttpConstants.CR);
        w = new zoa(i2, (byte) 14);
        x = new zoa(i2, (byte) 15);
        y = new zoa(i2, (byte) 16);
        z = new zoa(i2, (byte) 17);
        A = new zoa(i2, (byte) 18);
        B = new zoa(i2, (byte) 19);
        C = new zoa(i2, (byte) 20);
        D = new zoa(i2, (byte) 21);
        E = new zoa(i2, (byte) 22);
        F = new zoa(i2, (byte) 23);
        G = new zoa(i2, (byte) 24);
        H = new zoa(i2, (byte) 25);
        I = new zoa(i2, (byte) 26);
        J = new zoa(i2, (byte) 27);
        K = new zoa(i2, (byte) 28);
        L = new zoa(i2, (byte) 29);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zoa(int i2, byte b) {
        super(i2);
        this.h = b;
    }

    /* JADX WARN: Code duplicated, block: B:126:0x0283 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:127:0x0285 A[LOOP:0: B:117:0x024e->B:127:0x0285, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:263:0x0288 A[SYNTHETIC] */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.h) {
            case 0:
                ((Number) obj).intValue();
                return 0;
            case 1:
                return Integer.valueOf((-((Number) obj).intValue()) / 2);
            case 2:
                return Integer.valueOf((-((Number) obj).intValue()) / 2);
            case 3:
                return bpa.c;
            case 4:
                String str = (String) obj;
                str.getClass();
                return Boolean.valueOf(c.m(str, DiskFileUpload.postfix, false));
            case 5:
                String str2 = (String) obj;
                str2.getClass();
                return Boolean.valueOf(!c.m(str2, ".properties", false));
            case 6:
                String str3 = (String) obj;
                str3.getClass();
                return Boolean.valueOf((c.m(str3, DiskFileUpload.postfix, false) || c.m(str3, ".properties", false)) ? false : true);
            case 7:
                JSONObject jSONObject = (JSONObject) obj;
                jSONObject.getClass();
                String string = jSONObject.toString();
                string.getClass();
                return c.q(string, WebViewProviderFactoryBoundaryInterface.MULTI_COOKIE_VALUE_SEPARATOR, "", false);
            case 8:
                return Unit.a;
            case 9:
                return Unit.a;
            case 10:
                SourceState$Holder sourceState$Holder = (SourceState$Holder) obj;
                sourceState$Holder.getClass();
                String str4 = sourceState$Holder.b;
                LinkedHashMap linkedHashMap = sourceState$Holder.c;
                lje ljeVar = sourceState$Holder.d;
                Pair pair = (Pair) linkedHashMap.get("maxzoom");
                ujj ujjVar = pair != null ? new ujj((Value) pair.c) : ujj.b;
                Pair pair2 = (Pair) linkedHashMap.get("minzoom");
                ujj ujjVar2 = pair2 != null ? new ujj((Value) pair2.c) : ujj.b;
                Pair pair3 = (Pair) linkedHashMap.get("attribution");
                jdx jdxVar = pair3 != null ? new jdx((Value) pair3.c) : jdx.b;
                Pair pair4 = (Pair) linkedHashMap.get("buffer");
                ujj ujjVar3 = pair4 != null ? new ujj((Value) pair4.c) : ujj.b;
                Pair pair5 = (Pair) linkedHashMap.get("tolerance");
                rl9 rl9Var = pair5 != null ? new rl9((Value) pair5.c) : rl9.b;
                Pair pair6 = (Pair) linkedHashMap.get("cluster");
                lg3 lg3Var = pair6 != null ? new lg3((Value) pair6.c) : lg3.b;
                Pair pair7 = (Pair) linkedHashMap.get("clusterRadius");
                ujj ujjVar4 = pair7 != null ? new ujj((Value) pair7.c) : ujj.b;
                Pair pair8 = (Pair) linkedHashMap.get("clusterMaxZoom");
                ujj ujjVar5 = pair8 != null ? new ujj((Value) pair8.c) : ujj.b;
                Pair pair9 = (Pair) linkedHashMap.get("clusterMinPoints");
                ujj ujjVar6 = pair9 != null ? new ujj((Value) pair9.c) : ujj.b;
                Pair pair10 = (Pair) linkedHashMap.get("clusterProperties");
                tr4 tr4Var = pair10 != null ? new tr4((Value) pair10.c) : tr4.b;
                Pair pair11 = (Pair) linkedHashMap.get("lineMetrics");
                lg3 lg3Var2 = pair11 != null ? new lg3((Value) pair11.c) : lg3.b;
                Pair pair12 = (Pair) linkedHashMap.get("generateId");
                lg3 lg3Var3 = pair12 != null ? new lg3((Value) pair12.c) : lg3.b;
                Pair pair13 = (Pair) linkedHashMap.get("promoteId");
                fjr fjrVar = pair13 != null ? new fjr((Value) pair13.c) : fjr.b;
                Pair pair14 = (Pair) linkedHashMap.get("autoMaxZoom");
                lg3 lg3Var4 = pair14 != null ? new lg3((Value) pair14.c) : lg3.b;
                Pair pair15 = (Pair) linkedHashMap.get("prefetch-zoom-delta");
                ujj ujjVar7 = pair15 != null ? new ujj((Value) pair15.c) : ujj.b;
                Pair pair16 = (Pair) linkedHashMap.get("tile-cache-budget");
                return new xje(str4, linkedHashMap, ljeVar, ujjVar, ujjVar2, jdxVar, ujjVar3, rl9Var, lg3Var, ujjVar4, ujjVar5, ujjVar6, tr4Var, lg3Var2, lg3Var3, fjrVar, lg3Var4, ujjVar7, pair16 != null ? new ksy((Value) pair16.c) : ksy.b);
            case 11:
                ValueAnimator valueAnimator = (ValueAnimator) obj;
                valueAnimator.getClass();
                valueAnimator.setDuration(0L);
                return Unit.a;
            case 12:
                ValueAnimator valueAnimator2 = (ValueAnimator) obj;
                valueAnimator2.getClass();
                valueAnimator2.setDuration(0L);
                return Unit.a;
            case 13:
                ValueAnimator valueAnimator3 = (ValueAnimator) obj;
                valueAnimator3.getClass();
                valueAnimator3.setDuration(0L);
                return Unit.a;
            case 14:
                ValueAnimator valueAnimator4 = (ValueAnimator) obj;
                valueAnimator4.getClass();
                valueAnimator4.setDuration(0L);
                return Unit.a;
            case 15:
                return Unit.a;
            case 16:
                yr9.o0((yr9) obj, vz4.i, 0L, 0L, 0.0f, null, null, 126);
                return Unit.a;
            case 17:
                String str5 = (String) obj;
                str5.getClass();
                dxp dxpVarQ = p.q();
                dxpVarQ.c();
                ((p) dxpVarQ.c).s(str5);
                return new Permission((p) dxpVarQ.b());
            case 18:
                return ((Permission) obj).c.p();
            case 19:
                Context context = (Context) obj;
                context.getClass();
                return new ckg(context);
            case 20:
                skr skrVar = (skr) obj;
                skrVar.getClass();
                return skrVar.a + " = " + skrVar.c;
            case 21:
                String id = ((StyleObjectInfo) obj).getId();
                id.getClass();
                return id;
            case 22:
                ldq ldqVar = (ldq) obj;
                if (ldqVar.e0()) {
                    ckj ckjVar = ldqVar.c;
                    if (!ckjVar.l) {
                        Function1 function1C = ldqVar.b.c();
                        nhl nhlVar = ckjVar.o;
                        if (function1C != null) {
                            ckjVar.y0(ldqVar, 9223372034707292159L, 0L);
                            ckjVar.h = function1C;
                        } else if (nhlVar != null) {
                            Object[] objArr = nhlVar.c;
                            long[] jArr = nhlVar.a;
                            int length = jArr.length - 2;
                            if (length >= 0) {
                                int i2 = 0;
                                while (true) {
                                    long j2 = jArr[i2];
                                    if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i3 = 8 - ((~(i2 - length)) >>> 31);
                                        for (int i4 = 0; i4 < i3; i4++) {
                                            if ((255 & j2) < 128) {
                                                ckjVar.V0((ohl) objArr[(i2 << 3) + i4]);
                                            }
                                            j2 >>= 8;
                                        }
                                        if (i3 == 8) {
                                            if (i2 != length) {
                                                i2++;
                                            }
                                        }
                                    } else if (i2 != length) {
                                        i2++;
                                    }
                                }
                            }
                            nhlVar.a();
                        }
                    }
                }
                return Unit.a;
            case 23:
                MapState$Holder mapState$Holder = (MapState$Holder) obj;
                mapState$Holder.getClass();
                Object obj2 = mapState$Holder.b.get("GesturesSettings");
                GesturesSettings gesturesSettings = obj2 instanceof GesturesSettings ? (GesturesSettings) obj2 : null;
                if (gesturesSettings == null) {
                    lyu lyuVar = lyu.HORIZONTAL_AND_VERTICAL;
                    Unit unit = Unit.a;
                    gesturesSettings = new GesturesSettings(true, true, true, true, true, lyuVar, true, true, true, null, true, true, true, true, true, 1.0f, true);
                }
                MapboxLogger.logD("MapState", "restore: " + gesturesSettings);
                return new obk(gesturesSettings);
            case 24:
                CameraState cameraState = (CameraState) obj;
                cameraState.getClass();
                return new rek(cameraState);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return Integer.valueOf(((Number) obj).intValue());
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                iq5 iq5Var = (iq5) obj;
                iq5Var.getClass();
                return Boolean.valueOf(iq5Var.o <= 0);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                ((Boolean) obj).getClass();
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                bwq bwqVar = (bwq) obj;
                if (bwqVar.isAttachedToWindow()) {
                    bwqVar.q();
                }
                return Unit.a;
            default:
                SourceState$Holder sourceState$Holder2 = (SourceState$Holder) obj;
                sourceState$Holder2.getClass();
                String str6 = sourceState$Holder2.b;
                LinkedHashMap linkedHashMap2 = sourceState$Holder2.c;
                Pair pair17 = (Pair) linkedHashMap2.get(RtspHeaders.Values.URL);
                jdx jdxVar2 = pair17 != null ? new jdx((Value) pair17.c) : jdx.b;
                Pair pair18 = (Pair) linkedHashMap2.get("tiles");
                cdx cdxVar = pair18 != null ? new cdx((Value) pair18.c) : cdx.b;
                Pair pair19 = (Pair) linkedHashMap2.get("bounds");
                ml9 ml9Var = pair19 != null ? new ml9((Value) pair19.c) : ml9.b;
                Pair pair20 = (Pair) linkedHashMap2.get("minzoom");
                ujj ujjVar8 = pair20 != null ? new ujj((Value) pair20.c) : ujj.b;
                Pair pair21 = (Pair) linkedHashMap2.get("maxzoom");
                ujj ujjVar9 = pair21 != null ? new ujj((Value) pair21.c) : ujj.b;
                Pair pair22 = (Pair) linkedHashMap2.get("tileSize");
                ujj ujjVar10 = pair22 != null ? new ujj((Value) pair22.c) : ujj.b;
                Pair pair23 = (Pair) linkedHashMap2.get("attribution");
                jdx jdxVar3 = pair23 != null ? new jdx((Value) pair23.c) : jdx.b;
                Pair pair24 = (Pair) linkedHashMap2.get("encoding");
                aba abaVar = pair24 != null ? new aba((Value) pair24.c) : aba.b;
                Pair pair25 = (Pair) linkedHashMap2.get("volatile");
                lg3 lg3Var5 = pair25 != null ? new lg3((Value) pair25.c) : lg3.b;
                Pair pair26 = (Pair) linkedHashMap2.get("prefetch-zoom-delta");
                ujj ujjVar11 = pair26 != null ? new ujj((Value) pair26.c) : ujj.b;
                Pair pair27 = (Pair) linkedHashMap2.get("tile-cache-budget");
                ksy ksyVar = pair27 != null ? new ksy((Value) pair27.c) : ksy.b;
                Pair pair28 = (Pair) linkedHashMap2.get("minimum-tile-update-interval");
                rl9 rl9Var2 = pair28 != null ? new rl9((Value) pair28.c) : rl9.b;
                Pair pair29 = (Pair) linkedHashMap2.get("max-overscale-factor-for-parent-tiles");
                ujj ujjVar12 = pair29 != null ? new ujj((Value) pair29.c) : ujj.b;
                Pair pair30 = (Pair) linkedHashMap2.get("tile-requests-delay");
                rl9 rl9Var3 = pair30 != null ? new rl9((Value) pair30.c) : rl9.b;
                Pair pair31 = (Pair) linkedHashMap2.get("tile-network-requests-delay");
                return new lxr(str6, linkedHashMap2, jdxVar2, cdxVar, ml9Var, ujjVar8, ujjVar9, ujjVar10, jdxVar3, abaVar, lg3Var5, ujjVar11, ksyVar, rl9Var2, ujjVar12, rl9Var3, pair31 != null ? new rl9((Value) pair31.c) : rl9.b);
        }
    }
}

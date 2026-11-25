package defpackage;

import android.content.Context;
import com.alltrails.alltrails.ui.ads.InterstitialAdActivity;
import com.alltrails.alltrails.ui.flyover.FlyoverAnimationView;
import com.alltrails.alltrails.ui.map.mapviewcontrols.bottomsheet.mapoptions.MapOptionsArgs;
import com.alltrails.alltrails.ui.map.mapviewcontrols.bottomsheet.mapoptions.b;
import com.alltrails.alltrails.ui.map.mapviewcontrols.bottomsheet.mapoptions.c;
import com.alltrails.alltrails.ui.map.mapviewcontrols.bottomsheet.mapoptions.d;
import com.alltrails.infra.ui.compose.map.layer.menu.component.dialog.LayerMenuWifiOnlyDownloadDialog;
import com.alltrails.model.MapIdentifier;
import com.alltrails.model.rpc.response.MapCollectionResponse;
import com.alltrails.model.rpc.response.PhotoCollectionResponse;
import com.alltrails.model.rpc.response.WaypointCollectionResponse;
import com.mapbox.maps.CameraOptions;
import io.ktor.client.plugins.HttpRequestLifecycleKt;
import io.ktor.client.plugins.HttpRequestRetryKt;
import io.ktor.client.plugins.HttpTimeoutKt;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.server.netty.http2.HttpFrameAdapterKt;
import io.netty.buffer.ByteBuf;
import java.nio.ByteBuffer;
import java.time.Instant;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.h;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ojd implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ojd(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.Object, kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v9, types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        y2r y2rVarD;
        y2r y2rVarD2;
        y2r y2rVarD3;
        y2r y2rVarD4;
        y2r y2rVarD5;
        Object fctVar;
        Optional optionalEmpty;
        String str;
        String strM;
        pwh pwhVar;
        byte b = this.b;
        String str2 = "";
        byte b2 = 2;
        ?? r5 = 0;
        pwh pwhVar2 = null;
        boolean z = false;
        z = false;
        byte b3 = 1;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                int i = FlyoverAnimationView.l;
                return Double.valueOf(((zer) obj).a / ((hjd) obj2).k);
            case 1:
                ((Integer) obj).getClass();
                ((b55) ((jpd) obj2).f.c.a).e();
                return Unit.a;
            case 2:
                ztd ztdVar = (ztd) obj2;
                qn10 qn10Var = (qn10) obj;
                qn10Var.getClass();
                if (qn10Var instanceof pn10) {
                    ztdVar.B6(gtd.a);
                }
                return Unit.a;
            case 3:
                nml nmlVar = (nml) obj;
                nmlVar.getClass();
                return new dxd((fxd) obj2, nmlVar, z ? (byte) 1 : (byte) 0);
            case 4:
                n8e n8eVar = (n8e) obj2;
                List list = (List) obj;
                list.getClass();
                n8eVar.d = list;
                n8eVar.notifyDataSetChanged();
                return Unit.a;
            case 5:
                zae zaeVar = (zae) obj;
                zaeVar.getClass();
                ((s9e) obj2).Y5(new fce(zaeVar));
                return Unit.a;
            case 6:
                tab tabVar = (tab) obj2;
                Boolean bool = (Boolean) obj;
                bool.getClass();
                if (!bool.booleanValue()) {
                    return ddw.f(new jvp());
                }
                khd khdVar = new khd(((haj) tabVar.b).b("GetLocationUseCase"));
                qvu qvuVar = awu.b;
                cn1.d0(TimeUnit.MILLISECONDS, "unit is null");
                cn1.d0(qvuVar, "scheduler is null");
                return new xe5(new bfw(new zmk(khdVar, qvuVar, (byte) 5), new k8c(new m1e((byte) 18), (byte) 28), b3), new cjd((byte) 7), r5, b3);
            case 7:
                anc ancVar = (anc) obj2;
                b40 b40Var = (b40) obj;
                b40Var.getClass();
                Long lL0 = x2j.l0(b40Var.getOriginalMapId());
                if (lL0 == null) {
                    return qgn.u(new m5k(b40Var, null));
                }
                vf3 vf3VarF0 = ((sfk) ancVar.c).f0(lL0.longValue());
                qvu qvuVar2 = awu.b;
                cn1.d0(TimeUnit.SECONDS, "timeUnit is null");
                cn1.d0(qvuVar2, "scheduler is null");
                return new qin(new qin(new lhn(vf3VarF0, qvuVar2, b2), new mqe(new lqe(b40Var, z ? (byte) 1 : (byte) 0), z ? (byte) 1 : (byte) 0), (byte) 0), new mqe(new lqe(b40Var, b3), b3), (byte) 2);
            case 8:
                CameraOptions cameraOptions = (CameraOptions) obj;
                cameraOptions.getClass();
                ((uxd) obj2).invoke(cameraOptions);
                return Unit.a;
            case 9:
                dte dteVar = (dte) obj2;
                ioe ioeVar = dteVar.f;
                uye uyeVar = dteVar.e;
                gjr gjrVar = dteVar.c;
                s9 s9Var = dteVar.b;
                ws10 ws10Var = (ws10) obj;
                ws10Var.getClass();
                onx onxVar = ws10Var.i().a;
                if (!ws10Var.t()) {
                    return c3r.a;
                }
                onx.Companion.getClass();
                if (inx.f(onxVar)) {
                    ws10 ws10Var2 = s9Var.a.k;
                    ws10Var2.getClass();
                    lnx lnxVar = lnx.INSTANCE;
                    bk8 bk8VarC = gjrVar.c(lnxVar);
                    String strA = uyeVar.a(lnxVar);
                    if (bk8VarC != null) {
                        y2rVarD4 = bk8VarC.a;
                    } else if (ws10Var2.i().b) {
                        y2r.Companion.getClass();
                        y2rVarD4 = o2r.c("com.alltrails.peak.int", strA);
                    } else {
                        y2r.Companion.getClass();
                        y2rVarD4 = o2r.d("com.alltrails.peak.int");
                    }
                    ws10 ws10Var3 = s9Var.a.k;
                    ws10Var3.getClass();
                    mnx mnxVar = mnx.INSTANCE;
                    bk8 bk8VarC2 = gjrVar.c(mnxVar);
                    String strA2 = uyeVar.a(mnxVar);
                    if (bk8VarC2 != null) {
                        y2rVarD5 = bk8VarC2.a;
                    } else if (ws10Var3.i().b) {
                        o2r o2rVar = y2r.Companion;
                        String strA3 = ioeVar.a(true);
                        o2rVar.getClass();
                        y2rVarD5 = o2r.c(strA3, strA2);
                    } else {
                        o2r o2rVar2 = y2r.Companion;
                        String strB = dteVar.b();
                        o2rVar2.getClass();
                        y2rVarD5 = o2r.d(strB);
                    }
                    return new e3r(y2rVarD4, y2rVarD5);
                }
                lnx lnxVar2 = lnx.INSTANCE;
                if (onxVar.equals(lnxVar2)) {
                    o2r o2rVar3 = y2r.Companion;
                    String strA4 = ioeVar.a(false);
                    o2rVar3.getClass();
                    x2r x2rVar = new x2r(strA4);
                    ws10 ws10Var4 = s9Var.a.k;
                    ws10Var4.getClass();
                    bk8 bk8VarC3 = gjrVar.c(lnxVar2);
                    String strA5 = uyeVar.a(lnxVar2);
                    if (bk8VarC3 != null) {
                        y2rVarD3 = bk8VarC3.a;
                    } else if (ws10Var4.i().b) {
                        o2rVar3.getClass();
                        y2rVarD3 = o2r.c("com.alltrails.peak.int", strA5);
                    } else {
                        o2rVar3.getClass();
                        y2rVarD3 = o2r.d("com.alltrails.peak.int");
                    }
                    return new d3r(x2rVar, y2rVarD3);
                }
                ws10 ws10Var5 = s9Var.a.k;
                ws10Var5.getClass();
                mnx mnxVar2 = mnx.INSTANCE;
                bk8 bk8VarC4 = gjrVar.c(mnxVar2);
                String strA6 = uyeVar.a(mnxVar2);
                if (bk8VarC4 != null) {
                    y2rVarD = bk8VarC4.a;
                } else if (ws10Var5.i().b) {
                    o2r o2rVar4 = y2r.Companion;
                    String strA7 = ioeVar.a(true);
                    o2rVar4.getClass();
                    y2rVarD = o2r.c(strA7, strA6);
                } else {
                    o2r o2rVar5 = y2r.Companion;
                    String strB2 = dteVar.b();
                    o2rVar5.getClass();
                    y2rVarD = o2r.d(strB2);
                }
                ws10 ws10Var6 = s9Var.a.k;
                ws10Var6.getClass();
                bk8 bk8VarC5 = gjrVar.c(lnxVar2);
                String strA8 = uyeVar.a(lnxVar2);
                if (bk8VarC5 != null) {
                    y2rVarD2 = bk8VarC5.a;
                } else if (ws10Var6.i().b) {
                    y2r.Companion.getClass();
                    y2rVarD2 = o2r.c("com.alltrails.peak.int", strA8);
                } else {
                    y2r.Companion.getClass();
                    y2rVarD2 = o2r.d("com.alltrails.peak.int");
                }
                return new b3r(y2rVarD, y2rVarD2);
            case 10:
                MapOptionsArgs.MapTypeArgs mapTypeArgs = (MapOptionsArgs.MapTypeArgs) obj2;
                ((vyj) obj).getClass();
                MapIdentifier mapIdentifier = mapTypeArgs.b;
                Optional optionalOfNullable = Optional.ofNullable(mapIdentifier != null ? mapIdentifier.getTrailRemoteId() : null);
                MapIdentifier mapIdentifier2 = mapTypeArgs.b;
                return new Pair(optionalOfNullable, Optional.ofNullable(mapIdentifier2 != null ? mapIdentifier2.getMapRemoteId() : 0));
            case 11:
                d dVar = (d) obj2;
                Pair pair = (Pair) obj;
                pair.getClass();
                Object obj3 = pair.b;
                obj3.getClass();
                Optional optional = (Optional) obj3;
                Object obj4 = pair.c;
                obj4.getClass();
                Optional optional2 = (Optional) obj4;
                if (!optional.isPresent() || !hzg.J((Long) optional.get())) {
                    if (!optional2.isPresent() || !hzg.J((Long) optional2.get())) {
                        return qgn.u(Optional.empty());
                    }
                    qgn qgnVarM = oo3.S(h.b, new c(dVar, optional2, null)).m();
                    Optional optionalEmpty2 = Optional.empty();
                    cn1.d0(optionalEmpty2, "item is null");
                    return new qin(qgnVarM, new j5e(optionalEmpty2), (byte) 2);
                }
                try {
                    ect ectVar = gct.c;
                    fctVar = (t60) gn1.U(h.b, new b(dVar, optional, null));
                    break;
                } catch (Throwable th) {
                    ect ectVar2 = gct.c;
                    fctVar = new fct(th);
                }
                if (gct.b(fctVar) != null) {
                    return qgn.u(Optional.empty());
                }
                t60 t60Var = (t60) fctVar;
                if (t60Var == null || (str = t60Var.g.a.c) == null || (optionalEmpty = Optional.ofNullable(str)) == null) {
                    optionalEmpty = Optional.empty();
                }
                return qgn.u(optionalEmpty);
            case 12:
                Throwable th2 = (Throwable) obj;
                th2.getClass();
                return cn3.E(th2, (yct) ((xme) obj2).c, PhotoCollectionResponse.class);
            case 13:
                Throwable th3 = (Throwable) obj;
                th3.getClass();
                return cn3.E(th3, (yct) ((vge) obj2).d, MapCollectionResponse.class);
            case 14:
                Throwable th4 = (Throwable) obj;
                th4.getClass();
                return cn3.E(th4, (yct) ((tuc) obj2).c, WaypointCollectionResponse.class);
            case 15:
                return HttpFrameAdapterKt.http2frameLoop$lambda$0((ByteBuf) obj2, (ByteBuffer) obj);
            case 16:
                return HttpRequestLifecycleKt.attachToClientEngineJob$lambda$1((le5) obj2, (Throwable) obj);
            case 17:
                return HttpRequestLifecycleKt.attachToClientEngineJob$lambda$2((ij9) obj2, (Throwable) obj);
            case 18:
                return HttpRequestRetryKt.HttpRequestRetry$lambda$1$prepareRequest$lambda$0((HttpRequestBuilder) obj2, (Throwable) obj);
            case 19:
                return HttpTimeoutKt.applyRequestTimeout$lambda$2((y1x) obj2, (Throwable) obj);
            case 20:
                ws10 ws10Var7 = (ws10) obj;
                ws10Var7.getClass();
                ri1 ri1Var = ri1.a;
                Context context = (Context) ((p9b) obj2).c;
                ri1Var.getClass();
                String str3 = new oeg(ri1.a(context), d6e.j(ws10Var7.p(), "v3/profile_photos/", "/image"), feg.c, null, null, false, null, true, false, null, null, null, null, null, null, 65400).p;
                str3.getClass();
                String strM2 = ws10Var7.m();
                return new uw2(strM2 != null ? strM2 : "", false, new sw2(str3));
            case 21:
                uz5 uz5Var = (uz5) obj;
                uz5Var.getClass();
                return new bfw(oo3.S(h.b, new h2f((uhg) obj2, r5, (byte) 10)), new mqe(new phg(uz5Var, z ? (byte) 1 : (byte) 0), (byte) 17), b3);
            case 22:
                thg thgVar = (thg) obj2;
                Throwable th5 = (Throwable) obj;
                th5.getClass();
                y.b("InboundConnectionsWorker", "request patch error", th5);
                if (thgVar != null) {
                    thgVar.invoke(th5);
                }
                return Unit.a;
            case 23:
                ufy ufyVar = (ufy) obj;
                ufyVar.getClass();
                zti.y(ufyVar, new nwu((Throwable) obj2), kfj.ERROR, "", null, 16);
                return Unit.a;
            case 24:
                InterstitialAdActivity interstitialAdActivity = (InterstitialAdActivity) obj2;
                int i2 = InterstitialAdActivity.u;
                ((c4o) obj).getClass();
                interstitialAdActivity.H();
                vyg.D6();
                interstitialAdActivity.finish();
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                rdt rdtVar = (rdt) obj;
                rdtVar.getClass();
                rdtVar.c(((Number) ((a0h) obj2).q.e()).floatValue());
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                y1h y1hVar = (y1h) obj2;
                ws10 ws10Var8 = (ws10) obj;
                ws10Var8.getClass();
                if (ws10Var8.s()) {
                    ct10 ct10VarI = ws10Var8.a.i();
                    if (ct10VarI != null && (strM = ct10VarI.M()) != null) {
                        str2 = strM;
                    }
                    long jA = ((duy) y1hVar.b).a();
                    vu9 vu9Var = wu9.c;
                    long jH0 = bb20.H0(((Instant) DateTimeFormatter.ISO_DATE_TIME.parse(str2, new vty((byte) 1))).toEpochMilli(), cv9.MILLISECONDS);
                    int i3 = xty.b;
                    if (wu9.c(wu9.m(jA, jH0), y1h.d) < 0) {
                        z = true;
                    }
                }
                return Boolean.valueOf(z);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                LayerMenuWifiOnlyDownloadDialog layerMenuWifiOnlyDownloadDialog = (LayerMenuWifiOnlyDownloadDialog) obj;
                layerMenuWifiOnlyDownloadDialog.getClass();
                layerMenuWifiOnlyDownloadDialog.s = (xfi) obj2;
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return Integer.valueOf(((uwh) obj2).c(((Integer) obj).intValue()));
            default:
                ywh ywhVar = (ywh) obj2;
                float f = -((Float) obj).floatValue();
                if ((f >= 0.0f || ywhVar.d()) && (f <= 0.0f || ywhVar.c())) {
                    if (Math.abs(ywhVar.g) > 0.5f) {
                        jmg.c("entered drag with non-zero pending scroll");
                    }
                    float f2 = ywhVar.g + f;
                    ywhVar.g = f2;
                    if (Math.abs(f2) > 0.5f) {
                        float f3 = ywhVar.g;
                        int iB = gmk.b(f3);
                        pwh pwhVarE = ((pwh) ((nqw) ywhVar.e).getValue()).e(iB, !ywhVar.b);
                        if (pwhVarE == null || (pwhVar = ywhVar.c) == null) {
                            pwhVar2 = pwhVarE;
                        } else {
                            pwh pwhVarE2 = pwhVar.e(iB, true);
                            if (pwhVarE2 != null) {
                                ywhVar.c = pwhVarE2;
                                pwhVar2 = pwhVarE;
                            }
                        }
                        if (pwhVar2 != null) {
                            ywhVar.f(pwhVar2, ywhVar.b, true);
                            ywhVar.r.setValue(Unit.a);
                            ywhVar.h(f3 - ywhVar.g, pwhVar2);
                        } else {
                            bvh bvhVar = ywhVar.j;
                            if (bvhVar != null) {
                                bvhVar.l();
                            }
                            ywhVar.h(f3 - ywhVar.g, ywhVar.g());
                        }
                    }
                    if (Math.abs(ywhVar.g) > 0.5f) {
                        f -= ywhVar.g;
                        ywhVar.g = 0.0f;
                    }
                } else {
                    f = 0.0f;
                }
                return Float.valueOf(-f);
        }
    }
}

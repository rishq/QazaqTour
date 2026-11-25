package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.util.Range;
import androidx.camera.core.internal.CameraUseCaseAdapter$CameraException;
import androidx.compose.foundation.b;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import ch.qos.logback.classic.Level;
import ch.qos.logback.core.net.SyslogConstants;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.recordingshare.RecordingShareFragment;
import com.google.android.filament.Engine;
import com.google.android.filament.gltfio.FilamentAsset;
import com.google.android.filament.gltfio.FilamentInstance;
import com.mapbox.geojson.LineString;
import com.mapbox.geojson.Point;
import com.mapbox.maps.CoordinateBounds;
import io.ktor.http.ContentType;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import io.netty.handler.codec.http.HttpConstants;
import java.io.Serializable;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class u2j {
    public static final /* synthetic */ int a = 0;
    public static final /* synthetic */ int b = 0;
    public static n640 c;

    public static boolean A(float f, float f2) {
        float fAbs = Math.abs(f - f2);
        return fAbs <= 1.0E-10f || fAbs <= Math.max(Math.abs(f), Math.abs(f2)) * 1.1920929E-7f;
    }

    public static final o7l B(o7l o7lVar, thy thyVar, rk5 rk5Var, int i) {
        Object objPutIfAbsent;
        o7lVar.getClass();
        ConcurrentHashMap concurrentHashMap = rhy.a;
        String strG = thyVar.G();
        String lowerCase = thyVar.getName().toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        String str = lowerCase + "." + strG;
        ConcurrentHashMap concurrentHashMap2 = rhy.a;
        Object atomicInteger = concurrentHashMap2.get(str);
        if (atomicInteger == null && (objPutIfAbsent = concurrentHashMap2.putIfAbsent(str, (atomicInteger = new AtomicInteger(0)))) != null) {
            atomicInteger = objPutIfAbsent;
        }
        int andIncrement = ((AtomicInteger) atomicInteger).getAndIncrement();
        if (andIncrement != 0) {
            str = str + "." + andIncrement;
        }
        return C(o7lVar, str, rk5Var);
    }

    public static final o7l C(o7l o7lVar, String str, rk5 rk5Var) {
        o7lVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.F0(1685966260);
        phy phyVar = (phy) wceVar.n(b39.h);
        if (phyVar.a) {
            wceVar.F0(1273513299);
            Object objO0 = wceVar.o0();
            if (objO0 == qk5.a) {
                objO0 = new byx((byte) 16);
                wceVar.R0(objO0);
            }
            o7lVar = e78.T(yhv.c(o7lVar, false, (Function1) objO0), str);
            if (phyVar.b) {
                Log.i("TestTag", str);
            }
            wceVar.w(false);
        } else {
            wceVar.F0(1273466675);
            wceVar.w(false);
        }
        wceVar.w(false);
        return o7lVar;
    }

    public static nen D() {
        return nen.c;
    }

    public static final Engine E(FilamentInstance filamentInstance) {
        filamentInstance.getClass();
        return G(filamentInstance).getEngine();
    }

    public static final CoordinateBounds F(cuq cuqVar) {
        cuqVar.getClass();
        double[][] dArr = cuqVar.a;
        if (dArr.length == 0) {
            dArr = null;
        }
        if (dArr == null) {
            return null;
        }
        CoordinateBounds coordinateBoundsSingleton = CoordinateBounds.singleton(Point.fromLngLat(((double[]) w52.w(dArr))[1], ((double[]) w52.w(dArr))[0]));
        for (double[] dArr2 : dArr) {
            coordinateBoundsSingleton = coordinateBoundsSingleton.extend(Point.fromLngLat(dArr2[1], dArr2[0]));
        }
        return coordinateBoundsSingleton;
    }

    public static final FilamentAsset G(FilamentInstance filamentInstance) {
        filamentInstance.getClass();
        FilamentAsset asset = filamentInstance.getAsset();
        asset.getClass();
        return asset;
    }

    public static final boolean H(b030 b030Var) {
        if ((b030Var instanceof zz20) || (b030Var instanceof xz20) || (b030Var instanceof wz20)) {
            return true;
        }
        if (b030Var instanceof yz20) {
            return ((yz20) b030Var).a;
        }
        if (b030Var instanceof a030) {
            return ((a030) b030Var).a;
        }
        return false;
    }

    public static String I() {
        return z7v.a("VSVyEmxVWhNSCAQKbj1aG3k0ZlRQJWEbbzV0EX85XAs=");
    }

    public static zrx J(zrx zrxVar) {
        if ((zrxVar instanceof bsx) || (zrxVar instanceof asx)) {
            return zrxVar;
        }
        return zrxVar instanceof Serializable ? new asx(zrxVar) : new bsx(zrxVar);
    }

    public static RecordingShareFragment K(boolean z, long j, long j2, long j3) {
        Bundle bundle = new Bundle();
        bundle.putLong("this is the remote id key", j);
        bundle.putLong("this is the local id key", j2);
        bundle.putString("this is the share id key", UUID.randomUUID().toString());
        bundle.putLong("this is the preselected photo local id", j3);
        bundle.putBoolean("this is the new recording key", z);
        RecordingShareFragment recordingShareFragment = new RecordingShareFragment();
        recordingShareFragment.setArguments(bundle);
        return recordingShareFragment;
    }

    public static final j210 L() {
        return uq50.o0(500, 0, vx9.a, 2);
    }

    public static final void M(rao raoVar, int i, Object obj) {
        raoVar.f[(raoVar.g - raoVar.b[raoVar.c - 1].c) + i] = obj;
    }

    public static final void N(rao raoVar, int i, Object obj, int i2, Object obj2) {
        int i3 = raoVar.g - raoVar.b[raoVar.c - 1].c;
        Object[] objArr = raoVar.f;
        objArr[i + i3] = obj;
        objArr[i3 + i2] = obj2;
    }

    public static final void O(rao raoVar, Object obj, Object obj2, Object obj3) {
        int i = raoVar.g - raoVar.b[raoVar.c - 1].c;
        Object[] objArr = raoVar.f;
        objArr[i] = obj;
        objArr[i + 1] = obj2;
        objArr[i + 2] = obj3;
    }

    public static final void P(i34 i34Var, ov9 ov9Var, xi50 xi50Var) {
        uv3 uv3VarQ;
        n640 n640Var = c;
        if (n640Var == null) {
            k530.f("mCameraUseCaseAdapterProvider must be initialized first!");
            return;
        }
        String strC = i34Var.c();
        strC.getClass();
        k34 k34VarB = ((p44) n640Var.c).b(strC);
        aq aqVar = new aq(k34VarB.g(), k24.a);
        tb60 tb60Var = tb60.e;
        i54 i54Var = new i54(k34VarB, null, aqVar, null, tb60Var, tb60Var, (ly3) n640Var.d, (zxm) n640Var.f, (pq10) n640Var.e);
        synchronized (i54Var.l) {
        }
        List list = (List) ov9Var.b;
        synchronized (i54Var.l) {
            i54Var.i = list;
        }
        synchronized (i54Var.l) {
        }
        Range range = (Range) ov9Var.c;
        synchronized (i54Var.l) {
            i54Var.j = range;
        }
        List list2 = (List) ov9Var.g;
        chj.D("CameraUseCaseAdapter", "simulateAddUseCases: appUseCasesToAdd = " + list2 + ", featureGroup = " + xi50Var);
        synchronized (i54Var.l) {
            bq bqVar = i54Var.b;
            h24 h24Var = i54Var.k;
            bqVar.b(h24Var);
            bq bqVar2 = i54Var.c;
            if (bqVar2 != null) {
                bqVar2.b(h24Var);
            }
            LinkedHashSet linkedHashSet = new LinkedHashSet(i54Var.f);
            linkedHashSet.addAll(list2);
            HashMap mapJ = i54.j(linkedHashSet, xi50Var);
            try {
                try {
                    uv3VarQ = i54Var.q(linkedHashSet, i54Var.c != null);
                    i54.A(mapJ);
                } catch (IllegalArgumentException e) {
                    throw new CameraUseCaseAdapter$CameraException(e);
                }
            } catch (Throwable th) {
                i54.A(mapJ);
                throw th;
            }
        }
        uv3VarQ.getClass();
    }

    public static final sct Q(icc iccVar) {
        String strJ = mri.J(iccVar.a, true);
        ZonedDateTime zonedDateTime = iccVar.b;
        zonedDateTime.getClass();
        String str = zonedDateTime.format(DateTimeFormatter.ofLocalizedDate(FormatStyle.MEDIUM));
        str.getClass();
        return new sct(strJ, str);
    }

    public static final LineString R(cuq cuqVar) {
        cuqVar.getClass();
        double[][] dArr = cuqVar.a;
        dArr.getClass();
        ArrayList arrayList = new ArrayList(dArr.length);
        for (double[] dArr2 : dArr) {
            arrayList.add(Point.fromLngLat(dArr2[fg9.LONGITUDE.ordinal()], dArr2[fg9.LATITUDE.ordinal()]));
        }
        return s7j.Q(arrayList);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object S(ofy ofyVar, ili iliVar, Function2 function2, yk6 yk6Var) {
        evp evpVar;
        if (yk6Var instanceof evp) {
            evpVar = (evp) yk6Var;
            int i = evpVar.k;
            if ((i & Level.ALL_INT) != 0) {
                evpVar.k = i - Level.ALL_INT;
            } else {
                evpVar = new evp(yk6Var);
            }
        } else {
            evpVar = new evp(yk6Var);
        }
        Object objInvoke = evpVar.j;
        Object obj = vo6.COROUTINE_SUSPENDED;
        int i2 = evpVar.k;
        if (i2 == 0) {
            hzg.W(objInvoke);
            ofyVar.f(iliVar);
            Object fvpVar = new fvp(ofyVar, iliVar);
            evpVar.h = ofyVar;
            evpVar.i = iliVar;
            evpVar.k = 1;
            objInvoke = function2.invoke(fvpVar, evpVar);
            if (objInvoke == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            iliVar = evpVar.i;
            ofyVar = evpVar.h;
            hzg.W(objInvoke);
        }
        ofyVar.c(iliVar);
        return objInvoke;
    }

    public static final k200 T(j200 j200Var) {
        zfx.b.getClass();
        float f = y29.D;
        return new k200(1.5590909f, ut3.M(2, f, 0.0f), new cso(f, f, f, f), j200Var);
    }

    public static g620 U(rd50 rd50Var) {
        rd50Var.k(1);
        int iV = rd50Var.v();
        long j = rd50Var.b;
        long j2 = iV;
        int i = iV / 18;
        long[] jArrCopyOf = new long[i];
        long[] jArrCopyOf2 = new long[i];
        for (int i2 = 0; i2 < i; i2++) {
            long jA = rd50Var.A();
            if (jA == -1) {
                jArrCopyOf = Arrays.copyOf(jArrCopyOf, i2);
                jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i2);
                break;
            }
            jArrCopyOf[i2] = jA;
            jArrCopyOf2[i2] = rd50Var.A();
            rd50Var.k(2);
        }
        rd50Var.k((int) ((j + j2) - ((long) rd50Var.b)));
        return new g620((Object) jArrCopyOf, (Object) jArrCopyOf2, (byte) 6);
    }

    public static final void a(int i, gh5 gh5Var, rk5 rk5Var, o7l o7lVar) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(545783243);
        if (wceVar.t0(i & 1, (i & 19) != 18)) {
            b39.a(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), true ^ szr.D(wceVar), null, szr.K(1126423425, wceVar, new az0(o7lVar, gh5Var)), wceVar, 3072, 4);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new az0(o7lVar, gh5Var, i, (byte) 3);
        }
    }

    public static final void b(Function0 function0, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1381104359);
        int i2 = (wceVar.j(function0) ? 32 : 16) | i;
        byte b2 = 1;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            vlf vlfVar = vlf.j;
            o7l o7lVarA = fk3.a.a(ut3.F0(l7l.b, y29.C), jy9.e);
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            vlfVar.x(bx8.D, uq50.d0(wceVar, R.string.activity_video_remove_content_description), uq50.d0(wceVar, R.string.activity_video_remove_content_description), o7lVarA, false, a8g.XSMALL, c9g.b, y7g.b, function0, wceVar, ((i2 << 21) & 234881024) | 14352384, 16);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new c820(function0, i, b2);
        }
    }

    public static final void c(acb acbVar, vi7 vi7Var, rk5 rk5Var, int i) {
        int i2;
        acb acbVar2;
        vi7 vi7Var2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1921124411);
        if ((i & 6) == 0) {
            i2 = (wceVar.j(acbVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.j(vi7Var) ? 32 : 16;
        }
        byte b2 = 0;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            int i3 = i2 << 9;
            acbVar2 = acbVar;
            vi7Var2 = vi7Var;
            o(346.0f, new bpy(R.string.generic_satellite_iam_body_text), si3.g, acbVar2, vi7Var2, wceVar, (i3 & 7168) | 390 | (i3 & 57344));
        } else {
            acbVar2 = acbVar;
            vi7Var2 = vi7Var;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zgu(acbVar2, vi7Var2, i, b2);
        }
    }

    public static final void d(o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1026942253);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(o7lVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        byte b2 = 1;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            bx9 bx9Var = biw.a;
            vlf.c.s(false, szr.K(-782032670, wceVar, new zrd(o7lVar, (byte) 17)), wceVar, 48, 1);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new uef(o7lVar, i, b2);
        }
    }

    public static final void e(int i, rk5 rk5Var, cpy cpyVar, boolean z) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-818278370);
        int i2 = (wceVar.i(z) ? 4 : 2) | i | (wceVar.h(cpyVar) ? 32 : 16);
        byte b2 = 1;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            a(54, szr.K(-172077292, wceVar, new urj(z, cpyVar)), wceVar, phw.i(l7l.b, 36.0f, 0.0f, 2));
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new urj(z, cpyVar, i, b2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:80:0x015b A[PHI: r4
  0x015b: PHI (r4v59 cbm) = (r4v52 cbm), (r4v53 cbm), (r4v56 cbm), (r4v57 cbm), (r4v57 cbm), (r4v60 cbm) binds: [B:99:0x0188, B:101:0x018c, B:88:0x0170, B:90:0x0174, B:91:0x0176, B:79:0x0159] A[DONT_GENERATE, DONT_INLINE]] */
    public static final void f(ks ksVar, jim jimVar, npm npmVar, kpl kplVar, t6m t6mVar, aum aumVar, jpo jpoVar, ipo ipoVar, zum zumVar, boolean z, Function0 function0, o7l o7lVar, rk5 rk5Var, int i) {
        cbm cbmVar;
        cbm cbmVar2;
        npmVar.getClass();
        kplVar.getClass();
        t6mVar.getClass();
        aumVar.getClass();
        jpoVar.getClass();
        ipoVar.getClass();
        zumVar.getClass();
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1544323855);
        int i2 = i | (wceVar.h(ksVar) ? 4 : 2) | (wceVar.h(jimVar) ? 32 : 16) | (wceVar.h(npmVar) ? 256 : 128) | (wceVar.h(kplVar) ? 2048 : 1024) | (wceVar.h(t6mVar) ? 16384 : 8192) | (wceVar.j(aumVar) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) | (wceVar.j(jpoVar) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288) | (wceVar.j(ipoVar) ? 8388608 : 4194304) | (wceVar.j(zumVar) ? 67108864 : 33554432) | (wceVar.i(z) ? 536870912 : 268435456);
        if (wceVar.t0(i2 & 1, ((306783379 & i2) == 306783378 && (((wceVar.j(function0) ? (char) 4 : (char) 2) | (wceVar.h(o7lVar) ? ' ' : (char) 16)) & 19) == 18) ? false : true)) {
            uhl uhlVarC0 = ut3.c0(((s6m) t6mVar).G, Boolean.FALSE, null, wceVar, 48, 2);
            uhl uhlVarC1 = ut3.c0(aumVar.u.o, wm9.h, null, wceVar, 0, 2);
            boolean z2 = (i2 & 14) == 4;
            Object objO0 = wceVar.o0();
            if (z2 || objO0 == qk5.a) {
                objO0 = pqw.b(new gr(ksVar, (byte) 9));
                wceVar.R0(objO0);
            }
            w5x w5xVar = (w5x) objO0;
            iim iimVar = jimVar.a;
            boolean z3 = npmVar.c != null;
            boolean zBooleanValue = ((Boolean) w5xVar.getValue()).booleanValue();
            boolean z4 = jpoVar.b;
            iimVar.getClass();
            if (iimVar.equals(aim.a) || iimVar.equals(yhm.a)) {
                cbmVar = cbm.RoutePreviewButtons;
            } else {
                cbmVar = null;
                if (iimVar.equals(cim.a)) {
                    cbmVar2 = cbm.OverlayPlaybackControls;
                    if (z4) {
                        cbmVar = cbmVar2;
                    }
                } else if (iimVar.equals(zhm.a)) {
                    cbmVar2 = cbm.OverlayPlaybackControls;
                    if (!z4) {
                        cbmVar2 = null;
                    }
                    if (cbmVar2 == null) {
                        cbmVar2 = cbm.NavigatorButtons;
                        if (z3 || zBooleanValue) {
                            cbmVar = cbmVar2;
                        }
                    } else {
                        cbmVar = cbmVar2;
                    }
                } else if (iimVar.equals(xhm.a)) {
                    cbmVar2 = cbm.OverlayPlaybackControls;
                    if (!z4) {
                        cbmVar2 = null;
                    }
                    if (cbmVar2 == null) {
                        cbmVar2 = cbm.NavigatorButtons;
                        if (zBooleanValue) {
                            cbmVar = cbmVar2;
                        }
                    } else {
                        cbmVar = cbmVar2;
                    }
                } else if (!(iimVar instanceof dim) && !iimVar.equals(fim.a) && !iimVar.equals(him.a) && !iimVar.equals(gim.a) && !iimVar.equals(vhm.a) && !iimVar.equals(eim.a) && !iimVar.equals(uhm.a) && !iimVar.equals(whm.a)) {
                    k530.a();
                    return;
                }
            }
            cbm cbmVar3 = cbmVar;
            o7l o7lVarE = phw.e(o7lVar, 1.0f);
            owt owtVarB = pwt.b(0.0f);
            o7lVarE.getClass();
            o7l o7lVarX = isg.X(o7lVarE, 8.0f, owtVarB, false, 28);
            mx8 mx8Var = zfx.a;
            o7l o7lVarN = yg8.n(o7lVarX, py8.d.d(wceVar), bb20.k);
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarN);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVarC, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            swi.b(cbmVar3 != null, false, szr.K(-1314818333, wceVar, new dbm(cbmVar3, kplVar, z, t6mVar, function0, aumVar, jpoVar, ipoVar, npmVar, zumVar, uhlVarC0, uhlVarC1)), wceVar, 432, 0);
            wceVar = wceVar;
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ebm(ksVar, jimVar, npmVar, kplVar, t6mVar, aumVar, jpoVar, ipoVar, zumVar, z, function0, o7lVar, i);
        }
    }

    public static final void g(gh5 gh5Var, Function2 function2, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1302703572);
        int i2 = (wceVar.j(gh5Var) ? 4 : 2) | i | (wceVar.j(function2) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarJ0 = ut3.J0(l7lVar, 16.0f, 0.0f, 8.0f, 0.0f, 10);
            Object objO0 = wceVar.o0();
            if (objO0 == qk5.a) {
                objO0 = new xx(HttpConstants.CR);
                wceVar.R0(objO0);
            }
            mok mokVar = (mok) objO0;
            int iQ0 = al6.q0(wceVar);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarJ0);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar, mokVar, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar, q2qVarP, wa1Var2);
            wa1 wa1Var3 = ik5.j;
            if (wceVar.S || !Intrinsics.f(wceVar.o0(), Integer.valueOf(iQ0))) {
                u.z(iQ0, wceVar, iQ0, wa1Var3);
            }
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar, o7lVarF, wa1Var4);
            o7l o7lVarH0 = ut3.H0(hzg.H(l7lVar, ContentType.Text.TYPE), 0.0f, 6.0f, 1);
            ka3 ka3Var = jy9.c;
            mok mokVarC = rj3.c(ka3Var, false);
            int iQ1 = al6.q0(wceVar);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarH0);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVarC, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            if (wceVar.S || !Intrinsics.f(wceVar.o0(), Integer.valueOf(iQ1))) {
                u.z(iQ1, wceVar, iQ1, wa1Var3);
            }
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            hza.i(i2 & 14, gh5Var, wceVar, true);
            o7l o7lVarH = hzg.H(l7lVar, "action");
            mok mokVarC2 = rj3.c(ka3Var, false);
            int iQ2 = al6.q0(wceVar);
            q2q q2qVarP3 = wceVar.p();
            o7l o7lVarF3 = e78.F(wceVar, o7lVarH);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVarC2, wa1Var);
            h7z.f(wceVar, q2qVarP3, wa1Var2);
            if (wceVar.S || !Intrinsics.f(wceVar.o0(), Integer.valueOf(iQ2))) {
                u.z(iQ2, wceVar, iQ2, wa1Var3);
            }
            h7z.f(wceVar, o7lVarF3, wa1Var4);
            function2.invoke(wceVar, Integer.valueOf((i2 >> 3) & 14));
            wceVar.w(true);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new qow(gh5Var, function2, i);
        }
    }

    public static final void h(int i, rk5 rk5Var, o7l o7lVar, String str) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(787681662);
        byte b2 = 2;
        int i2 = (wceVar.h(str) ? 4 : 2) | i | (wceVar.h(o7lVar) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            Context context = (Context) wceVar.n(AndroidCompositionLocals_androidKt.b);
            Object[] objArr = new Object[0];
            Object objO0 = wceVar.o0();
            if (objO0 == qk5.a) {
                objO0 = new vpo((byte) 14);
                wceVar.R0(objO0);
            }
            ml6.n(szr.K(-76660639, wceVar, new d5p(str, o7lVar, (uhl) al6.M0(objArr, (Function0) objO0, wceVar, 48), context)), wceVar, 6);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new fe4(str, o7lVar, i, b2);
        }
    }

    public static final void i(o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1983716318);
        if (wceVar.t0(i & 1, (i & 3) != 2)) {
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVar);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            bx9 bx9Var = biw.a;
            jy9 jy9Var = jy9.G;
            zfx.b.getClass();
            float f = y29.C;
            l7l l7lVar = l7l.b;
            jy9Var.F(phw.g(phw.e(ut3.J0(l7lVar, 0.0f, 0.0f, 0.0f, f, 7), 1.0f), 12.0f), 0.0f, false, wceVar, 0, 6);
            jy9Var.F(phw.g(phw.e(ut3.J0(l7lVar, 0.0f, 0.0f, 0.0f, f, 7), 1.0f), 12.0f), 0.0f, false, wceVar, 0, 6);
            jy9Var.F(phw.g(phw.e(l7lVar, 0.71f), 12.0f), 0.0f, false, wceVar, 6, 6);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new s3n(o7lVar, i, (byte) 9);
        }
    }

    public static final void j(sxo sxoVar, vok vokVar, boolean z, Function0 function0, Function0 function1, o7l o7lVar, rk5 rk5Var, int i) {
        vok vokVar2;
        o7l o7lVar2;
        vokVar.getClass();
        function0.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1503782579);
        int i2 = i | (wceVar.j(sxoVar) ? 4 : 2) | (wceVar.f(vokVar.ordinal()) ? 32 : 16) | (wceVar.i(z) ? 256 : 128) | (wceVar.j(function0) ? 2048 : 1024) | (wceVar.j(function1) ? 16384 : 8192) | 196608;
        if (wceVar.t0(i2 & 1, (74899 & i2) != 74898)) {
            vokVar2 = vokVar;
            yhz yhzVarA = txo.a(sxoVar, vokVar2, z, (Context) wceVar.n(AndroidCompositionLocals_androidKt.b));
            l7l l7lVar = l7l.b;
            o7l o7lVarI = hzg.i(phw.e(l7lVar, 1.0f), pwt.b(y29.m));
            mx8 mx8Var = zfx.a;
            waj.D(yhzVarA, ut3.F0(yg8.n(o7lVarI, py8.d.d(wceVar), bb20.k), y29.E), 0.0f, 0.0f, null, function1, null, function0, wceVar, ((i2 << 3) & 458752) | ((i2 << 12) & 29360128), 92);
            o7lVar2 = l7lVar;
        } else {
            vokVar2 = vokVar;
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ia0((Object) sxoVar, (Object) vokVar2, z, function0, function1, o7lVar2, i, (byte) 7);
        }
    }

    public static final void k(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-751257640);
        if (wceVar.t0(i & 1, (i & 3) != 2)) {
            float f = y29.C;
            l7l l7lVar = l7l.b;
            o7l o7lVarI = hzg.i(phw.n(fk3.a.a(ut3.F0(l7lVar, f), jy9.i), 24.0f), pwt.a);
            mx8 mx8Var = zfx.a;
            o7l o7lVarN = yg8.n(o7lVarI, my8.d.d(wceVar), bb20.k);
            mok mokVarC = rj3.c(jy9.g, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarN);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVarC, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            ofj ofjVar = ofj.p;
            m8g m8gVar = m8g.ExtraSmall;
            o7l o7lVarN2 = phw.n(l7lVar, m8gVar.mo568getMeasurementD9Ej5fM());
            zfx.a.getClass();
            mx8 mx8Var2 = mx8.a;
            ofjVar.o(ex8.q, null, o7lVarN2, m8gVar, m29.d, wceVar, 3120, 0);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ih10(i, (byte) 10);
        }
    }

    public static final void l(onq onqVar, o7l o7lVar, rk5 rk5Var, int i, int i2) {
        int i3;
        onqVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1377789775);
        int i4 = (wceVar.h(onqVar) ? 4 : 2) | i;
        int i5 = i2 & 2;
        if (i5 != 0) {
            i3 = i4 | 48;
        } else {
            i3 = i4 | (wceVar.h(o7lVar) ? 32 : 16);
        }
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            l7l l7lVar = l7l.b;
            if (i5 != 0) {
                o7lVar = l7lVar;
            }
            e78.d(wceVar, phw.g(l7lVar, 16.0f));
            o7l o7lVarH0 = ut3.H0(o7lVar, y29.G, 0.0f, 2);
            idu iduVarA = hdu.a(al6.b, jy9.l, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarH0);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            String str = onqVar.a;
            boolean z = onqVar.d;
            u(new e5x(Integer.valueOf(z ? R.string.distance_kilometers_label : R.string.distance_miles_label), str), onqVar.c ? new bpy(R.string.poi_page_from_trailhead) : new bpy(R.string.poi_page_from_you), wceVar, 0);
            e78.d(wceVar, phw.r(l7lVar, 48.0f));
            u(new e5x(Integer.valueOf(z ? R.string.elevation_meters_label : R.string.elevation_feet_label), onqVar.b), new bpy(R.string.poi_page_elevation_gain), wceVar, 0);
            wceVar.w(true);
            e78.d(wceVar, phw.g(l7lVar, 16.0f));
        } else {
            wceVar.w0();
        }
        o7l o7lVar2 = o7lVar;
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ia4((byte) 24, i, i2, onqVar, o7lVar2);
        }
    }

    public static final void m(final sct sctVar, final Function0 function0, rk5 rk5Var, final int i) {
        f6s f6sVarE;
        Function2 function2;
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1392047129);
        int i2 = (wceVar.h(sctVar) ? 4 : 2) | i | (wceVar.j(function0) ? 32 : 16);
        final byte b2 = 0;
        final byte b3 = 1;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            if (sctVar == null) {
                f6sVarE = wceVar.E();
                if (f6sVarE == null) {
                    return;
                } else {
                    function2 = new Function2(sctVar, function0, i, b2) { // from class: tct
                        public final /* synthetic */ byte b;
                        public final /* synthetic */ sct c;
                        public final /* synthetic */ Function0 d;

                        {
                            this.b = b2;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            byte b4 = this.b;
                            rk5 rk5Var2 = (rk5) obj;
                            ((Integer) obj2).getClass();
                            switch (b4) {
                                case 0:
                                    u2j.m(this.c, this.d, rk5Var2, p45.i0(1));
                                    break;
                                default:
                                    u2j.m(this.c, this.d, rk5Var2, p45.i0(1));
                                    break;
                            }
                            return Unit.a;
                        }
                    };
                }
            } else {
                ss4.i.k(new bpy(R.string.manage_subscription_retention_claimed_dialog_title), new tb60(new bpy(R.string.manage_subscription_success_dialog_cta), function0), null, dpy.e(R.string.manage_subscription_retention_claimed_dialog_description, dpy.f(sctVar.a), new apy(sctVar.b)), null, function0, null, null, wceVar, (i2 << 12) & 458752, 212);
            }
            f6sVarE.d = function2;
        }
        wceVar.w0();
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            function2 = new Function2(sctVar, function0, i, b3) { // from class: tct
                public final /* synthetic */ byte b;
                public final /* synthetic */ sct c;
                public final /* synthetic */ Function0 d;

                {
                    this.b = b3;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    byte b4 = this.b;
                    rk5 rk5Var2 = (rk5) obj;
                    ((Integer) obj2).getClass();
                    switch (b4) {
                        case 0:
                            u2j.m(this.c, this.d, rk5Var2, p45.i0(1));
                            break;
                        default:
                            u2j.m(this.c, this.d, rk5Var2, p45.i0(1));
                            break;
                    }
                    return Unit.a;
                }
            };
            f6sVarE.d = function2;
        }
    }

    public static final void n(boolean z, acb acbVar, vi7 vi7Var, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-173293980);
        if ((i & 6) == 0) {
            i2 = (wceVar.i(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.j(acbVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.j(vi7Var) ? 256 : 128;
        }
        if (!wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            wceVar.w0();
        } else if (z) {
            wceVar.F0(-50091872);
            v(acbVar, vi7Var, wceVar, (i2 >> 3) & 126);
            wceVar.w(false);
        } else {
            wceVar.F0(-49929184);
            c(acbVar, vi7Var, wceVar, (i2 >> 3) & 126);
            wceVar.w(false);
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new wf(z, (Object) acbVar, (Object) vi7Var, i, (byte) 12);
        }
    }

    public static final void o(float f, cpy cpyVar, gh5 gh5Var, acb acbVar, vi7 vi7Var, rk5 rk5Var, int i) {
        int i2;
        wce wceVar;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(1531787525);
        if ((i & 6) == 0) {
            i2 = (wceVar2.e(f) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar2.h(cpyVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar2.j(gh5Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar2.j(acbVar) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= wceVar2.j(vi7Var) ? 16384 : 8192;
        }
        if (wceVar2.t0(i2 & 1, (i2 & 9363) != 9362)) {
            egc egcVar = egc.w;
            f7w f7wVar = f7w.MidExpanded;
            wceVar = wceVar2;
            egcVar.j(null, szr.K(925428457, wceVar2, new ggm(vi7Var, cpyVar, gh5Var, (byte) 20)), sjk.e(new Pair(f7wVar, new l6w(f)), new Pair(f7w.Hidden, m6w.b)), false, f7wVar, null, null, null, null, null, acbVar, null, null, wceVar, 24624, (i2 >> 9) & 14, 7145);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new hi7(f, cpyVar, gh5Var, acbVar, vi7Var, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x005f  */
    /* JADX WARN: Code duplicated, block: B:33:0x0065  */
    /* JADX WARN: Code duplicated, block: B:34:0x0068  */
    /* JADX WARN: Code duplicated, block: B:38:0x0071  */
    /* JADX WARN: Code duplicated, block: B:40:0x0075  */
    /* JADX WARN: Code duplicated, block: B:42:0x0078  */
    /* JADX WARN: Code duplicated, block: B:44:0x0080  */
    /* JADX WARN: Code duplicated, block: B:45:0x0083  */
    /* JADX WARN: Code duplicated, block: B:49:0x008b  */
    /* JADX WARN: Code duplicated, block: B:51:0x0091  */
    /* JADX WARN: Code duplicated, block: B:52:0x0094  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:60:0x00ac A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:70:0x0111  */
    /* JADX WARN: Code duplicated, block: B:71:0x0115  */
    /* JADX WARN: Code duplicated, block: B:74:0x0169  */
    /* JADX WARN: Code duplicated, block: B:76:0x0178  */
    /* JADX WARN: Code duplicated, block: B:78:0x017d  */
    /* JADX WARN: Code duplicated, block: B:80:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:82:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:85:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:87:? A[RETURN, SYNTHETIC] */
    public static final void p(l3w l3wVar, Function1 function1, o7l o7lVar, boolean z, Function0 function0, Function0 function2, y3e y3eVar, rk5 rk5Var, int i, int i2) {
        int i3;
        Function1 function3;
        boolean z2;
        int i4;
        Function0 function4;
        int i5;
        boolean z3;
        o7l o7lVar2;
        boolean z4;
        Function0 function5;
        f6s f6sVarE;
        Function0 function6;
        vuh vuhVar;
        boolean z5;
        Object objO0;
        int i6;
        int i7;
        l3wVar.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-919371974);
        if ((i & 6) == 0) {
            i3 = (wceVar.h(l3wVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        byte b2 = 16;
        if ((i & 48) == 0) {
            function3 = function1;
            i3 |= wceVar.j(function3) ? 32 : 16;
        } else {
            function3 = function1;
        }
        int i8 = i3 | 384;
        int i9 = i2 & 8;
        if (i9 == 0) {
            if ((i & 3072) == 0) {
                z2 = z;
                i8 |= wceVar.i(z2) ? 2048 : 1024;
            }
            if ((i & 24576) == 0) {
                if (wceVar.j(function0)) {
                    i7 = 16384;
                } else {
                    i7 = 8192;
                }
                i8 |= i7;
            }
            i4 = i2 & 32;
            if (i4 != 0) {
                if ((196608 & i) == 0) {
                    function4 = function2;
                    if (wceVar.j(function4)) {
                        i5 = 131072;
                    } else {
                        i5 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                    }
                    i8 |= i5;
                }
                if ((1572864 & i) == 0) {
                    if (wceVar.j(y3eVar)) {
                        i6 = ByteChannelKt.CHANNEL_MAX_SIZE;
                    } else {
                        i6 = 524288;
                    }
                    i8 |= i6;
                }
                if ((599187 & i8) != 599186) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (wceVar.t0(i8 & 1, z3)) {
                    if (i9 != 0) {
                        z2 = false;
                    }
                    if (i4 != 0) {
                        objO0 = wceVar.o0();
                        if (objO0 == qk5.a) {
                            objO0 = new kqv(b2);
                            wceVar.R0(objO0);
                        }
                        function6 = (Function0) objO0;
                    } else {
                        function6 = function4;
                    }
                    mx8 mx8Var = zfx.a;
                    long jD = py8.d.d(wceVar);
                    ejs ejsVar = bb20.k;
                    l7l l7lVar = l7l.b;
                    o7l o7lVarV = phw.v(phw.e(yg8.n(l7lVar, jD, ejsVar), 1.0f), 3);
                    zfx.b.getClass();
                    x05 x05VarA = v05.a(new j42(y29.E, false, null), jy9.o, wceVar, 0);
                    int iHashCode = Long.hashCode(wceVar.T);
                    q2q q2qVarP = wceVar.p();
                    o7l o7lVarF = e78.F(wceVar, o7lVarV);
                    jk5.j0.getClass();
                    vuhVar = ik5.b;
                    wceVar.J0();
                    if (wceVar.S) {
                        wceVar.o(vuhVar);
                    } else {
                        wceVar.U0();
                    }
                    h7z.f(wceVar, x05VarA, ik5.g);
                    h7z.f(wceVar, q2qVarP, ik5.f);
                    h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
                    h7z.e(wceVar, ik5.k);
                    h7z.f(wceVar, o7lVarF, ik5.d);
                    WeakHashMap weakHashMap = p530.x;
                    float fD = uq50.j(wsy.a(wceVar).f, wceVar).d();
                    tjf header = l3wVar.getHeader();
                    o7l o7lVarW = phw.w(l7lVar, 3);
                    float f = y29.G;
                    s7j.u(header, ut3.J0(o7lVarW, f, fD, f, 0.0f, 8), function0, function6, wceVar, (i8 >> 6) & 8064);
                    function5 = function6;
                    if (l3wVar instanceof j3w) {
                        wceVar.F0(-1608192007);
                        z5 = true;
                        a3j.q(0, 1, wceVar, false);
                        wceVar.w(false);
                    } else {
                        z5 = true;
                        if (l3wVar instanceof k3w) {
                            throw yjx.p(wceVar, -1608193803, false);
                        }
                        wceVar.F0(-1608190062);
                        y3eVar.invoke(y05.a, wceVar, Integer.valueOf(((i8 >> 15) & SyslogConstants.LOG_ALERT) | 6));
                        wceVar.w(false);
                    }
                    boolean z6 = z5;
                    boolean z7 = z2;
                    r(l3wVar.a(), function3, phw.w(l7lVar, 3), z7, null, wceVar, (i8 & SyslogConstants.LOG_ALERT) | 384 | (i8 & 7168), 16);
                    wceVar = wceVar;
                    wceVar.w(z6);
                    o7lVar2 = l7lVar;
                    z4 = z7;
                } else {
                    wceVar.w0();
                    o7lVar2 = o7lVar;
                    z4 = z2;
                    function5 = function4;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new ow2(l3wVar, function1, o7lVar2, z4, function0, function5, y3eVar, i, i2);
                }
            }
            i8 |= 196608;
            function4 = function2;
            if ((1572864 & i) == 0) {
                if (wceVar.j(y3eVar)) {
                    i6 = ByteChannelKt.CHANNEL_MAX_SIZE;
                } else {
                    i6 = 524288;
                }
                i8 |= i6;
            }
            if ((599187 & i8) != 599186) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (wceVar.t0(i8 & 1, z3)) {
                if (i9 != 0) {
                    z2 = false;
                }
                if (i4 != 0) {
                    objO0 = wceVar.o0();
                    if (objO0 == qk5.a) {
                        objO0 = new kqv(b2);
                        wceVar.R0(objO0);
                    }
                    function6 = (Function0) objO0;
                } else {
                    function6 = function4;
                }
                mx8 mx8Var2 = zfx.a;
                long jD2 = py8.d.d(wceVar);
                ejs ejsVar2 = bb20.k;
                l7l l7lVar2 = l7l.b;
                o7l o7lVarV2 = phw.v(phw.e(yg8.n(l7lVar2, jD2, ejsVar2), 1.0f), 3);
                zfx.b.getClass();
                x05 x05VarA2 = v05.a(new j42(y29.E, false, null), jy9.o, wceVar, 0);
                int iHashCode2 = Long.hashCode(wceVar.T);
                q2q q2qVarP2 = wceVar.p();
                o7l o7lVarF2 = e78.F(wceVar, o7lVarV2);
                jk5.j0.getClass();
                vuhVar = ik5.b;
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, x05VarA2, ik5.g);
                h7z.f(wceVar, q2qVarP2, ik5.f);
                h7z.b(wceVar, Integer.valueOf(iHashCode2), ik5.j);
                h7z.e(wceVar, ik5.k);
                h7z.f(wceVar, o7lVarF2, ik5.d);
                WeakHashMap weakHashMap2 = p530.x;
                float fD2 = uq50.j(wsy.a(wceVar).f, wceVar).d();
                tjf header2 = l3wVar.getHeader();
                o7l o7lVarW2 = phw.w(l7lVar2, 3);
                float f2 = y29.G;
                s7j.u(header2, ut3.J0(o7lVarW2, f2, fD2, f2, 0.0f, 8), function0, function6, wceVar, (i8 >> 6) & 8064);
                function5 = function6;
                if (l3wVar instanceof j3w) {
                    wceVar.F0(-1608192007);
                    z5 = true;
                    a3j.q(0, 1, wceVar, false);
                    wceVar.w(false);
                } else {
                    z5 = true;
                    if (l3wVar instanceof k3w) {
                        throw yjx.p(wceVar, -1608193803, false);
                    }
                    wceVar.F0(-1608190062);
                    y3eVar.invoke(y05.a, wceVar, Integer.valueOf(((i8 >> 15) & SyslogConstants.LOG_ALERT) | 6));
                    wceVar.w(false);
                }
                boolean z8 = z5;
                boolean z9 = z2;
                r(l3wVar.a(), function3, phw.w(l7lVar2, 3), z9, null, wceVar, (i8 & SyslogConstants.LOG_ALERT) | 384 | (i8 & 7168), 16);
                wceVar = wceVar;
                wceVar.w(z8);
                o7lVar2 = l7lVar2;
                z4 = z9;
            } else {
                wceVar.w0();
                o7lVar2 = o7lVar;
                z4 = z2;
                function5 = function4;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new ow2(l3wVar, function1, o7lVar2, z4, function0, function5, y3eVar, i, i2);
            }
        }
        i8 = i3 | 3456;
        z2 = z;
        if ((i & 24576) == 0) {
            if (wceVar.j(function0)) {
                i7 = 16384;
            } else {
                i7 = 8192;
            }
            i8 |= i7;
        }
        i4 = i2 & 32;
        if (i4 != 0) {
            if ((196608 & i) == 0) {
                function4 = function2;
                if (wceVar.j(function4)) {
                    i5 = 131072;
                } else {
                    i5 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                }
                i8 |= i5;
            }
            if ((1572864 & i) == 0) {
                if (wceVar.j(y3eVar)) {
                    i6 = ByteChannelKt.CHANNEL_MAX_SIZE;
                } else {
                    i6 = 524288;
                }
                i8 |= i6;
            }
            if ((599187 & i8) != 599186) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (wceVar.t0(i8 & 1, z3)) {
                if (i9 != 0) {
                    z2 = false;
                }
                if (i4 != 0) {
                    objO0 = wceVar.o0();
                    if (objO0 == qk5.a) {
                        objO0 = new kqv(b2);
                        wceVar.R0(objO0);
                    }
                    function6 = (Function0) objO0;
                } else {
                    function6 = function4;
                }
                mx8 mx8Var3 = zfx.a;
                long jD3 = py8.d.d(wceVar);
                ejs ejsVar3 = bb20.k;
                l7l l7lVar3 = l7l.b;
                o7l o7lVarV3 = phw.v(phw.e(yg8.n(l7lVar3, jD3, ejsVar3), 1.0f), 3);
                zfx.b.getClass();
                x05 x05VarA3 = v05.a(new j42(y29.E, false, null), jy9.o, wceVar, 0);
                int iHashCode3 = Long.hashCode(wceVar.T);
                q2q q2qVarP3 = wceVar.p();
                o7l o7lVarF3 = e78.F(wceVar, o7lVarV3);
                jk5.j0.getClass();
                vuhVar = ik5.b;
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, x05VarA3, ik5.g);
                h7z.f(wceVar, q2qVarP3, ik5.f);
                h7z.b(wceVar, Integer.valueOf(iHashCode3), ik5.j);
                h7z.e(wceVar, ik5.k);
                h7z.f(wceVar, o7lVarF3, ik5.d);
                WeakHashMap weakHashMap3 = p530.x;
                float fD3 = uq50.j(wsy.a(wceVar).f, wceVar).d();
                tjf header3 = l3wVar.getHeader();
                o7l o7lVarW3 = phw.w(l7lVar3, 3);
                float f3 = y29.G;
                s7j.u(header3, ut3.J0(o7lVarW3, f3, fD3, f3, 0.0f, 8), function0, function6, wceVar, (i8 >> 6) & 8064);
                function5 = function6;
                if (l3wVar instanceof j3w) {
                    wceVar.F0(-1608192007);
                    z5 = true;
                    a3j.q(0, 1, wceVar, false);
                    wceVar.w(false);
                } else {
                    z5 = true;
                    if (l3wVar instanceof k3w) {
                        throw yjx.p(wceVar, -1608193803, false);
                    }
                    wceVar.F0(-1608190062);
                    y3eVar.invoke(y05.a, wceVar, Integer.valueOf(((i8 >> 15) & SyslogConstants.LOG_ALERT) | 6));
                    wceVar.w(false);
                }
                boolean z10 = z5;
                boolean z11 = z2;
                r(l3wVar.a(), function3, phw.w(l7lVar3, 3), z11, null, wceVar, (i8 & SyslogConstants.LOG_ALERT) | 384 | (i8 & 7168), 16);
                wceVar = wceVar;
                wceVar.w(z10);
                o7lVar2 = l7lVar3;
                z4 = z11;
            } else {
                wceVar.w0();
                o7lVar2 = o7lVar;
                z4 = z2;
                function5 = function4;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new ow2(l3wVar, function1, o7lVar2, z4, function0, function5, y3eVar, i, i2);
            }
        }
        i8 |= 196608;
        function4 = function2;
        if ((1572864 & i) == 0) {
            if (wceVar.j(y3eVar)) {
                i6 = ByteChannelKt.CHANNEL_MAX_SIZE;
            } else {
                i6 = 524288;
            }
            i8 |= i6;
        }
        if ((599187 & i8) != 599186) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (wceVar.t0(i8 & 1, z3)) {
            if (i9 != 0) {
                z2 = false;
            }
            if (i4 != 0) {
                objO0 = wceVar.o0();
                if (objO0 == qk5.a) {
                    objO0 = new kqv(b2);
                    wceVar.R0(objO0);
                }
                function6 = (Function0) objO0;
            } else {
                function6 = function4;
            }
            mx8 mx8Var4 = zfx.a;
            long jD4 = py8.d.d(wceVar);
            ejs ejsVar4 = bb20.k;
            l7l l7lVar4 = l7l.b;
            o7l o7lVarV4 = phw.v(phw.e(yg8.n(l7lVar4, jD4, ejsVar4), 1.0f), 3);
            zfx.b.getClass();
            x05 x05VarA4 = v05.a(new j42(y29.E, false, null), jy9.o, wceVar, 0);
            int iHashCode4 = Long.hashCode(wceVar.T);
            q2q q2qVarP4 = wceVar.p();
            o7l o7lVarF4 = e78.F(wceVar, o7lVarV4);
            jk5.j0.getClass();
            vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA4, ik5.g);
            h7z.f(wceVar, q2qVarP4, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode4), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF4, ik5.d);
            WeakHashMap weakHashMap4 = p530.x;
            float fD4 = uq50.j(wsy.a(wceVar).f, wceVar).d();
            tjf header4 = l3wVar.getHeader();
            o7l o7lVarW4 = phw.w(l7lVar4, 3);
            float f4 = y29.G;
            s7j.u(header4, ut3.J0(o7lVarW4, f4, fD4, f4, 0.0f, 8), function0, function6, wceVar, (i8 >> 6) & 8064);
            function5 = function6;
            if (l3wVar instanceof j3w) {
                wceVar.F0(-1608192007);
                z5 = true;
                a3j.q(0, 1, wceVar, false);
                wceVar.w(false);
            } else {
                z5 = true;
                if (l3wVar instanceof k3w) {
                    throw yjx.p(wceVar, -1608193803, false);
                }
                wceVar.F0(-1608190062);
                y3eVar.invoke(y05.a, wceVar, Integer.valueOf(((i8 >> 15) & SyslogConstants.LOG_ALERT) | 6));
                wceVar.w(false);
            }
            boolean z12 = z5;
            boolean z13 = z2;
            r(l3wVar.a(), function3, phw.w(l7lVar4, 3), z13, null, wceVar, (i8 & SyslogConstants.LOG_ALERT) | 384 | (i8 & 7168), 16);
            wceVar = wceVar;
            wceVar.w(z12);
            o7lVar2 = l7lVar4;
            z4 = z13;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
            z4 = z2;
            function5 = function4;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ow2(l3wVar, function1, o7lVar2, z4, function0, function5, y3eVar, i, i2);
        }
    }

    public static final void q(vyv vyvVar, cpy cpyVar, Function0 function0, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1882842655);
        int i2 = i | (wceVar.h(vyvVar) ? 4 : 2) | (wceVar.h(cpyVar) ? 32 : 16) | (wceVar.j(function0) ? 256 : 128);
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            ia3 ia3Var = jy9.p;
            zfx.b.getClass();
            x05 x05VarA = v05.a(new j42(y29.A, false, null), ia3Var, wceVar, 48);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, l7l.b);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            vlf.j.r(vyvVar.a, null, null, null, false, null, vyvVar.c, null, function0, wceVar, ((i2 << 18) & 234881024) | 432, SyslogConstants.LOG_LOCAL7);
            if (cpyVar == null) {
                wceVar.F0(985323110);
                wceVar.w(false);
            } else {
                wceVar.F0(985323111);
                vlf.u.I(cpyVar, null, null, o29.d, uiy.Size100, 2, 1, null, null, null, wceVar, 1794048, 0, 902);
                wceVar.w(false);
            }
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zmu((Object) vyvVar, (Object) cpyVar, (Object) function0, i, (byte) 9);
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0069  */
    /* JADX WARN: Code duplicated, block: B:39:0x006e  */
    /* JADX WARN: Code duplicated, block: B:41:0x0072  */
    /* JADX WARN: Code duplicated, block: B:43:0x007a  */
    /* JADX WARN: Code duplicated, block: B:44:0x007d  */
    /* JADX WARN: Code duplicated, block: B:48:0x0089  */
    /* JADX WARN: Code duplicated, block: B:49:0x008c  */
    /* JADX WARN: Code duplicated, block: B:52:0x0095 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:53:0x0097  */
    /* JADX WARN: Code duplicated, block: B:54:0x0099  */
    /* JADX WARN: Code duplicated, block: B:56:0x009c  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:60:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:61:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:64:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:65:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:68:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:69:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:73:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:76:0x0105  */
    /* JADX WARN: Code duplicated, block: B:78:0x0109  */
    /* JADX WARN: Code duplicated, block: B:80:0x012a  */
    /* JADX WARN: Code duplicated, block: B:83:0x0137  */
    /* JADX WARN: Code duplicated, block: B:85:? A[RETURN, SYNTHETIC] */
    public static final void r(tfg tfgVar, Function1 function1, o7l o7lVar, boolean z, aso asoVar, rk5 rk5Var, int i, int i2) {
        int i3;
        boolean z2;
        int i4;
        aso asoVar2;
        int i5;
        boolean z3;
        wce wceVar;
        boolean z4;
        aso asoVar3;
        f6s f6sVarE;
        boolean z5;
        aso asoVar4;
        float fA;
        aso asoVarN;
        byte b2;
        boolean z6;
        boolean z7;
        boolean z8;
        Object objO0;
        tfgVar.getClass();
        function1.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(858956663);
        if ((i & 6) == 0) {
            i3 = (wceVar2.h(tfgVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= wceVar2.j(function1) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= wceVar2.h(o7lVar) ? 256 : 128;
        }
        int i6 = i2 & 8;
        if (i6 == 0) {
            if ((i & 3072) == 0) {
                z2 = z;
                i3 |= wceVar2.i(z2) ? 2048 : 1024;
            }
            i4 = i2 & 16;
            if (i4 != 0) {
                if ((i & 24576) == 0) {
                    asoVar2 = asoVar;
                    if (wceVar2.h(asoVar2)) {
                        i5 = 16384;
                    } else {
                        i5 = 8192;
                    }
                    i3 |= i5;
                }
                if ((i3 & 9363) != 9362) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (wceVar2.t0(i3 & 1, z3)) {
                    if (i6 != 0) {
                        z5 = false;
                    } else {
                        z5 = z2;
                    }
                    if (i4 != 0) {
                        asoVar4 = null;
                    } else {
                        asoVar4 = asoVar2;
                    }
                    WeakHashMap weakHashMap = p530.x;
                    fA = uq50.j(wsy.a(wceVar2).e, wceVar2).a();
                    if (asoVar4 == null) {
                        zfx.b.getClass();
                        float f = y29.G;
                        asoVarN = ut3.N(f, 0.0f, f, fA + f, 2);
                    } else {
                        asoVarN = asoVar4;
                    }
                    o7l o7lVarE = phw.e(o7lVar, 1.0f);
                    zfx.b.getClass();
                    b2 = 6;
                    j42 j42Var = new j42(y29.E, false, new pe(jy9.p, b2));
                    ja3 ja3Var = jy9.m;
                    if ((i3 & 14) == 4) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if ((i3 & 7168) == 2048) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    z8 = z6 | z7 | ((i3 & SyslogConstants.LOG_ALERT) == 32);
                    objO0 = wceVar2.o0();
                    if (z8 || objO0 == qk5.a) {
                        objO0 = new e43(tfgVar, function1, z5, b2);
                        wceVar2.R0(objO0);
                    }
                    wceVar = wceVar2;
                    p45.f(o7lVarE, null, asoVarN, j42Var, ja3Var, null, false, null, (Function1) objO0, wceVar, 196608, 458);
                    z4 = z5;
                    asoVar3 = asoVar4;
                } else {
                    wceVar = wceVar2;
                    wceVar.w0();
                    z4 = z2;
                    asoVar3 = asoVar2;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new v73(tfgVar, function1, o7lVar, z4, asoVar3, i, i2);
                }
            }
            i3 |= 24576;
            asoVar2 = asoVar;
            if ((i3 & 9363) != 9362) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (wceVar2.t0(i3 & 1, z3)) {
                if (i6 != 0) {
                    z5 = false;
                } else {
                    z5 = z2;
                }
                if (i4 != 0) {
                    asoVar4 = null;
                } else {
                    asoVar4 = asoVar2;
                }
                WeakHashMap weakHashMap2 = p530.x;
                fA = uq50.j(wsy.a(wceVar2).e, wceVar2).a();
                if (asoVar4 == null) {
                    zfx.b.getClass();
                    float f2 = y29.G;
                    asoVarN = ut3.N(f2, 0.0f, f2, fA + f2, 2);
                } else {
                    asoVarN = asoVar4;
                }
                o7l o7lVarE2 = phw.e(o7lVar, 1.0f);
                zfx.b.getClass();
                b2 = 6;
                j42 j42Var2 = new j42(y29.E, false, new pe(jy9.p, b2));
                ja3 ja3Var2 = jy9.m;
                if ((i3 & 14) == 4) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if ((i3 & 7168) == 2048) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                z8 = z6 | z7 | ((i3 & SyslogConstants.LOG_ALERT) == 32);
                objO0 = wceVar2.o0();
                if (z8) {
                    objO0 = new e43(tfgVar, function1, z5, b2);
                    wceVar2.R0(objO0);
                } else {
                    objO0 = new e43(tfgVar, function1, z5, b2);
                    wceVar2.R0(objO0);
                }
                wceVar = wceVar2;
                p45.f(o7lVarE2, null, asoVarN, j42Var2, ja3Var2, null, false, null, (Function1) objO0, wceVar, 196608, 458);
                z4 = z5;
                asoVar3 = asoVar4;
            } else {
                wceVar = wceVar2;
                wceVar.w0();
                z4 = z2;
                asoVar3 = asoVar2;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new v73(tfgVar, function1, o7lVar, z4, asoVar3, i, i2);
            }
        }
        i3 |= 3072;
        z2 = z;
        i4 = i2 & 16;
        if (i4 != 0) {
            if ((i & 24576) == 0) {
                asoVar2 = asoVar;
                if (wceVar2.h(asoVar2)) {
                    i5 = 16384;
                } else {
                    i5 = 8192;
                }
                i3 |= i5;
            }
            if ((i3 & 9363) != 9362) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (wceVar2.t0(i3 & 1, z3)) {
                if (i6 != 0) {
                    z5 = false;
                } else {
                    z5 = z2;
                }
                if (i4 != 0) {
                    asoVar4 = null;
                } else {
                    asoVar4 = asoVar2;
                }
                WeakHashMap weakHashMap3 = p530.x;
                fA = uq50.j(wsy.a(wceVar2).e, wceVar2).a();
                if (asoVar4 == null) {
                    zfx.b.getClass();
                    float f3 = y29.G;
                    asoVarN = ut3.N(f3, 0.0f, f3, fA + f3, 2);
                } else {
                    asoVarN = asoVar4;
                }
                o7l o7lVarE3 = phw.e(o7lVar, 1.0f);
                zfx.b.getClass();
                b2 = 6;
                j42 j42Var3 = new j42(y29.E, false, new pe(jy9.p, b2));
                ja3 ja3Var3 = jy9.m;
                if ((i3 & 14) == 4) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if ((i3 & 7168) == 2048) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                z8 = z6 | z7 | ((i3 & SyslogConstants.LOG_ALERT) == 32);
                objO0 = wceVar2.o0();
                if (z8) {
                    objO0 = new e43(tfgVar, function1, z5, b2);
                    wceVar2.R0(objO0);
                } else {
                    objO0 = new e43(tfgVar, function1, z5, b2);
                    wceVar2.R0(objO0);
                }
                wceVar = wceVar2;
                p45.f(o7lVarE3, null, asoVarN, j42Var3, ja3Var3, null, false, null, (Function1) objO0, wceVar, 196608, 458);
                z4 = z5;
                asoVar3 = asoVar4;
            } else {
                wceVar = wceVar2;
                wceVar.w0();
                z4 = z2;
                asoVar3 = asoVar2;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new v73(tfgVar, function1, o7lVar, z4, asoVar3, i, i2);
            }
        }
        i3 |= 24576;
        asoVar2 = asoVar;
        if ((i3 & 9363) != 9362) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (wceVar2.t0(i3 & 1, z3)) {
            if (i6 != 0) {
                z5 = false;
            } else {
                z5 = z2;
            }
            if (i4 != 0) {
                asoVar4 = null;
            } else {
                asoVar4 = asoVar2;
            }
            WeakHashMap weakHashMap4 = p530.x;
            fA = uq50.j(wsy.a(wceVar2).e, wceVar2).a();
            if (asoVar4 == null) {
                zfx.b.getClass();
                float f4 = y29.G;
                asoVarN = ut3.N(f4, 0.0f, f4, fA + f4, 2);
            } else {
                asoVarN = asoVar4;
            }
            o7l o7lVarE4 = phw.e(o7lVar, 1.0f);
            zfx.b.getClass();
            b2 = 6;
            j42 j42Var4 = new j42(y29.E, false, new pe(jy9.p, b2));
            ja3 ja3Var4 = jy9.m;
            if ((i3 & 14) == 4) {
                z6 = true;
            } else {
                z6 = false;
            }
            if ((i3 & 7168) == 2048) {
                z7 = true;
            } else {
                z7 = false;
            }
            z8 = z6 | z7 | ((i3 & SyslogConstants.LOG_ALERT) == 32);
            objO0 = wceVar2.o0();
            if (z8) {
                objO0 = new e43(tfgVar, function1, z5, b2);
                wceVar2.R0(objO0);
            } else {
                objO0 = new e43(tfgVar, function1, z5, b2);
                wceVar2.R0(objO0);
            }
            wceVar = wceVar2;
            p45.f(o7lVarE4, null, asoVarN, j42Var4, ja3Var4, null, false, null, (Function1) objO0, wceVar, 196608, 458);
            z4 = z5;
            asoVar3 = asoVar4;
        } else {
            wceVar = wceVar2;
            wceVar.w0();
            z4 = z2;
            asoVar3 = asoVar2;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new v73(tfgVar, function1, o7lVar, z4, asoVar3, i, i2);
        }
    }

    public static final void s(o7l o7lVar, Function2 function2, rwv rwvVar, long j, long j2, float f, gh5 gh5Var, rk5 rk5Var, int i) {
        int i2;
        wce wceVar;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-662779944);
        if ((i & 6) == 0) {
            i2 = (wceVar2.h(o7lVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar2.j(function2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar2.i(false) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar2.h(rwvVar) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= wceVar2.g(j) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= wceVar2.g(j2) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if ((i & 1572864) == 0) {
            i2 |= wceVar2.e(f) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= wceVar2.j(gh5Var) ? 8388608 : 4194304;
        }
        if (wceVar2.t0(i2 & 1, (4793491 & i2) != 4793490)) {
            wceVar2.y0();
            if ((i & 1) != 0 && !wceVar2.R()) {
                wceVar2.w0();
            }
            wceVar2.x();
            int i3 = i2 >> 6;
            wceVar = wceVar2;
            eo1.h(o7lVar, rwvVar, j, j2, null, f, szr.K(-1429068516, wceVar2, new qow(function2, gh5Var, (byte) 3)), wceVar, 1572864 | (i2 & 14) | (i3 & SyslogConstants.LOG_ALERT) | (i3 & 896) | (i3 & 7168) | ((i2 >> 3) & 458752), 16);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ck1(o7lVar, function2, rwvVar, j, j2, f, gh5Var, i);
        }
    }

    public static final void t(final how howVar, o7l o7lVar, rwv rwvVar, long j, long j2, long j3, float f, rk5 rk5Var, final int i) {
        int i2;
        wce wceVar;
        final o7l o7lVar2;
        final rwv rwvVar2;
        final long j4;
        final long j5;
        final long j6;
        final float f2;
        long jU;
        int i3;
        o7l o7lVar3;
        rwv rwvVar3;
        long j7;
        float f3;
        long j8;
        gh5 gh5VarK;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(258660814);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? wceVar2.h(howVar) : wceVar2.j(howVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i4 = i2 | 432;
        if ((i & 3072) == 0) {
            i4 = i2 | 1456;
        }
        if ((i & 24576) == 0) {
            i4 |= 8192;
        }
        if ((196608 & i) == 0) {
            i4 |= AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if ((1572864 & i) == 0) {
            i4 |= 524288;
        }
        int i5 = 12582912;
        int i6 = i4 | 12582912;
        if (wceVar2.t0(i6 & 1, (4793491 & i6) != 4793490)) {
            wceVar2.y0();
            if ((i & 1) == 0 || wceVar2.R()) {
                sn6 sn6Var = ((vxv) wceVar2.n(wxv.a)).a;
                bx9 bx9Var = u05.a;
                long jU2 = uq50.u(vz4.c(((t05) wceVar2.n(bx9Var)).c(), 0.8f), ((t05) wceVar2.n(bx9Var)).f());
                long jF = ((t05) wceVar2.n(bx9Var)).f();
                t05 t05Var = (t05) wceVar2.n(bx9Var);
                if (t05Var.g()) {
                    jU = uq50.u(vz4.c(t05Var.f(), 0.6f), t05Var.d());
                } else {
                    jU = ((vz4) ((nqw) t05Var.b).getValue()).a;
                }
                i3 = (-4193281) & i6;
                o7lVar3 = l7l.b;
                rwvVar3 = sn6Var;
                j7 = jU2;
                f3 = 6.0f;
                j8 = jF;
            } else {
                wceVar2.w0();
                o7lVar3 = o7lVar;
                rwvVar3 = rwvVar;
                j7 = j;
                j8 = j2;
                f3 = f;
                i5 = 12582912;
                i3 = i6 & (-4193281);
                jU = j3;
            }
            wceVar2.x();
            String str = ((now) howVar).b;
            if (str != null) {
                wceVar2.F0(593497188);
                gh5VarK = szr.K(1843479216, wceVar2, new d51(jU, howVar, str));
                wceVar2.w(false);
            } else {
                wceVar2.F0(593796152);
                wceVar2.w(false);
                gh5VarK = null;
            }
            wceVar = wceVar2;
            s(ut3.F0(o7lVar3, 12.0f), gh5VarK, rwvVar3, j7, j8, f3, szr.K(-261845785, wceVar2, new sau(howVar, (byte) 22)), wceVar, (i3 & 896) | i5 | ((i3 >> 3) & 3670016));
            j6 = jU;
            o7lVar2 = o7lVar3;
            rwvVar2 = rwvVar3;
            j4 = j7;
            j5 = j8;
            f2 = f3;
        } else {
            wceVar = wceVar2;
            wceVar.w0();
            o7lVar2 = o7lVar;
            rwvVar2 = rwvVar;
            j4 = j;
            j5 = j2;
            j6 = j3;
            f2 = f;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: sow
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    u2j.t(howVar, o7lVar2, rwvVar2, j4, j5, j6, f2, (rk5) obj, p45.i0(i | 1));
                    return Unit.a;
                }
            };
        }
    }

    public static final void u(e5x e5xVar, bpy bpyVar, rk5 rk5Var, int i) {
        bpy bpyVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(988953411);
        int i2 = i | (wceVar.h(e5xVar) ? 4 : 2) | (wceVar.h(bpyVar) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, l7l.b);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            riy riyVar = riy.Size400;
            riy riyVar2 = riy.Size100;
            mx8 mx8Var = zfx.a;
            pjf.l(e5xVar, riyVar, riyVar2, l29.d, null, wceVar, (i2 & 14) | 432, 16);
            bpyVar2 = bpyVar;
            vlf.u.t(bpyVar2, riyVar2, null, false, null, null, null, null, null, null, 0, 0, null, 0, wceVar, ((i2 >> 3) & 14) | 48, 0, 32764);
            wceVar.w(true);
        } else {
            bpyVar2 = bpyVar;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new e4w(e5xVar, bpyVar2, i, (byte) 11);
        }
    }

    public static final void v(acb acbVar, vi7 vi7Var, rk5 rk5Var, int i) {
        int i2;
        acb acbVar2;
        vi7 vi7Var2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-615626426);
        if ((i & 6) == 0) {
            i2 = (wceVar.j(acbVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.j(vi7Var) ? 32 : 16;
        }
        byte b2 = 1;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            int i3 = i2 << 9;
            acbVar2 = acbVar;
            vi7Var2 = vi7Var;
            o(370.0f, dpy.f(uq50.d0(wceVar, R.string.tmobile_iam_body_text)), si3.f, acbVar2, vi7Var2, wceVar, (i3 & 7168) | 390 | (i3 & 57344));
        } else {
            acbVar2 = acbVar;
            vi7Var2 = vi7Var;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zgu(acbVar2, vi7Var2, i, b2);
        }
    }

    public static final void w(gh5 gh5Var, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(343813818);
        int i2 = (wceVar.j(gh5Var) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            Object objO0 = wceVar.o0();
            if (objO0 == qk5.a) {
                objO0 = xx.k;
                wceVar.R0(objO0);
            }
            mok mokVar = (mok) objO0;
            int iQ0 = al6.q0(wceVar);
            q2q q2qVarP = wceVar.p();
            l7l l7lVar = l7l.b;
            o7l o7lVarF = e78.F(wceVar, l7lVar);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar, mokVar, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar, q2qVarP, wa1Var2);
            wa1 wa1Var3 = ik5.j;
            if (wceVar.S || !Intrinsics.f(wceVar.o0(), Integer.valueOf(iQ0))) {
                u.z(iQ0, wceVar, iQ0, wa1Var3);
            }
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar, o7lVarF, wa1Var4);
            o7l o7lVarG0 = ut3.G0(l7lVar, 16.0f, 6.0f);
            mok mokVarC = rj3.c(jy9.c, false);
            int iQ1 = al6.q0(wceVar);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarG0);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVarC, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            if (wceVar.S || !Intrinsics.f(wceVar.o0(), Integer.valueOf(iQ1))) {
                u.z(iQ1, wceVar, iQ1, wa1Var3);
            }
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            gh5Var.invoke(wceVar, Integer.valueOf(i2 & 14));
            wceVar.w(true);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zom(gh5Var, i, (byte) 9);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void x(final rn rnVar, final Function1 function1, boolean z, final Function1 function2, o7l o7lVar, rk5 rk5Var, int i) {
        Object obj;
        boolean z2;
        rnVar.getClass();
        function1.getClass();
        function2.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1273461380);
        int i2 = i | (wceVar.h(rnVar) ? 4 : 2) | (wceVar.j(function1) ? 32 : 16) | (wceVar.i(z) ? 256 : 128) | (wceVar.j(function2) ? 2048 : 1024) | (wceVar.h(o7lVar) ? 16384 : 8192);
        final byte b2 = 0;
        if (wceVar.t0(i2 & 1, (i2 & 9363) != 9362)) {
            o7l o7lVarI = hzg.i(ut3.F0(o7lVar, 2.5f), pwt.b(y29.l));
            mx8 mx8Var = zfx.a;
            o7l o7lVarN = yg8.n(o7lVarI, d19.d.d(wceVar), bb20.k);
            boolean z3 = nw4.x(rnVar) != null;
            String strD0 = uq50.d0(wceVar, R.string.activity_video_play_click_label);
            int i3 = i2 & 14;
            boolean z4 = ((i2 & SyslogConstants.LOG_ALERT) == 32) | (i3 == 4);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (z4 || objO0 == pk5Var) {
                objO0 = new Function0() { // from class: rg20
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        switch (b2) {
                            case 0:
                                function1.invoke(rnVar);
                                break;
                            default:
                                function1.invoke(rnVar);
                                break;
                        }
                        return Unit.a;
                    }
                };
                wceVar.R0(objO0);
            }
            o7l o7lVarC = b.c(o7lVarN, z3, strD0, null, (Function0) objO0, 12);
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarC);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVarC, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            if (rnVar instanceof nn) {
                obj = ((nn) rnVar).b;
            } else if (rnVar instanceof qn) {
                obj = ((qn) rnVar).b;
            } else if (rnVar instanceof on) {
                obj = ((on) rnVar).b;
            } else {
                if (!(rnVar instanceof pn)) {
                    k530.a();
                    return;
                }
                obj = ((pn) rnVar).b;
            }
            p45.c(obj, null, phw.d(l7l.b, 1.0f), null, ofj.g, wceVar, 1573296, 4024);
            y(rnVar, wceVar, ((i2 << 3) & SyslogConstants.LOG_ALERT) | 6);
            k(wceVar, 6);
            if (z) {
                wceVar.F0(1413606994);
                boolean z5 = (i3 == 4) | ((i2 & 7168) == 2048);
                Object objO1 = wceVar.o0();
                if (z5 || objO1 == pk5Var) {
                    z2 = true;
                    final char c2 = 1 == true ? 1 : 0;
                    objO1 = new Function0() { // from class: rg20
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            switch (c2) {
                                case 0:
                                    function2.invoke(rnVar);
                                    break;
                                default:
                                    function2.invoke(rnVar);
                                    break;
                            }
                            return Unit.a;
                        }
                    };
                    wceVar.R0(objO1);
                } else {
                    z2 = true;
                }
                b((Function0) objO1, wceVar, 6);
                wceVar.w(false);
            } else {
                z2 = true;
                wceVar.F0(1413685796);
                wceVar.w(false);
            }
            wceVar.w(z2);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new wk((Object) rnVar, (Object) function1, z, (b4e) function2, (Object) o7lVar, i, (byte) 22);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void y(rn rnVar, rk5 rk5Var, int i) {
        int i2;
        Integer numValueOf;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1030294106);
        int i3 = i & 6;
        fk3 fk3Var = fk3.a;
        if (i3 == 0) {
            i2 = (wceVar.h(fk3Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.h(rnVar) ? 32 : 16;
        }
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            if (rnVar != null) {
                if (rnVar instanceof nn) {
                    numValueOf = Integer.valueOf(R.string.activity_video_copying_content_description);
                } else if (rnVar instanceof qn) {
                    numValueOf = Integer.valueOf(R.string.activity_video_uploading_content_description);
                } else if (rnVar instanceof on) {
                    numValueOf = Integer.valueOf(R.string.activity_video_processing_content_description);
                } else if (rnVar instanceof pn) {
                    numValueOf = null;
                }
                if (numValueOf == null) {
                    wceVar.F0(-1654911313);
                    wceVar.w(false);
                } else {
                    wceVar.F0(-1654911312);
                    String strD0 = uq50.d0(wceVar, numValueOf.intValue());
                    l7l l7lVar = l7l.b;
                    o7l o7lVarB = fk3Var.b(l7lVar);
                    mx8 mx8Var = zfx.a;
                    rj3.a(yg8.n(o7lVarB, vz4.c(my8.d.d(wceVar), 0.4f), bb20.k), wceVar, 0);
                    qn qnVar = rnVar instanceof qn ? (qn) rnVar : null;
                    Float fValueOf = qnVar != null ? Float.valueOf(qnVar.c) : null;
                    o7l o7lVarA = fk3Var.a(l7lVar, jy9.g);
                    boolean zH = wceVar.h(strD0);
                    Object objO0 = wceVar.o0();
                    if (zH || objO0 == qk5.a) {
                        objO0 = new agy(strD0, (byte) 19);
                        wceVar.R0(objO0);
                    }
                    d3j.u(fValueOf, yhv.c(o7lVarA, false, (Function1) objO0), wceVar, 0);
                    wceVar.w(false);
                }
            }
            k530.a();
            return;
        }
        wceVar.w0();
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new y0y(rnVar, i, (byte) 6);
        }
    }

    public static final boolean z(double d) {
        return d == -2.0d || d == -3.0d;
    }
}

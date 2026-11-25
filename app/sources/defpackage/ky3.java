package defpackage;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.hardware.camera2.params.InputConfiguration;
import android.hardware.camera2.params.MeteringRectangle;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.os.Build;
import android.os.Looper;
import android.util.ArrayMap;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.CameraControl$OperationCanceledException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ky3 implements o24 {
    public long A;
    public final hy3 B;
    public final iy3 b;
    public final dmv c;
    public final Object d = new Object();
    public final g24 e;
    public final xp30 f;
    public final aqv g;
    public final jmd h;
    public final df30 i;
    public final j7z j;
    public final ecj k;
    public final gj l;
    public final tf30 m;
    public final ay3 n;
    public final vz3 o;
    public final j3h p;
    public int q;
    public cbg r;
    public volatile byte s;
    public volatile int t;
    public volatile int u;
    public final qop v;
    public boolean w;
    public final AtomicLong x;
    public volatile lpi y;
    public int z;

    public ky3(g24 g24Var, dif difVar, dmv dmvVar, xp30 xp30Var, jkh jkhVar) {
        aqv aqvVar = new aqv();
        this.g = aqvVar;
        this.q = 0;
        this.s = (byte) 0;
        this.u = 2;
        this.w = true;
        this.x = new AtomicLong(0L);
        this.y = dfg.d;
        this.z = 1;
        this.A = 0L;
        hy3 hy3Var = new hy3();
        hy3Var.b = new HashSet();
        hy3Var.c = new ArrayMap();
        this.B = hy3Var;
        this.e = g24Var;
        this.f = xp30Var;
        this.c = dmvVar;
        this.p = new j3h(dmvVar);
        iy3 iy3Var = new iy3(dmvVar);
        this.b = iy3Var;
        aqvVar.b.a = this.z;
        aqvVar.b.b(new x74(iy3Var));
        aqvVar.b.b(hy3Var);
        gj gjVar = new gj();
        gjVar.b = false;
        gjVar.c = new x4c();
        this.l = gjVar;
        this.h = new jmd(this, difVar, dmvVar, jkhVar);
        this.i = new df30(this, g24Var, dmvVar);
        this.j = new j7z(this, g24Var, dmvVar);
        this.t = g24Var.b();
        this.k = new ecj(this, g24Var, dmvVar);
        this.m = new tf30(g24Var, dmvVar);
        this.v = new qop(jkhVar, (byte) 1);
        this.n = new ay3(this, dmvVar);
        this.o = new vz3(this, g24Var, jkhVar, dmvVar, difVar);
    }

    public static int o(g24 g24Var, int i) {
        int[] iArr = (int[]) g24Var.a(CameraCharacteristics.CONTROL_AE_AVAILABLE_MODES);
        if (iArr == null) {
            return 0;
        }
        if (r(i, iArr)) {
            return i;
        }
        return r(1, iArr) ? 1 : 0;
    }

    public static boolean r(int i, int[] iArr) {
        for (int i2 : iArr) {
            if (i == i2) {
                return true;
            }
        }
        return false;
    }

    public static boolean s(TotalCaptureResult totalCaptureResult, long j) {
        Long l;
        if (totalCaptureResult.getRequest() == null) {
            return false;
        }
        Object tag = totalCaptureResult.getRequest().getTag();
        return (tag instanceof f6y) && (l = (Long) ((f6y) tag).a.get("CameraControlSessionUpdateId")) != null && l.longValue() >= j;
    }

    @Override // defpackage.o24
    public final void a(lq5 lq5Var) {
        ay3 ay3Var = this.n;
        owm owmVarE = mpd.k(lq5Var).e();
        synchronized (ay3Var.e) {
            c04 c04Var = (c04) ay3Var.f;
            jq5 jq5Var = jq5.OPTIONAL;
            for (er2 er2Var : owmVarE.c()) {
                c04Var.c.l(er2Var, jq5Var, owmVarE.g(er2Var));
            }
        }
        tw3 tw3Var = new tw3();
        tw3Var.c = new k8t();
        ww3 ww3Var = new ww3(tw3Var);
        tw3Var.b = ww3Var;
        tw3Var.a = cy3.class;
        try {
            ((dmv) ay3Var.d).execute(new zx3(ay3Var, tw3Var, (byte) 1));
            tw3Var.a = "addCaptureRequestOptions";
        } catch (Exception e) {
            ww3Var.a(e);
        }
        k4q.U(ww3Var).k(new n((byte) 6), pg9.b());
    }

    @Override // defpackage.o24
    public final void b(int i) {
        if (!q()) {
            chj.c0("Camera2CameraControlImp", "Camera is not active.");
            return;
        }
        this.u = i;
        chj.D("Camera2CameraControlImp", "setFlashMode: mFlashMode = " + this.u);
        byte b = 1;
        this.m.e = this.u == 1 || this.u == 0;
        tw3 tw3Var = new tw3();
        tw3Var.c = new k8t();
        ww3 ww3Var = new ww3(tw3Var);
        tw3Var.b = ww3Var;
        tw3Var.a = cy3.class;
        try {
            this.c.execute(new dy3(this, tw3Var, b));
            tw3Var.a = "updateSessionConfigAsync";
        } catch (Exception e) {
            ww3Var.a(e);
        }
        this.y = k4q.U(ww3Var);
    }

    @Override // defpackage.o24
    public final void c(cbg cbgVar) {
        this.r = cbgVar;
    }

    @Override // defpackage.o24
    public final void d(aqv aqvVar) {
        StreamConfigurationMap streamConfigurationMap;
        int i;
        HashMap map;
        StreamConfigurationMap streamConfigurationMap2;
        int[] validOutputFormatsForInput;
        vz3 vz3Var = aqvVar.b;
        tf30 tf30Var = this.m;
        dmv dmvVar = tf30Var.b;
        g24 g24Var = tf30Var.a;
        tf30Var.a();
        if (tf30Var.d) {
            vz3Var.a = 1;
            return;
        }
        if (tf30Var.g) {
            vz3Var.a = 1;
            return;
        }
        try {
            streamConfigurationMap = (StreamConfigurationMap) g24Var.a(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
        } catch (AssertionError e) {
            chj.F("ZslControlImpl", "Failed to retrieve StreamConfigurationMap, error = " + e.getMessage());
            streamConfigurationMap = null;
        }
        if (streamConfigurationMap == null || streamConfigurationMap.getInputFormats() == null) {
            i = 0;
            map = new HashMap();
        } else {
            map = new HashMap();
            for (int i2 : streamConfigurationMap.getInputFormats()) {
                Size[] inputSizes = streamConfigurationMap.getInputSizes(i2);
                if (inputSizes != null) {
                    Arrays.sort(inputSizes, new zc5(true));
                    map.put(Integer.valueOf(i2), inputSizes[0]);
                }
            }
            i = 0;
        }
        if (tf30Var.f && !map.isEmpty() && map.containsKey(34) && (streamConfigurationMap2 = (StreamConfigurationMap) g24Var.a(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP)) != null && (validOutputFormatsForInput = streamConfigurationMap2.getValidOutputFormatsForInput(34)) != null) {
            int length = validOutputFormatsForInput.length;
            for (int i3 = i; i3 < length; i3++) {
                if (validOutputFormatsForInput[i3] == 256) {
                    Size size = (Size) map.get(34);
                    r2l r2lVar = new r2l(size.getWidth(), size.getHeight(), 34, 9);
                    wfu wfuVar = new wfu(r2lVar);
                    Surface surface = wfuVar.getSurface();
                    Objects.requireNonNull(surface);
                    ffg ffgVar = new ffg(surface, new Size(wfuVar.getWidth(), wfuVar.d()), 34);
                    hys hysVar = new hys(dmvVar);
                    tf30Var.h = wfuVar;
                    tf30Var.i = ffgVar;
                    tf30Var.j = hysVar;
                    wfuVar.o(new w920(tf30Var), b1h.a());
                    k4q.U(ffgVar.e).k(new w0v(wfuVar, hysVar, (byte) 24), dmvVar);
                    aqvVar.b(ffgVar, cx9.d, -1);
                    g84 g84Var = r2lVar.c;
                    vz3Var.b(g84Var);
                    ArrayList arrayList = aqvVar.e;
                    if (!arrayList.contains(g84Var)) {
                        arrayList.add(g84Var);
                    }
                    d24 d24Var = new d24(hysVar, (byte) 2);
                    ArrayList arrayList2 = aqvVar.d;
                    if (!arrayList2.contains(d24Var)) {
                        arrayList2.add(d24Var);
                    }
                    aqvVar.g = new InputConfiguration(wfuVar.getWidth(), wfuVar.d(), wfuVar.g());
                    return;
                }
            }
        }
        vz3Var.a = 1;
    }

    @Override // defpackage.o24
    public final lq5 e() {
        d04 d04Var;
        ay3 ay3Var = this.n;
        synchronized (ay3Var.e) {
            d04Var = new d04(ebo.i(((c04) ay3Var.f).c), (byte) 11);
        }
        return d04Var;
    }

    @Override // defpackage.o24
    public final void f() {
        this.m.a();
    }

    @Override // defpackage.o24
    public final lpi g(final ArrayList arrayList, final int i, final int i2) {
        if (q()) {
            final int i3 = this.u;
            return k4q.c0(u5e.a(k4q.U(this.y)), new d72() { // from class: ey3
                @Override // defpackage.d72
                /* JADX INFO: renamed from: apply */
                public final lpi mo567apply(Object obj) {
                    vz3 vz3Var = this.b.o;
                    int i4 = i;
                    int i5 = i3;
                    nz3 nz3VarG = vz3Var.g(i4, i5, i2);
                    u5e u5eVarA = u5e.a(nz3VarG.a(i5));
                    oa2 oa2Var = new oa2(i5, nz3VarG, arrayList);
                    dmv dmvVar = (dmv) nz3VarG.e;
                    ed4 ed4VarC0 = k4q.c0(u5eVarA, oa2Var, dmvVar);
                    ed4VarC0.k(new a7(nz3VarG, (byte) 18), dmvVar);
                    return k4q.U(ed4VarC0);
                }
            }, this.c);
        }
        chj.c0("Camera2CameraControlImp", "Camera is not active.");
        return new dfg(new CameraControl$OperationCanceledException("Camera is not active."), (byte) 1);
    }

    @Override // defpackage.o24
    public final void h() {
        byte b;
        ay3 ay3Var = this.n;
        synchronized (ay3Var.e) {
            b = 0;
            ay3Var.f = new c04((byte) 0);
        }
        tw3 tw3Var = new tw3();
        tw3Var.c = new k8t();
        ww3 ww3Var = new ww3(tw3Var);
        tw3Var.b = ww3Var;
        tw3Var.a = cy3.class;
        try {
            ((dmv) ay3Var.d).execute(new zx3(ay3Var, tw3Var, b));
            tw3Var.a = "clearCaptureRequestOptions";
        } catch (Exception e) {
            ww3Var.a(e);
        }
        k4q.U(ww3Var).k(new n((byte) 6), pg9.b());
    }

    @Override // defpackage.o24
    public final lpi i(emd emdVar) {
        if (!q()) {
            return new dfg(new CameraControl$OperationCanceledException("Camera is not active."), (byte) 1);
        }
        try {
            try {
                if (!((Boolean) dl5.G(new pe(this, (byte) 26)).c.get()).booleanValue()) {
                    return new dfg(new CameraControl$OperationCanceledException("Repeating request is not available possibly because it's disable for the ImageCapture."), (byte) 1);
                }
                jmd jmdVar = this.h;
                jmdVar.getClass();
                tw3 tw3Var = new tw3();
                tw3Var.c = new k8t();
                ww3 ww3Var = new ww3(tw3Var);
                tw3Var.b = ww3Var;
                tw3Var.a = cy3.class;
                try {
                    jmdVar.b.execute(new h1(jmdVar, tw3Var, emdVar, (byte) 17));
                    tw3Var.a = "startFocusAndMetering";
                } catch (Exception e) {
                    ww3Var.a(e);
                }
                return k4q.U(ww3Var);
            } catch (ExecutionException e2) {
                e = e2;
                rbc.i("Unable to check if repeating request is available.", e);
                return null;
            }
        } catch (InterruptedException | ExecutionException e3) {
            e = e3;
        }
    }

    @Override // defpackage.o24
    public final lpi j(int i) {
        if (q()) {
            return k4q.c0(u5e.a(k4q.U(this.y)), new by3(i, this.u, this), this.c);
        }
        chj.c0("Camera2CameraControlImp", "Camera is not active.");
        return new dfg(new CameraControl$OperationCanceledException("Camera is not active."), (byte) 1);
    }

    public final void k(jy3 jy3Var) {
        ((HashSet) this.b.b).add(jy3Var);
    }

    public final void l() {
        synchronized (this.d) {
            try {
                int i = this.q;
                if (i == 0) {
                    throw new IllegalStateException("Decrementing use count occurs more times than incrementing");
                }
                this.q = i - 1;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void m(int i) {
        this.s = i;
        if (i == 0) {
            vz3 vz3Var = new vz3();
            vz3Var.a = this.z;
            vz3Var.c = true;
            zgl zglVarJ = zgl.j();
            CaptureRequest.Key key = CaptureRequest.CONTROL_AE_MODE;
            zglVarJ.n(d04.n0(key), Integer.valueOf(o(this.e, 1)));
            zglVarJ.n(d04.n0(CaptureRequest.FLASH_MODE), 0);
            vz3Var.c(new d04(ebo.i(zglVarJ), (byte) 11));
            v(Collections.singletonList(vz3Var.e()));
        }
        w();
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:46:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:60:0x011f A[Catch: all -> 0x0161, LOOP:0: B:58:0x0119->B:60:0x011f, LOOP_END, TryCatch #0 {, blocks: (B:57:0x0109, B:58:0x0119, B:60:0x011f, B:61:0x012f), top: B:70:0x0109 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x0109 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:0x00fc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final gqv n() {
        int[] iArr;
        gj gjVar;
        ay3 ay3Var;
        zgl zglVar;
        jq5 jq5Var;
        aqv aqvVar = this.g;
        aqvVar.b.a = this.z;
        c04 c04Var = new c04((byte) 0);
        CaptureRequest.Key key = CaptureRequest.CONTROL_MODE;
        int i = 1;
        jq5 jq5Var2 = jq5.REQUIRED;
        c04Var.a(key, 1, jq5Var2);
        jmd jmdVar = this.h;
        int i2 = 3;
        c04Var.a(CaptureRequest.CONTROL_AF_MODE, Integer.valueOf(jmdVar.a.p(jmdVar.g ? 1 : jmdVar.m != 3 ? 4 : 3)), jq5Var2);
        MeteringRectangle[] meteringRectangleArr = jmdVar.o;
        if (meteringRectangleArr.length != 0) {
            c04Var.a(CaptureRequest.CONTROL_AF_REGIONS, meteringRectangleArr, jq5Var2);
        }
        MeteringRectangle[] meteringRectangleArr2 = jmdVar.p;
        if (meteringRectangleArr2.length != 0) {
            c04Var.a(CaptureRequest.CONTROL_AE_REGIONS, meteringRectangleArr2, jq5Var2);
        }
        MeteringRectangle[] meteringRectangleArr3 = jmdVar.q;
        if (meteringRectangleArr3.length != 0) {
            c04Var.a(CaptureRequest.CONTROL_AWB_REGIONS, meteringRectangleArr3, jq5Var2);
        }
        this.i.d.f(c04Var);
        int i3 = this.h.s ? 5 : 1;
        if (this.s == 0) {
            int i4 = this.u;
            if (i4 == 0) {
                qop qopVar = this.v;
                if (qopVar.b || qopVar.c) {
                    i2 = 1;
                } else {
                    i2 = 2;
                }
            } else if (i4 != 1) {
                if (i4 == 2) {
                    i2 = 1;
                }
            }
            c04Var.a(CaptureRequest.CONTROL_AE_MODE, Integer.valueOf(o(this.e, i2)), jq5Var2);
            CaptureRequest.Key key2 = CaptureRequest.CONTROL_AWB_MODE;
            iArr = (int[]) this.e.a(CameraCharacteristics.CONTROL_AWB_AVAILABLE_MODES);
            if (iArr != null || (!r(1, iArr) && !r(1, iArr))) {
                i = 0;
            }
            c04Var.a(key2, Integer.valueOf(i), jq5Var2);
            gjVar = this.l;
            gjVar.getClass();
            CaptureRequest.Key key3 = CaptureRequest.CONTROL_AE_EXPOSURE_COMPENSATION;
            synchronized (((x4c) gjVar.c).b) {
            }
            c04Var.a(key3, 0, jq5Var2);
            ay3Var = this.n;
            synchronized (ay3Var.e) {
                zglVar = ((c04) ay3Var.f).c;
                jq5Var = jq5.ALWAYS_OVERRIDE;
                for (er2 er2Var : zglVar.c()) {
                    c04Var.c.l(er2Var, jq5Var, zglVar.g(er2Var));
                }
            }
            aqvVar.b.e = zgl.k(new d04(ebo.i(c04Var.c), (byte) 11));
            ((yhl) this.g.b.g).a.put("CameraControlSessionUpdateId", Long.valueOf(this.A));
            return this.g.c();
        }
        c04Var.a(CaptureRequest.FLASH_MODE, 2, jq5Var2);
        if (Build.VERSION.SDK_INT >= 35) {
            if (this.s == 1) {
                c04Var.a(CaptureRequest.FLASH_STRENGTH_LEVEL, Integer.valueOf(this.t), jq5Var2);
            } else if (this.s == 2) {
                c04Var.a(CaptureRequest.FLASH_STRENGTH_LEVEL, Integer.valueOf(this.e.b()), jq5Var2);
            }
        }
        i2 = i3;
        c04Var.a(CaptureRequest.CONTROL_AE_MODE, Integer.valueOf(o(this.e, i2)), jq5Var2);
        CaptureRequest.Key key4 = CaptureRequest.CONTROL_AWB_MODE;
        iArr = (int[]) this.e.a(CameraCharacteristics.CONTROL_AWB_AVAILABLE_MODES);
        if (iArr != null) {
            i = 0;
        } else {
            i = 0;
        }
        c04Var.a(key4, Integer.valueOf(i), jq5Var2);
        gjVar = this.l;
        gjVar.getClass();
        CaptureRequest.Key key5 = CaptureRequest.CONTROL_AE_EXPOSURE_COMPENSATION;
        synchronized (((x4c) gjVar.c).b) {
            c04Var.a(key5, 0, jq5Var2);
            ay3Var = this.n;
            synchronized (ay3Var.e) {
                zglVar = ((c04) ay3Var.f).c;
                jq5Var = jq5.ALWAYS_OVERRIDE;
                while (r5.hasNext()) {
                    c04Var.c.l(er2Var, jq5Var, zglVar.g(er2Var));
                }
                aqvVar.b.e = zgl.k(new d04(ebo.i(c04Var.c), (byte) 11));
                ((yhl) this.g.b.g).a.put("CameraControlSessionUpdateId", Long.valueOf(this.A));
                return this.g.c();
            }
        }
    }

    public final int p(int i) {
        int[] iArr = (int[]) this.e.a(CameraCharacteristics.CONTROL_AF_AVAILABLE_MODES);
        if (iArr == null) {
            return 0;
        }
        if (r(i, iArr)) {
            return i;
        }
        if (r(4, iArr)) {
            return 4;
        }
        return r(1, iArr) ? 1 : 0;
    }

    public final boolean q() {
        int i;
        synchronized (this.d) {
            i = this.q;
        }
        return i > 0;
    }

    public final void t(boolean z) {
        ot2 ot2Var;
        chj.D("Camera2CameraControlImp", "setActive: isActive = " + z);
        jmd jmdVar = this.h;
        if (z != jmdVar.d) {
            jmdVar.d = z;
            if (!jmdVar.d) {
                jmdVar.b();
            }
        }
        df30 df30Var = this.i;
        if (df30Var.e != z) {
            df30Var.e = z;
            if (!z) {
                synchronized (df30Var.b) {
                    df30Var.b.e();
                    jf30 jf30Var = df30Var.b;
                    ot2Var = new ot2(jf30Var.d(), jf30Var.b(), jf30Var.c(), jf30Var.a());
                }
                Looper looperMyLooper = Looper.myLooper();
                Looper mainLooper = Looper.getMainLooper();
                mgl mglVar = df30Var.c;
                if (looperMyLooper == mainLooper) {
                    mglVar.k(ot2Var);
                } else {
                    mglVar.i(ot2Var);
                }
                df30Var.d.k();
                df30Var.a.w();
            }
        }
        ecj ecjVar = this.k;
        if (ecjVar.c != z) {
            ecjVar.c = z;
        }
        j7z j7zVar = this.j;
        int i = j7zVar.f;
        if (j7zVar.e != z) {
            j7zVar.e = z;
            if (!z) {
                if (j7zVar.h) {
                    j7zVar.h = false;
                    j7zVar.a.m(0);
                    j7zVar.b(0);
                    mgl mglVar2 = j7zVar.c;
                    Integer numValueOf = Integer.valueOf(i);
                    if (egj.S()) {
                        mglVar2.k(numValueOf);
                    } else {
                        mglVar2.i(numValueOf);
                    }
                }
                tw3 tw3Var = j7zVar.g;
                if (tw3Var != null) {
                    tw3Var.b(new CameraControl$OperationCanceledException("Camera is not active."));
                    j7zVar.g = null;
                }
            }
        }
        gj gjVar = this.l;
        if (z != gjVar.b) {
            gjVar.b = z;
            if (!z) {
                synchronized (((x4c) gjVar.c).b) {
                }
            }
        }
        ay3 ay3Var = this.n;
        ((dmv) ay3Var.d).execute(new pd2((Object) ay3Var, z, (byte) 1));
        if (z) {
            return;
        }
        this.r = null;
        ((AtomicInteger) this.p.c).set(0);
        chj.D("VideoUsageControl", "resetDirectly: mVideoUsage reset!");
    }

    public final void u(boolean z) {
        synchronized (this.k.b) {
            try {
                if (z) {
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void v(List list) {
        int iD;
        int iC;
        b24 b24Var;
        bz3 bz3Var = (bz3) this.f.b;
        list.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            y74 y74Var = (y74) it.next();
            HashSet hashSet = new HashSet();
            zgl.j();
            ArrayList arrayList2 = new ArrayList();
            yhl.a();
            hashSet.addAll(y74Var.a);
            zgl zglVarK = zgl.k(y74Var.b);
            int i = y74Var.c;
            arrayList2.addAll(y74Var.e);
            boolean z = y74Var.f;
            f6y f6yVar = y74Var.g;
            ArrayMap arrayMap = new ArrayMap();
            ArrayMap arrayMap2 = f6yVar.a;
            for (String str : arrayMap2.keySet()) {
                arrayMap.put(str, arrayMap2.get(str));
            }
            yhl yhlVar = new yhl(arrayMap);
            boolean z2 = y74Var.d;
            b24 b24Var2 = (y74Var.c != 5 || (b24Var = y74Var.h) == null) ? null : b24Var;
            if (Collections.unmodifiableList(y74Var.a).isEmpty() && y74Var.f) {
                if (hashSet.isEmpty()) {
                    f000 f000Var = bz3Var.b;
                    f000Var.getClass();
                    ArrayList arrayList3 = new ArrayList();
                    for (Map.Entry entry : ((LinkedHashMap) f000Var.d).entrySet()) {
                        jq10 jq10Var = (jq10) entry.getValue();
                        if (jq10Var.f && jq10Var.e) {
                            arrayList3.add(((jq10) entry.getValue()).a);
                        }
                    }
                    Iterator it2 = Collections.unmodifiableCollection(arrayList3).iterator();
                    while (it2.hasNext()) {
                        y74 y74Var2 = ((gqv) it2.next()).g;
                        List listUnmodifiableList = Collections.unmodifiableList(y74Var2.a);
                        if (!listUnmodifiableList.isEmpty()) {
                            if (y74Var2.c() != 0 && (iC = y74Var2.c()) != 0) {
                                zglVarK.n(mq10.h1, Integer.valueOf(iC));
                            }
                            if (y74Var2.d() != 0 && (iD = y74Var2.d()) != 0) {
                                zglVarK.n(mq10.j1, Integer.valueOf(iD));
                            }
                            Iterator it3 = listUnmodifiableList.iterator();
                            while (it3.hasNext()) {
                                hashSet.add((bt8) it3.next());
                            }
                        }
                    }
                    if (hashSet.isEmpty()) {
                        chj.c0("Camera2CameraImpl", "Unable to find a repeating surface to attach to CaptureConfig");
                    }
                } else {
                    chj.c0("Camera2CameraImpl", "The capture config builder already has surface inside.");
                }
            }
            ArrayList arrayList4 = new ArrayList(hashSet);
            ebo eboVarI = ebo.i(zglVarK);
            ArrayList arrayList5 = new ArrayList(arrayList2);
            f6y f6yVar2 = f6y.b;
            ArrayMap arrayMap3 = new ArrayMap();
            ArrayMap arrayMap4 = yhlVar.a;
            for (String str2 : arrayMap4.keySet()) {
                arrayMap3.put(str2, arrayMap4.get(str2));
            }
            arrayList.add(new y74(arrayList4, eboVarI, i, z2, arrayList5, z, new f6y(arrayMap3), b24Var2));
        }
        bz3Var.u("Issue capture request", null);
        bz3Var.n.n(arrayList);
    }

    public final long w() {
        this.A = this.x.getAndIncrement();
        ((bz3) this.f.b).K();
        return this.A;
    }
}

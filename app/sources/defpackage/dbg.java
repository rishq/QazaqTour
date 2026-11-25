package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.hardware.camera2.CameraCharacteristics;
import android.os.Looper;
import android.util.Log;
import android.util.Pair;
import android.util.Rational;
import android.util.Size;
import androidx.camera.core.ImageCaptureException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class dbg extends iq10 {
    public static final abg B = new abg();
    public final mpd A;
    public final int q;
    public final AtomicReference r;
    public final int s;
    public final int t;
    public Rational u;
    public final lxu v;
    public aqv w;
    public skd x;
    public oay y;
    public bqv z;

    public dbg(ebg ebgVar) {
        super(ebgVar);
        this.r = new AtomicReference(null);
        this.t = -1;
        this.u = null;
        this.A = new mpd((Object) this, (byte) 26);
        ebg ebgVar2 = (ebg) this.h;
        er2 er2Var = ebg.c;
        if (ebgVar2.e(er2Var)) {
            this.q = ((Integer) ebgVar2.g(er2Var)).intValue();
        } else {
            this.q = 1;
        }
        this.s = ((Integer) ebgVar2.b(ebg.j, 0)).intValue();
        this.v = new lxu((cbg) ebgVar2.b(ebg.l, null));
    }

    public static boolean F(int i, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((Integer) ((Pair) it.next()).first).equals(Integer.valueOf(i))) {
                return true;
            }
        }
        return false;
    }

    public final void C(boolean z) {
        oay oayVar;
        Log.d("ImageCapture", "clearPipeline");
        egj.R();
        bqv bqvVar = this.z;
        if (bqvVar != null) {
            bqvVar.b();
            this.z = null;
        }
        skd skdVar = this.x;
        if (skdVar != null) {
            skdVar.d();
            this.x = null;
        }
        if (!z && (oayVar = this.y) != null) {
            oayVar.b();
            this.y = null;
        }
        d().f();
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00de  */
    /* JADX WARN: Code duplicated, block: B:7:0x005b  */
    public final aqv D(String str, ebg ebgVar, ev2 ev2Var) {
        lq5 lq5VarA;
        HashSet hashSet;
        ffg ffgVar;
        boolean zContains;
        byte b = 0;
        egj.R();
        Log.d("ImageCapture", "createPipeline(cameraId: " + str + ", streamSpec: " + ev2Var + ")");
        Size size = ev2Var.a;
        k34 k34VarC = c();
        Objects.requireNonNull(k34VarC);
        boolean zN = k34VarC.n() ^ true;
        CameraCharacteristics cameraCharacteristics = null;
        if (this.x != null) {
            oo3.D(null, zN);
            this.x.d();
        }
        i34 i34VarA = c().a();
        if ((i34VarA instanceof aq) && (lq5VarA = ((pq10) ((aq) i34VarA).c.b(h24.d0, pq10.a)).a(oq10.IMAGE_CAPTURE, 1)) != null) {
            er2 er2Var = dcg.I0;
            ebo eboVar = (ebo) lq5VarA;
            if (eboVar.b.containsKey(er2Var)) {
                hashSet = new HashSet();
                hashSet.add(0);
                Iterator it = ((List) eboVar.g(er2Var)).iterator();
                while (it.hasNext()) {
                    if (((Integer) ((Pair) it.next()).first).intValue() == 4101) {
                        hashSet.add(1);
                        break;
                    }
                }
            } else {
                hashSet = null;
            }
        } else {
            hashSet = null;
        }
        if (hashSet == null) {
            hashSet = new HashSet();
            hashSet.add(0);
            if (i34VarA != null ? i34VarA.q().contains(4101) : false) {
                hashSet.add(1);
            }
            if (i34VarA != null) {
                i34 i34Var = i34VarA;
                if (i34Var.k().contains(3)) {
                    zContains = i34Var.q().contains(32);
                } else {
                    zContains = false;
                }
            } else {
                zContains = false;
            }
            if (zContains) {
                hashSet.add(2);
                hashSet.add(3);
            }
        }
        mq10 mq10Var = this.h;
        er2 er2Var2 = ebg.g;
        Integer num = (Integer) mq10Var.b(er2Var2, 0);
        num.getClass();
        boolean zContains2 = hashSet.contains(num);
        StringBuilder sb = new StringBuilder("The specified output format (");
        Integer num2 = (Integer) this.h.b(er2Var2, 0);
        num2.getClass();
        sb.append(num2.intValue());
        sb.append(") is not supported by current configuration. Supported output formats: ");
        sb.append(hashSet);
        oo3.w(sb.toString(), zContains2);
        if (((Boolean) this.h.b(ebg.m, Boolean.FALSE)).booleanValue()) {
            ebgVar.m();
            c().e().z();
        }
        if (c() != null) {
            try {
                Object objH = c().g().h();
                if (objH instanceof CameraCharacteristics) {
                    cameraCharacteristics = (CameraCharacteristics) objH;
                }
            } catch (Exception e) {
                Log.e("ImageCapture", "getCameraCharacteristics failed", e);
            }
        }
        this.x = new skd(ebgVar, size, cameraCharacteristics, zN);
        oay oayVar = this.y;
        if (oayVar == null) {
            Objects.requireNonNull((kq10) this.h.b(mq10.k1, new kq10()));
            oay oayVar2 = new oay(this.A);
            this.y = oayVar2;
            oayVar = oayVar2;
        }
        skd skdVar = this.x;
        egj.R();
        oayVar.d = skdVar;
        skdVar.getClass();
        egj.R();
        sb60 sb60Var = (sb60) skdVar.d;
        egj.R();
        oo3.D("The ImageReader is not initialized.", ((wfu) sb60Var.d) != null);
        wfu wfuVar = (wfu) sb60Var.d;
        synchronized (wfuVar.b) {
            wfuVar.g = oayVar;
        }
        skd skdVar2 = this.x;
        aqv aqvVarD = aqv.d((ebg) skdVar2.b, ev2Var.a);
        br2 br2Var = (br2) skdVar2.e;
        ffg ffgVar2 = br2Var.c;
        Objects.requireNonNull(ffgVar2);
        cx9 cx9Var = cx9.d;
        xs4 xs4VarA = vu2.a(ffgVar2);
        xs4VarA.c = cx9Var;
        aqvVarD.a.add(xs4VarA.e());
        if (br2Var.h.size() > 1 && (ffgVar = br2Var.d) != null) {
            xs4 xs4VarA2 = vu2.a(ffgVar);
            xs4VarA2.c = cx9Var;
            aqvVarD.a.add(xs4VarA2.e());
        }
        ffg ffgVar3 = br2Var.e;
        if (ffgVar3 != null) {
            aqvVarD.i = vu2.a(ffgVar3).e();
        }
        aqvVarD.h = ev2Var.d;
        if (this.q == 2 && !ev2Var.g) {
            d().d(aqvVarD);
        }
        lq5 lq5Var = ev2Var.f;
        if (lq5Var != null) {
            aqvVarD.b.c(lq5Var);
        }
        bqv bqvVar = this.z;
        if (bqvVar != null) {
            bqvVar.b();
        }
        bqv bqvVar2 = new bqv(new zag(this, b));
        this.z = bqvVar2;
        aqvVarD.f = bqvVar2;
        return aqvVarD;
    }

    public final int E() {
        int iIntValue;
        synchronized (this.r) {
            iIntValue = this.t;
            if (iIntValue == -1) {
                iIntValue = ((Integer) ((ebg) this.h).b(ebg.d, 2)).intValue();
            }
        }
        return iIntValue;
    }

    public final void G(Executor executor, bbg bbgVar) {
        int i;
        int iRound;
        int i2;
        int i3;
        int i4;
        int iIntValue;
        if (Looper.getMainLooper() != Looper.myLooper()) {
            ((dif) doj.D()).execute(new h1(this, executor, bbgVar, (byte) 21));
            return;
        }
        egj.R();
        if (E() == 3 && this.v.a == null) {
            k530.l("A ScreenFlash instance is required for FLASH_MODE_SCREEN but was not found. If value from PreviewView.getScreenFlash() is set to ImageCapture.setScreenFlash(), ensure PreviewView.setScreenFlashWindow() is invoked first.");
            return;
        }
        Log.d("ImageCapture", "takePictureInternal");
        k34 k34VarC = c();
        Rect rect = null;
        if (k34VarC == null || !this.a) {
            ImageCaptureException imageCaptureException = new ImageCaptureException("Not bound to a valid Camera [" + this + "]", null);
            if (bbgVar != null) {
                bbgVar.d(imageCaptureException);
                return;
            } else {
                k530.l("Must have either in-memory or on-disk callback.");
                return;
            }
        }
        boolean z = ((Integer) this.h.b(tbg.z0, 0)).intValue() != 0;
        if (z) {
            k530.l("Simultaneous capture RAW and JPEG needs two output file options");
            return;
        }
        oay oayVar = this.y;
        Objects.requireNonNull(oayVar);
        Rect rect2 = this.k;
        ev2 ev2Var = this.i;
        Size size = ev2Var != null ? ev2Var.a : null;
        Objects.requireNonNull(size);
        if (rect2 != null) {
            rect = rect2;
            i = 2;
        } else {
            Rational rational = this.u;
            if (rational == null || rational.floatValue() <= 0.0f || rational.isNaN()) {
                i = 2;
                rect = new Rect(0, 0, size.getWidth(), size.getHeight());
            } else {
                k34 k34VarC2 = c();
                Objects.requireNonNull(k34VarC2);
                int iH = h(k34VarC2, false);
                Rational rational2 = new Rational(this.u.getDenominator(), this.u.getNumerator());
                if (!io00.c(iH)) {
                    rational2 = this.u;
                }
                if (rational2 == null || rational2.floatValue() <= 0.0f || rational2.isNaN()) {
                    i = 2;
                    chj.c0("ImageUtil", "Invalid view ratio.");
                } else {
                    int width = size.getWidth();
                    int height = size.getHeight();
                    float f = width;
                    float f2 = height;
                    float f3 = f / f2;
                    int numerator = rational2.getNumerator();
                    i = 2;
                    int denominator = rational2.getDenominator();
                    if (rational2.floatValue() > f3) {
                        int iRound2 = Math.round((f / numerator) * denominator);
                        i4 = (height - iRound2) / 2;
                        i3 = iRound2;
                        iRound = width;
                        i2 = 0;
                    } else {
                        iRound = Math.round((f2 / denominator) * numerator);
                        i2 = (width - iRound) / 2;
                        i3 = height;
                        i4 = 0;
                    }
                    rect = new Rect(i2, i4, iRound + i2, i3 + i4);
                }
                Objects.requireNonNull(rect);
            }
        }
        Matrix matrix = this.l;
        int iH2 = h(k34VarC, false);
        ebg ebgVar = (ebg) this.h;
        er2 er2Var = ebg.k;
        if (ebgVar.e(er2Var)) {
            iIntValue = ((Integer) ebgVar.g(er2Var)).intValue();
        } else {
            int i5 = this.q;
            if (i5 == 0) {
                iIntValue = 100;
            } else {
                if (i5 != 1 && i5 != i) {
                    k530.f(d6e.h(i5, "CaptureMode ", " is invalid"));
                    return;
                }
                iIntValue = 95;
            }
        }
        List listUnmodifiableList = Collections.unmodifiableList(this.w.e);
        oo3.w("One and only one on-disk or in-memory callback should be present.", true ^ (bbgVar == null));
        nv2 nv2Var = new nv2(executor, bbgVar, rect, matrix, iH2, iIntValue, this.q, z, listUnmodifiableList);
        if (z) {
            Boolean bool = Boolean.FALSE;
            HashMap map = nv2Var.b;
            map.put(32, bool);
            map.put(256, bool);
        }
        egj.R();
        oayVar.b.offer(nv2Var);
        oayVar.c();
    }

    public final void H() {
        synchronized (this.r) {
            try {
                if (this.r.get() != null) {
                    return;
                }
                d().b(E());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.iq10
    public final mq10 f(boolean z, pq10 pq10Var) {
        B.getClass();
        ebg ebgVar = abg.a;
        lq5 lq5VarA = pq10Var.a(ebgVar.S(), this.q);
        if (z) {
            lq5VarA = lq5.O(lq5VarA, ebgVar);
        }
        if (lq5VarA == null) {
            return null;
        }
        return new ebg(ebo.i((zgl) ((owm) l(lq5VarA)).c));
    }

    @Override // defpackage.iq10
    public final void r() {
        oo3.C(c(), "Attached camera cannot be null");
        if (E() == 3) {
            k34 k34VarC = c();
            if ((k34VarC != null ? k34VarC.a().f() : -1) == 0) {
                return;
            }
            k530.l("Not a front camera despite setting FLASH_MODE_SCREEN in ImageCapture");
        }
    }

    @Override // defpackage.iq10
    public final void s() {
        chj.D("ImageCapture", "onCameraControlReady");
        H();
        d().c(this.v);
    }

    public final String toString() {
        return "ImageCapture:".concat(g());
    }

    @Override // defpackage.iq10
    public final void v() {
        lxu lxuVar = this.v;
        lxuVar.c();
        lxuVar.b();
        oay oayVar = this.y;
        if (oayVar != null) {
            oayVar.b();
        }
    }

    @Override // defpackage.iq10
    public final ev2 w(lq5 lq5Var) {
        this.w.a(lq5Var);
        Object[] objArr = {this.w.c()};
        ArrayList arrayList = new ArrayList(1);
        Object obj = objArr[0];
        Objects.requireNonNull(obj);
        arrayList.add(obj);
        B(Collections.unmodifiableList(arrayList));
        ov9 ov9VarB = this.i.b();
        ov9VarB.h = lq5Var;
        return ov9VarB.c();
    }

    @Override // defpackage.iq10
    public final ev2 x(ev2 ev2Var, ev2 ev2Var2) {
        chj.D("ImageCapture", "onSuggestedStreamSpecUpdated: primaryStreamSpec = " + ev2Var + ", secondaryStreamSpec " + ev2Var2);
        aqv aqvVarD = D(e(), (ebg) this.h, ev2Var);
        this.w = aqvVarD;
        Object[] objArr = {aqvVarD.c()};
        ArrayList arrayList = new ArrayList(1);
        Object obj = objArr[0];
        Objects.requireNonNull(obj);
        arrayList.add(obj);
        B(Collections.unmodifiableList(arrayList));
        o();
        return ev2Var;
    }

    @Override // defpackage.iq10
    public final void y() {
        lxu lxuVar = this.v;
        lxuVar.c();
        lxuVar.b();
        oay oayVar = this.y;
        if (oayVar != null) {
            oayVar.b();
        }
        C(false);
        d().c(null);
    }
}

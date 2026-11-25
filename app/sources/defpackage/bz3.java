package defpackage;

import android.content.Context;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Range;
import android.util.Rational;
import android.util.Size;
import androidx.camera.camera2.internal.compat.CameraAccessExceptionCompat;
import androidx.camera.camera2.internal.compat.quirk.CaptureSessionStuckWhenCreatingBeforeClosingCameraQuirk;
import androidx.camera.camera2.internal.compat.quirk.LegacyCameraOutputConfigNullPointerQuirk;
import androidx.camera.camera2.internal.compat.quirk.LegacyCameraSurfaceCleanupQuirk;
import androidx.camera.core.CameraUnavailableException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class bz3 implements k34 {
    public boolean A;
    public boolean B;
    public k3l C;
    public final ftg D;
    public final sb60 E;
    public final HashSet F;
    public h24 G;
    public final Object H;
    public boolean I;
    public final vi9 J;
    public final hx9 K;
    public final zsx L;
    public final i550 M;
    public final f000 b;
    public final r34 c;
    public final dmv d;
    public final dif e;
    public volatile xy3 f = xy3.INITIALIZED;
    public final xme g;
    public final zk60 h;
    public final ky3 i;
    public final az3 j;
    public final cz3 k;
    public CameraDevice l;
    public int m;
    public o84 n;
    public final AtomicInteger o;
    public lpi p;
    public tw3 q;
    public final LinkedHashMap r;
    public int s;
    public final vy3 t;
    public final ly3 u;
    public final a54 v;
    public final q54 w;
    public final boolean x;
    public final boolean y;
    public boolean z;

    public bz3(Context context, r34 r34Var, String str, cz3 cz3Var, ly3 ly3Var, a54 a54Var, Executor executor, Handler handler, vi9 vi9Var, long j, q54 q54Var) throws CameraUnavailableException {
        ltk ltkVar;
        xme xmeVar = new xme((byte) 11);
        this.g = xmeVar;
        this.m = 0;
        this.o = new AtomicInteger(0);
        this.r = new LinkedHashMap();
        this.s = 0;
        this.z = false;
        this.A = false;
        this.B = true;
        this.F = new HashSet();
        this.G = k24.a;
        this.H = new Object();
        this.I = false;
        this.M = new i550(this);
        this.c = r34Var;
        this.u = ly3Var;
        this.v = a54Var;
        dif difVar = new dif(handler);
        this.e = difVar;
        dmv dmvVar = new dmv(executor);
        this.d = dmvVar;
        this.j = new az3(this, dmvVar, difVar, j);
        this.b = new f000(str);
        ((mgl) xmeVar.b).i(new dri(j34.CLOSED));
        zk60 zk60Var = new zk60(a54Var);
        this.h = zk60Var;
        ftg ftgVar = new ftg(dmvVar);
        this.D = ftgVar;
        this.J = vi9Var;
        this.w = q54Var;
        try {
            g24 g24VarB = r34Var.b(str);
            ky3 ky3Var = new ky3(g24VarB, difVar, dmvVar, new xp30(this), cz3Var.h);
            this.i = ky3Var;
            this.k = cz3Var;
            cz3Var.r(ky3Var);
            mgl mglVar = (mgl) zk60Var.d;
            vks vksVar = cz3Var.f;
            mgl mglVar2 = vksVar.o;
            if (mglVar2 != null && (ltkVar = (ltk) vksVar.l.f(mglVar2)) != null) {
                ltkVar.b();
            }
            vksVar.o = mglVar;
            egj.b0(new c9i(vksVar, mglVar, (byte) 6));
            this.K = hx9.d(g24VarB);
            this.n = A();
            this.E = new sb60(dmvVar, difVar, handler, ftgVar, cz3Var.h, lb9.a, (byte) 17);
            jkh jkhVar = cz3Var.h;
            this.x = jkhVar.c(LegacyCameraOutputConfigNullPointerQuirk.class) || jkhVar.c(CaptureSessionStuckWhenCreatingBeforeClosingCameraQuirk.class);
            this.y = cz3Var.h.c(LegacyCameraSurfaceCleanupQuirk.class);
            vy3 vy3Var = new vy3(this, str);
            this.t = vy3Var;
            n030 n030Var = new n030(this);
            synchronized (a54Var.b) {
                oo3.D("Camera is already registered: " + this, !a54Var.e.containsKey(this));
                a54Var.e.put(this, new z44(dmvVar, n030Var, vy3Var));
            }
            ((CameraManager) r34Var.a.b).registerAvailabilityCallback(dmvVar, vy3Var);
            this.L = new zsx(context, str, r34Var, new s2l(), ufc.p0);
        } catch (CameraAccessExceptionCompat e) {
            throw new CameraUnavailableException(e);
        }
    }

    public static String w(int i) {
        if (i == 0) {
            return "ERROR_NONE";
        }
        if (i == 1) {
            return "ERROR_CAMERA_IN_USE";
        }
        if (i == 2) {
            return "ERROR_MAX_CAMERAS_IN_USE";
        }
        if (i == 3) {
            return "ERROR_CAMERA_DISABLED";
        }
        if (i != 4) {
            return i != 5 ? "UNKNOWN ERROR" : "ERROR_CAMERA_SERVICE";
        }
        return "ERROR_CAMERA_DEVICE";
    }

    public static String x(k3l k3lVar) {
        StringBuilder sb = new StringBuilder("MeteringRepeating");
        k3lVar.getClass();
        sb.append(k3lVar.hashCode());
        return sb.toString();
    }

    public static String y(iq10 iq10Var) {
        return iq10Var.g() + iq10Var.hashCode();
    }

    public final o84 A() {
        o84 o84Var;
        synchronized (this.H) {
            try {
                q54 q54Var = this.w;
                if (q54Var != null) {
                    er2 er2Var = xz3.a;
                    if (q54Var.b.b(xz3.a, null) != null) {
                        throw new ClassCastException();
                    }
                }
                o84Var = new o84(this.K, this.k.h, false);
            } catch (Throwable th) {
                throw th;
            }
        }
        return o84Var;
    }

    public final void B(boolean z) {
        if (!z) {
            this.j.e.c = -1L;
        }
        this.j.a();
        this.M.e();
        u("Opening camera.", null);
        E(xy3.OPENING);
        try {
            this.c.a.F(this.k.a, this.d, t());
        } catch (CameraAccessExceptionCompat e) {
            u("Unable to open camera due to " + e.getMessage(), null);
            if (e.b == 10001) {
                F(xy3.INITIALIZED, new zq2(e, 7), true);
                return;
            }
            i550 i550Var = this.M;
            xy3 xy3Var = ((bz3) i550Var.d).f;
            xy3 xy3Var2 = xy3.OPENING;
            bz3 bz3Var = (bz3) i550Var.d;
            if (xy3Var != xy3Var2) {
                bz3Var.u("Don't need the onError timeout handler.", null);
                return;
            }
            bz3Var.u("Camera waiting for onError.", null);
            i550Var.e();
            i550Var.c = new ko40(i550Var);
        } catch (SecurityException e2) {
            u("Unable to open camera due to " + e2.getMessage(), null);
            E(xy3.REOPENING);
            this.j.b();
        } catch (RuntimeException e3) {
            u("Unexpected error occurred when opening camera.", e3);
            F(xy3.OPENING_WITH_ERROR, new zq2(null, 6), true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void C() {
        boolean z = false;
        oo3.D(null, this.f == xy3.OPENED);
        eqv eqvVarP = this.b.p();
        if (!eqvVarP.c()) {
            u("Unable to create capture session due to conflicting configurations", null);
            return;
        }
        if (!this.v.e(this.l.getId(), this.u.c(this.l.getId()))) {
            u("Unable to create capture session in camera operating mode = " + this.u.b(), null);
            return;
        }
        HashMap map = new HashMap();
        Collection<gqv> collectionQ = this.b.q();
        Collection collectionT = this.b.t();
        er2 er2Var = lcx.a;
        collectionQ.getClass();
        collectionT.getClass();
        ArrayList arrayList = new ArrayList(collectionT);
        Iterator it = collectionQ.iterator();
        while (true) {
            if (it.hasNext()) {
                gqv gqvVar = (gqv) it.next();
                if (gqvVar.g.b.b.containsKey(er2Var) && gqvVar.b().size() != 1) {
                    chj.F("StreamUseCaseUtil", String.format("SessionConfig has stream use case but also contains %d surfaces, abort populateSurfaceToStreamUseCaseMapping().", Arrays.copyOf(new Object[]{Integer.valueOf(gqvVar.b().size())}, 1)));
                    break;
                }
                if (gqvVar.g.b.b.containsKey(er2Var)) {
                    int i = 0;
                    for (gqv gqvVar2 : collectionQ) {
                        if (((mq10) arrayList.get(i)).S() == oq10.METERING_REPEATING) {
                            List listB = gqvVar2.b();
                            listB.getClass();
                            oo3.D("MeteringRepeating should contain a surface", !listB.isEmpty());
                            map.put(gqvVar2.b().get(0), 1L);
                        } else if (gqvVar2.g.b.b.containsKey(er2Var)) {
                            List listB2 = gqvVar2.b();
                            listB2.getClass();
                            if (!listB2.isEmpty()) {
                                Object obj = gqvVar2.b().get(0);
                                Object objG = gqvVar2.g.b.g(er2Var);
                                objG.getClass();
                                map.put(obj, objG);
                            }
                        }
                        i++;
                    }
                }
            }
            chj.D("StreamUseCaseUtil", "populateSurfaceToStreamUseCaseMapping() - streamUseCaseMap = " + map);
            break;
        }
        o84 o84Var = this.n;
        synchronized (o84Var.b) {
            o84Var.i = map;
        }
        o84 o84Var2 = this.n;
        gqv gqvVarB = eqvVarP.b();
        CameraDevice cameraDevice = this.l;
        cameraDevice.getClass();
        sb60 sb60Var = this.E;
        lpi lpiVarT = o84Var2.t(gqvVarB, cameraDevice, new u2y((jkh) sb60Var.g, (jkh) sb60Var.h, (ftg) sb60Var.f, (dmv) sb60Var.c, (dif) sb60Var.d, (Handler) sb60Var.e));
        lpiVarT.k(new b6e(lpiVarT, new lng(this, o84Var2, z, (byte) 11), null == true ? 1 : 0), this.d);
    }

    public final void D() {
        gqv gqvVar;
        List listUnmodifiableList;
        byte b = 0;
        oo3.D(null, this.n != null);
        u("Resetting Capture Session", null);
        o84 o84Var = this.n;
        synchronized (o84Var.b) {
            gqvVar = (gqv) o84Var.g;
        }
        synchronized (o84Var.b) {
            listUnmodifiableList = Collections.unmodifiableList((ArrayList) o84Var.c);
        }
        o84 o84VarA = A();
        this.n = o84VarA;
        o84VarA.y(gqvVar);
        this.n.n(listUnmodifiableList);
        if (this.f.ordinal() != 9) {
            u("Skipping Capture Session state check due to current camera state: " + this.f + " and previous session status: " + o84Var.l(), null);
        } else if (this.x && o84Var.l()) {
            u("Close camera before creating new session", null);
            E(xy3.REOPENING_QUIRK);
        }
        if (this.y && o84Var.l()) {
            u("ConfigAndClose is required when close the camera.", null);
            this.z = true;
        }
        o84Var.b();
        lpi lpiVarW = o84Var.w();
        u("Releasing session in state " + this.f.name(), null);
        this.r.put(o84Var, lpiVarW);
        lpiVarW.k(new b6e(lpiVarW, new zk60(this, o84Var), b), pg9.b());
    }

    public final void E(xy3 xy3Var) {
        F(xy3Var, null, true);
    }

    /* JADX WARN: Code duplicated, block: B:61:0x00ff  */
    public final void F(xy3 xy3Var, zq2 zq2Var, boolean z) {
        j34 j34Var;
        j34 j34Var2;
        z44 z44VarA;
        HashMap map = null;
        u("Transitioning camera internal state: " + this.f + " --> " + xy3Var, null);
        if (u9z.d()) {
            u9z.e(xy3Var.ordinal(), "CX:C2State[" + this + "]");
            if (zq2Var != null) {
                this.s++;
            }
            if (this.s > 0) {
                u9z.e(zq2Var != null ? zq2Var.a : 0, "CX:C2StateErrorCode[" + this + "]");
            }
        }
        this.f = xy3Var;
        switch (xy3Var.ordinal()) {
            case 0:
                j34Var = j34.RELEASED;
                break;
            case 1:
                j34Var = j34.RELEASING;
                break;
            case 2:
                j34Var = j34.CLOSED;
                break;
            case 3:
                j34Var = j34.PENDING_OPEN;
                break;
            case 4:
            case 5:
            case 6:
                j34Var = j34.CLOSING;
                break;
            case 7:
            case 8:
                j34Var = j34.OPENING;
                break;
            case 9:
                j34Var = j34.OPEN;
                break;
            case 10:
                j34Var = j34.CONFIGURED;
                break;
            default:
                qfu.h(xy3Var, "Unknown state: ");
                return;
        }
        a54 a54Var = this.v;
        synchronized (a54Var.b) {
            try {
                int i = a54Var.f;
                j34 j34Var3 = j34.RELEASED;
                HashMap map2 = a54Var.e;
                if (j34Var == j34Var3) {
                    z44 z44Var = (z44) map2.remove(this);
                    if (z44Var != null) {
                        a54Var.b();
                        j34Var2 = z44Var.a;
                    } else {
                        j34Var2 = null;
                    }
                } else {
                    z44 z44Var2 = (z44) map2.get(this);
                    oo3.C(z44Var2, "Cannot update state of camera which has not yet been registered. Register with CameraStateRegistry.registerCamera()");
                    j34 j34Var4 = z44Var2.a;
                    z44Var2.a = j34Var;
                    j34 j34Var5 = j34.OPENING;
                    if (j34Var == j34Var5) {
                        oo3.D("Cannot mark camera as opening until camera was successful at calling CameraStateRegistry.tryOpenCamera()", (j34Var != null && j34Var.b) || j34Var4 == j34Var5);
                    }
                    if (j34Var4 != j34Var) {
                        a54.c(this, j34Var);
                        a54Var.b();
                    }
                    j34Var2 = j34Var4;
                }
                if (j34Var2 != j34Var) {
                    if (a54Var.d.b() == 2 && j34Var == j34.CONFIGURED) {
                        String strC = a54Var.d.c(g().c());
                        if (strC != null) {
                            z44VarA = a54Var.a(strC);
                        } else {
                            z44VarA = null;
                        }
                    } else {
                        z44VarA = null;
                    }
                    if (i < 1 && a54Var.f > 0) {
                        map = new HashMap();
                        for (Map.Entry entry : a54Var.e.entrySet()) {
                            if (((z44) entry.getValue()).a == j34.PENDING_OPEN) {
                                map.put((i04) entry.getKey(), (z44) entry.getValue());
                            }
                        }
                    } else if (j34Var == j34.PENDING_OPEN && a54Var.f > 0) {
                        map = new HashMap();
                        map.put(this, (z44) a54Var.e.get(this));
                    }
                    if (map != null && !z) {
                        map.remove(this);
                    }
                    if (map != null) {
                        for (z44 z44Var3 : map.values()) {
                            z44Var3.getClass();
                            try {
                                z44Var3.b.execute(new a7(z44Var3.d, (byte) 21));
                            } catch (RejectedExecutionException e) {
                                chj.G("CameraStateRegistry", "Unable to notify camera to open.", e);
                            }
                        }
                    }
                    if (z44VarA != null) {
                        try {
                            z44VarA.b.execute(new a7(z44VarA.c, (byte) 22));
                        } catch (RejectedExecutionException e2) {
                            chj.G("CameraStateRegistry", "Unable to notify camera to configure.", e2);
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        ((mgl) this.g.b).i(new dri(j34Var));
        this.h.F(j34Var, zq2Var);
    }

    public final ArrayList G(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            iq10 iq10Var = (iq10) it.next();
            boolean z = this.B;
            String strY = y(iq10Var);
            Class<?> cls = iq10Var.getClass();
            gqv gqvVar = z ? iq10Var.o : iq10Var.p;
            mq10 mq10Var = iq10Var.h;
            ev2 ev2Var = iq10Var.i;
            arrayList2.add(new xq2(strY, cls, gqvVar, mq10Var, ev2Var != null ? ev2Var.a : null, ev2Var, iq10Var.c() != null ? hcx.G(iq10Var) : null));
        }
        return arrayList2;
    }

    public final void H(ArrayList arrayList) {
        Size size;
        boolean zIsEmpty = this.b.q().isEmpty();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        Rational rational = null;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            xq2 xq2Var = (xq2) it.next();
            if (!this.b.v(xq2Var.a)) {
                f000 f000Var = this.b;
                String str = xq2Var.a;
                gqv gqvVar = xq2Var.c;
                mq10 mq10Var = xq2Var.d;
                ev2 ev2Var = xq2Var.f;
                List list = xq2Var.g;
                LinkedHashMap linkedHashMap = (LinkedHashMap) f000Var.d;
                jq10 jq10Var = (jq10) linkedHashMap.get(str);
                if (jq10Var == null) {
                    jq10Var = new jq10(gqvVar, mq10Var, ev2Var, list);
                    linkedHashMap.put(str, jq10Var);
                }
                jq10Var.e = true;
                f000Var.x(str, gqvVar, mq10Var, ev2Var, list);
                arrayList2.add(xq2Var.a);
                if (xq2Var.b == h4r.class && (size = xq2Var.e) != null) {
                    rational = new Rational(size.getWidth(), size.getHeight());
                }
            }
        }
        if (arrayList2.isEmpty()) {
            return;
        }
        u("Use cases [" + TextUtils.join(", ", arrayList2) + "] now ATTACHED", null);
        if (zIsEmpty) {
            this.i.t(true);
            ky3 ky3Var = this.i;
            synchronized (ky3Var.d) {
                ky3Var.q++;
            }
        }
        q();
        M();
        L();
        K();
        D();
        xy3 xy3Var = this.f;
        xy3 xy3Var2 = xy3.OPENED;
        if (xy3Var == xy3Var2) {
            C();
        } else {
            int iOrdinal = this.f.ordinal();
            if (iOrdinal == 2 || iOrdinal == 3 || iOrdinal == 4) {
                I(false);
            } else if (iOrdinal != 5) {
                u("open() ignored due to being in state: " + this.f, null);
            } else {
                E(xy3.REOPENING);
                if (!this.r.isEmpty() && !this.A && this.m == 0) {
                    oo3.D("Camera Device should be open if session close is not complete", this.l != null);
                    E(xy3Var2);
                    C();
                }
            }
        }
        if (rational != null) {
            this.i.h.e = rational;
        }
    }

    public final void I(boolean z) {
        u("Attempting to force open the camera.", null);
        if (this.v.d(this)) {
            B(z);
        } else {
            u("No cameras available. Waiting for available camera before opening camera.", null);
            E(xy3.PENDING_OPEN);
        }
    }

    public final void J(boolean z) {
        u("Attempting to open the camera.", null);
        if (this.t.b && this.v.d(this)) {
            B(z);
        } else {
            u("No cameras available. Waiting for available camera before opening camera.", null);
            E(xy3.PENDING_OPEN);
        }
    }

    public final void K() {
        eqv eqvVarM = this.b.m();
        boolean zC = eqvVarM.c();
        ky3 ky3Var = this.i;
        if (!zC) {
            ky3Var.z = 1;
            ky3Var.h.m = 1;
            ky3Var.o.a = 1;
            this.n.y(ky3Var.n());
            return;
        }
        int i = eqvVarM.b().g.c;
        ky3Var.z = i;
        ky3Var.h.m = i;
        ky3Var.o.a = i;
        eqvVarM.a(ky3Var.n());
        this.n.y(eqvVarM.b());
    }

    public final void L() {
        if (ecj.a(this.k.b)) {
            eqv eqvVarM = this.b.m();
            if (eqvVarM.c()) {
                int iIntValue = ((Integer) eqvVarM.b().g.a().getUpper()).intValue();
                ky3 ky3Var = this.i;
                if (iIntValue > 30) {
                    ky3Var.u(true);
                } else {
                    ky3Var.u(false);
                }
            }
        }
    }

    public final void M() {
        Iterator it = this.b.t().iterator();
        boolean zBooleanValue = false;
        while (it.hasNext()) {
            zBooleanValue |= ((Boolean) ((mq10) it.next()).b(mq10.e1, Boolean.FALSE)).booleanValue();
        }
        tf30 tf30Var = this.i.m;
        if (tf30Var.d != zBooleanValue && zBooleanValue) {
            tf30Var.b();
        }
        tf30Var.d = zBooleanValue;
    }

    @Override // defpackage.k34
    public final void b(h24 h24Var) {
        if (h24Var == null) {
            h24Var = k24.a;
        }
        h24Var.z();
        this.G = h24Var;
        synchronized (this.H) {
        }
    }

    @Override // defpackage.gq10
    public final void c(iq10 iq10Var) {
        this.d.execute(new ty3(this, y(iq10Var), this.B ? iq10Var.o : iq10Var.p, iq10Var.h, iq10Var.i, iq10Var.c() == null ? null : hcx.G(iq10Var), (byte) 2));
    }

    @Override // defpackage.k34
    public final o24 d() {
        return this.i;
    }

    @Override // defpackage.k34
    public final h24 e() {
        return this.G;
    }

    @Override // defpackage.k34
    public final void f(boolean z) {
        this.d.execute(new pd2((Object) this, z, (byte) 2));
    }

    @Override // defpackage.k34
    public final i34 g() {
        return this.k;
    }

    @Override // defpackage.k34
    public final rgn getCameraState() {
        return this.g;
    }

    @Override // defpackage.gq10
    public final void i(iq10 iq10Var) {
        this.d.execute(new ty3(this, y(iq10Var), this.B ? iq10Var.o : iq10Var.p, iq10Var.h, iq10Var.i, iq10Var.c() == null ? null : hcx.G(iq10Var), (byte) 1));
    }

    @Override // defpackage.gq10
    public final void j(iq10 iq10Var) {
        this.d.execute(new ty3(this, y(iq10Var), this.B ? iq10Var.o : iq10Var.p, iq10Var.h, iq10Var.i, iq10Var.c() == null ? null : hcx.G(iq10Var), (byte) 0));
    }

    @Override // defpackage.k34
    public final void k(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList(arrayList);
        if (arrayList2.isEmpty()) {
            return;
        }
        ArrayList arrayList3 = new ArrayList(G(arrayList2));
        for (iq10 iq10Var : new ArrayList(arrayList2)) {
            String strY = y(iq10Var);
            HashSet hashSet = this.F;
            if (hashSet.contains(strY)) {
                iq10Var.v();
                hashSet.remove(strY);
            }
        }
        this.d.execute(new sy3(this, arrayList3, (byte) 1));
    }

    @Override // defpackage.k34
    public final void l(ArrayList arrayList) {
        ky3 ky3Var = this.i;
        ArrayList arrayList2 = new ArrayList(arrayList);
        if (arrayList2.isEmpty()) {
            return;
        }
        synchronized (ky3Var.d) {
            ky3Var.q++;
        }
        ArrayList<iq10> arrayList3 = new ArrayList(arrayList2);
        HashSet hashSet = this.F;
        for (iq10 iq10Var : arrayList3) {
            String strY = y(iq10Var);
            if (!hashSet.contains(strY)) {
                hashSet.add(strY);
                iq10Var.u();
                iq10Var.s();
            }
        }
        try {
            this.d.execute(new sy3(this, new ArrayList(G(arrayList2)), (byte) 0));
        } catch (RejectedExecutionException e) {
            u("Unable to attach use cases.", e);
            ky3Var.l();
        }
    }

    @Override // defpackage.k34
    public final void m() {
        this.d.execute(new py3(this, (byte) 1));
    }

    @Override // defpackage.k34
    public final void o(boolean z) {
        this.B = z;
    }

    @Override // defpackage.gq10
    public final void p(iq10 iq10Var) {
        this.d.execute(new s41(this, y(iq10Var), (byte) 18));
    }

    /* JADX WARN: Code duplicated, block: B:53:0x013d  */
    public final void q() {
        f000 f000Var = this.b;
        eqv eqvVarP = f000Var.p();
        LinkedHashMap linkedHashMap = (LinkedHashMap) f000Var.d;
        gqv gqvVarB = eqvVarP.b();
        int size = Collections.unmodifiableList(gqvVarB.g.a).size();
        int size2 = gqvVarB.b().size();
        k3l k3lVar = this.C;
        boolean z = false;
        byte b = 1;
        if (k3lVar == null ? false : f000Var.v(x(k3lVar))) {
            boolean z2 = size != 1 || size2 == 1;
            if (z2 || z(this.C)) {
                if (this.C != null) {
                    StringBuilder sb = new StringBuilder("MeteringRepeating");
                    this.C.getClass();
                    sb.append(this.C.hashCode());
                    String string = sb.toString();
                    if (linkedHashMap.containsKey(string)) {
                        jq10 jq10Var = (jq10) linkedHashMap.get(string);
                        jq10Var.e = false;
                        if (!jq10Var.f) {
                            linkedHashMap.remove(string);
                        }
                    }
                    StringBuilder sb2 = new StringBuilder("MeteringRepeating");
                    this.C.getClass();
                    sb2.append(this.C.hashCode());
                    String string2 = sb2.toString();
                    if (linkedHashMap.containsKey(string2)) {
                        jq10 jq10Var2 = (jq10) linkedHashMap.get(string2);
                        jq10Var2.f = false;
                        if (!jq10Var2.e) {
                            linkedHashMap.remove(string2);
                        }
                    }
                    k3l k3lVar2 = this.C;
                    k3lVar2.getClass();
                    chj.D("MeteringRepeating", "MeteringRepeating clear!");
                    ffg ffgVar = (ffg) k3lVar2.c;
                    if (ffgVar != null) {
                        ffgVar.a();
                    }
                    k3lVar2.c = null;
                    this.C = null;
                }
                if (z2) {
                    z = true;
                }
            } else {
                z = true;
            }
        } else if (size != 0 || size2 <= 0) {
            z = true;
        } else {
            k3l k3lVar3 = this.C;
            if (k3lVar3 == null) {
                k3lVar3 = new k3l(this.k.b, this.J, new qy3(this, b));
                this.C = k3lVar3;
            }
            if (!z(k3lVar3)) {
                k3l k3lVar4 = this.C;
                if (k3lVar4 != null) {
                    String strX = x(k3lVar4);
                    k3l k3lVar5 = this.C;
                    gqv gqvVar = (gqv) k3lVar5.d;
                    j3l j3lVar = (j3l) k3lVar5.e;
                    oq10 oq10Var = oq10.METERING_REPEATING;
                    List listSingletonList = Collections.singletonList(oq10Var);
                    LinkedHashMap linkedHashMap2 = (LinkedHashMap) f000Var.d;
                    jq10 jq10Var3 = (jq10) linkedHashMap2.get(strX);
                    if (jq10Var3 == null) {
                        jq10Var3 = new jq10(gqvVar, j3lVar, null, listSingletonList);
                        linkedHashMap2.put(strX, jq10Var3);
                    }
                    jq10Var3.e = true;
                    f000Var.x(strX, gqvVar, j3lVar, null, listSingletonList);
                    k3l k3lVar6 = this.C;
                    gqv gqvVar2 = (gqv) k3lVar6.d;
                    j3l j3lVar2 = (j3l) k3lVar6.e;
                    List listSingletonList2 = Collections.singletonList(oq10Var);
                    LinkedHashMap linkedHashMap3 = (LinkedHashMap) f000Var.d;
                    jq10 jq10Var4 = (jq10) linkedHashMap3.get(strX);
                    if (jq10Var4 == null) {
                        jq10Var4 = new jq10(gqvVar2, j3lVar2, null, listSingletonList2);
                        linkedHashMap3.put(strX, jq10Var4);
                    }
                    jq10Var4.f = true;
                }
                z = true;
            }
        }
        this.i.w = z;
        if (z) {
            return;
        }
        chj.F("Camera2CameraImpl", "The repeating surface is missing, CameraControl and ImageCapture may encounter issues due to the absence of repeating surface. Please add a UseCase (Preview or ImageAnalysis) that can provide a repeating surface for CameraControl and ImageCapture to function properly.");
    }

    public final void r() {
        ArrayList<y74> arrayList;
        oo3.D("closeCamera should only be called in a CLOSING, RELEASING or REOPENING (with error) state. Current state: " + this.f + " (error: " + w(this.m) + ")", this.f == xy3.CLOSING || this.f == xy3.RELEASING || (this.f == xy3.REOPENING && this.m != 0));
        D();
        o84 o84Var = this.n;
        synchronized (o84Var.b) {
            try {
                if (((ArrayList) o84Var.c).isEmpty()) {
                    arrayList = null;
                } else {
                    arrayList = new ArrayList((ArrayList) o84Var.c);
                    ((ArrayList) o84Var.c).clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (arrayList != null) {
            for (y74 y74Var : arrayList) {
                Iterator it = y74Var.e.iterator();
                while (it.hasNext()) {
                    ((p14) it.next()).a(y74Var.b());
                }
            }
        }
    }

    @Override // defpackage.k34
    public final lpi release() {
        return dl5.G(new qy3(this, (byte) 4));
    }

    public final void s() {
        byte b = 0;
        oo3.D(null, this.f == xy3.RELEASING || this.f == xy3.CLOSING);
        oo3.D(null, this.r.isEmpty());
        if (!this.z) {
            v();
            return;
        }
        if (this.A) {
            u("Ignored since configAndClose is processing", null);
            return;
        }
        if (!this.t.b) {
            this.z = false;
            v();
            u("Ignore configAndClose and finish the close flow directly since camera is unavailable.", null);
        } else {
            u("Open camera to configAndClose", null);
            ww3 ww3VarG = dl5.G(new qy3(this, b));
            this.A = true;
            ww3VarG.c.k(new py3(this, b), this.d);
        }
    }

    public final CameraDevice.StateCallback t() {
        ArrayList arrayList = new ArrayList(this.b.p().b().c);
        arrayList.add((r24) this.D.h);
        arrayList.add(this.j);
        return c0f.r(arrayList);
    }

    public final String toString() {
        return String.format(Locale.US, "Camera@%x[id=%s]", Integer.valueOf(hashCode()), this.k.a);
    }

    public final void u(String str, Throwable th) {
        chj.E("Camera2CameraImpl", u.j("{", toString(), "} ", str), th);
    }

    public final void v() {
        oo3.D(null, this.f == xy3.RELEASING || this.f == xy3.CLOSING);
        oo3.D(null, this.r.isEmpty());
        this.l = null;
        if (this.f == xy3.CLOSING) {
            E(xy3.INITIALIZED);
            return;
        }
        ((CameraManager) this.c.a.b).unregisterAvailabilityCallback(this.t);
        E(xy3.RELEASED);
        tw3 tw3Var = this.q;
        if (tw3Var != null) {
            tw3Var.a(null);
            this.q = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean z(k3l k3lVar) {
        int i;
        int i2;
        boolean z;
        boolean z2;
        HashMap map;
        k3lVar.getClass();
        ArrayList arrayList = new ArrayList();
        synchronized (this.H) {
            try {
                i = 0;
                i2 = this.u.b() == 2 ? 1 : 0;
            } catch (Throwable th) {
                throw th;
            }
        }
        f000 f000Var = this.b;
        f000Var.getClass();
        ArrayList arrayList2 = new ArrayList();
        for (Map.Entry entry : ((LinkedHashMap) f000Var.d).entrySet()) {
            if (((jq10) entry.getValue()).e) {
                arrayList2.add((jq10) entry.getValue());
            }
        }
        try {
            for (jq10 jq10Var : Collections.unmodifiableCollection(arrayList2)) {
                List list = jq10Var.d;
                if (list == null || list.get(i) != oq10.METERING_REPEATING) {
                    if (jq10Var.c == null || jq10Var.d == null) {
                        z2 = true;
                        chj.c0("Camera2CameraImpl", "Invalid stream spec or capture types in " + jq10Var);
                    }
                    gqv gqvVar = jq10Var.a;
                    mq10 mq10Var = jq10Var.b;
                    for (bt8 bt8Var : gqvVar.b()) {
                        zsx zsxVar = this.L;
                        int iM = mq10Var.m();
                        Size size = bt8Var.h;
                        kcx kcxVarQ = mq10Var.Q();
                        lv2 lv2VarL = zsxVar.l(iM);
                        ftx ftxVar = ftx.CAPTURE_SESSION_TABLES;
                        kcx kcxVar = itx.e;
                        itx itxVarQ0 = x2j.q0(iM, size, lv2VarL, i2, ftxVar, kcxVarQ);
                        int iM2 = mq10Var.m();
                        Size size2 = bt8Var.h;
                        ev2 ev2Var = jq10Var.c;
                        cx9 cx9Var = ev2Var.c;
                        List list2 = jq10Var.d;
                        lq5 lq5Var = ev2Var.f;
                        int i3 = ev2Var.d;
                        Range range = ev2Var.e;
                        Boolean bool = (Boolean) mq10Var.b(mq10.d1, Boolean.FALSE);
                        Objects.requireNonNull(bool);
                        arrayList.add(new uq2(itxVarQ0, iM2, size2, cx9Var, list2, lq5Var, i3, range, bool.booleanValue()));
                        i = i;
                    }
                }
            }
            this.L.j(i2, arrayList, map, false, false, false);
            u("Surface combination with metering repeating supported!", null);
            q54 q54Var = this.w;
            return (q54Var == null || ((Boolean) q54Var.b.b(q54.n, Boolean.TRUE)).booleanValue()) ? z : z2;
        } catch (IllegalArgumentException e) {
            u("Surface combination with metering repeating  not supported!", e);
        }
        z = i;
        z2 = true;
        map = new HashMap();
        map.put((j3l) k3lVar.e, Collections.singletonList((Size) k3lVar.f));
    }
}

package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.os.Handler;
import android.view.Surface;
import androidx.camera.camera2.internal.compat.quirk.CaptureSessionOnClosedNotCalledQuirk;
import androidx.camera.camera2.internal.compat.quirk.CaptureSessionStuckQuirk;
import androidx.camera.camera2.internal.compat.quirk.ConfigureSurfaceToSecondarySessionFailQuirk;
import androidx.camera.camera2.internal.compat.quirk.IncorrectCaptureStateQuirk;
import androidx.camera.camera2.internal.compat.quirk.PreviewOrientationIncorrectQuirk;
import androidx.camera.camera2.internal.compat.quirk.TextureViewIsClosedQuirk;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class u2y extends r2y {
    public final ftg b;
    public final dmv c;
    public final dif d;
    public n84 e;
    public ox50 f;
    public ww3 g;
    public tw3 h;
    public u5e i;
    public final dif n;
    public ArrayList p;
    public wgi q;
    public final dd2 r;
    public final z340 s;
    public final ayh t;
    public final eig u;
    public final Object a = new Object();
    public List j = null;
    public boolean k = false;
    public boolean l = false;
    public boolean m = false;
    public final Object o = new Object();
    public final AtomicBoolean v = new AtomicBoolean(false);

    public u2y(jkh jkhVar, jkh jkhVar2, ftg ftgVar, dmv dmvVar, dif difVar, Handler handler) {
        this.b = ftgVar;
        this.c = dmvVar;
        this.d = difVar;
        dd2 dd2Var = new dd2();
        dd2Var.a = jkhVar2.c(TextureViewIsClosedQuirk.class);
        dd2Var.b = jkhVar.c(PreviewOrientationIncorrectQuirk.class);
        dd2Var.c = jkhVar.c(ConfigureSurfaceToSecondarySessionFailQuirk.class);
        this.r = dd2Var;
        this.t = new ayh(jkhVar.c(CaptureSessionStuckQuirk.class) || jkhVar.c(IncorrectCaptureStateQuirk.class));
        this.s = new z340(jkhVar2);
        this.u = new eig(jkhVar2, (byte) 6);
        this.n = difVar;
    }

    @Override // defpackage.r2y
    public final void a(u2y u2yVar) {
        Objects.requireNonNull(this.e);
        this.e.a(u2yVar);
    }

    @Override // defpackage.r2y
    public final void b(u2y u2yVar) {
        Objects.requireNonNull(this.e);
        this.e.b(u2yVar);
    }

    @Override // defpackage.r2y
    public final void c(u2y u2yVar) {
        ww3 ww3Var;
        synchronized (this.o) {
            this.r.c(this.p);
        }
        k("onClosed()");
        synchronized (this.a) {
            try {
                if (this.k) {
                    ww3Var = null;
                } else {
                    this.k = true;
                    oo3.C(this.g, "Need to call openCaptureSession before using this API.");
                    ww3Var = this.g;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (this.a) {
            try {
                List list = this.j;
                if (list != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((bt8) it.next()).b();
                    }
                    this.j = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.t.e();
        if (ww3Var != null) {
            ww3Var.c.k(new s2y(this, u2yVar, (byte) 0), pg9.b());
        }
    }

    @Override // defpackage.r2y
    public final void d(u2y u2yVar) {
        u2y u2yVar2;
        Objects.requireNonNull(this.e);
        synchronized (this.a) {
            try {
                List list = this.j;
                if (list != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((bt8) it.next()).b();
                    }
                    this.j = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.t.e();
        ftg ftgVar = this.b;
        Iterator it2 = ftgVar.m().iterator();
        while (it2.hasNext() && (u2yVar2 = (u2y) it2.next()) != this) {
            synchronized (u2yVar2.a) {
                try {
                    List list2 = u2yVar2.j;
                    if (list2 != null) {
                        Iterator it3 = list2.iterator();
                        while (it3.hasNext()) {
                            ((bt8) it3.next()).b();
                        }
                        u2yVar2.j = null;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            u2yVar2.t.e();
        }
        synchronized (ftgVar.d) {
            ((LinkedHashSet) ftgVar.g).remove(this);
        }
        this.e.d(u2yVar);
    }

    @Override // defpackage.r2y
    public final void e(u2y u2yVar) {
        ArrayList arrayList;
        u2y u2yVar2;
        u2y u2yVar3;
        u2y u2yVar4;
        k("Session onConfigured()");
        z340 z340Var = this.s;
        ftg ftgVar = this.b;
        synchronized (ftgVar.d) {
            arrayList = new ArrayList((LinkedHashSet) ftgVar.g);
        }
        ArrayList arrayListK = this.b.k();
        if (((CaptureSessionOnClosedNotCalledQuirk) z340Var.c) != null) {
            LinkedHashSet<u2y> linkedHashSet = new LinkedHashSet();
            Iterator it = arrayList.iterator();
            while (it.hasNext() && (u2yVar4 = (u2y) it.next()) != u2yVar) {
                linkedHashSet.add(u2yVar4);
            }
            for (u2y u2yVar5 : linkedHashSet) {
                u2yVar5.getClass();
                u2yVar5.d(u2yVar5);
            }
        }
        Objects.requireNonNull(this.e);
        ftg ftgVar2 = this.b;
        synchronized (ftgVar2.d) {
            ((LinkedHashSet) ftgVar2.e).add(this);
            ((LinkedHashSet) ftgVar2.g).remove(this);
        }
        Iterator it2 = ftgVar2.m().iterator();
        while (it2.hasNext() && (u2yVar3 = (u2y) it2.next()) != this) {
            synchronized (u2yVar3.a) {
                try {
                    List list = u2yVar3.j;
                    if (list != null) {
                        Iterator it3 = list.iterator();
                        while (it3.hasNext()) {
                            ((bt8) it3.next()).b();
                        }
                        u2yVar3.j = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            u2yVar3.t.e();
        }
        this.e.e(u2yVar);
        if (((CaptureSessionOnClosedNotCalledQuirk) z340Var.c) != null) {
            LinkedHashSet<u2y> linkedHashSet2 = new LinkedHashSet();
            Iterator it4 = arrayListK.iterator();
            while (it4.hasNext() && (u2yVar2 = (u2y) it4.next()) != u2yVar) {
                linkedHashSet2.add(u2yVar2);
            }
            for (u2y u2yVar6 : linkedHashSet2) {
                u2yVar6.getClass();
                u2yVar6.c(u2yVar6);
            }
        }
    }

    @Override // defpackage.r2y
    public final void f(u2y u2yVar) {
        Objects.requireNonNull(this.e);
        this.e.f(u2yVar);
    }

    @Override // defpackage.r2y
    public final void g(u2y u2yVar) {
        byte b;
        ww3 ww3Var;
        synchronized (this.a) {
            try {
                b = 1;
                if (this.m) {
                    ww3Var = null;
                } else {
                    this.m = true;
                    oo3.C(this.g, "Need to call openCaptureSession before using this API.");
                    ww3Var = this.g;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (ww3Var != null) {
            ww3Var.c.k(new s2y(this, u2yVar, b), pg9.b());
        }
    }

    @Override // defpackage.r2y
    public final void h(u2y u2yVar, Surface surface) {
        Objects.requireNonNull(this.e);
        this.e.h(u2yVar, surface);
    }

    public final void i() {
        byte b = 1;
        if (!this.v.compareAndSet(false, true)) {
            k("close() has been called. Skip this invocation.");
            return;
        }
        if (this.u.c) {
            try {
                k("Call abortCaptures() before closing session.");
                oo3.C(this.f, "Need to call openCaptureSession before using this API.");
                ((CameraCaptureSession) ((mpd) this.f.c).c).abortCaptures();
            } catch (Exception e) {
                k("Exception when calling abortCaptures()" + e);
            }
        }
        k("Session call close()");
        this.t.d().k(new t2y(this, b), this.c);
    }

    public final void j(CameraCaptureSession cameraCaptureSession) {
        if (this.f == null) {
            this.f = new ox50(cameraCaptureSession);
        }
    }

    public final void k(String str) {
        chj.D("SyncCaptureSessionImpl", "[" + this + "] " + str);
    }

    public final boolean l() {
        boolean z;
        synchronized (this.a) {
            z = this.g != null;
        }
        return z;
    }

    public final lpi m(CameraDevice cameraDevice, jqv jqvVar, List list) {
        lpi lpiVarU;
        synchronized (this.o) {
            try {
                ArrayList<u2y> arrayListK = this.b.k();
                ArrayList arrayList = new ArrayList();
                for (u2y u2yVar : arrayListK) {
                    arrayList.add(dl5.G(new w5e(u2yVar.t.d(), u2yVar.n, 1500L)));
                }
                wgi wgiVar = new wgi(new ArrayList(arrayList), false, pg9.b());
                this.q = wgiVar;
                lpiVarU = k4q.U(k4q.c0(u5e.a(wgiVar), new s82((Object) this, (Object) cameraDevice, (Object) jqvVar, (Object) list, (byte) 8), this.c));
            } catch (Throwable th) {
                throw th;
            }
        }
        return lpiVarU;
    }

    public final int n(List list, CameraCaptureSession.CaptureCallback captureCallback) {
        oo3.C(this.f, "Need to call openCaptureSession before using this API.");
        return ((CameraCaptureSession) ((mpd) this.f.c).c).setRepeatingBurstRequests(list, this.c, captureCallback);
    }

    public final int o(CaptureRequest captureRequest, CameraCaptureSession.CaptureCallback captureCallback) {
        CameraCaptureSession.CaptureCallback captureCallbackA = this.t.a(captureCallback);
        oo3.C(this.f, "Need to call openCaptureSession before using this API.");
        return ((CameraCaptureSession) ((mpd) this.f.c).c).setSingleRepeatingRequest(captureRequest, this.c, captureCallbackA);
    }

    public final lpi p(ArrayList arrayList) {
        synchronized (this.a) {
            try {
                if (this.l) {
                    return new dfg(new CancellationException("Opener is disabled"), (byte) 1);
                }
                ed4 ed4VarC0 = k4q.c0(u5e.a(nw4.C(arrayList, this.c, this.d)), new qoi(this, arrayList, (byte) 27), this.c);
                this.i = ed4VarC0;
                return k4q.U(ed4VarC0);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean q() {
        boolean z;
        synchronized (this.o) {
            try {
                if (l()) {
                    this.r.c(this.p);
                } else {
                    wgi wgiVar = this.q;
                    if (wgiVar != null) {
                        wgiVar.cancel(true);
                    }
                }
                u5e u5eVar = null;
                try {
                    synchronized (this.a) {
                        try {
                            if (!this.l) {
                                u5e u5eVar2 = this.i;
                                u5eVar = u5eVar2 != null ? u5eVar2 : null;
                                this.l = true;
                            }
                            z = !l();
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    if (u5eVar != null) {
                        u5eVar.cancel(true);
                    }
                } catch (Throwable th2) {
                    if (u5eVar != null) {
                        u5eVar.cancel(true);
                    }
                    throw th2;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        return z;
    }

    public final ox50 r() {
        this.f.getClass();
        return this.f;
    }
}

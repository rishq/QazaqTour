package defpackage;

import android.hardware.camera2.CameraDevice;
import android.os.SystemClock;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class az3 extends CameraDevice.StateCallback {
    public final dmv a;
    public final dif b;
    public zy3 c;
    public ScheduledFuture d;
    public final yy3 e;
    public final /* synthetic */ bz3 f;

    public az3(bz3 bz3Var, dmv dmvVar, dif difVar, long j) {
        this.f = bz3Var;
        this.a = dmvVar;
        this.b = difVar;
        yy3 yy3Var = new yy3();
        yy3Var.d = this;
        yy3Var.c = -1L;
        yy3Var.b = j;
        this.e = yy3Var;
    }

    public final boolean a() {
        if (this.d == null) {
            return false;
        }
        this.f.u("Cancelling scheduled re-open: " + this.c, null);
        this.c.c = true;
        this.c = null;
        this.d.cancel(false);
        this.d = null;
        return true;
    }

    public final void b() {
        oo3.D(null, this.c == null);
        oo3.D(null, this.d == null);
        long jUptimeMillis = SystemClock.uptimeMillis();
        yy3 yy3Var = this.e;
        long j = yy3Var.c;
        if (j == -1) {
            yy3Var.c = jUptimeMillis;
            j = jUptimeMillis;
        }
        long j2 = jUptimeMillis - j;
        long jF = yy3Var.f();
        bz3 bz3Var = this.f;
        if (j2 >= jF) {
            yy3Var.c = -1L;
            chj.F("Camera2CameraImpl", "Camera reopening attempted for " + yy3Var.f() + "ms without success.");
            bz3Var.F(xy3.PENDING_OPEN, null, false);
            return;
        }
        this.c = new zy3(this, this.a);
        bz3Var.u("Attempting camera re-open in " + yy3Var.e() + "ms: " + this.c + " activeResuming = " + bz3Var.I, null);
        this.d = this.b.schedule(this.c, (long) yy3Var.e(), TimeUnit.MILLISECONDS);
    }

    public final boolean c() {
        bz3 bz3Var = this.f;
        if (!bz3Var.I) {
            return false;
        }
        int i = bz3Var.m;
        return i == 1 || i == 2;
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onClosed(CameraDevice cameraDevice) {
        this.f.u("CameraDevice.onClosed()", null);
        oo3.D("Unexpected onClose callback on camera device: " + cameraDevice, this.f.l == null);
        int iOrdinal = this.f.f.ordinal();
        if (iOrdinal == 1 || iOrdinal == 5) {
            oo3.D(null, this.f.r.isEmpty());
            this.f.s();
            return;
        }
        if (iOrdinal != 6 && iOrdinal != 7) {
            bwm.w(this.f.f, "Camera closed while in state: ");
            return;
        }
        bz3 bz3Var = this.f;
        int i = bz3Var.m;
        if (i == 0) {
            bz3Var.J(false);
        } else {
            bz3Var.u("Camera closed due to error: ".concat(bz3.w(i)), null);
            b();
        }
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onDisconnected(CameraDevice cameraDevice) {
        this.f.u("CameraDevice.onDisconnected()", null);
        onError(cameraDevice, 1);
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onError(CameraDevice cameraDevice, int i) {
        bz3 bz3Var = this.f;
        bz3Var.l = cameraDevice;
        bz3Var.m = i;
        i550 i550Var = bz3Var.M;
        ((bz3) i550Var.d).u("Camera receive onErrorCallback", null);
        i550Var.e();
        int iOrdinal = this.f.f.ordinal();
        if (iOrdinal != 1) {
            switch (iOrdinal) {
                case 5:
                    break;
                case 6:
                case 7:
                case 8:
                case 9:
                case 10:
                    String id = cameraDevice.getId();
                    String strW = bz3.w(i);
                    String strName = this.f.f.name();
                    StringBuilder sbW = rr4.w("CameraDevice.onError(): ", id, " failed with ", strW, " while in ");
                    sbW.append(strName);
                    sbW.append(" state. Will attempt recovering from error.");
                    chj.D("Camera2CameraImpl", sbW.toString());
                    oo3.D("Attempt to handle open error from non open state: " + this.f.f, this.f.f == xy3.OPENING || this.f.f == xy3.OPENED || this.f.f == xy3.CONFIGURED || this.f.f == xy3.REOPENING || this.f.f == xy3.REOPENING_QUIRK);
                    int i2 = 3;
                    if (i == 1 || i == 2 || i == 4) {
                        chj.D("Camera2CameraImpl", u.k("Attempt to reopen camera[", cameraDevice.getId(), "] after error[", bz3.w(i), "]"));
                        bz3 bz3Var2 = this.f;
                        oo3.D("Can only reopen camera device after error if the camera device is actually in an error state.", bz3Var2.m != 0);
                        if (i == 1) {
                            i2 = 2;
                        } else if (i == 2) {
                            i2 = 1;
                        }
                        bz3Var2.F(xy3.REOPENING, new zq2(null, i2), true);
                        bz3Var2.r();
                    } else {
                        chj.F("Camera2CameraImpl", "Error observed on open (or opening) camera device " + cameraDevice.getId() + ": " + bz3.w(i) + " closing camera.");
                        this.f.F(xy3.CLOSING, new zq2(null, i == 3 ? 5 : 6), true);
                        this.f.r();
                    }
                    break;
                default:
                    bwm.w(this.f.f, "onError() should not be possible from state: ");
                    break;
            }
            return;
        }
        String id2 = cameraDevice.getId();
        String strW2 = bz3.w(i);
        String strName2 = this.f.f.name();
        StringBuilder sbW2 = rr4.w("CameraDevice.onError(): ", id2, " failed with ", strW2, " while in ");
        sbW2.append(strName2);
        sbW2.append(" state. Will finish closing camera.");
        chj.F("Camera2CameraImpl", sbW2.toString());
        this.f.r();
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onOpened(CameraDevice cameraDevice) {
        this.f.u("CameraDevice.onOpened()", null);
        bz3 bz3Var = this.f;
        bz3Var.l = cameraDevice;
        bz3Var.m = 0;
        this.e.c = -1L;
        int iOrdinal = bz3Var.f.ordinal();
        if (iOrdinal == 1 || iOrdinal == 5) {
            oo3.D(null, this.f.r.isEmpty());
            this.f.l.close();
            this.f.l = null;
        } else {
            if (iOrdinal != 6 && iOrdinal != 7 && iOrdinal != 8) {
                bwm.w(this.f.f, "onOpened() should not be possible from state: ");
                return;
            }
            this.f.E(xy3.OPENED);
            a54 a54Var = this.f.v;
            String id = cameraDevice.getId();
            bz3 bz3Var2 = this.f;
            if (a54Var.e(id, bz3Var2.u.c(bz3Var2.l.getId()))) {
                this.f.C();
            }
        }
    }
}

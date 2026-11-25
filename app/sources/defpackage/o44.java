package defpackage;

import androidx.camera.core.impl.CameraValidator$CameraIdListIncorrectException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class o44 implements fdt {
    public final /* synthetic */ byte b;
    public final fdt c;

    public o44(long j, byte b) {
        this.b = b;
        switch (b) {
            case 1:
                this.c = new ivy(j, new n44(j));
                break;
            default:
                this.c = new o44(j, (byte) 1);
                break;
        }
    }

    @Override // defpackage.fdt
    public final long a() {
        byte b = this.b;
        fdt fdtVar = this.c;
        switch (b) {
            case 0:
                return ((ivy) ((o44) fdtVar).c).b;
            default:
                return ((ivy) fdtVar).b;
        }
    }

    @Override // defpackage.fdt
    public final edt b(m44 m44Var) {
        byte b = this.b;
        fdt fdtVar = this.c;
        switch (b) {
            case 0:
                if (((ivy) ((o44) fdtVar).c).b(m44Var).b) {
                    return edt.e;
                }
                Throwable th = m44Var.c;
                if (th instanceof CameraValidator$CameraIdListIncorrectException) {
                    chj.F("CameraX", "The device might underreport the amount of the cameras. Finish the initialize task since we are already reaching the maximum number of retries.");
                    if (((CameraValidator$CameraIdListIncorrectException) th).b > 0) {
                        return edt.f;
                    }
                }
                return edt.d;
            default:
                return ((ivy) fdtVar).b(m44Var);
        }
    }
}

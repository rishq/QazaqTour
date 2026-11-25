package defpackage;

import android.hardware.camera2.CaptureResult;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public interface b24 {
    long b();

    default void c(z0b z0bVar) {
        int i;
        ArrayList arrayList = z0bVar.a;
        z14 z14VarD = d();
        if (z14VarD == z14.UNKNOWN) {
            return;
        }
        int i2 = w0b.a[z14VarD.ordinal()];
        if (i2 == 1) {
            i = 0;
        } else if (i2 == 2) {
            i = 32;
        } else {
            if (i2 != 3) {
                chj.c0("ExifData", "Unknown flash state: " + z14VarD);
                return;
            }
            i = 1;
        }
        if ((i & 1) == 1) {
            z0bVar.c("LightSource", String.valueOf(4), arrayList);
        }
        z0bVar.c("Flash", String.valueOf(i), arrayList);
    }

    z14 d();

    f6y e();

    default CaptureResult l() {
        return null;
    }

    w14 m();

    y14 r();

    u14 w();
}

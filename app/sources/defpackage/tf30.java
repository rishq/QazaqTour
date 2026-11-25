package defpackage;

import android.hardware.camera2.CameraCharacteristics;
import androidx.camera.camera2.internal.compat.quirk.ZslDisablerQuirk;
import java.util.ArrayDeque;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class tf30 {
    public final g24 a;
    public final dmv b;
    public final f000 c;
    public boolean d = false;
    public boolean e = false;
    public final boolean f;
    public final boolean g;
    public wfu h;
    public ffg i;
    public hys j;

    public tf30(g24 g24Var, dmv dmvVar) {
        boolean z;
        this.f = false;
        this.g = false;
        this.a = g24Var;
        this.b = dmvVar;
        int[] iArr = (int[]) g24Var.a(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES);
        if (iArr == null) {
            z = false;
            break;
        }
        int length = iArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                z = false;
                break;
            } else {
                if (iArr[i] == 4) {
                    z = true;
                    break;
                }
                i++;
            }
        }
        this.f = z;
        this.g = lb9.a.d(ZslDisablerQuirk.class) != null;
        this.c = new f000(new sh20((byte) 29));
    }

    public final void a() {
        wfu wfuVar = this.h;
        if (wfuVar != null) {
            wfuVar.h();
            this.h = null;
        }
        hys hysVar = this.j;
        if (hysVar != null) {
            ((AtomicBoolean) hysVar.d).set(false);
            this.j = null;
        }
        b();
        ffg ffgVar = this.i;
        if (ffgVar != null) {
            ffgVar.a();
            this.i = null;
        }
    }

    public final void b() {
        boolean zIsEmpty;
        f000 f000Var = this.c;
        while (true) {
            synchronized (f000Var.d) {
                zIsEmpty = ((ArrayDeque) f000Var.c).isEmpty();
            }
            if (zIsEmpty) {
                return;
            } else {
                ((icg) f000Var.k()).close();
            }
        }
    }
}

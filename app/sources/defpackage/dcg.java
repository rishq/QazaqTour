package defpackage;

import android.util.Size;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public interface dcg extends z0s {
    public static final er2 B0 = new er2("camerax.core.imageOutput.targetAspectRatio", j62.class, null);
    public static final er2 C0;
    public static final er2 D0;
    public static final er2 E0;
    public static final er2 F0;
    public static final er2 G0;
    public static final er2 H0;
    public static final er2 I0;
    public static final er2 J0;
    public static final er2 K0;

    static {
        Class cls = Integer.TYPE;
        C0 = new er2("camerax.core.imageOutput.targetRotation", cls, null);
        D0 = new er2("camerax.core.imageOutput.appTargetRotation", cls, null);
        E0 = new er2("camerax.core.imageOutput.mirrorMode", cls, null);
        F0 = new er2("camerax.core.imageOutput.targetResolution", Size.class, null);
        G0 = new er2("camerax.core.imageOutput.defaultResolution", Size.class, null);
        H0 = new er2("camerax.core.imageOutput.maxResolution", Size.class, null);
        I0 = new er2("camerax.core.imageOutput.supportedResolutions", List.class, null);
        J0 = new er2("camerax.core.imageOutput.resolutionSelector", i8t.class, null);
        K0 = new er2("camerax.core.imageOutput.customOrderedResolutions", List.class, null);
    }

    static void H(dcg dcgVar) {
        boolean zE = dcgVar.e(B0);
        boolean z = ((Size) dcgVar.b(F0, null)) != null;
        if (zE && z) {
            k530.l("Cannot use both setTargetResolution and setTargetAspectRatio on the same config.");
        } else if (((i8t) dcgVar.b(J0, null)) != null) {
            if (zE || z) {
                k530.l("Cannot use setTargetResolution or setTargetAspectRatio with setResolutionSelector on the same config.");
            }
        }
    }

    default int x() {
        return ((Integer) b(C0, 0)).intValue();
    }
}

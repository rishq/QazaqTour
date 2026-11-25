package defpackage;

import android.util.Range;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public interface mq10 extends bey, tbg {
    public static final er2 W0 = new er2("camerax.core.useCase.defaultSessionConfig", gqv.class, null);
    public static final er2 X0 = new er2("camerax.core.useCase.defaultCaptureConfig", y74.class, null);
    public static final er2 Y0 = new er2("camerax.core.useCase.sessionConfigUnpacker", g04.class, null);
    public static final er2 Z0 = new er2("camerax.core.useCase.captureConfigUnpacker", fz3.class, null);
    public static final er2 a1;
    public static final er2 b1;
    public static final er2 c1;
    public static final er2 d1;
    public static final er2 e1;
    public static final er2 f1;
    public static final er2 g1;
    public static final er2 h1;
    public static final er2 j1;
    public static final er2 k1;
    public static final er2 l1;

    static {
        Class cls = Integer.TYPE;
        a1 = new er2("camerax.core.useCase.surfaceOccupancyPriority", cls, null);
        b1 = new er2("camerax.core.useCase.sessionType", cls, null);
        c1 = new er2("camerax.core.useCase.targetFrameRate", Range.class, null);
        d1 = new er2("camerax.core.useCase.isStrictFrameRateRequired", Boolean.class, null);
        Class cls2 = Boolean.TYPE;
        e1 = new er2("camerax.core.useCase.zslDisabled", cls2, null);
        f1 = new er2("camerax.core.useCase.highResolutionDisabled", cls2, null);
        g1 = new er2("camerax.core.useCase.captureType", oq10.class, null);
        h1 = new er2("camerax.core.useCase.previewStabilizationMode", cls, null);
        j1 = new er2("camerax.core.useCase.videoStabilizationMode", cls, null);
        k1 = new er2("camerax.core.useCase.takePictureManagerProvider", kq10.class, null);
        l1 = new er2("camerax.core.useCase.streamUseCase", kcx.class, null);
    }

    default int C() {
        return ((Integer) b(h1, 0)).intValue();
    }

    default kcx Q() {
        kcx kcxVar = (kcx) b(l1, kcx.DEFAULT);
        Objects.requireNonNull(kcxVar);
        return kcxVar;
    }

    default oq10 S() {
        return (oq10) g(g1);
    }
}

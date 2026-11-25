package defpackage;

import android.os.Handler;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class q54 implements bey {
    public static final er2 c = new er2("camerax.core.appConfig.cameraFactoryProvider", yz3.class, null);
    public static final er2 d = new er2("camerax.core.appConfig.deviceSurfaceManagerProvider", zz3.class, null);
    public static final er2 e = new er2("camerax.core.appConfig.useCaseConfigFactoryProvider", a04.class, null);
    public static final er2 f = new er2("camerax.core.appConfig.cameraExecutor", Executor.class, null);
    public static final er2 g = new er2("camerax.core.appConfig.schedulerHandler", Handler.class, null);
    public static final er2 h;
    public static final er2 i;
    public static final er2 j;
    public static final er2 k;
    public static final er2 l;
    public static final er2 m;
    public static final er2 n;
    public final ebo b;

    static {
        Class cls = Integer.TYPE;
        h = new er2("camerax.core.appConfig.minimumLoggingLevel", cls, null);
        i = new er2("camerax.core.appConfig.availableCamerasLimiter", t44.class, null);
        j = new er2("camerax.core.appConfig.cameraOpenRetryMaxTimeoutInMillisWhileResuming", Long.TYPE, null);
        k = new er2("camerax.core.appConfig.cameraProviderInitRetryPolicy", fdt.class, null);
        l = new er2("camerax.core.appConfig.quirksSettings", uur.class, null);
        m = new er2("camerax.core.appConfig.configImplType", cls, null);
        n = new er2("camerax.core.appConfig.repeatingStreamForced", Boolean.TYPE, null);
    }

    public q54(ebo eboVar) {
        this.b = eboVar;
    }

    @Override // defpackage.z0s
    public final lq5 getConfig() {
        return this.b;
    }

    public final t44 i() {
        return (t44) this.b.b(i, null);
    }

    public final yz3 j() {
        return (yz3) this.b.b(c, null);
    }

    public final long k() {
        return ((Long) this.b.b(j, -1L)).longValue();
    }

    public final zz3 l() {
        return (zz3) this.b.b(d, null);
    }

    public final a04 n() {
        return (a04) this.b.b(e, null);
    }
}

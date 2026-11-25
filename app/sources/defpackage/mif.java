package defpackage;

import android.os.Build;
import android.util.Log;
import ch.qos.logback.classic.Level;
import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class mif {
    public static final boolean d;
    public static final boolean e;
    public static final File f;
    public static volatile mif g;
    public static volatile int h;
    public int a;
    public boolean b = true;
    public final AtomicBoolean c = new AtomicBoolean(false);

    static {
        d = Build.VERSION.SDK_INT < 29;
        e = true;
        f = new File("/proc/self/fd");
        h = -1;
    }

    public static mif a() {
        if (g == null) {
            synchronized (mif.class) {
                try {
                    if (g == null) {
                        g = new mif();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return g;
    }

    public final boolean b(int i, int i2, boolean z, boolean z2) {
        boolean z3;
        if (z) {
            if (e) {
                if (!d || this.c.get()) {
                    if (z2) {
                        if (Log.isLoggable("HardwareConfig", 2)) {
                            Log.v("HardwareConfig", "Hardware config disallowed because exif orientation is required");
                            return false;
                        }
                    } else if (i < 0) {
                        if (Log.isLoggable("HardwareConfig", 2)) {
                            Log.v("HardwareConfig", "Hardware config disallowed because width is too small");
                            return false;
                        }
                    } else if (i2 >= 0) {
                        synchronized (this) {
                            try {
                                int i3 = this.a + 1;
                                this.a = i3;
                                if (i3 >= 50) {
                                    this.a = 0;
                                    int length = f.list().length;
                                    long j = h != -1 ? h : Level.INFO_INT;
                                    boolean z4 = ((long) length) < j;
                                    this.b = z4;
                                    if (!z4 && Log.isLoggable("Downsampler", 5)) {
                                        Log.w("Downsampler", "Excluding HARDWARE bitmap config because we're over the file descriptor limit, file descriptors " + length + ", limit " + j);
                                    }
                                }
                                z3 = this.b;
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        if (z3) {
                            return true;
                        }
                        if (Log.isLoggable("HardwareConfig", 2)) {
                            Log.v("HardwareConfig", "Hardware config disallowed because there are insufficient FDs");
                        }
                    } else if (Log.isLoggable("HardwareConfig", 2)) {
                        Log.v("HardwareConfig", "Hardware config disallowed because height is too small");
                        return false;
                    }
                } else if (Log.isLoggable("HardwareConfig", 2)) {
                    Log.v("HardwareConfig", "Hardware config disallowed by app state");
                    return false;
                }
            } else if (Log.isLoggable("HardwareConfig", 2)) {
                Log.v("HardwareConfig", "Hardware config disallowed by sdk");
                return false;
            }
        } else if (Log.isLoggable("HardwareConfig", 2)) {
            Log.v("HardwareConfig", "Hardware config disallowed by caller");
            return false;
        }
        return false;
    }
}

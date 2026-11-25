package defpackage;

import android.os.Build;
import android.os.StrictMode;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class e350 {
    public static StrictMode.VmPolicy a() {
        StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
        if (Build.VERSION.SDK_INT >= 31) {
            StrictMode.setVmPolicy(kq40.a(new StrictMode.VmPolicy.Builder(vmPolicy)).build());
        }
        return vmPolicy;
    }

    public static /* synthetic */ boolean b(Unsafe unsafe, x460 x460Var, long j, Object obj, Object obj2) {
        while (!unsafe.compareAndSwapObject(x460Var, j, obj, obj2)) {
            if (unsafe.getObject(x460Var, j) != obj && unsafe.getObject(x460Var, j) != obj) {
                return false;
            }
        }
        return true;
    }
}

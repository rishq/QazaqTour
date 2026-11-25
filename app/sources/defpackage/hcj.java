package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public class hcj {
    public static final /* synthetic */ AtomicReferenceFieldUpdater a = AtomicReferenceFieldUpdater.newUpdater(hcj.class, Object.class, "_cur$volatile");
    public static final /* synthetic */ long b = rp.a.objectFieldOffset(hcj.class.getDeclaredField("_cur$volatile"));
    private volatile /* synthetic */ Object _cur$volatile = new jcj(8, false);

    public final boolean a(Runnable runnable) {
        hcj hcjVar;
        while (true) {
            Unsafe unsafe = rp.a;
            long j = b;
            jcj jcjVar = (jcj) unsafe.getObjectVolatile(this, j);
            int iA = jcjVar.a(runnable);
            if (iA == 0) {
                return true;
            }
            if (iA == 1) {
                jcj jcjVarC = jcjVar.c();
                while (true) {
                    Unsafe unsafe2 = rp.a;
                    hcjVar = this;
                    if (unsafe2.compareAndSwapObject(hcjVar, b, jcjVar, jcjVarC) || unsafe2.getObjectVolatile(hcjVar, j) != jcjVar) {
                        break;
                    }
                    this = hcjVar;
                }
            } else {
                if (iA == 2) {
                    return false;
                }
                hcjVar = this;
            }
            this = hcjVar;
        }
    }

    public final int b() {
        jcj jcjVar = (jcj) rp.a.getObjectVolatile(this, b);
        jcjVar.getClass();
        long longVolatile = rp.a.getLongVolatile(jcjVar, jcj.h);
        return 1073741823 & (((int) ((longVolatile & 1152921503533105152L) >> 30)) - ((int) (1073741823 & longVolatile)));
    }

    public final Object c() {
        hcj hcjVar;
        while (true) {
            Unsafe unsafe = rp.a;
            long j = b;
            jcj jcjVar = (jcj) unsafe.getObjectVolatile(this, j);
            Object objD = jcjVar.d();
            if (objD != jcj.f) {
                return objD;
            }
            jcj jcjVarC = jcjVar.c();
            while (true) {
                hcjVar = this;
                if (rp.a.compareAndSwapObject(hcjVar, b, jcjVar, jcjVarC) || rp.a.getObjectVolatile(hcjVar, j) != jcjVar) {
                    break;
                }
                this = hcjVar;
            }
            this = hcjVar;
        }
    }
}

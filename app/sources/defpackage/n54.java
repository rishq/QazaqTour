package defpackage;

import android.os.Handler;
import android.os.HandlerThread;
import android.util.SparseArray;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class n54 {
    public static final Object r = new Object();
    public static final SparseArray s = new SparseArray();
    public final q54 c;
    public final Executor d;
    public final Handler e;
    public final HandlerThread f;
    public oy3 g;
    public b04 h;
    public h04 i;
    public zxm j;
    public n640 k;
    public final fdt l;
    public final ww3 m;
    public final l44 n;
    public m54 o;
    public final Integer q;
    public final p44 a = new p44();
    public final Object b = new Object();
    public lpi p = dfg.d;

    /* JADX WARN: Code restructure failed: missing block: B:131:0x0285, code lost:
    
        r5 = r12;
        r12 = r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public n54(android.content.Context r11, defpackage.s7i r12) {
        /*
            Method dump skipped, instruction units count: 666
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n54.<init>(android.content.Context, s7i):void");
    }

    public static void a(Integer num) {
        synchronized (r) {
            try {
                if (num == null) {
                    return;
                }
                SparseArray sparseArray = s;
                int iIntValue = ((Integer) sparseArray.get(num.intValue())).intValue() - 1;
                if (iIntValue == 0) {
                    sparseArray.remove(num.intValue());
                } else {
                    sparseArray.put(num.intValue(), Integer.valueOf(iIntValue));
                }
                b();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void b() {
        SparseArray sparseArray = s;
        if (sparseArray.size() == 0) {
            chj.a = (byte) 3;
            return;
        }
        if (sparseArray.get(3) != null) {
            chj.a = (byte) 3;
            return;
        }
        if (sparseArray.get(4) != null) {
            chj.a = (byte) 4;
        } else if (sparseArray.get(5) != null) {
            chj.a = (byte) 5;
        } else if (sparseArray.get(6) != null) {
            chj.a = (byte) 6;
        }
    }
}

package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class qp40 {
    public static final pp40 a;
    public static final pp40 b;
    public static final pp40 c;
    public static final op40 d;
    public static final m660 e;
    public static final pp40 f;
    public static final pp40 g;

    /* JADX WARN: Code duplicated, block: B:11:0x0065  */
    static {
        ThreadPoolExecutor threadPoolExecutor;
        qa40 qa40Var = xa40.Ta;
        qb40 qb40Var = qb40.d;
        wa40 wa40Var = qb40Var.c;
        wa40 wa40Var2 = qb40Var.c;
        Object objB = wa40Var.b(qa40Var);
        TimeUnit timeUnit = TimeUnit.SECONDS;
        if (objB == null || !((Boolean) wa40Var2.b(qa40Var)).booleanValue()) {
            threadPoolExecutor = new ThreadPoolExecutor(2, Integer.MAX_VALUE, 10L, timeUnit, new SynchronousQueue(), new qq30("Default", (byte) 1));
        } else {
            qa40 qa40Var2 = xa40.Ua;
            if (wa40Var2.b(qa40Var2) != null) {
                qa40 qa40Var3 = xa40.Va;
                if (wa40Var2.b(qa40Var3) != null) {
                    threadPoolExecutor = new ThreadPoolExecutor(((Integer) wa40Var2.b(qa40Var2)).intValue(), ((Integer) wa40Var2.b(qa40Var2)).intValue(), 10L, timeUnit, new LinkedBlockingQueue(), new qq30("Default", (byte) 1));
                    threadPoolExecutor.allowCoreThreadTimeOut(((Boolean) wa40Var2.b(qa40Var3)).booleanValue());
                } else {
                    threadPoolExecutor = new ThreadPoolExecutor(2, Integer.MAX_VALUE, 10L, timeUnit, new SynchronousQueue(), new qq30("Default", (byte) 1));
                }
            } else {
                threadPoolExecutor = new ThreadPoolExecutor(2, Integer.MAX_VALUE, 10L, timeUnit, new SynchronousQueue(), new qq30("Default", (byte) 1));
            }
        }
        a = new pp40((Executor) threadPoolExecutor);
        ThreadPoolExecutor threadPoolExecutor2 = new ThreadPoolExecutor(5, 5, 10L, timeUnit, new LinkedBlockingQueue(), new qq30("Loader", (byte) 1));
        threadPoolExecutor2.allowCoreThreadTimeOut(true);
        b = new pp40((Executor) threadPoolExecutor2);
        ThreadPoolExecutor threadPoolExecutor3 = new ThreadPoolExecutor(1, 1, 10L, timeUnit, new LinkedBlockingQueue(), new qq30("Activeview", (byte) 1));
        threadPoolExecutor3.allowCoreThreadTimeOut(true);
        c = new pp40((Executor) threadPoolExecutor3);
        op40 op40Var = new op40(3, new qq30("Schedule", (byte) 1));
        d = op40Var;
        e = new m660(op40Var);
        f = new pp40(new b1h((byte) 1));
        g = new pp40(y560.zza);
    }
}

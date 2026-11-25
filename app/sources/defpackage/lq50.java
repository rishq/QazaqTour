package defpackage;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class lq50 implements sl60 {
    public final /* synthetic */ byte a;

    public /* synthetic */ lq50(byte b) {
        this.a = b;
    }

    @Override // defpackage.wl60
    public final Object g() {
        switch (this.a) {
            case 0:
                return new kq50();
            case 1:
                return vl8.a;
            case 2:
                sq50 sq50Var = new sq50();
                sq50Var.a = null;
                return sq50Var;
            case 3:
                return new gr50();
            case 4:
                pp40 pp40Var = qp40.f;
                av50.b(pp40Var);
                return pp40Var;
            case 5:
                ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), Executors.defaultThreadFactory());
                threadPoolExecutor.allowCoreThreadTimeOut(true);
                ExecutorService executorServiceUnconfigurableExecutorService = Executors.unconfigurableExecutorService(threadPoolExecutor);
                if (executorServiceUnconfigurableExecutorService instanceof pp40) {
                    return (pp40) executorServiceUnconfigurableExecutorService;
                }
                return executorServiceUnconfigurableExecutorService instanceof ScheduledExecutorService ? new m660((ScheduledExecutorService) executorServiceUnconfigurableExecutorService) : new pp40(executorServiceUnconfigurableExecutorService);
            case 6:
                m660 m660Var = qp40.e;
                av50.b(m660Var);
                return m660Var;
            case 7:
                pp40 pp40Var2 = qp40.f;
                av50.b(pp40Var2);
                return pp40Var2;
            default:
                return new v24((byte) 3);
        }
    }
}

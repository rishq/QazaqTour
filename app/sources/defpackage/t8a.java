package defpackage;

import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class t8a extends uq50 {
    public final /* synthetic */ uq50 g;
    public final /* synthetic */ ThreadPoolExecutor h;

    public t8a(uq50 uq50Var, ThreadPoolExecutor threadPoolExecutor) {
        this.g = uq50Var;
        this.h = threadPoolExecutor;
    }

    @Override // defpackage.uq50
    public final void S(Throwable th) {
        ThreadPoolExecutor threadPoolExecutor = this.h;
        try {
            this.g.S(th);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }

    @Override // defpackage.uq50
    public final void U(opv opvVar) {
        ThreadPoolExecutor threadPoolExecutor = this.h;
        try {
            this.g.U(opvVar);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }
}

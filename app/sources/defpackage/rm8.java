package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class rm8 implements Callable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ xm8 c;

    public /* synthetic */ rm8(xm8 xm8Var, byte b) {
        this.b = b;
        this.c = xm8Var;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() throws ExecutionException {
        byte b = this.b;
        xm8 xm8Var = this.c;
        switch (b) {
            case 0:
                xm8Var.d(xm8Var.f(), 10000L, true);
                break;
            default:
                e72 e72VarB = xm8Var.b();
                if (!xm8Var.b.d) {
                    e72VarB.get();
                } else {
                    xm8Var.d(xm8Var.f(), 10000L, true);
                    e72VarB.get();
                }
                break;
        }
        return xm8Var;
    }
}

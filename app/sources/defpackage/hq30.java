package defpackage;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class hq30 implements Callable {
    public final /* synthetic */ byte b;
    public /* synthetic */ l740 c;

    public /* synthetic */ hq30(byte b) {
        this.b = b;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.b) {
            case 0:
                ne20 ne20Var = this.c.d;
                wr60 wr60Var = new wr60("internal.registerCallback");
                wr60Var.e = ne20Var;
                return wr60Var;
            default:
                return new wr60(this.c.c);
        }
    }
}

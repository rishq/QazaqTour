package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class eb60 {
    public static final eb60 b = new eb60();
    public final AtomicReference a = new AtomicReference(new ob60(new g620((byte) 28)));

    public final synchronized void a(lb60 lb60Var) {
        g620 g620Var = new g620((ob60) this.a.get());
        g620Var.u(lb60Var);
        this.a.set(new ob60(g620Var));
    }

    public final synchronized void b(x760 x760Var) {
        g620 g620Var = new g620((ob60) this.a.get());
        g620Var.B(x760Var);
        this.a.set(new ob60(g620Var));
    }
}

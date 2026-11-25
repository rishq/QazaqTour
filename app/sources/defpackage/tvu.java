package defpackage;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class tvu {
    public static final q0b a;
    public static final q0b b;
    public static final q0b c;
    public static final q0b d;
    public static final gif e;
    public static final ExecutorService f;

    static {
        qhj qhjVar = new qhj(new p930(false), new lkl("worker"));
        qvu qvuVar = awu.a;
        a = new q0b(qhjVar);
        b = new q0b(Executors.newFixedThreadPool(6, new lkl("network")));
        c = new q0b(Executors.newFixedThreadPool(10, new lkl("netresult")));
        d = new q0b(Executors.newFixedThreadPool(1, new lkl("db-write")));
        gif gifVar = t81.a;
        if (gifVar == null) {
            k530.j("scheduler == null");
            return;
        }
        e = gifVar;
        new q0b(Executors.newFixedThreadPool(1, new lkl("homepage-query")));
        f = Executors.newFixedThreadPool(3, new lkl("ATWatchdog"));
    }
}

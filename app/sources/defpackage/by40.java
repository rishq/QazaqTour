package defpackage;

import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class by40 implements sl60 {
    public final rl60 a;
    public final rl60 b;

    public by40(rl60 rl60Var, rl60 rl60Var2) {
        this.a = rl60Var;
        this.b = rl60Var2;
    }

    @Override // defpackage.wl60
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final c250 g() {
        return new c250((ScheduledExecutorService) this.a.g(), (vl8) this.b.g());
    }
}

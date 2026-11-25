package defpackage;

import androidx.work.impl.WorkDatabase;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class q830 {
    public final i930 a;
    public final wbr b;
    public final x930 c;

    static {
        tgj.f("WMFgUpdater");
    }

    public q830(WorkDatabase workDatabase, wbr wbrVar, i930 i930Var) {
        this.b = wbrVar;
        this.a = i930Var;
        this.c = workDatabase.E();
    }
}

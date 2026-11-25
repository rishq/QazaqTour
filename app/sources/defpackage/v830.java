package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class v830 implements eor {
    public final eor a;
    public final eor b;
    public final cwu c;
    public final eor d;

    public v830(eor eorVar, eor eorVar2, cwu cwuVar, eor eorVar3) {
        this.a = eorVar;
        this.b = eorVar2;
        this.c = cwuVar;
        this.d = eorVar3;
    }

    @Override // defpackage.eor
    public final Object get() {
        return new m930((Executor) this.a.get(), (tfu) this.b.get(), (rt60) this.c.get(), (tfu) this.d.get());
    }
}

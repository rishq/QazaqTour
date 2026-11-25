package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class lq8 implements eor {
    public final eor a;
    public final eor b;
    public final cwu c;
    public final eor d;
    public final eor e;

    public lq8(eor eorVar, eor eorVar2, cwu cwuVar, eor eorVar3, eor eorVar4) {
        this.a = eorVar;
        this.b = eorVar2;
        this.c = cwuVar;
        this.d = eorVar3;
        this.e = eorVar4;
    }

    @Override // defpackage.eor
    public final Object get() {
        return new kq8((Executor) this.a.get(), (m2l) this.b.get(), (rt60) this.c.get(), (tfu) this.d.get(), (tfu) this.e.get());
    }
}

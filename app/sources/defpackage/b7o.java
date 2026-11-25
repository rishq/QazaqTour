package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class b7o extends n7l implements sok {
    public Function1 p;
    public long q = -9223372034707292160L;

    public b7o(Function1 function1) {
        this.p = function1;
    }

    @Override // defpackage.n7l
    public final boolean R0() {
        return true;
    }

    @Override // defpackage.sok
    public final void a(long j) {
        if (uug.a(this.q, j)) {
            return;
        }
        this.p.invoke(new uug(j));
        this.q = j;
    }

    public final void c1(Function1 function1) {
        this.p = function1;
        this.q = -9223372034707292160L;
    }
}

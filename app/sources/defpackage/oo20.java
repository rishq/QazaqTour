package defpackage;

import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class oo20 extends tud {
    public final String b;
    public int c;

    public oo20(i34 i34Var) {
        super(i34Var);
        this.b = "virtual-" + i34Var.c() + "-" + UUID.randomUUID().toString();
    }

    @Override // defpackage.tud, defpackage.i34
    public final int b() {
        return p(0);
    }

    @Override // defpackage.tud, defpackage.i34
    public final String c() {
        return this.b;
    }

    @Override // defpackage.tud, defpackage.i34
    public final int p(int i) {
        return io00.i(this.a.p(i) - this.c);
    }
}

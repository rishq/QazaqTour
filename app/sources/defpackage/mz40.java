package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class mz40 implements y070 {
    public final n150 b;
    public final AtomicBoolean c = new AtomicBoolean(false);
    public final AtomicBoolean d = new AtomicBoolean(false);

    public mz40(n150 n150Var) {
        this.b = n150Var;
    }

    @Override // defpackage.y070
    public final void E1(int i) {
        this.c.set(true);
        AtomicBoolean atomicBoolean = this.d;
        if (atomicBoolean.get()) {
            return;
        }
        atomicBoolean.set(true);
        this.b.R1(new u4u((byte) 20));
    }

    @Override // defpackage.y070
    public final void i1() {
        this.b.R1(new dbu((byte) 20));
    }

    @Override // defpackage.y070
    public final void l0() {
        AtomicBoolean atomicBoolean = this.d;
        if (atomicBoolean.get()) {
            return;
        }
        atomicBoolean.set(true);
        this.b.R1(new u4u((byte) 20));
    }

    @Override // defpackage.y070
    public final void C2() {
    }

    @Override // defpackage.y070
    public final void U2() {
    }

    @Override // defpackage.y070
    public final void g0() {
    }
}

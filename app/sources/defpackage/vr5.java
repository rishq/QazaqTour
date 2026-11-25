package defpackage;

import java.io.ObjectStreamException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class vr5 extends ls5 {
    public final long d;

    public vr5(ns5 ns5Var, long j, String str) {
        super(ns5Var, str);
        this.d = j;
    }

    private Object writeReplace() throws ObjectStreamException {
        return new wmv(this);
    }

    @Override // defpackage.i2
    public final i2 D(ecw ecwVar) {
        return new vr5(ecwVar, this.d, this.c);
    }

    @Override // defpackage.ls5, defpackage.i2
    public final String M() {
        String str = this.c;
        return str == null ? Long.toString(this.d) : str;
    }

    @Override // defpackage.ls5
    public final double Q() {
        return this.d;
    }

    @Override // defpackage.ls5
    public final long S() {
        return this.d;
    }

    @Override // defpackage.gt5
    public final Object d() {
        return Long.valueOf(this.d);
    }

    @Override // defpackage.gt5
    public final ht5 l() {
        return ht5.NUMBER;
    }
}

package defpackage;

import java.io.ObjectStreamException;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class oq5 extends i2 implements Serializable {
    public final boolean c;

    public oq5(ns5 ns5Var, boolean z) {
        super(ns5Var);
        this.c = z;
    }

    private Object writeReplace() throws ObjectStreamException {
        return new wmv(this);
    }

    @Override // defpackage.i2
    public final i2 D(ecw ecwVar) {
        return new oq5(ecwVar, this.c);
    }

    @Override // defpackage.i2
    public final String M() {
        return this.c ? "true" : "false";
    }

    @Override // defpackage.gt5
    public final Object d() {
        return Boolean.valueOf(this.c);
    }

    @Override // defpackage.gt5
    public final ht5 l() {
        return ht5.BOOLEAN;
    }
}

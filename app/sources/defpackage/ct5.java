package defpackage;

import java.io.ObjectStreamException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ct5 extends dt5 {
    private Object writeReplace() throws ObjectStreamException {
        return new wmv(this);
    }

    @Override // defpackage.i2
    public final i2 D(ecw ecwVar) {
        return new ct5(ecwVar, this.c);
    }

    @Override // defpackage.gt5
    public final Object d() {
        return this.c;
    }
}

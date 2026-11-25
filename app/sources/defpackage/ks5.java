package defpackage;

import java.io.ObjectStreamException;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ks5 extends i2 implements Serializable {
    private Object writeReplace() throws ObjectStreamException {
        return new wmv(this);
    }

    @Override // defpackage.i2
    public final void F(StringBuilder sb, int i, boolean z, us5 us5Var) {
        sb.append("null");
    }

    @Override // defpackage.i2
    public final String M() {
        return "null";
    }

    @Override // defpackage.gt5
    public final Object d() {
        return null;
    }

    @Override // defpackage.gt5
    public final ht5 l() {
        return ht5.NULL;
    }
}

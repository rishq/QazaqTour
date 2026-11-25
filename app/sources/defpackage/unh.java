package defpackage;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class unh implements j4e, Serializable {
    private final int arity;

    public unh(int i) {
        this.arity = i;
    }

    @Override // defpackage.j4e
    public int getArity() {
        return this.arity;
    }

    public String toString() {
        String strK = tos.a.k(this);
        strK.getClass();
        return strK;
    }
}

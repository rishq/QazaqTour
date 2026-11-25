package defpackage;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class dt5 extends i2 implements Serializable {
    public final String c;

    public dt5(ns5 ns5Var, String str) {
        super(ns5Var);
        this.c = str;
    }

    @Override // defpackage.i2
    public final void F(StringBuilder sb, int i, boolean z, us5 us5Var) {
        sb.append(rr5.d(this.c));
    }

    @Override // defpackage.i2
    public final String M() {
        return this.c;
    }

    @Override // defpackage.gt5
    public final ht5 l() {
        return ht5.STRING;
    }
}

package defpackage;

import java.io.ObjectStreamException;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class ls5 extends i2 implements Serializable {
    public final String c;

    public ls5(ns5 ns5Var, String str) {
        super(ns5Var);
        this.c = str;
    }

    private Object writeReplace() throws ObjectStreamException {
        return new wmv(this);
    }

    @Override // defpackage.i2
    public abstract String M();

    public abstract double Q();

    public final boolean R() {
        return ((double) S()) == Q();
    }

    public abstract long S();

    @Override // defpackage.i2, java.util.List, java.util.Collection
    public final boolean equals(Object obj) {
        if (!(obj instanceof ls5)) {
            return false;
        }
        ls5 ls5Var = (ls5) obj;
        if (R()) {
            return ls5Var.R() && S() == ls5Var.S();
        }
        return !ls5Var.R() && Q() == ls5Var.Q();
    }

    @Override // defpackage.i2, java.util.List, java.util.Collection
    public final int hashCode() {
        long jS = R() ? S() : Double.doubleToLongBits(Q());
        return (int) (jS ^ (jS >>> 32));
    }

    @Override // defpackage.i2
    public final boolean t(gt5 gt5Var) {
        return gt5Var instanceof ls5;
    }
}

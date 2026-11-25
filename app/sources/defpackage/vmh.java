package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class vmh implements bf1, zmh {
    public int b;

    public List R() {
        return y9a.b;
    }

    public t210 a0() {
        t210.c.getClass();
        return t210.d;
    }

    public abstract y210 c0();

    public abstract boolean d0();

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vmh)) {
            return false;
        }
        vmh vmhVar = (vmh) obj;
        return d0() == vmhVar.d0() && s9j.J(g0(), vmhVar.g0());
    }

    public abstract od10 g0();

    @Override // defpackage.bf1
    public final zg1 getAnnotations() {
        return dh1.a(a0());
    }

    public final int hashCode() {
        int iHashCode;
        int i = this.b;
        if (i != 0) {
            return i;
        }
        if (hzg.D(this)) {
            iHashCode = super.hashCode();
        } else {
            iHashCode = (d0() ? 1 : 0) + ((R().hashCode() + (c0().hashCode() * 31)) * 31);
        }
        this.b = iHashCode;
        return iHashCode;
    }

    public kuk w() {
        return oua.a(gua.CAPTURED_TYPE_SCOPE, true, new String[0]);
    }

    public vmh f0(bnh bnhVar) {
        return this;
    }
}

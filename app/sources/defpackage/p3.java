package defpackage;

import java.util.List;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class p3 implements hgh, lt8, cbd, xcw, r210 {
    public final mos b;

    public p3(Function0 function0) {
        mos mosVarN = null;
        mos mosVar = function0 instanceof mos ? (mos) function0 : null;
        if (mosVar != null) {
            mosVarN = mosVar;
        } else if (function0 != null) {
            mosVarN = oo3.N(null, function0);
        }
        this.b = mosVarN;
    }

    public boolean C() {
        return false;
    }

    public boolean E() {
        return false;
    }

    public boolean H() {
        return false;
    }

    public boolean I() {
        return false;
    }

    public p3 J() {
        return null;
    }

    public p3 K(boolean z) {
        if (!z) {
            return this;
        }
        ktg.o(this, "Definitely not null captured type is not supported yet: ");
        return null;
    }

    public abstract p3 L(boolean z);

    public p3 M() {
        return null;
    }

    public fgh d() {
        return null;
    }

    public boolean equals(Object obj) {
        return (obj instanceof p3) && coj.L(gjk.o, this, (zmh) obj);
    }

    @Override // defpackage.zdh
    public final List getAnnotations() {
        return (List) n().getValue();
    }

    public int hashCode() {
        peh pehVarO = o();
        int iHashCode = pehVarO != null ? pehVarO.hashCode() : 0;
        return Boolean.hashCode(f()) + ((getArguments().hashCode() + (iHashCode * 31)) * 31);
    }

    public abstract xvh n();

    public ceh s() {
        return null;
    }

    public String toString() {
        return e3o.H(this, false);
    }
}

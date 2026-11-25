package defpackage;

import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public abstract class hos implements vfh {
    public hos() {
        myh.a(f2i.PUBLICATION, new a6h(this, (byte) 23));
    }

    public abstract dos d();

    public final boolean equals(Object obj) {
        if (!(obj instanceof hos)) {
            return false;
        }
        hos hosVar = (hos) obj;
        return Intrinsics.f(d(), hosVar.d()) && getIndex() == hosVar.getIndex();
    }

    public final int hashCode() {
        return Integer.hashCode(getIndex()) + (d().hashCode() * 31);
    }

    public boolean n() {
        return false;
    }

    public final String toString() throws IOException {
        String strE;
        StringBuilder sb = new StringBuilder();
        int i = zos.a[b().ordinal()];
        if (i == 1) {
            sb.append("instance parameter");
        } else if (i == 2) {
            sb.append("context parameter " + getName());
        } else if (i == 3) {
            sb.append("extension receiver parameter");
        } else {
            if (i != 4) {
                k530.a();
                return null;
            }
            sb.append("parameter #" + getIndex() + ' ' + getName());
        }
        sb.append(" of ");
        dos dosVarD = d();
        if (dosVarD instanceof dgh) {
            dgh dghVar = (dgh) dosVarD;
            StringBuilder sb2 = new StringBuilder();
            e3o.m(sb2, dghVar);
            sb2.append(dghVar instanceof ofh ? "var " : "val ");
            e3o.o(sb2, dghVar);
            e3o.n(dghVar.getName(), sb2);
            sb2.append(": ");
            sb2.append(e3o.H(dghVar.getReturnType(), false));
            strE = sb2.toString();
        } else {
            if (!(dosVarD instanceof dfh)) {
                lr6.i(dosVarD, "Illegal callable: ");
                return null;
            }
            strE = e3o.E((dfh) dosVarD);
        }
        sb.append(strE);
        return sb.toString();
    }
}

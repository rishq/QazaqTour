package defpackage;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public abstract class igh implements peh {
    public final Object b;
    public final xvh c;

    public igh(Object obj) {
        obj.getClass();
        this.b = obj;
        this.c = myh.a(f2i.PUBLICATION, new rog(this, (byte) 6));
    }

    public abstract String b();

    public final boolean equals(Object obj) {
        if (!(obj instanceof igh)) {
            return false;
        }
        igh ighVar = (igh) obj;
        return Intrinsics.f(b(), ighVar.b()) && Intrinsics.f(this.b, ighVar.b);
    }

    public abstract List getUpperBounds();

    public final int hashCode() {
        return b().hashCode() + (this.b.hashCode() * 31);
    }

    public abstract rgh k();

    public final String toString() {
        y310.g.getClass();
        StringBuilder sb = new StringBuilder();
        int i = w310.a[k().ordinal()];
        if (i == 1) {
            Unit unit = Unit.a;
        } else if (i == 2) {
            sb.append("in ");
        } else {
            if (i != 3) {
                k530.a();
                return null;
            }
            sb.append("out ");
        }
        sb.append(b());
        return sb.toString();
    }
}

package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class w7y {
    public final z8y a;
    public final v8y b;
    public final List c;

    public w7y(z8y z8yVar, v8y v8yVar, vei veiVar) {
        veiVar.getClass();
        this.a = z8yVar;
        this.b = v8yVar;
        this.c = veiVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w7y)) {
            return false;
        }
        w7y w7yVar = (w7y) obj;
        return this.a == w7yVar.a && this.b.equals(w7yVar.b) && Intrinsics.f(this.c, w7yVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TagalongModel(viewerRelationshipToMap=");
        sb.append(this.a);
        sb.append(", owner=");
        sb.append(this.b);
        sb.append(", taggedUsers=");
        return u.l(")", sb, this.c);
    }
}

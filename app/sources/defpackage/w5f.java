package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class w5f {
    public final int a;
    public final ArrayList b;
    public final x5f c;

    public w5f(int i, ArrayList arrayList, x5f x5fVar) {
        x5fVar.getClass();
        this.a = i;
        this.b = arrayList;
        this.c = x5fVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w5f)) {
            return false;
        }
        w5f w5fVar = (w5f) obj;
        return this.a == w5fVar.a && this.b.equals(w5fVar.b) && this.c == w5fVar.c;
    }

    public final int hashCode() {
        return this.c.hashCode() + jwo.c(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        return "Tab(titleRes=" + this.a + ", sections=" + this.b + ", kind=" + this.c + ")";
    }
}

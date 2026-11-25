package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class zdi {
    public final int a;
    public final fcv b;
    public final ArrayList c;

    public zdi(int i, fcv fcvVar, ArrayList arrayList) {
        this.a = i;
        this.b = fcvVar;
        this.c = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zdi)) {
            return false;
        }
        zdi zdiVar = (zdi) obj;
        return this.a == zdiVar.a && this.b == zdiVar.b && this.c.equals(zdiVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (Integer.hashCode(this.a) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LinkedNeighborData(index=");
        sb.append(this.a);
        sb.append(", direction=");
        sb.append(this.b);
        sb.append(", paths=");
        return jwo.k(")", sb, this.c);
    }
}

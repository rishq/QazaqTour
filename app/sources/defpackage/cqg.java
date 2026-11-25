package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class cqg implements dqg {
    public final ArrayList a;
    public final boolean b;
    public final boolean c;

    public cqg(ArrayList arrayList, boolean z, boolean z2) {
        this.a = arrayList;
        this.b = z;
        this.c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cqg)) {
            return false;
        }
        cqg cqgVar = (cqg) obj;
        return this.a.equals(cqgVar.a) && this.b == cqgVar.b && this.c == cqgVar.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + jg3.b(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TrailListSection(trails=");
        sb.append(this.a);
        sb.append(", isNumbered=");
        sb.append(this.b);
        sb.append(", showMap=");
        return u.m(")", sb, this.c);
    }
}

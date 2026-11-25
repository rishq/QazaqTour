package defpackage;

import java.util.LinkedHashMap;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class v6i implements Comparable {
    public static final o6i d = new o6i();
    public static final LinkedHashMap e;
    public final double b;
    public final u6i c;

    static {
        u6i[] u6iVarArrValues = u6i.values();
        int iA = rjk.a(u6iVarArrValues.length);
        if (iA < 16) {
            iA = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
        for (u6i u6iVar : u6iVarArrValues) {
            linkedHashMap.put(u6iVar, new v6i(0.0d, u6iVar));
        }
        e = linkedHashMap;
    }

    public v6i(double d2, u6i u6iVar) {
        this.b = d2;
        this.c = u6iVar;
    }

    public final double a() {
        return this.c.getMetersPerUnit() * this.b;
    }

    public final v6i b() {
        return (v6i) sjk.c(this.c, e);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        v6i v6iVar = (v6i) obj;
        v6iVar.getClass();
        return this.c == v6iVar.c ? Double.compare(this.b, v6iVar.b) : Double.compare(a(), v6iVar.a());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v6i)) {
            return false;
        }
        v6i v6iVar = (v6i) obj;
        if (this.c == v6iVar.c) {
            return this.b == v6iVar.b;
        }
        return a() == v6iVar.a();
    }

    public final int hashCode() {
        return Double.hashCode(a());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.b);
        sb.append(' ');
        String lowerCase = this.c.name().toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        sb.append(lowerCase);
        return sb.toString();
    }
}

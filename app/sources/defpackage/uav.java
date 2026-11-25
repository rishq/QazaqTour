package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class uav {
    public final xav a;
    public final xav b;

    public uav(xav xavVar, xav xavVar2) {
        this.a = xavVar;
        this.b = xavVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || uav.class != obj.getClass()) {
            return false;
        }
        uav uavVar = (uav) obj;
        return this.a.equals(uavVar.a) && this.b.equals(uavVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("[");
        xav xavVar = this.a;
        sb.append(xavVar);
        xav xavVar2 = this.b;
        if (xavVar.equals(xavVar2)) {
            str = "";
        } else {
            str = ", " + xavVar2;
        }
        return u.p(sb, str, "]");
    }
}

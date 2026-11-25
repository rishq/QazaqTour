package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class hbz {
    public static final hbz d = new hbz(new gbz[0]);
    public final int a;
    public final cqs b;
    public int c;

    static {
        va20.L(0);
    }

    public hbz(gbz... gbzVarArr) {
        cqs cqsVarV = sfg.v(gbzVarArr);
        this.b = cqsVarV;
        this.a = gbzVarArr.length;
        int i = 0;
        while (i < cqsVarV.e) {
            int i2 = i + 1;
            for (int i3 = i2; i3 < cqsVarV.e; i3++) {
                if (((gbz) cqsVarV.get(i)).equals(cqsVarV.get(i3))) {
                    sm30.u("TrackGroupArray", "", new IllegalArgumentException("Multiple identical TrackGroups added to one TrackGroupArray."));
                }
            }
            i = i2;
        }
    }

    public final gbz a(int i) {
        return (gbz) this.b.get(i);
    }

    public final int b(gbz gbzVar) {
        int iIndexOf = this.b.indexOf(gbzVar);
        if (iIndexOf >= 0) {
            return iIndexOf;
        }
        return -1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || hbz.class != obj.getClass()) {
            return false;
        }
        hbz hbzVar = (hbz) obj;
        return this.a == hbzVar.a && this.b.equals(hbzVar.b);
    }

    public final int hashCode() {
        int i = this.c;
        if (i != 0) {
            return i;
        }
        int iHashCode = this.b.hashCode();
        this.c = iHashCode;
        return iHashCode;
    }

    public final String toString() {
        return this.b.toString();
    }
}

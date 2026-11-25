package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class e570 {
    public static final e570 d = new e570(new ri40[0]);
    public final int a;
    public final g260 b;
    public int c;

    static {
        int i = vi50.a;
        Integer.toString(0, 36);
    }

    public e570(ri40... ri40VarArr) {
        this.b = o160.u(ri40VarArr);
        this.a = ri40VarArr.length;
        int i = 0;
        while (i < this.b.e) {
            int i2 = i + 1;
            int i3 = i2;
            while (true) {
                g260 g260Var = this.b;
                if (i3 < g260Var.e) {
                    if (((ri40) g260Var.get(i)).equals(this.b.get(i3))) {
                        uwm.R("TrackGroupArray", "", new IllegalArgumentException("Multiple identical TrackGroups added to one TrackGroupArray."));
                    }
                    i3++;
                }
            }
            i = i2;
        }
    }

    public final ri40 a(int i) {
        return (ri40) this.b.get(i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || e570.class != obj.getClass()) {
            return false;
        }
        e570 e570Var = (e570) obj;
        return this.a == e570Var.a && this.b.equals(e570Var.b);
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
}

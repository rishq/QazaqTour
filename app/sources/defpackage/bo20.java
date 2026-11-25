package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class bo20 {
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public bo20(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public final int a(h1j h1jVar) {
        h1jVar.getClass();
        int i = ao20.a[h1jVar.ordinal()];
        if (i == 1) {
            k530.l("Cannot get presentedItems for loadType: REFRESH");
            return 0;
        }
        if (i == 2) {
            return this.a;
        }
        if (i == 3) {
            return this.b;
        }
        k530.a();
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bo20)) {
            return false;
        }
        bo20 bo20Var = (bo20) obj;
        return this.a == bo20Var.a && this.b == bo20Var.b && this.c == bo20Var.c && this.d == bo20Var.d;
    }

    public int hashCode() {
        return Integer.hashCode(this.d) + Integer.hashCode(this.c) + Integer.hashCode(this.b) + Integer.hashCode(this.a);
    }
}

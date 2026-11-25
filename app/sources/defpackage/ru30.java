package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ru30 extends pu30 {
    public final String b;
    public final String c;
    public final String d;

    public ru30(String str, String str2, String str3) {
        super("----");
        this.b = str;
        this.c = str2;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ru30.class != obj.getClass()) {
            return false;
        }
        ru30 ru30Var = (ru30) obj;
        String str = ru30Var.c;
        int i = vi50.a;
        return this.c.equals(str) && this.b.equals(ru30Var.b) && this.d.equals(ru30Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + 527) * 31)) * 31);
    }

    @Override // defpackage.pu30
    public final String toString() {
        return this.a + ": domain=" + this.b + ", description=" + this.c;
    }
}

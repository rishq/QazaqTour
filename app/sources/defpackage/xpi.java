package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class xpi {
    public final Object a;
    public h6d b = new h6d((byte) 0);
    public boolean c;
    public boolean d;

    public xpi(Object obj) {
        this.a = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || xpi.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((xpi) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}

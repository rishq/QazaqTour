package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class h850 {
    public final Object a;
    public h6d b = new h6d((byte) 1);
    public boolean c;
    public boolean d;

    public h850(Object obj) {
        this.a = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || h850.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((h850) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}

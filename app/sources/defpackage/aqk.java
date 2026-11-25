package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public class aqk {
    public final long a;

    static {
        new aqk(new s5d((byte) 1));
        va20.L(0);
        va20.L(1);
        va20.L(2);
        va20.L(3);
        va20.L(4);
        va20.L(5);
        va20.L(6);
        va20.L(7);
    }

    public aqk(s5d s5dVar) {
        s5dVar.getClass();
        String str = va20.a;
        this.a = s5dVar.b;
    }

    public final s5d a() {
        s5d s5dVar = new s5d();
        s5dVar.b = this.a;
        return s5dVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof aqk) && this.a == ((aqk) obj).a;
    }

    public final int hashCode() {
        long j = this.a;
        return ((int) (j ^ (j >>> 32))) * 923521;
    }
}

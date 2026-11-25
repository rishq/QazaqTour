package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class dqk {
    public final long a;
    public final long b;
    public final long c;
    public final float d;
    public final float e;

    static {
        new dqk(new cqk());
        va20.L(0);
        va20.L(1);
        va20.L(2);
        va20.L(3);
        va20.L(4);
    }

    public dqk(cqk cqkVar) {
        long j = cqkVar.a;
        long j2 = cqkVar.b;
        long j3 = cqkVar.c;
        float f = cqkVar.d;
        float f2 = cqkVar.e;
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = f;
        this.e = f2;
    }

    public final cqk a() {
        cqk cqkVar = new cqk();
        cqkVar.a = this.a;
        cqkVar.b = this.b;
        cqkVar.c = this.c;
        cqkVar.d = this.d;
        cqkVar.e = this.e;
        return cqkVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dqk)) {
            return false;
        }
        dqk dqkVar = (dqk) obj;
        return this.a == dqkVar.a && this.b == dqkVar.b && this.c == dqkVar.c && this.d == dqkVar.d && this.e == dqkVar.e;
    }

    public final int hashCode() {
        long j = this.a;
        long j2 = this.b;
        int i = ((((int) (j ^ (j >>> 32))) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.c;
        int i2 = (i + ((int) ((j3 >>> 32) ^ j3))) * 31;
        float f = this.d;
        int iFloatToIntBits = (i2 + (f != 0.0f ? Float.floatToIntBits(f) : 0)) * 31;
        float f2 = this.e;
        return iFloatToIntBits + (f2 != 0.0f ? Float.floatToIntBits(f2) : 0);
    }
}

package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class zav {
    public long a;
    public zd20 b;
    public boolean c;
    public float d;
    public final we1 e = new we1(0.0f);
    public we1 f;
    public long g;
    public long h;

    public final long a() {
        return this.g;
    }

    public final float b() {
        return this.d;
    }

    public final void c() {
        this.c = false;
    }

    public final String toString() {
        return "progress nanos: " + this.a + ", animationSpec: " + this.b + ", isComplete: " + this.c + ", value: " + this.d + ", start: " + this.e + ", initialVelocity: " + this.f + ", durationNanos: " + this.g + ", animationSpecDuration: " + this.h;
    }
}

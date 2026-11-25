package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class xaj {
    public final long a;
    public int b;
    public long c;
    public float d;

    public xaj(long j) {
        oo3.z(j, "intervalMillis");
        this.a = j;
        this.b = 102;
        this.c = -1L;
        this.d = 0.0f;
    }

    public final yaj a() {
        oo3.D("passive location requests must have an explicit minimum update interval", (this.a == Long.MAX_VALUE && this.c == -1) ? false : true);
        int i = this.b;
        long j = this.c;
        long j2 = this.a;
        return new yaj(j2, i, Math.min(j, j2), this.d);
    }

    public final void b(int i) {
        boolean z = i == 104 || i == 102 || i == 100;
        Object[] objArr = {Integer.valueOf(i)};
        if (!z) {
            throw new IllegalArgumentException(String.format("quality must be a defined QUALITY constant, not %d", objArr));
        }
        this.b = i;
    }
}

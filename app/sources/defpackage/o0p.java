package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class o0p {
    public final byte a;
    public final int b;
    public final boolean c;
    public final int d;
    public final int e;

    /* JADX WARN: Multi-variable type inference failed */
    public o0p(int i, int i2, int i3, int i4) {
        int i5 = (i4 & 2) != 0 ? i : 5;
        boolean z = (i4 & 4) != 0;
        i2 = (i4 & 8) != 0 ? i * 3 : i2;
        i3 = (i4 & 16) != 0 ? Integer.MAX_VALUE : i3;
        this.a = i;
        this.b = i5;
        this.c = z;
        this.d = i2;
        this.e = i3;
        if (!z && i5 == 0) {
            k530.l("Placeholders and prefetch are the only ways to trigger loading of more data in PagingData, so either placeholders must be enabled, or prefetch distance must be > 0.");
            throw null;
        }
        if (i3 == Integer.MAX_VALUE || i3 >= (i5 * 2) + i) {
            return;
        }
        k530.b(i3, d6e.s(i, i5, "Maximum size must be at least pageSize + 2*prefetchDist, pageSize=", ", prefetchDist=", ", maxSize="));
        throw null;
    }
}

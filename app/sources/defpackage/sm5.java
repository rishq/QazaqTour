package defpackage;

import java.util.concurrent.ThreadFactory;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class sm5 {
    public final int a;
    public final tm5[] b;
    public long c;

    public sm5(int i, ThreadFactory threadFactory) {
        this.a = i;
        this.b = new tm5[i];
        for (int i2 = 0; i2 < i; i2++) {
            this.b[i2] = new tm5(threadFactory);
        }
    }

    public final tm5 a() {
        int i = this.a;
        if (i == 0) {
            return um5.g;
        }
        long j = this.c;
        this.c = 1 + j;
        return this.b[(int) (j % ((long) i))];
    }
}

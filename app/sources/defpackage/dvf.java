package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class dvf implements dpk {
    public final long b;
    public long c = -1;
    public final List d;
    public final long e;

    public dvf(List list, long j) {
        this.b = list.size() - 1;
        this.e = j;
        this.d = list;
    }

    @Override // defpackage.dpk
    public final long b() {
        long j = this.c;
        if (j < 0 || j > this.b) {
            ea20.f();
            return 0L;
        }
        return this.e + ((svf) this.d.get((int) j)).f;
    }

    @Override // defpackage.dpk
    public final long c() {
        long j = this.c;
        if (j < 0 || j > this.b) {
            ea20.f();
            return 0L;
        }
        svf svfVar = (svf) this.d.get((int) j);
        return this.e + svfVar.f + svfVar.d;
    }

    @Override // defpackage.dpk
    public final boolean next() {
        long j = this.c + 1;
        this.c = j;
        return !(j > this.b);
    }
}

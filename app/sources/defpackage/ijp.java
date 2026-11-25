package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class ijp extends x8k {
    public final c9k i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ijp(long j, String str, vie vieVar, c9k c9kVar, double d, boolean z) {
        super(j, vieVar, c9kVar, z, d);
        c9kVar.getClass();
        this.i = c9kVar;
    }

    @Override // defpackage.x8k
    public abstract long c();

    @Override // defpackage.x8k
    public abstract boolean e();

    @Override // defpackage.x8k
    public final Map f() {
        return d6e.w(p9d.Name.getKey(), h());
    }

    @Override // defpackage.x8k
    public final c9k g() {
        return this.i;
    }

    public abstract String h();

    public abstract double i();
}

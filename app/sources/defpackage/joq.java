package defpackage;

import java.util.Map;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class joq extends x8k {
    public final long i;
    public final vie j;
    public final double k;
    public final lqq l;
    public final boolean m;
    public final String n;
    public final boolean o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public joq(double d, long j, vie vieVar, lqq lqqVar, String str, boolean z, boolean z2) {
        super(j, vieVar, c9k.PoiPin, z, d);
        vieVar.getClass();
        lqqVar.getClass();
        str.getClass();
        this.i = j;
        this.j = vieVar;
        this.k = d;
        this.l = lqqVar;
        this.m = z;
        this.n = str;
        this.o = z2;
    }

    @Override // defpackage.x8k
    public final vie b() {
        return this.j;
    }

    @Override // defpackage.x8k
    public final long c() {
        return this.i;
    }

    @Override // defpackage.x8k
    public final boolean e() {
        return this.m;
    }

    @Override // defpackage.x8k
    public final Map f() {
        return sjk.e(new Pair(p9d.Name.getKey(), this.n), new Pair(p9d.PoiType.getKey(), this.l.getValue()));
    }
}

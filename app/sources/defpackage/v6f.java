package defpackage;

import java.util.Map;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class v6f extends x8k {
    public final long i;
    public final vie j;
    public final String k;
    public final int l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v6f(long j, vie vieVar, String str, int i) {
        super(j, vieVar, c9k.GroundReportPin, false, 0.0d);
        str.getClass();
        this.i = j;
        this.j = vieVar;
        this.k = str;
        this.l = i;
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
    public final Map d() {
        return rjk.b(new Pair(p9d.GroundReportSortOrder.getKey(), Integer.valueOf(this.l)));
    }

    @Override // defpackage.x8k
    public final boolean e() {
        return false;
    }

    @Override // defpackage.x8k
    public final Map f() {
        return d6e.w(p9d.ConditionType.getKey(), this.k);
    }
}

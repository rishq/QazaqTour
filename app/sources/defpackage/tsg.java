package defpackage;

import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class tsg implements usg {
    public final int a;
    public final long b;

    public /* synthetic */ tsg(int i, long j) {
        this.a = i;
        this.b = j;
    }

    public static tsg a(d7c d7cVar, lop lopVar) {
        d7cVar.J(lopVar.a, 0, 8);
        lopVar.M(0);
        return new tsg(lopVar.m(), lopVar.q());
    }

    public static tsg b(ds30 ds30Var, rd50 rd50Var) {
        ds30Var.F(rd50Var.a, 0, 8);
        rd50Var.j(0);
        return new tsg(rd50Var.o(), rd50Var.z());
    }

    @Override // defpackage.usg
    public osg toInstant() {
        long j = osg.d.b;
        long j2 = this.b;
        if (j2 >= j && j2 <= osg.e.b) {
            return cm60.B(this.a, j2);
        }
        throw new qsg("The parsed date is outside the range representable by Instant (Unix epoch second " + j2 + CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }

    public tsg(long j, int i) {
        this.b = j;
        this.a = i;
    }
}

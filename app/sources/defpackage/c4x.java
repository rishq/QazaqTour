package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class c4x extends yud {
    public final /* synthetic */ vav b;
    public final /* synthetic */ edj c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c4x(edj edjVar, vav vavVar, vav vavVar2) {
        super(vavVar);
        this.c = edjVar;
        this.b = vavVar2;
    }

    @Override // defpackage.yud, defpackage.vav
    public final uav b(long j) {
        uav uavVarB = this.b.b(j);
        xav xavVar = uavVarB.a;
        long j2 = xavVar.a;
        long j3 = xavVar.b;
        long j4 = this.c.b;
        xav xavVar2 = new xav(j2, j3 + j4);
        xav xavVar3 = uavVarB.b;
        return new uav(xavVar2, new xav(xavVar3.a, xavVar3.b + j4));
    }
}

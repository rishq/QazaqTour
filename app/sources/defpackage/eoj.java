package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class eoj implements ewq {
    public final xi50 b;
    public uug c;
    public huh d;
    public uug e;
    public mug f;

    public eoj(xi50 xi50Var) {
        this.b = xi50Var;
    }

    @Override // defpackage.ewq
    public final long b(qug qugVar, long j, huh huhVar, long j2) {
        mug mugVar = this.f;
        if (mugVar != null) {
            uug uugVar = this.c;
            if ((uugVar == null ? false : uug.a(uugVar.a, j)) && this.d == huhVar) {
                uug uugVar2 = this.e;
                if (uugVar2 != null ? uug.a(uugVar2.a, j2) : false) {
                    return mugVar.a;
                }
            }
        }
        long jB = this.b.b(qugVar, j, huhVar, j2);
        this.c = new uug(j);
        this.d = huhVar;
        this.e = new uug(j2);
        this.f = new mug(jB);
        return jB;
    }
}

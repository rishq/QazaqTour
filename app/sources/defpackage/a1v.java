package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class a1v implements wej {
    public final nhj b;
    public final yt2 c;
    public final b1v d;
    public long e;
    public long f;
    public wvv g = wvv.UNDEFINED_SEVERITY_NUMBER;
    public String h;
    public nc20 i;
    public qb2 j;

    public a1v(nhj nhjVar, ut2 ut2Var, b1v b1vVar) {
        this.b = nhjVar;
        this.c = (yt2) nhjVar.c.get();
        this.d = b1vVar;
    }

    @Override // defpackage.wej
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public a1v o(iwg iwgVar, Object obj) {
        if (iwgVar != null && !iwgVar.b.isEmpty() && obj != null) {
            qb2 qb2VarE = this.j;
            if (qb2VarE == null) {
                yt2 yt2Var = this.c;
                long j = yt2Var.a;
                yt2Var.getClass();
                qb2VarE = qb2.e(j);
                this.j = qb2VarE;
            }
            qb2VarE.put(iwgVar, obj);
        }
        return this;
    }

    public a1v b(nc20 nc20Var) {
        this.i = nc20Var;
        return this;
    }

    @Override // defpackage.wej
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public a1v l(String str) {
        return b(nc20.c(str));
    }

    @Override // defpackage.wej
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public a1v q(wvv wvvVar) {
        this.g = wvvVar;
        return this;
    }

    @Override // defpackage.wej
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public a1v j(String str) {
        this.h = str;
        return this;
    }

    @Override // defpackage.wej
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public a1v p(long j) {
        this.e = j;
        return this;
    }

    @Override // defpackage.wej
    public wej h(long j) {
        this.f = j;
        return this;
    }

    @Override // defpackage.wej
    public final void k() {
        if (this.b.g != null) {
            return;
        }
        ri6 ri6VarCurrent = ri6.current();
        b1v b1vVar = this.d;
        wvv wvvVar = this.g;
        if (b1vVar.c) {
            if (wvvVar == wvv.UNDEFINED_SEVERITY_NUMBER || wvvVar.getSeverityNumber() >= b1vVar.d.getSeverityNumber()) {
                if (b1vVar.e) {
                    mt2 mt2VarA = vtw.m(ri6VarCurrent).a();
                    if (mt2VarA.f && (mt2VarA.c.b & 1) == 0) {
                        return;
                    }
                }
                if (this.f == 0) {
                    this.b.e.d();
                }
                this.b.f.a();
                nhj nhjVar = this.b;
                nhjVar.d.e1(ri6VarCurrent, new j1v((yt2) nhjVar.c.get(), this.e, vtw.m(ri6VarCurrent).a(), this.g, this.h, this.i, this.j));
            }
        }
    }
}

package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class m0z extends lxy {
    public final String e;
    public final String f;
    public final boolean g;
    public final Throwable h;

    public m0z(ecw ecwVar, String str, String str2, boolean z, Throwable th) {
        super(oxy.PROBLEM, ecwVar, null, null);
        this.e = str;
        this.f = str2;
        this.g = z;
        this.h = th;
    }

    @Override // defpackage.lxy
    public final boolean a(lxy lxyVar) {
        return lxyVar instanceof m0z;
    }

    @Override // defpackage.lxy
    public final boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return false;
        }
        m0z m0zVar = (m0z) obj;
        return m0zVar.e.equals(this.e) && m0zVar.f.equals(this.f) && m0zVar.g == this.g && rr5.a(m0zVar.h, this.h);
    }

    @Override // defpackage.lxy
    public final int hashCode() {
        int iHashCode = (Boolean.valueOf(this.g).hashCode() + fbu.a(fbu.a((this.a.hashCode() + 41) * 41, 41, this.e), 41, this.f)) * 41;
        Throwable th = this.h;
        return th != null ? (th.hashCode() + iHashCode) * 41 : iHashCode;
    }

    @Override // defpackage.lxy
    public final String toString() {
        StringBuilder sb = new StringBuilder("'");
        sb.append(this.e);
        sb.append("' (");
        return u.p(sb, this.f, ")");
    }
}

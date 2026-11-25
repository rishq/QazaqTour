package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class keo extends p45 {
    public final jwt i;
    public final v71 j;

    public keo(jwt jwtVar) {
        v71 v71VarA;
        this.i = jwtVar;
        if (j740.L(jwtVar)) {
            v71VarA = null;
        } else {
            v71VarA = z71.a();
            v71.c(v71VarA, jwtVar);
        }
        this.j = v71VarA;
    }

    @Override // defpackage.p45
    public final zis J() {
        jwt jwtVar = this.i;
        return new zis(jwtVar.a, jwtVar.b, jwtVar.c, jwtVar.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof keo) {
            return this.i.equals(((keo) obj).i);
        }
        return false;
    }

    public final int hashCode() {
        return this.i.hashCode();
    }
}

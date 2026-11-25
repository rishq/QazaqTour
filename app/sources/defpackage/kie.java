package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class kie implements rwv {
    public final y3e a;

    public kie(y3e y3eVar) {
        this.a = y3eVar;
    }

    @Override // defpackage.rwv
    public final p45 a(long j, huh huhVar, j39 j39Var) {
        v71 v71VarA = z71.a();
        this.a.invoke(v71VarA, new bhw(j), huhVar);
        v71VarA.d();
        return new ieo(v71VarA);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        kie kieVar = obj instanceof kie ? (kie) obj : null;
        return (kieVar != null ? kieVar.a : null) == this.a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}

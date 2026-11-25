package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class mc3 implements vh8 {
    public final n1b a;
    public final siv b;

    public mc3(int i, n1b n1bVar) {
        this.a = n1bVar;
        this.b = tiv.a(i);
    }

    @Override // defpackage.vh8
    public final wh8 a(htw htwVar, dbo dboVar) {
        return new oc3(htwVar.a, dboVar, this.b, this.a);
    }

    public final boolean equals(Object obj) {
        return obj instanceof mc3;
    }

    public final int hashCode() {
        return mc3.class.hashCode();
    }
}

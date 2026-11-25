package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class oct extends p7h {
    public final q7h h;

    public oct(q7h q7hVar) {
        this.h = q7hVar;
    }

    @Override // defpackage.p7h
    public final boolean j() {
        return false;
    }

    @Override // defpackage.p7h
    public final void k(Throwable th) {
        Object objM = i().M();
        boolean z = objM instanceof gf5;
        q7h q7hVar = this.h;
        if (z) {
            ect ectVar = gct.c;
            q7hVar.resumeWith(hzg.p(((gf5) objM).a));
        } else {
            ect ectVar2 = gct.c;
            q7hVar.resumeWith(al6.Y0(objM));
        }
    }
}

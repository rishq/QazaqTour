package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class jwn implements fj9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ emn b;

    public /* synthetic */ jwn(emn emnVar, byte b) {
        this.a = b;
        this.b = emnVar;
    }

    @Override // defpackage.fj9
    public final void dispose() {
        byte b = this.a;
        emn emnVar = this.b;
        switch (b) {
            case 0:
                pqn pqnVar = (pqn) emnVar.n.c;
                pqnVar.a.setValue(pqnVar, pqn.c[0], Boolean.FALSE);
                break;
            default:
                emnVar.E6();
                break;
        }
    }
}

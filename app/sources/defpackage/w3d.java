package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class w3d extends uup {
    public final tge a;

    public w3d(tge tgeVar) {
        this.a = tgeVar;
    }

    @Override // defpackage.uup
    public final boolean a() {
        tge tgeVar = this.a;
        if (!tgeVar.E()) {
            return false;
        }
        if (tgeVar.A() > 0 || tgeVar.z() > 0) {
            return true;
        }
        return tgeVar.D() && tgeVar.C().x();
    }
}

package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class pdj implements x7o {
    public final ofy a;

    public pdj(ofy ofyVar) {
        ofyVar.getClass();
        this.a = ofyVar;
    }

    @Override // defpackage.x7o
    public final Object a(long j, long j2, oe9 oe9Var) {
        ofy ofyVar = this.a;
        tfj.i(ofyVar.a(), "OnUserChangedLoggingAction", "Detected authentication update for Remote Id: ".concat(w30.c(j2)), null, 12);
        tfj.i(ofyVar.a(), "OnUserChangedLoggingAction", "Previous Remote Id: ".concat(w30.c(j)), null, 12);
        return Unit.a;
    }
}

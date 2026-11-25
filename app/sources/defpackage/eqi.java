package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public interface eqi {
    public static final /* synthetic */ dqi c = dqi.a;

    static void l(lvw lvwVar, fy10 fy10Var, s0y s0yVar) {
        kvw kvwVar = lvwVar.d;
        c.getClass();
        String str = dqi.b;
        long localId = fy10Var.getLocalId();
        long remoteId = fy10Var.getRemoteId();
        StringBuilder sbP = fbu.p(localId, "Unable to create list local Id: ", ", remote Id ");
        sbP.append(remoteId);
        StringBuilder sb = new StringBuilder(sbP.toString());
        if (s0yVar != null) {
            sb.append(" - " + s0yVar.a());
        }
        Unit unit = Unit.a;
        tfj.k(kvwVar, str, sb.toString(), null, null, null, 28);
    }
}

package defpackage;

import io.ktor.sse.ServerSentEventKt;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public interface qji {
    public static final /* synthetic */ pji a = pji.a;

    static c9j b() {
        a.getClass();
        return szr.w(pji.b);
    }

    static void c(lvw lvwVar, Long l, long j, s0y s0yVar) {
        kvw kvwVar = lvwVar.d;
        a.getClass();
        String str = pji.b;
        String strA = s0yVar != null ? s0yVar.a() : null;
        StringBuilder sb = new StringBuilder("Error deleting list item ");
        sb.append(l);
        sb.append(" for list ");
        sb.append(j);
        tfj.c(kvwVar, str, u.q(sb, ": ", strA, " - Cleaning up local copy"), null, 12);
    }

    static void i(lvw lvwVar, r020 r020Var, long j, long j2) {
        kvw kvwVar = lvwVar.d;
        a.getClass();
        String str = pji.b;
        long id = r020Var.getId();
        r020.b type = r020Var.getType();
        StringBuilder sbP = fbu.p(id, "Attempting creation of list item with local id ", " on list ");
        sbP.append(j);
        sbP.append(" - ");
        sbP.append(type);
        sbP.append(ServerSentEventKt.SPACE);
        sbP.append(j2);
        tfj.b(kvwVar, str, sbP.toString(), null, 12);
    }

    static void j(lvw lvwVar, r020 r020Var) {
        kvw kvwVar = lvwVar.d;
        a.getClass();
        String str = pji.b;
        tfj.h(kvwVar, str, "Unable to determine entity remote id for item " + r020Var, null, null, null, 28);
        Long itemLocalId = r020Var.getItemLocalId();
        Long itemRemoteId = r020Var.getItemRemoteId();
        r020.b type = r020Var.getType();
        StringBuilder sbD = phd.d("List item - local id: ", itemLocalId, ", remote id: ", itemRemoteId, ", type: ");
        sbD.append(type);
        tfj.h(kvwVar, str, sbD.toString(), null, null, null, 28);
    }

    static void m(lvw lvwVar, Long l, long j) {
        kvw kvwVar = lvwVar.d;
        a.getClass();
        tfj.k(kvwVar, pji.b, "Error deleting list item " + l + " for list " + j + " - no server response", null, null, null, 28);
    }

    static pnk o() {
        a.getClass();
        return new pnk(pji.b, "Error deleting local list item", (byte) 1);
    }

    static void p(lvw lvwVar, r020 r020Var, long j, s0y s0yVar) {
        kvw kvwVar = lvwVar.d;
        a.getClass();
        String str = pji.b;
        Long remoteId = r020Var.getRemoteId();
        String strA = s0yVar != null ? s0yVar.a() : null;
        StringBuilder sb = new StringBuilder("Error creating list item ");
        sb.append(remoteId);
        sb.append(" (");
        sb.append(r020Var);
        sb.append(") for list ");
        jg3.j(j, ": ", strA, sb);
        sb.append(" - item not found on server - Deleting local copy");
        tfj.k(kvwVar, str, sb.toString(), null, null, null, 28);
    }

    static void s(lvw lvwVar, Long l, long j, s0y s0yVar) {
        kvw kvwVar = lvwVar.d;
        a.getClass();
        String str = pji.b;
        StringBuilder sb = new StringBuilder("Error creating list item " + l + " for list " + j);
        if (s0yVar != null) {
            sb.append(": " + s0yVar.a());
        }
        sb.append(" - Local copy in tact");
        Unit unit = Unit.a;
        tfj.k(kvwVar, str, sb.toString(), null, null, null, 28);
    }

    static void u(lvw lvwVar, Long l, long j, s0y s0yVar) {
        kvw kvwVar = lvwVar.d;
        a.getClass();
        String str = pji.b;
        String strA = s0yVar != null ? s0yVar.a() : null;
        StringBuilder sb = new StringBuilder("Error deleting list item ");
        sb.append(l);
        sb.append(" for list ");
        sb.append(j);
        tfj.k(kvwVar, str, u.q(sb, ": ", strA, " - Local copy in tact"), null, null, null, 28);
    }
}

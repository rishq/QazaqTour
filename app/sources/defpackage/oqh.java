package defpackage;

import java.util.TimeZone;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class oqh {
    public final nqh a;

    public oqh(nqh nqhVar) {
        nqhVar.getClass();
        this.a = nqhVar;
    }

    public final nvy a(long j) {
        x0y x0yVarW = ((v78) this.a).n.w(j, "lists");
        long j2 = x0yVarW != null ? x0yVarW.b : -1L;
        return j2 > 0 ? new mvy(hyg.d(j2, TimeZone.getTimeZone("UTC"))) : lvy.a;
    }
}

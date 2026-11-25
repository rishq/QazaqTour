package defpackage;

import kotlin.sequences.Sequence;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class w7l implements m7l, iog {
    public log b;

    @Override // defpackage.iog
    public final Sequence g() {
        return l().b();
    }

    @Override // defpackage.iog
    public final String i() {
        return l().a();
    }

    public n7l k() {
        return new wld();
    }

    public final log l() {
        log logVar = this.b;
        if (logVar != null) {
            return logVar;
        }
        log logVar2 = new log();
        logVar2.c(tos.a.b(getClass()).A());
        m(logVar2);
        this.b = logVar2;
        return logVar2;
    }

    public void m(log logVar) {
        nie.L(logVar, this);
    }

    public void n(n7l n7lVar) {
    }
}

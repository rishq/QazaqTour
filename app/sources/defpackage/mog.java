package defpackage;

import kotlin.Unit;
import kotlin.sequences.Sequence;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class mog implements iog {
    public log b;

    @Override // defpackage.iog
    public final Sequence g() {
        log logVar = this.b;
        if (logVar == null) {
            logVar = new log();
            Unit unit = Unit.a;
        }
        this.b = logVar;
        return logVar.b();
    }

    @Override // defpackage.iog
    public final String i() {
        log logVar = this.b;
        if (logVar == null) {
            logVar = new log();
            Unit unit = Unit.a;
        }
        this.b = logVar;
        return logVar.a();
    }
}

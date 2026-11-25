package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class j170 extends lx60 {
    public final /* synthetic */ e270 i;

    public j170(e270 e270Var) {
        this.i = e270Var;
    }

    @Override // defpackage.lx60
    public final String a() {
        wy60 wy60Var = (wy60) this.i.b.get();
        return wy60Var == null ? "Completer object has been garbage collected, future will fail soon" : d6e.B("tag=[", String.valueOf(wy60Var.a), "]");
    }
}

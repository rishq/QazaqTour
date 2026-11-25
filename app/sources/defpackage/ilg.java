package defpackage;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class ilg implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ jlg c;

    public /* synthetic */ ilg(jlg jlgVar, byte b) {
        this.b = b;
        this.c = jlgVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        jlg jlgVar = this.c;
        switch (b) {
            case 0:
                return (qsv) jlgVar.q.d;
            case 1:
                return jlgVar.q.l().b();
            case 2:
                return jlgVar.q.l().a();
            default:
                return Integer.valueOf(((Number) ((v2y) jlgVar.g.f).getValue()).intValue());
        }
    }
}

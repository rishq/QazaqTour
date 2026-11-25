package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class jol extends c4o {
    public final /* synthetic */ dol d;
    public final /* synthetic */ p9b e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jol(dol dolVar, p9b p9bVar) {
        super(true);
        this.d = dolVar;
        this.e = p9bVar;
    }

    @Override // defpackage.c4o
    public final void b() throws Exception {
        if (this.d.b.C()) {
            return;
        }
        p9b p9bVar = this.e;
        jol jolVar = (jol) p9bVar.d;
        if (jolVar == null) {
            Intrinsics.l("callback");
            throw null;
        }
        jolVar.e();
        ((d64) p9bVar.c).invoke();
    }
}

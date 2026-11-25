package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class op9 extends unh implements Function1 {
    public final /* synthetic */ byte h = 0;
    public final /* synthetic */ zks i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public op9(mpd mpdVar, pp9 pp9Var, zks zksVar) {
        super(1);
        this.i = zksVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.h;
        zks zksVar = this.i;
        switch (b) {
            case 0:
                pp9 pp9Var = (pp9) obj;
                if (!pp9Var.o) {
                    return er00.SkipSubtreeAndContinueTraversal;
                }
                if (pp9Var.q != null) {
                    gmg.b("DragAndDropTarget self reference must be null at the start of a drag and drop session");
                }
                pp9Var.q = null;
                zksVar.b = zksVar.b;
                return er00.ContinueTraversal;
            default:
                if (!((p1g) obj).r) {
                    return er00.ContinueTraversal;
                }
                zksVar.b = false;
                return er00.CancelTraversal;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public op9(zks zksVar) {
        super(1);
        this.i = zksVar;
    }
}

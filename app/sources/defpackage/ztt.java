package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ztt extends unh implements Function1 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ aut i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ztt(aut autVar, byte b) {
        super(1);
        this.h = b;
        this.i = autVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.h;
        aut autVar = this.i;
        switch (b) {
            case 0:
                return Double.valueOf(autVar.n.c(ixr.b(((Number) obj).doubleValue(), autVar.e, autVar.f)));
            default:
                return Double.valueOf(ixr.b(autVar.k.c(((Number) obj).doubleValue()), autVar.e, autVar.f));
        }
    }
}

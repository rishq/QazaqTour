package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class bsa implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ csa c;

    public /* synthetic */ bsa(csa csaVar, byte b) {
        this.b = b;
        this.c = csaVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        csa csaVar = this.c;
        switch (b) {
            case 0:
                ckl cklVar = (ckl) obj;
                if (cklVar != null) {
                    return csaVar.j(cklVar, csaVar.i().b(cklVar, y3n.FOR_NON_TRACKED_SCOPE));
                }
                csa.h(8);
                throw null;
            default:
                ckl cklVar2 = (ckl) obj;
                if (cklVar2 != null) {
                    return csaVar.j(cklVar2, csaVar.i().d(cklVar2, y3n.FOR_NON_TRACKED_SCOPE));
                }
                csa.h(4);
                throw null;
        }
    }
}

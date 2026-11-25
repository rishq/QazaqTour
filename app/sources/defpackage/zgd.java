package defpackage;

import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class zgd extends n2 {
    public final /* synthetic */ byte d;
    public final Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zgd(egd egdVar, Object obj, byte b) {
        super(egdVar);
        this.d = b;
        this.e = obj;
    }

    @Override // defpackage.egd
    public final void p(xhx xhxVar) {
        byte b = this.d;
        byte b2 = 0;
        Object obj = this.e;
        egd egdVar = this.c;
        switch (b) {
            case 0:
                try {
                    Object objCall = ((i5e) obj).call();
                    cn1.d0(objCall, "The collectionSupplier returned a null collection. Null values are generally not allowed in 2.x operators and sources.");
                    egdVar.o(new ygd(xhxVar, (Collection) objCall, b2));
                } catch (Throwable th) {
                    hvo.K(th);
                    laa.error(th, xhxVar);
                    return;
                }
                break;
            case 1:
                nyq nyqVar = (nyq) obj;
                if (!(xhxVar instanceof xo5)) {
                    egdVar.o(new nhd(xhxVar, nyqVar));
                } else {
                    egdVar.o(new mhd((xo5) xhxVar, nyqVar, b2));
                }
                break;
            case 2:
                x3e x3eVar = (x3e) obj;
                byte b3 = 1;
                if (!(xhxVar instanceof xo5)) {
                    egdVar.o(new ygd(xhxVar, x3eVar, b3));
                } else {
                    egdVar.o(new mhd((xo5) xhxVar, x3eVar, b3));
                }
                break;
            default:
                egdVar.o(new qid(xhxVar, (e42) obj));
                break;
        }
    }
}

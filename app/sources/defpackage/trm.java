package defpackage;

import com.qazaqtour.qazaqtour.ui.navigator.a;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class trm implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ dsm c;

    public /* synthetic */ trm(dsm dsmVar, byte b) {
        this.b = b;
        this.c = dsmVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        byte b2 = 0;
        dsm dsmVar = this.c;
        switch (b) {
            case 0:
                dsmVar.h.B6(cyl.b);
                dsmVar.g.a.g(new nak(false));
                return Unit.a;
            case 1:
                a aVar = dsmVar.h;
                aVar.B6(new mzl(spm.USER_TOO_FAR));
                aVar.B6(new fzl(bxl.NotAtTrailModal));
                return Unit.a;
            case 2:
                a aVar2 = dsmVar.h;
                aVar2.B6(nzl.b);
                aVar2.B6(axl.b);
                return Unit.a;
            case 3:
                a aVar3 = dsmVar.h;
                aVar3.B6(new mzl(spm.USER_TOO_FAR));
                aVar3.B6(zwl.b);
                return Unit.a;
            case 4:
                return new srm(dsmVar, b2);
            default:
                dsmVar.w.c(true);
                return Unit.a;
        }
    }
}

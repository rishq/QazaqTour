package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class wji implements y3e {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Function0 c;
    public final /* synthetic */ guj d;

    public /* synthetic */ wji(Function0 function0, guj gujVar, byte b) {
        this.b = b;
        this.c = function0;
        this.d = gujVar;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.b;
        guj gujVar = this.d;
        od1 od1Var = (od1) obj;
        rk5 rk5Var = (rk5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        switch (b) {
            case 0:
                od1Var.getClass();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                    evg.g.P((int) gujVar.c, 0, wceVar, null, this.c);
                } else {
                    wceVar.w0();
                }
                break;
            default:
                od1Var.getClass();
                wce wceVar2 = (wce) rk5Var;
                if (wceVar2.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                    evg.g.P((int) gujVar.c, 0, wceVar2, null, this.c);
                } else {
                    wceVar2.w0();
                }
                break;
        }
        return Unit.a;
    }
}

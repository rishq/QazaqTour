package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class hle extends unh implements Function1 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ s5o i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hle(s5o s5oVar, byte b) {
        super(1);
        this.h = b;
        this.i = s5oVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.h;
        s5o s5oVar = this.i;
        switch (b) {
            case 0:
                tke tkeVar = (tke) obj;
                tkeVar.getClass();
                s5oVar.getClass();
                ((fle) tkeVar).o.add(s5oVar);
                break;
            default:
                tke tkeVar2 = (tke) obj;
                tkeVar2.getClass();
                s5oVar.getClass();
                ((fle) tkeVar2).o.remove(s5oVar);
                break;
        }
        return Unit.a;
    }
}

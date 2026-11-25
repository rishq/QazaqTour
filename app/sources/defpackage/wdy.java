package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class wdy extends unh implements Function1 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ xdy i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wdy(xdy xdyVar, byte b) {
        super(1);
        this.h = b;
        this.i = xdyVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.h;
        xdy xdyVar = this.i;
        switch (b) {
            case 0:
                z1o z1oVar = (z1o) obj;
                long j = z1oVar.a;
                xdyVar.r.invoke(z1oVar);
                break;
            case 1:
                z1o z1oVar2 = (z1o) obj;
                long j2 = z1oVar2.a;
                if (xdyVar.v) {
                    xdyVar.s.invoke(z1oVar2);
                }
                break;
            default:
                sur surVar = (sur) obj;
                surVar.getClass();
                if (xdyVar.v) {
                    xdyVar.w.mo44trySendJP2dKIU(surVar);
                }
                break;
        }
        return Unit.a;
    }
}

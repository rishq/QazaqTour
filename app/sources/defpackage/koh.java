package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class koh implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ooh c;
    public final /* synthetic */ aoh d;
    public final /* synthetic */ o7l e;

    public /* synthetic */ koh(ooh oohVar, aoh aohVar, o7l o7lVar, int i, byte b) {
        this.b = b;
        this.c = oohVar;
        this.d = aohVar;
        this.e = o7lVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        o7l o7lVar = this.e;
        aoh aohVar = this.d;
        ooh oohVar = this.c;
        rk5 rk5Var = (rk5) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                yqk.k(oohVar, aohVar, o7lVar, rk5Var, p45.i0(1));
                break;
            default:
                yqk.j(oohVar, aohVar, o7lVar, rk5Var, p45.i0(1));
                break;
        }
        return Unit.a;
    }
}

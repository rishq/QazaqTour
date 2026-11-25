package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class cj implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ cpy c;
    public final /* synthetic */ cpy d;
    public final /* synthetic */ o7l e;

    public /* synthetic */ cj(cpy cpyVar, cpy cpyVar2, o7l o7lVar, int i, byte b) {
        this.b = b;
        this.c = cpyVar;
        this.d = cpyVar2;
        this.e = o7lVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        o7l o7lVar = this.e;
        cpy cpyVar = this.d;
        cpy cpyVar2 = this.c;
        rk5 rk5Var = (rk5) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                e250.C(p45.i0(1), rk5Var, o7lVar, cpyVar2, cpyVar);
                break;
            default:
                ghj.B(p45.i0(1), rk5Var, o7lVar, cpyVar2, cpyVar);
                break;
        }
        return Unit.a;
    }
}

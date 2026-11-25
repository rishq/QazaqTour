package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class dge implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ e1i c;
    public final /* synthetic */ tfg d;
    public final /* synthetic */ o7l e;

    public /* synthetic */ dge(tfg tfgVar, o7l o7lVar, e1i e1iVar, int i) {
        this.b = (byte) 0;
        this.d = tfgVar;
        this.e = o7lVar;
        this.c = e1iVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        o7l o7lVar = this.e;
        tfg tfgVar = this.d;
        e1i e1iVar = this.c;
        rk5 rk5Var = (rk5) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                z0v.k(p45.i0(3073), rk5Var, tfgVar, e1iVar, o7lVar);
                break;
            case 1:
                rzi.a(p45.i0(1), rk5Var, tfgVar, e1iVar, o7lVar);
                break;
            case 2:
                p2j.p(p45.i0(1), rk5Var, tfgVar, e1iVar, o7lVar);
                break;
            default:
                thj.m(p45.i0(1), rk5Var, tfgVar, e1iVar, o7lVar);
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ dge(e1i e1iVar, tfg tfgVar, o7l o7lVar, int i, byte b) {
        this.b = b;
        this.c = e1iVar;
        this.d = tfgVar;
        this.e = o7lVar;
    }
}

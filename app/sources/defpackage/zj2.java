package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class zj2 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ bpy c;
    public final /* synthetic */ cpy d;
    public final /* synthetic */ o7l e;

    public /* synthetic */ zj2(bpy bpyVar, o7l o7lVar, cpy cpyVar, int i) {
        this.b = (byte) 0;
        this.c = bpyVar;
        this.e = o7lVar;
        this.d = cpyVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        o7l o7lVar = this.e;
        cpy cpyVar = this.d;
        bpy bpyVar = this.c;
        rk5 rk5Var = (rk5) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                ak2.b(p45.i0(1), rk5Var, o7lVar, bpyVar, cpyVar);
                break;
            case 1:
                p9q.i(p45.i0(1), rk5Var, o7lVar, bpyVar, cpyVar);
                break;
            default:
                qej.n(p45.i0(1), rk5Var, o7lVar, bpyVar, cpyVar);
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ zj2(bpy bpyVar, cpy cpyVar, o7l o7lVar, int i, byte b) {
        this.b = b;
        this.c = bpyVar;
        this.d = cpyVar;
        this.e = o7lVar;
    }
}

package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class pn6 implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ rn6 c;

    public /* synthetic */ pn6(rn6 rn6Var, byte b) {
        this.b = b;
        this.c = rn6Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        x21 x21Var;
        x21 x21Var2;
        byte b = this.b;
        rn6 rn6Var = this.c;
        switch (b) {
            case 0:
                bvh bvhVarY0 = ln1.y0(rn6Var);
                if (!bvhVarY0.u && (x21Var = ((a41) evh.a(bvhVarY0)).O) != null) {
                    x21Var.j(bvhVarY0);
                }
                return Unit.a;
            case 1:
                rn6Var.x.e(true);
                break;
            case 2:
                rn6Var.x.a(true);
                break;
            case 3:
                rn6Var.x.c();
                break;
            case 4:
                bvh bvhVarY1 = ln1.y0(rn6Var);
                if (!bvhVarY1.u && (x21Var2 = ((a41) evh.a(bvhVarY1)).O) != null) {
                    x21Var2.j(bvhVarY1);
                }
                return Unit.a;
            case 5:
                rn6Var.x.o();
                break;
            case 6:
                rn6Var.t.w.c.r.b(rn6Var.y.e);
                Unit unit = Unit.a;
                break;
            default:
                x5i x5iVar = rn6Var.t;
                vmd vmdVar = rn6Var.z;
                if (x5iVar.c()) {
                    trw trwVarF = x5iVar.f();
                    if (trwVarF != null) {
                        ((ou8) trwVarF).b();
                    }
                } else {
                    vmd.a(vmdVar);
                }
                return Boolean.TRUE;
        }
        return Boolean.TRUE;
    }
}

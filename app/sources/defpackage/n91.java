package defpackage;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class n91 implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ r91 c;
    public final /* synthetic */ ejy d;

    public /* synthetic */ n91(r91 r91Var, ejy ejyVar, byte b) {
        this.b = b;
        this.c = r91Var;
        this.d = ejyVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        byte b2 = 9;
        ejy ejyVar = this.d;
        r91 r91Var = this.c;
        switch (b) {
            case 0:
                m91 m91Var = r91Var.f;
                u8 u8Var = new u8(ejyVar, (byte) 14);
                els elsVar = new els();
                r91Var.e.d("dataBuilder", m91Var, new pb(elsVar, u8Var, b2));
                Object obj = elsVar.b;
                if (obj != null) {
                    return (djy) obj;
                }
                Intrinsics.l("result");
                throw null;
            case 1:
                m91 m91Var2 = r91Var.g;
                n91 n91Var = new n91(r91Var, ejyVar, (byte) 2);
                els elsVar2 = new els();
                r91Var.e.d("positioner", m91Var2, new pb(elsVar2, n91Var, b2));
                Object obj2 = elsVar2.b;
                if (obj2 != null) {
                    return (zis) obj2;
                }
                Intrinsics.l("result");
                throw null;
            default:
                Object objInvoke = r91Var.c.invoke();
                guh guhVar = (guh) (((guh) objInvoke).h() ? objInvoke : null);
                return guhVar == null ? zis.e : ejyVar.Z(guhVar).j(guhVar.V(0L));
        }
    }
}

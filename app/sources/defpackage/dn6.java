package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class dn6 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ x5i c;

    public /* synthetic */ dn6(x5i x5iVar, byte b) {
        this.b = b;
        this.c = x5iVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        x5i x5iVar = this.c;
        switch (b) {
            case 0:
                guh guhVar = (guh) obj;
                fny fnyVarH = x5iVar.h();
                if (fnyVarH != null) {
                    fnyVarH.c = guhVar;
                }
                return Unit.a;
            case 1:
                vly vlyVar = (vly) obj;
                String str = vlyVar.a.c;
                vf1 vf1Var = x5iVar.j;
                if (!Intrinsics.f(str, vf1Var != null ? vf1Var.c : null)) {
                    x5iVar.v(rhf.None);
                    if (x5iVar.e()) {
                        ((nqw) x5iVar.t).setValue(Boolean.FALSE);
                    } else {
                        ((nqw) x5iVar.s).setValue(Boolean.FALSE);
                    }
                }
                long j = tny.b;
                x5iVar.y(j);
                x5iVar.u(j);
                x5iVar.u.invoke(vlyVar);
                f6s f6sVar = x5iVar.b;
                g6s g6sVar = f6sVar.a;
                if (g6sVar != null) {
                    g6sVar.b(f6sVar, null);
                }
                return Unit.a;
            case 2:
                x5iVar.r.b(((xeg) obj).a);
                return Unit.a;
            case 3:
                return Boolean.valueOf(x5iVar.r.b(((xeg) obj).a));
            default:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                ((nqw) x5iVar.q).setValue(bool);
                return Unit.a;
        }
    }
}

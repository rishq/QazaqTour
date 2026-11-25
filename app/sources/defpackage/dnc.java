package defpackage;

import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class dnc implements pyo {
    public static final long a = UUID.randomUUID().getLeastSignificantBits();
    public static final long b = UUID.randomUUID().getLeastSignificantBits();

    @Override // defpackage.pyo
    public final Object a(Object obj, Object obj2) {
        lk9 lk9Var;
        lk9 lk9Var2;
        bnc bncVar = (bnc) obj;
        bnc bncVar2 = (bnc) obj2;
        if (bncVar == null) {
            return new ljc(a);
        }
        if (bncVar2 == null) {
            return new mjc(b);
        }
        xpc xpcVar = bncVar.a;
        if (xpcVar instanceof cpc) {
            lk9Var = lk9.Space;
        } else if (xpcVar instanceof vpc) {
            lk9Var = lk9.None;
        } else if (xpcVar instanceof xoc) {
            lk9Var = ((xoc) xpcVar).e;
        } else {
            lk9.Companion.getClass();
            lk9Var = lk9.b;
        }
        xpc xpcVar2 = bncVar2.a;
        if ((xpcVar2 instanceof cpc) || (xpcVar2 instanceof vpc)) {
            lk9Var2 = lk9.None;
        } else {
            lk9Var2 = xpcVar2 instanceof xoc ? ((xoc) xpcVar2).d : lk9.Line;
        }
        lk9.Companion.getClass();
        lk9Var.getClass();
        lk9Var2.getClass();
        if (lk9Var.getPriority() > lk9Var2.getPriority()) {
            lk9Var = lk9Var2;
        }
        long j = bncVar.b + bncVar2.b;
        int i = cnc.a[lk9Var.ordinal()];
        if (i == 1) {
            return new kjc(0, j, 0, 62);
        }
        if (i == 2) {
            return new mjc(j);
        }
        if (i == 3) {
            return null;
        }
        k530.a();
        return null;
    }
}

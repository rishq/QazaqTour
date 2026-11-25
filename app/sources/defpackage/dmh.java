package defpackage;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class dmh implements Function0 {
    public final /* synthetic */ byte b;
    public final omh c;

    public /* synthetic */ dmh(omh omhVar, byte b) {
        this.b = b;
        this.c = omhVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        omh omhVar = this.c;
        switch (b) {
            case 0:
                lkh lkhVar = omhVar.g;
                nkh nkhVar = lkhVar.f;
                if (nb2.v.p(lkhVar, nb2.a[45])) {
                    return null;
                }
                return nkhVar;
            case 1:
                omh omhVar2 = this.c;
                return c0f.p(omhVar2, omhVar2.g.h, (nkh) omhVar2.h.getValue(), y9a.b, (a410) omhVar2.l.getValue(), true);
            case 2:
                omh omhVar3 = this.c;
                return fos.H(omhVar3) ? c0f.p(omhVar3, omhVar3.g.h, (nkh) omhVar3.h.getValue(), y9a.b, (a410) omhVar3.l.getValue(), false) : omhVar3.a();
            case 3:
                return wv7.Q(omhVar.g.c(), zms.d(omhVar.d.s()), (a410) omhVar.l.getValue(), vzd.w(omhVar) ? null : new dmh(omhVar, (byte) 6), 4);
            case 4:
                cfh cfhVar = omhVar.d;
                ieh iehVar = cfhVar instanceof ieh ? (ieh) cfhVar : null;
                a410 a410VarD = iehVar != null ? ((geh) iehVar.d.getValue()).d() : null;
                a410 a410Var = a410.d;
                return l3j.C(omhVar.g.e, a410VarD, omhVar, zms.d(cfhVar.s()));
            case 5:
                boolean zW = vzd.w(omhVar);
                lkh lkhVar2 = omhVar.g;
                if (zW) {
                    return null;
                }
                cfh cfhVar2 = omhVar.d;
                lkhVar2.getClass();
                ach achVar = uwm.z(lkhVar2).b;
                if (achVar == null) {
                    return null;
                }
                if (cfhVar2 instanceof tfh) {
                    try {
                        return ((tfh) cfhVar2).c.getDeclaredField(achVar.f);
                    } catch (NoSuchFieldException unused) {
                        return null;
                    }
                }
                StringBuilder sb = new StringBuilder("javaField is only supported for top-level properties for now: ");
                sb.append(cfhVar2);
                ktg.m(sb, lkhVar2.b, omhVar.e);
                return null;
            default:
                return omhVar.v().getReturnType();
        }
    }
}

package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class mfv {
    public final /* synthetic */ byte a;

    /* JADX WARN: Code duplicated, block: B:28:0x0070  */
    public final lfv a(fgv fgvVar) {
        kfv kfvVarV;
        kfv kfvVarV2;
        boolean z;
        boolean z2 = false;
        z2 = false;
        switch (this.a) {
            case 0:
                return new lfv(fgvVar.i().a(fgvVar.i().c), fgvVar.h().a(fgvVar.h().d), fgvVar.e() == fz6.CROSSED);
            case 1:
                return pgj.C(fgvVar, gjk.q);
            case 2:
                return pgj.C(fgvVar, fb20.p);
            default:
                lfv lfvVarG = fgvVar.g();
                if (lfvVarG == null) {
                    return pgj.C(fgvVar, gjk.q);
                }
                kfv kfvVar = lfvVarG.b;
                kfv kfvVar2 = lfvVarG.a;
                if (fgvVar.a()) {
                    kfvVarV2 = pgj.V(fgvVar, fgvVar.i(), kfvVar2);
                    kfvVarV = kfvVar;
                    kfvVar = kfvVar2;
                    kfvVar2 = kfvVarV2;
                } else {
                    kfvVarV = pgj.V(fgvVar, fgvVar.h(), kfvVar);
                    kfvVarV2 = kfvVarV;
                }
                if (Intrinsics.f(kfvVarV2, kfvVar)) {
                    return lfvVarG;
                }
                lfv lfvVar = new lfv(kfvVar2, kfvVarV, fgvVar.e() == fz6.CROSSED || (fgvVar.e() == fz6.COLLAPSED && kfvVar2.b > kfvVarV.b));
                kfv kfvVar3 = lfvVar.a;
                long j = kfvVar3.c;
                kfv kfvVar4 = lfvVar.b;
                if (j != kfvVar4.c) {
                    boolean z3 = lfvVar.c;
                    if ((z3 ? kfvVar3 : kfvVar4).b == 0) {
                        if (fgvVar.c().f.a.a.c.length() != (z3 ? kfvVar4 : kfvVar3).b) {
                            z = false;
                        } else {
                            zks zksVar = new zks();
                            zksVar.b = true;
                            fgvVar.f(new igv(zksVar, z2 ? (byte) 1 : (byte) 0));
                            z = zksVar.b;
                        }
                    } else {
                        z = false;
                    }
                } else if (kfvVar3.b == kfvVar4.b) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    String str = fgvVar.b().f.a.a.c;
                    if (fgvVar.getSize() <= 1 && fgvVar.g() != null && str.length() != 0) {
                        bev bevVarB = fgvVar.b();
                        String str2 = bevVarB.f.a.a.c;
                        int i = bevVarB.c;
                        int length = str2.length();
                        if (i == 0) {
                            int iW = iaj.W(0, str2);
                            return fgvVar.a() ? lfv.a(lfvVar, pgj.E(kfvVar3, bevVarB, iW), null, true, 2) : lfv.a(lfvVar, null, pgj.E(kfvVar4, bevVarB, iW), false, 1);
                        }
                        if (i == length) {
                            int iX = iaj.X(length, str2);
                            return fgvVar.a() ? lfv.a(lfvVar, pgj.E(kfvVar3, bevVarB, iX), null, false, 2) : lfv.a(lfvVar, null, pgj.E(kfvVar4, bevVarB, iX), true, 1);
                        }
                        lfv lfvVarG2 = fgvVar.g();
                        if (lfvVarG2 != null && lfvVarG2.c) {
                            z2 = true;
                        }
                        int iX2 = ((fgvVar.a() ? 1 : 0) ^ z2) != 0 ? iaj.X(i, str2) : iaj.W(i, str2);
                        return fgvVar.a() ? lfv.a(lfvVar, pgj.E(kfvVar3, bevVarB, iX2), null, z2, 2) : lfv.a(lfvVar, null, pgj.E(kfvVar4, bevVarB, iX2), z2, 1);
                    }
                }
                return lfvVar;
        }
    }
}

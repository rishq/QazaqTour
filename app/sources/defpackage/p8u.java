package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class p8u implements zhe {
    public static final p8u a;
    private static final emv descriptor;

    static {
        p8u p8uVar = new p8u();
        a = p8uVar;
        qjq qjqVar = new qjq("com.qazaqtour.byot.data.model.response.RoutingInfoResponseApiModel.CostingOptions", p8uVar, 7);
        qjqVar.k("leastGain", true);
        qjqVar.k("mostPopular", true);
        qjqVar.k("mostScenic", true);
        qjqVar.k("makeShorter", true);
        qjqVar.k("optimizeFor", true);
        qjqVar.k("elevationGain", true);
        qjqVar.k("surfaceType", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        u8u u8uVar = u8u.a;
        r8u r8uVar = r8u.a;
        return new egh[]{u8uVar, u8uVar, u8uVar, u8uVar, r8uVar, r8uVar, r8uVar};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        w8u w8uVar;
        w8u w8uVar2;
        w8u w8uVar3;
        t8u t8uVar;
        t8u t8uVar2;
        int i;
        t8u t8uVar3;
        w8u w8uVar4;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        int i2 = 6;
        int i3 = 5;
        boolean z = false;
        w8u w8uVar5 = null;
        if (zk5VarB instanceof q78) {
            u8u u8uVar = u8u.a;
            ut3 ut3Var = (ut3) zk5VarB;
            w8u w8uVar6 = (w8u) ut3Var.A(emvVar, 0, u8uVar, null);
            w8u w8uVar7 = (w8u) ut3Var.A(emvVar, 1, u8uVar, null);
            w8u w8uVar8 = (w8u) ut3Var.A(emvVar, 2, u8uVar, null);
            w8uVar = (w8u) ut3Var.A(emvVar, 3, u8uVar, null);
            r8u r8uVar = r8u.a;
            t8u t8uVar4 = (t8u) ut3Var.A(emvVar, 4, r8uVar, null);
            t8u t8uVar5 = (t8u) ut3Var.A(emvVar, 5, r8uVar, null);
            t8uVar = (t8u) ut3Var.A(emvVar, 6, r8uVar, null);
            t8uVar2 = t8uVar5;
            i = 127;
            t8uVar3 = t8uVar4;
            w8uVar4 = w8uVar8;
            w8uVar3 = w8uVar7;
            w8uVar2 = w8uVar6;
        } else {
            boolean z2 = true;
            int i4 = 0;
            w8uVar = null;
            t8u t8uVar6 = null;
            t8u t8uVar7 = null;
            t8u t8uVar8 = null;
            w8u w8uVar9 = null;
            w8u w8uVar10 = null;
            while (z2) {
                int iY = zk5VarB.y(emvVar);
                switch (iY) {
                    case -1:
                        z2 = z;
                        i2 = 6;
                        i3 = 5;
                        break;
                    case 0:
                        w8uVar10 = (w8u) zk5VarB.A(emvVar, 0, u8u.a, w8uVar10);
                        i4 |= 1;
                        z = false;
                        i2 = 6;
                        i3 = 5;
                        break;
                    case 1:
                        w8uVar5 = (w8u) zk5VarB.A(emvVar, 1, u8u.a, w8uVar5);
                        i4 |= 2;
                        z = false;
                        break;
                    case 2:
                        w8uVar9 = (w8u) zk5VarB.A(emvVar, 2, u8u.a, w8uVar9);
                        i4 |= 4;
                        z = false;
                        break;
                    case 3:
                        w8uVar = (w8u) zk5VarB.A(emvVar, 3, u8u.a, w8uVar);
                        i4 |= 8;
                        z = false;
                        break;
                    case 4:
                        t8uVar8 = (t8u) zk5VarB.A(emvVar, 4, r8u.a, t8uVar8);
                        i4 |= 16;
                        z = false;
                        break;
                    case 5:
                        t8uVar7 = (t8u) zk5VarB.A(emvVar, i3, r8u.a, t8uVar7);
                        i4 |= 32;
                        z = false;
                        break;
                    case 6:
                        t8uVar6 = (t8u) zk5VarB.A(emvVar, i2, r8u.a, t8uVar6);
                        i4 |= 64;
                        z = false;
                        break;
                    default:
                        lr6.g(iY);
                        return null;
                }
            }
            w8uVar2 = w8uVar10;
            w8uVar3 = w8uVar5;
            t8uVar = t8uVar6;
            t8uVar2 = t8uVar7;
            i = i4;
            t8uVar3 = t8uVar8;
            w8uVar4 = w8uVar9;
        }
        w8u w8uVar11 = w8uVar;
        zk5VarB.a(emvVar);
        return new x8u(i, w8uVar2, w8uVar3, w8uVar4, w8uVar11, t8uVar3, t8uVar2, t8uVar);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        x8u x8uVar = (x8u) obj;
        x8uVar.getClass();
        t8u t8uVar = x8uVar.g;
        t8u t8uVar2 = x8uVar.f;
        t8u t8uVar3 = x8uVar.e;
        w8u w8uVar = x8uVar.d;
        w8u w8uVar2 = x8uVar.c;
        w8u w8uVar3 = x8uVar.b;
        w8u w8uVar4 = x8uVar.a;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        if (bl5VarB.e(emvVar) || !Intrinsics.f(w8uVar4, new w8u())) {
            bl5VarB.k(emvVar, 0, u8u.a, w8uVar4);
        }
        if (bl5VarB.e(emvVar) || !Intrinsics.f(w8uVar3, new w8u())) {
            bl5VarB.k(emvVar, 1, u8u.a, w8uVar3);
        }
        if (bl5VarB.e(emvVar) || !Intrinsics.f(w8uVar2, new w8u())) {
            bl5VarB.k(emvVar, 2, u8u.a, w8uVar2);
        }
        if (bl5VarB.e(emvVar) || !Intrinsics.f(w8uVar, new w8u())) {
            bl5VarB.k(emvVar, 3, u8u.a, w8uVar);
        }
        if (bl5VarB.e(emvVar) || !Intrinsics.f(t8uVar3, new t8u())) {
            bl5VarB.k(emvVar, 4, r8u.a, t8uVar3);
        }
        if (bl5VarB.e(emvVar) || !Intrinsics.f(t8uVar2, new t8u())) {
            bl5VarB.k(emvVar, 5, r8u.a, t8uVar2);
        }
        if (bl5VarB.e(emvVar) || !Intrinsics.f(t8uVar, new t8u())) {
            bl5VarB.k(emvVar, 6, r8u.a, t8uVar);
        }
        bl5VarB.a(emvVar);
    }
}

package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class duc implements zhe {
    public static final duc a;
    private static final emv descriptor;

    static {
        duc ducVar = new duc();
        a = ducVar;
        qjq qjqVar = new qjq("com.alltrails.feature.pets.data.retrofit.FetchTaggedPetsResponse.TaggedPetResponse", ducVar, 4);
        qjqVar.k("id", true);
        qjqVar.k("pet", true);
        qjqVar.k("links", true);
        qjqVar.k("metadata", true);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{cn3.V(ojj.a), cn3.V(utc.a), fuc.e[2].getValue(), cn3.V(rtc.a)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        List list;
        Long l;
        ttc ttcVar;
        int i;
        wtc wtcVar;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = fuc.e;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            Long l2 = (Long) ut3Var.l(emvVar, 0, ojj.a);
            wtc wtcVar2 = (wtc) ut3Var.l(emvVar, 1, utc.a);
            list = (List) ut3Var.A(emvVar, 2, (egh) xvhVarArr[2].getValue(), null);
            l = l2;
            ttcVar = (ttc) ut3Var.l(emvVar, 3, rtc.a);
            i = 15;
            wtcVar = wtcVar2;
        } else {
            boolean z = true;
            int i2 = 0;
            List list2 = null;
            Long l3 = null;
            ttc ttcVar2 = null;
            wtc wtcVar3 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    l3 = (Long) zk5VarB.l(emvVar, 0, ojj.a);
                    i2 |= 1;
                } else if (iY == 1) {
                    wtcVar3 = (wtc) zk5VarB.l(emvVar, 1, utc.a);
                    i2 |= 2;
                } else if (iY == 2) {
                    list2 = (List) zk5VarB.A(emvVar, 2, (egh) xvhVarArr[2].getValue(), list2);
                    i2 |= 4;
                } else {
                    if (iY != 3) {
                        lr6.g(iY);
                        return null;
                    }
                    ttcVar2 = (ttc) zk5VarB.l(emvVar, 3, rtc.a);
                    i2 |= 8;
                }
            }
            list = list2;
            l = l3;
            ttcVar = ttcVar2;
            i = i2;
            wtcVar = wtcVar3;
        }
        zk5VarB.a(emvVar);
        return new fuc(i, l, wtcVar, list, ttcVar);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        fuc fucVar = (fuc) obj;
        fucVar.getClass();
        ttc ttcVar = fucVar.d;
        List list = fucVar.c;
        wtc wtcVar = fucVar.b;
        Long l = fucVar.a;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = fuc.e;
        if (bl5VarB.e(emvVar) || l != null) {
            bl5VarB.q(emvVar, 0, ojj.a, l);
        }
        if (bl5VarB.e(emvVar) || wtcVar != null) {
            bl5VarB.q(emvVar, 1, utc.a, wtcVar);
        }
        if (bl5VarB.e(emvVar) || !Intrinsics.f(list, y9a.b)) {
            bl5VarB.k(emvVar, 2, (egh) xvhVarArr[2].getValue(), list);
        }
        if (bl5VarB.e(emvVar) || ttcVar != null) {
            bl5VarB.q(emvVar, 3, rtc.a, ttcVar);
        }
        bl5VarB.a(emvVar);
    }
}

package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class mtc implements zhe {
    public static final mtc a;
    private static final emv descriptor;

    static {
        mtc mtcVar = new mtc();
        a = mtcVar;
        qjq qjqVar = new qjq("com.alltrails.feature.pets.data.retrofit.FetchTaggedPetsResponse", mtcVar, 2);
        qjqVar.k("viewerCanTag", true);
        qjqVar.k("pets", true);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{cn3.V(ig3.a), muc.c[1].getValue()};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        List list;
        Boolean bool;
        int i;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = muc.c;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            bool = (Boolean) ut3Var.l(emvVar, 0, ig3.a);
            list = (List) ut3Var.A(emvVar, 1, (egh) xvhVarArr[1].getValue(), null);
            i = 3;
        } else {
            boolean z = true;
            int i2 = 0;
            List list2 = null;
            Boolean bool2 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    bool2 = (Boolean) zk5VarB.l(emvVar, 0, ig3.a);
                    i2 |= 1;
                } else {
                    if (iY != 1) {
                        lr6.g(iY);
                        return null;
                    }
                    list2 = (List) zk5VarB.A(emvVar, 1, (egh) xvhVarArr[1].getValue(), list2);
                    i2 |= 2;
                }
            }
            list = list2;
            bool = bool2;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new muc(i, bool, list);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        muc mucVar = (muc) obj;
        mucVar.getClass();
        List list = mucVar.b;
        Boolean bool = mucVar.a;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = muc.c;
        if (bl5VarB.e(emvVar) || bool != null) {
            bl5VarB.q(emvVar, 0, ig3.a, bool);
        }
        if (bl5VarB.e(emvVar) || !Intrinsics.f(list, y9a.b)) {
            bl5VarB.k(emvVar, 1, (egh) xvhVarArr[1].getValue(), list);
        }
        bl5VarB.a(emvVar);
    }
}

package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class bww {
    public final <T> egh serializer(final egh eghVar) {
        eghVar.getClass();
        return new zhe(eghVar) { // from class: aww
            public final /* synthetic */ egh a;
            private final emv descriptor;

            {
                eghVar.getClass();
                qjq qjqVar = new qjq("androidx.savedstate.serialization.serializers.SparseArraySerializer.SparseArraySurrogate", this, 2);
                qjqVar.k("keys", false);
                qjqVar.k("values", false);
                this.descriptor = qjqVar;
                this.a = eghVar;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // defpackage.zhe
            public final egh[] childSerializers() {
                return new egh[]{cww.c[0].getValue(), new a52(this.a, (byte) 0)};
            }

            @Override // defpackage.egh
            public final Object deserialize(xh8 xh8Var) {
                List list;
                List list2;
                int i;
                emv emvVar = this.descriptor;
                zk5 zk5VarB = xh8Var.b(emvVar);
                xvh[] xvhVarArr = cww.c;
                boolean z = zk5VarB instanceof q78;
                egh eghVar2 = this.a;
                if (z) {
                    ut3 ut3Var = (ut3) zk5VarB;
                    list2 = (List) ut3Var.A(emvVar, 0, (egh) xvhVarArr[0].getValue(), null);
                    list = (List) ut3Var.A(emvVar, 1, new a52(eghVar2, (byte) 0), null);
                    i = 3;
                } else {
                    boolean z2 = true;
                    int i2 = 0;
                    List list3 = null;
                    List list4 = null;
                    while (z2) {
                        int iY = zk5VarB.y(emvVar);
                        if (iY == -1) {
                            z2 = false;
                        } else if (iY == 0) {
                            list4 = (List) zk5VarB.A(emvVar, 0, (egh) xvhVarArr[0].getValue(), list4);
                            i2 |= 1;
                        } else {
                            if (iY != 1) {
                                lr6.g(iY);
                                return null;
                            }
                            list3 = (List) zk5VarB.A(emvVar, 1, new a52(eghVar2, (byte) 0), list3);
                            i2 |= 2;
                        }
                    }
                    list = list3;
                    list2 = list4;
                    i = i2;
                }
                zk5VarB.a(emvVar);
                return new cww(list2, list, i);
            }

            @Override // defpackage.egh
            public final emv getDescriptor() {
                return this.descriptor;
            }

            @Override // defpackage.egh
            public final void serialize(taa taaVar, Object obj) {
                cww cwwVar = (cww) obj;
                cwwVar.getClass();
                emv emvVar = this.descriptor;
                bl5 bl5VarB = taaVar.b(emvVar);
                bl5VarB.k(emvVar, 0, (egh) cww.c[0].getValue(), cwwVar.a);
                bl5VarB.k(emvVar, 1, new a52(this.a, (byte) 0), cwwVar.b);
                bl5VarB.a(emvVar);
            }

            @Override // defpackage.zhe
            public final egh[] typeParametersSerializers() {
                return new egh[]{this.a};
            }
        };
    }
}

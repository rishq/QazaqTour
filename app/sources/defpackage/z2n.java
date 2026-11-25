package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class z2n {
    public final <T> egh serializer(final egh eghVar) {
        eghVar.getClass();
        return new zhe(eghVar) { // from class: y2n
            public final /* synthetic */ egh a;
            private final emv descriptor;

            {
                eghVar.getClass();
                qjq qjqVar = new qjq("com.qazaqtour.byot.data.nigel.model.NigelStatusApiModel", this, 5);
                qjqVar.k("task_id", false);
                qjqVar.k("state", false);
                qjqVar.k("result", true);
                qjqVar.k("failure", true);
                qjqVar.k("progress", true);
                this.descriptor = qjqVar;
                this.a = eghVar;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // defpackage.zhe
            public final egh[] childSerializers() {
                return new egh[]{gdx.a, a3n.f[1].getValue(), cn3.V(this.a), cn3.V(e2n.a), cn3.V(d3n.a)};
            }

            @Override // defpackage.egh
            public final Object deserialize(xh8 xh8Var) {
                Object obj;
                i3n i3nVar;
                f3n f3nVar;
                g2n g2nVar;
                int i;
                String str;
                emv emvVar = this.descriptor;
                zk5 zk5VarB = xh8Var.b(emvVar);
                xvh[] xvhVarArr = a3n.f;
                boolean z = zk5VarB instanceof q78;
                egh eghVar2 = this.a;
                Object obj2 = null;
                if (z) {
                    ut3 ut3Var = (ut3) zk5VarB;
                    String strB = ut3Var.B();
                    i3n i3nVar2 = (i3n) ut3Var.A(emvVar, 1, (egh) xvhVarArr[1].getValue(), null);
                    Object objL = ut3Var.l(emvVar, 2, eghVar2);
                    g2n g2nVar2 = (g2n) ut3Var.l(emvVar, 3, e2n.a);
                    obj = objL;
                    i3nVar = i3nVar2;
                    f3nVar = (f3n) ut3Var.l(emvVar, 4, d3n.a);
                    g2nVar = g2nVar2;
                    i = 31;
                    str = strB;
                } else {
                    boolean z2 = true;
                    Object objL2 = null;
                    i3n i3nVar3 = null;
                    f3n f3nVar2 = null;
                    g2n g2nVar3 = null;
                    String strJ = null;
                    int i2 = 0;
                    while (z2) {
                        obj2 = obj2;
                        int iY = zk5VarB.y(emvVar);
                        if (iY == -1) {
                            z2 = false;
                        } else if (iY == 0) {
                            strJ = zk5VarB.j(emvVar, 0);
                            i2 |= 1;
                        } else if (iY == 1) {
                            i3nVar3 = (i3n) zk5VarB.A(emvVar, 1, (egh) xvhVarArr[1].getValue(), i3nVar3);
                            i2 |= 2;
                        } else if (iY == 2) {
                            objL2 = zk5VarB.l(emvVar, 2, eghVar2);
                            i2 |= 4;
                        } else if (iY == 3) {
                            g2nVar3 = (g2n) zk5VarB.l(emvVar, 3, e2n.a);
                            i2 |= 8;
                        } else {
                            if (iY != 4) {
                                lr6.g(iY);
                                return obj2;
                            }
                            f3nVar2 = (f3n) zk5VarB.l(emvVar, 4, d3n.a);
                            i2 |= 16;
                        }
                    }
                    obj = objL2;
                    i3nVar = i3nVar3;
                    f3nVar = f3nVar2;
                    g2nVar = g2nVar3;
                    i = i2;
                    str = strJ;
                }
                zk5VarB.a(emvVar);
                return new a3n(i, str, i3nVar, obj, g2nVar, f3nVar);
            }

            @Override // defpackage.egh
            public final emv getDescriptor() {
                return this.descriptor;
            }

            @Override // defpackage.egh
            public final void serialize(taa taaVar, Object obj) {
                a3n a3nVar = (a3n) obj;
                a3nVar.getClass();
                emv emvVar = this.descriptor;
                bl5 bl5VarB = taaVar.b(emvVar);
                xvh[] xvhVarArr = a3n.f;
                String str = a3nVar.a;
                f3n f3nVar = a3nVar.e;
                g2n g2nVar = a3nVar.d;
                Object obj2 = a3nVar.c;
                bl5VarB.p(emvVar, 0, str);
                bl5VarB.k(emvVar, 1, (egh) xvhVarArr[1].getValue(), a3nVar.b);
                if (bl5VarB.e(emvVar) || obj2 != null) {
                    bl5VarB.q(emvVar, 2, this.a, obj2);
                }
                if (bl5VarB.e(emvVar) || g2nVar != null) {
                    bl5VarB.q(emvVar, 3, e2n.a, g2nVar);
                }
                if (bl5VarB.e(emvVar) || f3nVar != null) {
                    bl5VarB.q(emvVar, 4, d3n.a, f3nVar);
                }
                bl5VarB.a(emvVar);
            }

            @Override // defpackage.zhe
            public final egh[] typeParametersSerializers() {
                return new egh[]{this.a};
            }
        };
    }
}

package defpackage;

import io.ktor.http.LinkHeader;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class hsa {
    public final <T> egh serializer(final egh eghVar) {
        eghVar.getClass();
        return new zhe(eghVar) { // from class: gsa
            public final /* synthetic */ egh a;
            private final emv descriptor;

            {
                eghVar.getClass();
                qjq qjqVar = new qjq("io.embrace.android.embracesdk.internal.payload.Envelope", this, 5);
                qjqVar.k("resource", true);
                qjqVar.k("metadata", true);
                qjqVar.k("version", true);
                qjqVar.k(LinkHeader.Parameters.Type, true);
                qjqVar.k("data", false);
                this.descriptor = qjqVar;
                this.a = eghVar;
            }

            @Override // defpackage.zhe
            public final egh[] childSerializers() {
                egh eghVarV = cn3.V(osa.a);
                egh eghVarV2 = cn3.V(jsa.a);
                gdx gdxVar = gdx.a;
                return new egh[]{eghVarV, eghVarV2, cn3.V(gdxVar), cn3.V(gdxVar), this.a};
            }

            @Override // defpackage.egh
            public final Object deserialize(xh8 xh8Var) {
                Object objA;
                nsa nsaVar;
                String str;
                int i;
                String str2;
                lsa lsaVar;
                emv emvVar = this.descriptor;
                zk5 zk5VarB = xh8Var.b(emvVar);
                boolean z = zk5VarB instanceof q78;
                egh eghVar2 = this.a;
                Object obj = null;
                if (z) {
                    ut3 ut3Var = (ut3) zk5VarB;
                    nsa nsaVar2 = (nsa) ut3Var.l(emvVar, 0, osa.a);
                    lsa lsaVar2 = (lsa) ut3Var.l(emvVar, 1, jsa.a);
                    gdx gdxVar = gdx.a;
                    String str3 = (String) ut3Var.l(emvVar, 2, gdxVar);
                    String str4 = (String) ut3Var.l(emvVar, 3, gdxVar);
                    objA = ut3Var.A(emvVar, 4, eghVar2, null);
                    nsaVar = nsaVar2;
                    str = str4;
                    i = 31;
                    str2 = str3;
                    lsaVar = lsaVar2;
                } else {
                    boolean z2 = true;
                    int i2 = 0;
                    Object objA2 = null;
                    nsa nsaVar3 = null;
                    String str5 = null;
                    String str6 = null;
                    lsa lsaVar3 = null;
                    while (z2) {
                        obj = obj;
                        int iY = zk5VarB.y(emvVar);
                        if (iY == -1) {
                            z2 = false;
                        } else if (iY == 0) {
                            nsaVar3 = (nsa) zk5VarB.l(emvVar, 0, osa.a);
                            i2 |= 1;
                        } else if (iY == 1) {
                            lsaVar3 = (lsa) zk5VarB.l(emvVar, 1, jsa.a);
                            i2 |= 2;
                        } else if (iY == 2) {
                            str6 = (String) zk5VarB.l(emvVar, 2, gdx.a);
                            i2 |= 4;
                        } else if (iY == 3) {
                            str5 = (String) zk5VarB.l(emvVar, 3, gdx.a);
                            i2 |= 8;
                        } else {
                            if (iY != 4) {
                                lr6.g(iY);
                                return obj;
                            }
                            objA2 = zk5VarB.A(emvVar, 4, eghVar2, objA2);
                            i2 |= 16;
                        }
                    }
                    objA = objA2;
                    nsaVar = nsaVar3;
                    str = str5;
                    i = i2;
                    str2 = str6;
                    lsaVar = lsaVar3;
                }
                zk5VarB.a(emvVar);
                return new isa(i, nsaVar, lsaVar, str2, str, objA);
            }

            @Override // defpackage.egh
            public final emv getDescriptor() {
                return this.descriptor;
            }

            @Override // defpackage.egh
            public final void serialize(taa taaVar, Object obj) {
                isa isaVar = (isa) obj;
                isaVar.getClass();
                String str = isaVar.d;
                String str2 = isaVar.c;
                lsa lsaVar = isaVar.b;
                nsa nsaVar = isaVar.a;
                emv emvVar = this.descriptor;
                bl5 bl5VarB = taaVar.b(emvVar);
                if (bl5VarB.e(emvVar) || nsaVar != null) {
                    bl5VarB.q(emvVar, 0, osa.a, nsaVar);
                }
                if (bl5VarB.e(emvVar) || lsaVar != null) {
                    bl5VarB.q(emvVar, 1, jsa.a, lsaVar);
                }
                if (bl5VarB.e(emvVar) || str2 != null) {
                    bl5VarB.q(emvVar, 2, gdx.a, str2);
                }
                if (bl5VarB.e(emvVar) || str != null) {
                    bl5VarB.q(emvVar, 3, gdx.a, str);
                }
                bl5VarB.k(emvVar, 4, this.a, isaVar.e);
                bl5VarB.a(emvVar);
            }

            @Override // defpackage.zhe
            public final egh[] typeParametersSerializers() {
                return new egh[]{this.a};
            }
        };
    }
}

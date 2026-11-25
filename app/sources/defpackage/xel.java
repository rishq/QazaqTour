package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class xel {
    public final <T> egh serializer(final egh eghVar) {
        eghVar.getClass();
        return new zhe(eghVar) { // from class: wel
            public final /* synthetic */ egh a;
            private final emv descriptor;

            {
                eghVar.getClass();
                qjq qjqVar = new qjq("alltrails.kmp.model.polyline.MultiPolyline", this, 1);
                qjqVar.k("polylines", false);
                this.descriptor = qjqVar;
                this.a = eghVar;
            }

            @Override // defpackage.zhe
            public final egh[] childSerializers() {
                return new egh[]{new a52(wtq.Companion.serializer(this.a), (byte) 0)};
            }

            @Override // defpackage.egh
            public final Object deserialize(xh8 xh8Var) {
                List list;
                emv emvVar = this.descriptor;
                zk5 zk5VarB = xh8Var.b(emvVar);
                boolean z = zk5VarB instanceof q78;
                egh eghVar2 = this.a;
                int i = 1;
                if (z) {
                    list = (List) ((ut3) zk5VarB).A(emvVar, 0, new a52(wtq.Companion.serializer(eghVar2), (byte) 0), null);
                } else {
                    boolean z2 = true;
                    int i2 = 0;
                    List list2 = null;
                    while (z2) {
                        int iY = zk5VarB.y(emvVar);
                        if (iY == -1) {
                            z2 = false;
                        } else {
                            if (iY != 0) {
                                lr6.g(iY);
                                return null;
                            }
                            list2 = (List) zk5VarB.A(emvVar, 0, new a52(wtq.Companion.serializer(eghVar2), (byte) 0), list2);
                            i2 = 1;
                        }
                    }
                    list = list2;
                    i = i2;
                }
                zk5VarB.a(emvVar);
                return new yel(i, list);
            }

            @Override // defpackage.egh
            public final emv getDescriptor() {
                return this.descriptor;
            }

            @Override // defpackage.egh
            public final void serialize(taa taaVar, Object obj) {
                yel yelVar = (yel) obj;
                yelVar.getClass();
                emv emvVar = this.descriptor;
                bl5 bl5VarB = taaVar.b(emvVar);
                bl5VarB.k(emvVar, 0, new a52(wtq.Companion.serializer(this.a), (byte) 0), yelVar.b);
                bl5VarB.a(emvVar);
            }

            @Override // defpackage.zhe
            public final egh[] typeParametersSerializers() {
                return new egh[]{this.a};
            }
        };
    }
}

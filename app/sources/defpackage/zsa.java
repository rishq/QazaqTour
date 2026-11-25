package defpackage;

import java.util.Iterator;
import java.util.List;
import kotlin.sequences.Sequence;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class zsa implements x6c {
    @Override // defpackage.x6c
    public final v6c a() {
        return v6c.SUCCESS_ONLY;
    }

    @Override // defpackage.x6c
    public final w6c b(cw3 cw3Var, cw3 cw3Var2, x9l x9lVar) {
        cw3Var.getClass();
        cw3Var2.getClass();
        if (cw3Var2 instanceof n6h) {
            n6h n6hVar = (n6h) cw3Var2;
            if (n6hVar.getTypeParameters().isEmpty()) {
                qqo qqoVarI = rqo.i(cw3Var, cw3Var2);
                if ((qqoVarI != null ? qqoVarI.c() : null) != null) {
                    return w6c.UNKNOWN;
                }
                List listX = n6hVar.x();
                listX.getClass();
                xo00 xo00VarO = zlv.o(new rz4(listX, (byte) 0), a29.v);
                vmh vmhVar = n6hVar.i;
                vmhVar.getClass();
                Sequence sequenceS = w52.s(new Sequence[]{xo00VarO, new v52(vmhVar, (byte) 2)});
                sequenceS.getClass();
                s6d s6dVarC = vlv.c(sequenceS, new qhv((byte) 5));
                e3s e3sVar = n6hVar.k;
                List listK = iz4.k(e3sVar != null ? ((awh) e3sVar).getType() : null);
                listK.getClass();
                Sequence sequenceS2 = w52.s(new Sequence[]{s6dVarC, new rz4(listK, (byte) 0)});
                sequenceS2.getClass();
                Iterator it = vlv.c(sequenceS2, new qhv((byte) 5)).iterator();
                while (true) {
                    r6d r6dVar = (r6d) it;
                    if (!r6dVar.hasNext()) {
                        cw3 cw3VarBuild = (cw3) cw3Var.e(new m410(new qzr()));
                        if (cw3VarBuild == null) {
                            return w6c.UNKNOWN;
                        }
                        if (cw3VarBuild instanceof gcw) {
                            gcw gcwVar = (gcw) cw3VarBuild;
                            if (!gcwVar.getTypeParameters().isEmpty()) {
                                cw3VarBuild = gcwVar.b0().R(y9a.b).build();
                                cw3VarBuild.getClass();
                            }
                        }
                        pqo pqoVarC = rqo.c.n(cw3VarBuild, cw3Var2, false).c();
                        pqoVarC.getClass();
                        return ysa.a[pqoVarC.ordinal()] == 1 ? w6c.OVERRIDABLE : w6c.UNKNOWN;
                    }
                    vmh vmhVar2 = (vmh) r6dVar.next();
                    if (!vmhVar2.R().isEmpty() && !(vmhVar2.g0() instanceof rzr)) {
                        return w6c.UNKNOWN;
                    }
                }
            }
        }
        return w6c.UNKNOWN;
    }
}

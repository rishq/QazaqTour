package defpackage;

import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b4s implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ c4s c;
    public final /* synthetic */ cpy d;

    public /* synthetic */ b4s(c4s c4sVar, cpy cpyVar, byte b) {
        this.b = b;
        this.c = c4sVar;
        this.d = cpyVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        cpy cpyVar = this.d;
        c4s c4sVar = this.c;
        byte b2 = 1;
        switch (b) {
            case 0:
                fhx fhxVar = (fhx) obj;
                b96 b96Var = (b96) obj2;
                fhxVar.getClass();
                int i = ((znk) CollectionsKt.U(fhxVar.j(nkg.Measure, new gh5(true, -208692271, new b4s(c4sVar, cpyVar, b2))))).S(b96.a(b96Var.a, 0, Integer.MAX_VALUE, 0, 0, 12)).b;
                long j = b96Var.a;
                jdq jdqVarS = ((znk) CollectionsKt.U(fhxVar.j(nkg.Content, new gh5(true, -1114465401, new q1r(c4sVar, cpyVar, i <= b96.h(j), (byte) 2))))).S(j);
                return ook.w0(fhxVar, jdqVarS.b, jdqVarS.c, new c53(jdqVarS, (byte) 23));
            default:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    bti.o(c4sVar, cpyVar, wceVar, 0);
                } else {
                    wceVar.w0();
                }
                return Unit.a;
        }
    }
}

package defpackage;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class kok extends unh implements Function0 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ lok i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kok(lok lokVar, byte b) {
        super(0);
        this.h = b;
        this.i = lokVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.h;
        lok lokVar = this.i;
        switch (b) {
            case 0:
                fvh fvhVar = lokVar.g;
                fvhVar.i = 0;
                cil cilVarA = fvhVar.a.A();
                Object[] objArr = cilVarA.b;
                int i = cilVarA.d;
                for (int i2 = 0; i2 < i; i2++) {
                    lok lokVar2 = ((bvh) objArr[i2]).H.p;
                    lokVar2.i = lokVar2.j;
                    lokVar2.j = Integer.MAX_VALUE;
                    lokVar2.v = false;
                    if (lokVar2.m == zuh.InLayoutBlock) {
                        lokVar2.m = zuh.NotUsed;
                    }
                }
                bvh bvhVar = fvhVar.a;
                bvh bvhVar2 = fvhVar.a;
                cil cilVarA2 = bvhVar.A();
                Object[] objArr2 = cilVarA2.b;
                int i3 = cilVarA2.d;
                for (int i4 = 0; i4 < i3; i4++) {
                    ((bvh) objArr2[i4]).H.p.z.d = false;
                    Unit unit = Unit.a;
                }
                if (lokVar.D().l) {
                    List listO = bvhVar2.o();
                    int size = listO.size();
                    for (int i5 = 0; i5 < size; i5++) {
                        ((w4n) ((bvh) ((ail) listO).get(i5)).G.e).l = true;
                    }
                }
                lokVar.D().Q0().b();
                if (lokVar.D().l) {
                    List listO2 = bvhVar2.o();
                    int size2 = listO2.size();
                    for (int i6 = 0; i6 < size2; i6++) {
                        ((w4n) ((bvh) ((ail) listO2).get(i6)).G.e).l = false;
                    }
                }
                cil cilVarA3 = bvhVar2.A();
                Object[] objArr3 = cilVarA3.b;
                int i7 = cilVarA3.d;
                for (int i8 = 0; i8 < i7; i8++) {
                    bvh bvhVar3 = (bvh) objArr3[i8];
                    fvh fvhVar2 = bvhVar3.H;
                    if (fvhVar2.p.i != bvhVar3.x()) {
                        bvhVar2.P();
                        bvhVar2.D();
                        if (bvhVar3.x() == Integer.MAX_VALUE) {
                            if (fvhVar2.c || j740.K(bvhVar3)) {
                                jkj jkjVar = fvhVar2.q;
                                jkjVar.getClass();
                                jkjVar.Q0(false);
                            }
                            fvhVar2.p.X0();
                        }
                    }
                }
                cil cilVarA4 = bvhVar2.A();
                Object[] objArr4 = cilVarA4.b;
                int i9 = cilVarA4.d;
                for (int i10 = 0; i10 < i9; i10++) {
                    cvh cvhVar = ((bvh) objArr4[i10]).H.p.z;
                    cvhVar.e = cvhVar.d;
                    Unit unit2 = Unit.a;
                }
                break;
            case 1:
                lokVar.g.a().S(lokVar.D);
                break;
            default:
                fvh fvhVar3 = lokVar.g;
                w4n w4nVar = fvhVar3.a().r;
                idq placementScope = w4nVar != null ? w4nVar.m : ((a41) evh.a(fvhVar3.a)).getPlacementScope();
                Function1 function1 = lokVar.I;
                m4f m4fVar = lokVar.J;
                if (m4fVar != null) {
                    w4n w4nVarA = fvhVar3.a();
                    long j = lokVar.K;
                    float f = lokVar.L;
                    placementScope.g(w4nVarA);
                    w4nVarA.h0(mug.d(j, w4nVarA.f), f, m4fVar);
                } else if (function1 == null) {
                    w4n w4nVarA2 = fvhVar3.a();
                    long j2 = lokVar.K;
                    float f2 = lokVar.L;
                    placementScope.g(w4nVarA2);
                    w4nVarA2.i0(mug.d(j2, w4nVarA2.f), f2, null);
                } else {
                    w4n w4nVarA3 = fvhVar3.a();
                    long j3 = lokVar.K;
                    float f3 = lokVar.L;
                    placementScope.g(w4nVarA3);
                    w4nVarA3.i0(mug.d(j3, w4nVarA3.f), f3, function1);
                }
                break;
        }
        return Unit.a;
    }
}

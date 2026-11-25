package defpackage;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ikj extends unh implements Function0 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ jkj i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ikj(jkj jkjVar, byte b) {
        super(0);
        this.h = b;
        this.i = jkjVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ekj ekjVarG1;
        byte b = this.h;
        jkj jkjVar = this.i;
        switch (b) {
            case 0:
                fvh fvhVar = jkjVar.g;
                fvhVar.h = 0;
                cil cilVarA = fvhVar.a.A();
                Object[] objArr = cilVarA.b;
                int i = cilVarA.d;
                for (int i2 = 0; i2 < i; i2++) {
                    jkj jkjVar2 = ((bvh) objArr[i2]).H.q;
                    jkjVar2.getClass();
                    jkjVar2.i = jkjVar2.j;
                    jkjVar2.j = Integer.MAX_VALUE;
                    if (jkjVar2.k == zuh.InLayoutBlock) {
                        jkjVar2.k = zuh.NotUsed;
                    }
                }
                bvh bvhVar = fvhVar.a;
                bvh bvhVar2 = fvhVar.a;
                cil cilVarA2 = bvhVar.A();
                Object[] objArr2 = cilVarA2.b;
                int i3 = cilVarA2.d;
                for (int i4 = 0; i4 < i3; i4++) {
                    jkj jkjVar3 = ((bvh) objArr2[i4]).H.q;
                    jkjVar3.getClass();
                    jkjVar3.t.d = false;
                    Unit unit = Unit.a;
                }
                rmg rmgVar = jkjVar.D().U;
                if (rmgVar != null) {
                    boolean z = rmgVar.l;
                    List listO = bvhVar2.o();
                    int size = listO.size();
                    for (int i5 = 0; i5 < size; i5++) {
                        ekj ekjVarG2 = ((w4n) ((bvh) ((ail) listO).get(i5)).G.e).g1();
                        if (ekjVarG2 != null) {
                            ekjVarG2.l = z;
                        }
                    }
                }
                rmg rmgVar2 = jkjVar.D().U;
                rmgVar2.getClass();
                rmgVar2.Q0().b();
                if (jkjVar.D().U != null) {
                    List listO2 = bvhVar2.o();
                    int size2 = listO2.size();
                    for (int i6 = 0; i6 < size2; i6++) {
                        ekj ekjVarG3 = ((w4n) ((bvh) ((ail) listO2).get(i6)).G.e).g1();
                        if (ekjVarG3 != null) {
                            ekjVarG3.l = false;
                        }
                    }
                }
                cil cilVarA3 = bvhVar2.A();
                Object[] objArr3 = cilVarA3.b;
                int i7 = cilVarA3.d;
                for (int i8 = 0; i8 < i7; i8++) {
                    jkj jkjVar4 = ((bvh) objArr3[i8]).H.q;
                    jkjVar4.getClass();
                    int i9 = jkjVar4.i;
                    int i10 = jkjVar4.j;
                    if (i9 != i10 && i10 == Integer.MAX_VALUE) {
                        jkjVar4.Q0(true);
                    }
                }
                cil cilVarA4 = bvhVar2.A();
                Object[] objArr4 = cilVarA4.b;
                int i11 = cilVarA4.d;
                for (int i12 = 0; i12 < i11; i12++) {
                    jkj jkjVar5 = ((bvh) objArr4[i12]).H.q;
                    jkjVar5.getClass();
                    yjj yjjVar = jkjVar5.t;
                    yjjVar.e = yjjVar.d;
                    Unit unit2 = Unit.a;
                }
                break;
            case 1:
                fvh fvhVar2 = jkjVar.g;
                idq placementScope = null;
                if (j740.K(fvhVar2.a) || fvhVar2.c) {
                    w4n w4nVar = fvhVar2.a().r;
                    if (w4nVar != null) {
                        placementScope = w4nVar.m;
                    }
                } else {
                    w4n w4nVar2 = fvhVar2.a().r;
                    if (w4nVar2 != null && (ekjVarG1 = w4nVar2.g1()) != null) {
                        placementScope = ekjVarG1.m;
                    }
                }
                if (placementScope == null) {
                    placementScope = ((a41) evh.a(fvhVar2.a)).getPlacementScope();
                }
                ekj ekjVarG4 = fvhVar2.a().g1();
                ekjVarG4.getClass();
                idq.n(placementScope, ekjVarG4, jkjVar.p);
                break;
            default:
                ekj ekjVarG5 = jkjVar.g.a().g1();
                ekjVarG5.getClass();
                ekjVarG5.S(jkjVar.A);
                break;
        }
        return Unit.a;
    }
}

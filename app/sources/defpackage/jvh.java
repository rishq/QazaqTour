package defpackage;

import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class jvh implements fhx {
    public huh b = huh.Rtl;
    public float c;
    public float d;
    public final /* synthetic */ pvh e;

    public jvh(pvh pvhVar) {
        this.e = pvhVar;
    }

    @Override // defpackage.ook
    public final nok D0(int i, int i2, Map map, Function1 function1, Function1 function2) {
        if ((i & (-16777216)) != 0 || ((-16777216) & i2) != 0) {
            gmg.b("Size(" + i + " x " + i2 + ") is out of range. Each dimension must be between 0 and 16777215.");
        }
        return new ivh(i, i2, map, function1, this, this.e, function2);
    }

    @Override // defpackage.azg
    public final boolean H() {
        xuh xuhVar = this.e.b.H.d;
        return xuhVar == xuh.LookaheadLayingOut || xuhVar == xuh.LookaheadMeasuring;
    }

    @Override // defpackage.j39
    public final float b() {
        return this.c;
    }

    @Override // defpackage.azg
    public final huh getLayoutDirection() {
        return this.b;
    }

    @Override // defpackage.fhx
    public final List j(Object obj, Function2 function2) {
        pvh pvhVar = this.e;
        pvhVar.i();
        bvh bvhVar = pvhVar.b;
        xuh xuhVar = bvhVar.H.d;
        xuh xuhVar2 = xuh.Measuring;
        if (xuhVar != xuhVar2 && xuhVar != xuh.LayingOut && xuhVar != xuh.LookaheadMeasuring && xuhVar != xuh.LookaheadLayingOut) {
            gmg.b("subcompose can only be used inside the measure or layout blocks");
        }
        nhl nhlVar = pvhVar.h;
        Object objG = nhlVar.g(obj);
        if (objG == null) {
            objG = (bvh) pvhVar.k.j(obj);
            if (objG != null) {
                if (pvhVar.p <= 0) {
                    gmg.b("Check failed.");
                }
                pvhVar.p--;
            } else {
                objG = pvhVar.o(obj);
                if (objG == null) {
                    int i = pvhVar.e;
                    bvh bvhVar2 = new bvh(2);
                    bvhVar.r = true;
                    bvhVar.C(i, bvhVar2);
                    Unit unit = Unit.a;
                    bvhVar.r = false;
                    objG = bvhVar2;
                }
            }
            nhlVar.l(obj, objG);
        }
        bvh bvhVar3 = (bvh) objG;
        if (CollectionsKt.W(pvhVar.e, bvhVar.p()) != bvhVar3) {
            int iK = ((ail) bvhVar.p()).b.k(bvhVar3);
            if (iK < pvhVar.e) {
                gmg.a("Key \"" + obj + "\" was already used. If you are using LazyColumn/Row please make sure you provide a unique key for each item.");
            }
            int i2 = pvhVar.e;
            if (i2 != iK) {
                pvhVar.k(iK, i2);
            }
        }
        pvhVar.e++;
        pvhVar.n(bvhVar3, obj, false, function2);
        return (xuhVar == xuhVar2 || xuhVar == xuh.LayingOut) ? bvhVar3.n() : bvhVar3.m();
    }

    @Override // defpackage.j39
    public final float u0() {
        return this.d;
    }
}

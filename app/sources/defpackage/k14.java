package defpackage;

import com.mapbox.maps.EdgeInsets;
import com.mapbox.maps.util.MathUtils;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class k14 extends e14 {
    public final boolean o;
    public final g14 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k14(f14 f14Var, Function1 function1) {
        super(lwa.b, f14Var);
        EdgeInsets edgeInsets = mwa.a;
        this.o = true;
        if (function1 != null) {
            function1.invoke(this);
        }
        this.p = g14.BEARING;
    }

    @Override // defpackage.e14
    public final g14 k() {
        return this.p;
    }

    @Override // defpackage.e14
    public final Object[] n(Object obj) {
        obj.getClass();
        if (!this.o) {
            return super.n(obj);
        }
        MathUtils mathUtils = MathUtils.INSTANCE;
        Object[] objArr = this.e;
        int length = objArr.length + 1;
        double[] dArr = new double[length];
        int i = 0;
        while (i < length) {
            dArr[i] = i == 0 ? ((Double) obj).doubleValue() : ((Double[]) objArr)[i - 1].doubleValue();
            i++;
        }
        return t52.q(mathUtils.prepareOptimalBearingPath(dArr));
    }
}

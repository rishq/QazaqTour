package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class fx9 extends f8f {
    public static final /* synthetic */ int c = 0;
    public final cx9 a = cx9.e;
    public final cic b = cic.DYNAMIC_RANGE;

    @Override // defpackage.f8f
    public final cic a() {
        return this.b;
    }

    @Override // defpackage.f8f
    public final boolean b(i34 i34Var, ov9 ov9Var) {
        Set setA = i34Var.a();
        setA.getClass();
        chj.D("DynamicRangeFeature", "isSupportedIndividually: cameraInfoSupportedDynamicRanges = " + setA + ", this = " + this);
        cx9 cx9Var = this.a;
        if (!setA.contains(cx9Var)) {
            return false;
        }
        for (iq10 iq10Var : (List) ov9Var.g) {
            Set setJ = iq10Var.j(i34Var);
            chj.D("DynamicRangeFeature", "isSupportedIndividually: useCaseSupportedDynamicRanges = " + setJ + ", this = " + this + ", useCases = " + iq10Var);
            if (setJ != null && !setJ.contains(cx9Var)) {
                return false;
            }
        }
        return true;
    }

    public final String toString() {
        return "DynamicRangeFeature(dynamicRange=" + this.a + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}

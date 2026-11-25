package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class zcl implements mok {
    public final ycl a;

    public zcl(ycl yclVar) {
        this.a = yclVar;
    }

    @Override // defpackage.mok
    public final int a(azg azgVar, List list, int i) {
        return this.a.a(azgVar, f6j.K(azgVar), i);
    }

    @Override // defpackage.mok
    public final nok b(ook ookVar, List list, long j) {
        return this.a.b(ookVar, f6j.K(ookVar), j);
    }

    @Override // defpackage.mok
    public final int c(azg azgVar, List list, int i) {
        return this.a.c(azgVar, f6j.K(azgVar), i);
    }

    @Override // defpackage.mok
    public final int d(azg azgVar, List list, int i) {
        return this.a.d(azgVar, f6j.K(azgVar), i);
    }

    @Override // defpackage.mok
    public final int e(azg azgVar, List list, int i) {
        return this.a.e(azgVar, f6j.K(azgVar), i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof zcl) && Intrinsics.f(this.a, ((zcl) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "MultiContentMeasurePolicyImpl(measurePolicy=" + this.a + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}

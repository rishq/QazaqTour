package bo.p000app;

import ch.qos.logback.core.CoreConstants;
import com.braze.support.DateTimeUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B3\b\u0017\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0006\u0010\u0003\u001a\u00020\u0002J\b\u0010\u0005\u001a\u00020\u0004H\u0016R(\u0010\f\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00068V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lbo/app/m3;", "Lbo/app/c5;", "", "A", "", "toString", "", "value", "w", "()Ljava/lang/Double;", "a", "(Ljava/lang/Double;)V", "endTime", "Lbo/app/e5;", "sessionId", "startTimeSeconds", "endTimeSeconds", "", "sealed", "<init>", "(Lbo/app/e5;DLjava/lang/Double;Z)V", "android-sdk-base_release"}, k = 1, mv = {1, 6, 0})
public final class m3 extends c5 {
    public /* synthetic */ m3(e5 e5Var, double d, Double d2, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? e5.d.a() : e5Var, (i & 2) != 0 ? DateTimeUtils.nowInSecondsPrecise() : d, (i & 4) != 0 ? null : d2, (i & 8) != 0 ? false : z);
    }

    public final void A() {
        a(true);
        a(Double.valueOf(DateTimeUtils.nowInSecondsPrecise()));
    }

    @Override // bo.p000app.c5
    public void a(Double d) {
        super.a(d);
    }

    @Override // bo.p000app.c5
    public String toString() {
        return "\nMutableSession(sessionId=" + getB() + ", startTime=" + getC() + ", endTime=" + getD() + ", isSealed=" + getE() + ", duration=" + v() + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }

    @Override // bo.p000app.c5
    /* JADX INFO: renamed from: w */
    public Double getD() {
        return super.getD();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m3(e5 e5Var, double d, Double d2, boolean z) {
        super(e5Var, d, d2, z);
        e5Var.getClass();
    }
}

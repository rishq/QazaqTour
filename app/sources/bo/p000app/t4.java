package bo.p000app;

import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000e\u001a\u00020\u0004\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u001a\u0010\n\u001a\u00020\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0017\u0010\u0015¨\u0006\u001a"}, d2 = {"Lbo/app/t4;", "", "", "toString", "", "hashCode", "other", "", "equals", "Lbo/app/z1;", "originalRequest", "Lbo/app/z1;", "b", "()Lbo/app/z1;", "sdkAuthErrorCode", "I", "c", "()I", "sdkAuthErrorReason", "Ljava/lang/String;", DateTokenConverter.CONVERTER_KEY, "()Ljava/lang/String;", "errorMessage", "a", "<init>", "(Lbo/app/z1;ILjava/lang/String;Ljava/lang/String;)V", "android-sdk-base_release"}, k = 1, mv = {1, 6, 0})
public final /* data */ class t4 implements n2 {
    private final z1 a;
    private final int b;
    private final String c;
    private final String d;

    public t4(z1 z1Var, int i, String str, String str2) {
        z1Var.getClass();
        this.a = z1Var;
        this.b = i;
        this.c = str;
        this.d = str2;
    }

    @Override // bo.p000app.n2
    /* JADX INFO: renamed from: a, reason: from getter */
    public String getD() {
        return this.d;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public z1 getA() {
        return this.a;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public int getB() {
        return this.b;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public String getC() {
        return this.c;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof t4)) {
            return false;
        }
        t4 t4Var = (t4) other;
        return Intrinsics.f(getA(), t4Var.getA()) && getB() == t4Var.getB() && Intrinsics.f(getC(), t4Var.getC()) && Intrinsics.f(getD(), t4Var.getD());
    }

    public int hashCode() {
        return ((((Integer.hashCode(getB()) + (getA().hashCode() * 31)) * 31) + (getC() == null ? 0 : getC().hashCode())) * 31) + (getD() != null ? getD().hashCode() : 0);
    }

    public String toString() {
        return "{code = " + getB() + ", reason = " + getC() + ", message = " + getD() + CoreConstants.CURLY_RIGHT;
    }
}

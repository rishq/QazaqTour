package bo.p000app;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.braze.models.inappmessage.IInAppMessage;
import com.braze.support.JsonUtils;
import defpackage.ndx;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0010\u001a\u00020\u0004\u0012\u0006\u0010\u0011\u001a\u00020\u0006\u0012\u0006\u0010\u0012\u001a\u00020\b\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\t\u0010\u0005\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0007\u001a\u00020\u0006HÆ\u0003J\t\u0010\t\u001a\u00020\bHÆ\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\t\u0010\f\u001a\u00020\u000bHÖ\u0001J\u0013\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¨\u0006\u0016"}, d2 = {"Lbo/app/c3;", "", "", "toString", "Lbo/app/s2;", "a", "Lbo/app/x2;", "b", "Lcom/braze/models/inappmessage/IInAppMessage;", "c", DateTokenConverter.CONVERTER_KEY, "", "hashCode", "other", "", "equals", "triggerEvent", "triggeredAction", "inAppMessage", "userId", "<init>", "(Lbo/app/s2;Lbo/app/x2;Lcom/braze/models/inappmessage/IInAppMessage;Ljava/lang/String;)V", "android-sdk-base_release"}, k = 1, mv = {1, 6, 0})
public final /* data */ class c3 {
    private final s2 a;
    private final x2 b;
    private final IInAppMessage c;
    private final String d;

    public c3(s2 s2Var, x2 x2Var, IInAppMessage iInAppMessage, String str) {
        s2Var.getClass();
        x2Var.getClass();
        iInAppMessage.getClass();
        this.a = s2Var;
        this.b = x2Var;
        this.c = iInAppMessage;
        this.d = str;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final s2 getA() {
        return this.a;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final x2 getB() {
        return this.b;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final IInAppMessage getC() {
        return this.c;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getD() {
        return this.d;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof c3)) {
            return false;
        }
        c3 c3Var = (c3) other;
        return Intrinsics.f(this.a, c3Var.a) && Intrinsics.f(this.b, c3Var.b) && Intrinsics.f(this.c, c3Var.c) && Intrinsics.f(this.d, c3Var.d);
    }

    public int hashCode() {
        int iHashCode = (this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31;
        String str = this.d;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return ndx.c("\n             " + JsonUtils.getPrettyPrintedString(this.c.getJsonObject()) + "\n             Triggered Action Id: " + this.b.getB() + "\n             Trigger Event: " + this.a + "\n             User Id: " + this.d + "\n        ");
    }
}

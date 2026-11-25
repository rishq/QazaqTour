package defpackage;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\fR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006¨\u0006\r"}, d2 = {"Lyi1;", "", "", "a", "Ljava/lang/String;", "getName", "()Ljava/lang/String;", "name", "Lzi1;", "b", "getStatus-2IBPZSM", "status", "uf30", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class yi1 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @SerializedName("name")
    private final String name;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("status")
    private final String status;

    public yi1(String str, String str2) {
        this.name = str;
        this.status = str2;
    }

    public final Object a() {
        try {
            ect ectVar = gct.c;
            if (this.name == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            String str = this.status;
            if ((str != null ? new zi1(str) : null) == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            bj1 bj1Var = cj1.Companion;
            String str2 = this.name;
            bj1Var.getClass();
            Serializable serializableA = bj1.a(str2);
            hzg.W(serializableA);
            return new mcn((ocn) serializableA, Intrinsics.f(this.status, "enabled"));
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            return new fct(th);
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0021  */
    public final boolean equals(Object obj) {
        boolean zEquals;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yi1)) {
            return false;
        }
        yi1 yi1Var = (yi1) obj;
        if (!Intrinsics.f(this.name, yi1Var.name)) {
            return false;
        }
        String str = this.status;
        String str2 = yi1Var.status;
        if (str == null) {
            if (str2 == null) {
                zEquals = true;
            } else {
                zEquals = false;
            }
        } else if (str2 == null) {
            zEquals = false;
        } else {
            zEquals = str.equals(str2);
        }
        return zEquals;
    }

    public final int hashCode() {
        return ((this.name == null ? 0 : this.name.hashCode()) * 31) + (this.status != null ? this.status.hashCode() : 0);
    }

    public final String toString() {
        String str = this.name;
        String str2 = this.status;
        return u.k("ApiNotificationSubscription(name=", str, ", status=", str2 == null ? "null" : d6e.B("ApiNotificationSubscriptionEnabled(value=", str2, ")"), ")");
    }

    public yi1() {
        this(null, null);
    }
}

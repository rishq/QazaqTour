package defpackage;

import com.qazaqtour.shared.flexmap.android.models.FlexMapPadding$Dp;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class dg7 implements eg7 {
    public final vie a;
    public final FlexMapPadding$Dp b;
    public final String c;

    public dg7(vie vieVar, FlexMapPadding$Dp flexMapPadding$Dp) {
        String string = UUID.randomUUID().toString();
        string.getClass();
        vieVar.getClass();
        this.a = vieVar;
        this.b = flexMapPadding$Dp;
        this.c = string;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dg7)) {
            return false;
        }
        dg7 dg7Var = (dg7) obj;
        return Intrinsics.f(this.a, dg7Var.a) && this.b.equals(dg7Var.b) && this.c.equals(dg7Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CenterWithPadding(center=");
        sb.append(this.a);
        sb.append(", padding=");
        sb.append(this.b);
        sb.append(", requestId=");
        return u.p(sb, this.c, ")");
    }
}

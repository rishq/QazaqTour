package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class h34 {
    public final ArrayList a;
    public final gt2 b;

    public h34(ArrayList arrayList, gt2 gt2Var) {
        this.a = arrayList;
        this.b = gt2Var;
        oo3.w("Camera ID set cannot be empty.", !arrayList.isEmpty());
    }

    public final String a() {
        ArrayList arrayList = this.a;
        oo3.D("getInternalId() is only available for single-camera identifiers.", arrayList.size() == 1);
        return (String) CollectionsKt.U(arrayList);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h34)) {
            return false;
        }
        h34 h34Var = (h34) obj;
        return this.a.equals(h34Var.a) && Intrinsics.f(this.b, h34Var.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        gt2 gt2Var = this.b;
        return iHashCode + (gt2Var != null ? gt2Var.hashCode() : 0);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("CameraIdentifier{cameraIds=");
        sb.append(CollectionsKt.b0(this.a, ",", null, null, null, 62));
        gt2 gt2Var = this.b;
        if (gt2Var != null) {
            str = ", compatId=" + gt2Var;
        } else {
            str = "";
        }
        return u.o(sb, str, CoreConstants.CURLY_RIGHT);
    }
}

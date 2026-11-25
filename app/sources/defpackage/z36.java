package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class z36 {
    public static final z36 c = new z36(new h16(a16.FACEBOOK), new h16(a16.CONTACT_BOOK));
    public static final z36 d = new z36(null, null);
    public final i16 a;
    public final i16 b;

    public z36(i16 i16Var, i16 i16Var2) {
        this.a = i16Var;
        this.b = i16Var2;
    }

    public final boolean a() {
        ArrayList arrayListV = w52.v(new i16[]{this.a, this.b});
        if (arrayListV.isEmpty()) {
            return false;
        }
        Iterator it = arrayListV.iterator();
        while (it.hasNext()) {
            if (((i16) it.next()) instanceof h16) {
                return true;
            }
        }
        return false;
    }

    public final boolean b() {
        ArrayList arrayListV = w52.v(new i16[]{this.a, this.b});
        if (arrayListV.isEmpty()) {
            return true;
        }
        Iterator it = arrayListV.iterator();
        while (it.hasNext()) {
            if (((i16) it.next()) instanceof h16) {
                return false;
            }
        }
        return true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z36)) {
            return false;
        }
        z36 z36Var = (z36) obj;
        return Intrinsics.f(this.a, z36Var.a) && Intrinsics.f(this.b, z36Var.b);
    }

    public final int hashCode() {
        i16 i16Var = this.a;
        int iHashCode = (i16Var == null ? 0 : i16Var.hashCode()) * 31;
        i16 i16Var2 = this.b;
        return iHashCode + (i16Var2 != null ? i16Var2.hashCode() : 0);
    }

    public final String toString() {
        return "ConnectionsIntegrationsUpdate(facebookIntegrationStatus=" + this.a + ", contactBookIntegrationStatus=" + this.b + ")";
    }
}

package defpackage;

import com.qazaqtour.qazaqtour.R;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class oz5 {
    public static final oz5 f = new oz5(qb9.a, new ca9(iy5.Garmin), r3r.DEFAULT, null);
    public final sb9 a;
    public final ea9 b;
    public final r3r c;
    public final Integer d;
    public final int e;

    public oz5(sb9 sb9Var, ea9 ea9Var, r3r r3rVar, Integer num) {
        r3rVar.getClass();
        this.a = sb9Var;
        this.b = ea9Var;
        this.c = r3rVar;
        this.d = num;
        boolean zEquals = sb9Var.equals(qb9.a);
        int i = R.string.preference_title_connect_device;
        if (!zEquals) {
            if (!(sb9Var instanceof rb9)) {
                k530.a();
                throw null;
            }
            rb9 rb9Var = (rb9) sb9Var;
            if (rb9Var.a || rb9Var.b) {
                i = R.string.preference_title_connected_devices;
            }
        }
        this.e = i;
    }

    public static oz5 a(oz5 oz5Var, rb9 rb9Var, ea9 ea9Var, r3r r3rVar, Integer num, int i) {
        sb9 sb9Var = rb9Var;
        if ((i & 1) != 0) {
            sb9Var = oz5Var.a;
        }
        if ((i & 2) != 0) {
            ea9Var = oz5Var.b;
        }
        if ((i & 4) != 0) {
            r3rVar = oz5Var.c;
        }
        if ((i & 8) != 0) {
            num = oz5Var.d;
        }
        oz5Var.getClass();
        ea9Var.getClass();
        r3rVar.getClass();
        return new oz5(sb9Var, ea9Var, r3rVar, num);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oz5)) {
            return false;
        }
        oz5 oz5Var = (oz5) obj;
        return this.a.equals(oz5Var.a) && this.b.equals(oz5Var.b) && this.c == oz5Var.c && Intrinsics.f(this.d, oz5Var.d);
    }

    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31;
        Integer num = this.d;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        return "ConnectedDeviceSettingsViewState(deviceSelectionState=" + this.a + ", deviceDetailsState=" + this.b + ", presentedState=" + this.c + ", errorMessageResId=" + this.d + ")";
    }
}

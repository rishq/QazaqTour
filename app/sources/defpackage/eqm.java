package defpackage;

import com.alltrails.alltrails.R;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class eqm {
    public static final eqm b = new eqm(null);
    public static final bpy c = new bpy(R.string.navigator_battery_saver_toast_message);
    public final cpy a;

    public eqm(cpy cpyVar) {
        this.a = cpyVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof eqm) && Intrinsics.f(this.a, ((eqm) obj).a);
    }

    public final int hashCode() {
        cpy cpyVar = this.a;
        if (cpyVar == null) {
            return 0;
        }
        return cpyVar.hashCode();
    }

    public final String toString() {
        return sh5.q("BatterySaver(text=", this.a, ")");
    }
}

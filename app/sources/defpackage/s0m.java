package defpackage;

import com.qazaqtour.qazaqtour.R;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class s0m extends u0m {
    public final List d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0m(List list) {
        super(tom.DeviceConnectionNone, R.drawable.ic_denali_watch, R.string.preference_title_send_to_a_watch);
        list.getClass();
        this.d = list;
    }

    @Override // defpackage.u0m
    public final List b() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof s0m) && Intrinsics.f(this.d, ((s0m) obj).d);
    }

    public final int hashCode() {
        return this.d.hashCode();
    }

    public final String toString() {
        return yjx.j("MultipleConnections(activeWearableTypes=", ")", this.d);
    }
}

package defpackage;

import com.qazaqtour.qazaqtour.R;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class p0m extends u0m {
    public final List d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0m(y9a y9aVar) {
        super(tom.DeviceConnectionNone, R.drawable.ic_denali_watch, R.string.preference_title_connect_watch);
        y9aVar.getClass();
        this.d = y9aVar;
    }

    @Override // defpackage.u0m
    public final List b() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof p0m) && Intrinsics.f(this.d, ((p0m) obj).d);
    }

    public final int hashCode() {
        return this.d.hashCode();
    }

    public final String toString() {
        return yjx.j("ConnectWatch(activeWearableTypes=", ")", this.d);
    }
}

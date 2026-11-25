package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class uwa {
    public static final twa Companion = new twa();
    public final wya a;

    public /* synthetic */ uwa(int i, wya wyaVar) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = wyaVar;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof uwa) && Intrinsics.f(this.a, ((uwa) obj).a);
    }

    public final int hashCode() {
        wya wyaVar = this.a;
        if (wyaVar == null) {
            return 0;
        }
        return wyaVar.hashCode();
    }

    public final String toString() {
        return "EventAttendeeApiModel(user=" + this.a + ")";
    }
}

package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class nld implements i4e {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ nld(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    public final boolean equals(Object obj) {
        switch (this.b) {
            case 0:
                if ((obj instanceof nld) && (obj instanceof i4e)) {
                    return Intrinsics.f(getFunctionDelegate(), ((i4e) obj).getFunctionDelegate());
                }
                return false;
            default:
                if ((obj instanceof nld) && (obj instanceof i4e)) {
                    return Intrinsics.f(getFunctionDelegate(), ((i4e) obj).getFunctionDelegate());
                }
                return false;
        }
    }

    @Override // defpackage.i4e
    public final b4e getFunctionDelegate() {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                return new v4e(1, (old) obj, old.class, "onSettled", "onSettled(J)V", 0);
            default:
                return new v4e(1, (rxu) obj, rxu.class, "onSettled", "onSettled(J)V", 0);
        }
    }

    public final int hashCode() {
        switch (this.b) {
            case 0:
                break;
        }
        return getFunctionDelegate().hashCode();
    }
}

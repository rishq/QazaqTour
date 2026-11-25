package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class mih {
    public final Float a;
    public ux9 b;

    public mih(Float f, ux9 ux9Var) {
        this.a = f;
        this.b = ux9Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof mih) {
            mih mihVar = (mih) obj;
            if (mihVar.a.equals(this.a) && Intrinsics.f(mihVar.b, this.b) && nie.y(0)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + ((nie.B() + (this.a.hashCode() * 31)) * 31);
    }
}

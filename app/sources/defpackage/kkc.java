package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class kkc implements mkc {
    public final vlc a;
    public final boolean b;
    public final boolean c;

    public kkc(vlc vlcVar, boolean z, boolean z2) {
        vlcVar.getClass();
        this.a = vlcVar;
        this.b = z;
        this.c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kkc)) {
            return false;
        }
        kkc kkcVar = (kkc) obj;
        return Intrinsics.f(this.a, kkcVar.a) && this.b == kkcVar.b && this.c == kkcVar.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + jg3.b(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Loaded(feedMetadata=");
        sb.append(this.a);
        sb.append(", wasPromptDismissed=");
        sb.append(this.b);
        sb.append(", showFollowingAddFriendsCta=");
        return u.m(")", sb, this.c);
    }
}

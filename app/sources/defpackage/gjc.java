package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class gjc {
    private final String href;
    private final o47 rel;

    public gjc(o47 o47Var, String str) {
        o47Var.getClass();
        str.getClass();
        this.rel = o47Var;
        this.href = str;
    }

    public static /* synthetic */ gjc copy$default(gjc gjcVar, o47 o47Var, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            o47Var = gjcVar.rel;
        }
        if ((i & 2) != 0) {
            str = gjcVar.href;
        }
        return gjcVar.copy(o47Var, str);
    }

    public final o47 component1() {
        return this.rel;
    }

    public final String component2() {
        return this.href;
    }

    public final gjc copy(o47 o47Var, String str) {
        o47Var.getClass();
        str.getClass();
        return new gjc(o47Var, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gjc)) {
            return false;
        }
        gjc gjcVar = (gjc) obj;
        return this.rel == gjcVar.rel && Intrinsics.f(this.href, gjcVar.href);
    }

    public final String getHref() {
        return this.href;
    }

    public final o47 getRel() {
        return this.rel;
    }

    public int hashCode() {
        return this.href.hashCode() + (this.rel.hashCode() * 31);
    }

    public String toString() {
        return "FeedCursorLinkModel(rel=" + this.rel + ", href=" + this.href + ")";
    }
}

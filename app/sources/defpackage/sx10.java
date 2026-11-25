package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class sx10 {
    public final boolean a;
    public final dvg b;
    public final boolean c;

    public sx10(boolean z, dvg dvgVar, boolean z2) {
        dvgVar.getClass();
        this.a = z;
        this.b = dvgVar;
        this.c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sx10)) {
            return false;
        }
        sx10 sx10Var = (sx10) obj;
        return this.a == sx10Var.a && this.b == sx10Var.b && this.c == sx10Var.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + ((this.b.hashCode() + (Boolean.hashCode(this.a) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("UserFacebookStatus(isFacebookConnected=");
        sb.append(this.a);
        sb.append(", facebookFriendsStatus=");
        sb.append(this.b);
        sb.append(", showDisconnectFriendSync=");
        return u.m(")", sb, this.c);
    }
}

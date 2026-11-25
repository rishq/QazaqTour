package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class yg60 {
    public final Context a;
    public final zrx b;

    public yg60(Context context, zrx zrxVar) {
        this.a = context;
        this.b = zrxVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof yg60)) {
            return false;
        }
        yg60 yg60Var = (yg60) obj;
        if (!this.a.equals(yg60Var.a)) {
            return false;
        }
        zrx zrxVar = yg60Var.b;
        zrx zrxVar2 = this.b;
        if (zrxVar2 == null) {
            return zrxVar == null;
        }
        return zrxVar2.equals(zrxVar);
    }

    public final int hashCode() {
        int iHashCode = (this.a.hashCode() ^ 1000003) * 1000003;
        zrx zrxVar = this.b;
        return (zrxVar == null ? 0 : zrxVar.hashCode()) ^ iHashCode;
    }

    public final String toString() {
        return u.k("FlagsContext{context=", String.valueOf(this.a), ", hermeticFileOverrides=", String.valueOf(this.b), "}");
    }
}

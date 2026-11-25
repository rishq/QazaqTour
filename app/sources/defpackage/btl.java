package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@lmv
public final class btl extends oul {
    public static final atl Companion = new atl();
    public static final xvh[] f;
    public final Long b;
    public final jer c;
    public final zsl d;
    public final mb20 e;

    static {
        f2i f2iVar = f2i.PUBLICATION;
        f = new xvh[]{null, myh.a(f2iVar, new prl((byte) 10)), myh.a(f2iVar, new prl((byte) 11)), null};
    }

    public /* synthetic */ btl(int i, Long l, jer jerVar, zsl zslVar, mb20 mb20Var) {
        if (7 != (i & 7)) {
            waj.j0(i, 7, usl.a.getDescriptor());
            throw null;
        }
        this.b = l;
        this.c = jerVar;
        this.d = zslVar;
        if ((i & 8) == 0) {
            this.e = null;
        } else {
            this.e = mb20Var;
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0033  */
    public final boolean equals(Object obj) {
        boolean zEquals;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof btl)) {
            return false;
        }
        btl btlVar = (btl) obj;
        if (!Intrinsics.f(this.b, btlVar.b) || this.c != btlVar.c || !Intrinsics.f(this.d, btlVar.d)) {
            return false;
        }
        mb20 mb20Var = btlVar.e;
        mb20 mb20Var2 = this.e;
        if (mb20Var2 == null) {
            if (mb20Var == null) {
                zEquals = true;
            } else {
                zEquals = false;
            }
        } else if (mb20Var == null) {
            zEquals = false;
        } else {
            zEquals = mb20Var2.equals(mb20Var);
        }
        return zEquals;
    }

    public final int hashCode() {
        Long l = this.b;
        int iHashCode = (this.c.hashCode() + ((l == null ? 0 : l.hashCode()) * 31)) * 31;
        zsl zslVar = this.d;
        int iHashCode2 = (iHashCode + (zslVar == null ? 0 : Boolean.hashCode(((ysl) zslVar).b))) * 31;
        mb20 mb20Var = this.e;
        return iHashCode2 + (mb20Var != null ? mb20Var.hashCode() : 0);
    }

    public final String toString() {
        mb20 mb20Var = this.e;
        return "Profile(userRemoteId=" + this.b + ", selectedTab=" + this.c + ", child=" + this.d + ", userUuid=" + (mb20Var == null ? "null" : z30.a(mb20Var)) + ")";
    }

    public btl(Long l, jer jerVar, ysl yslVar) {
        jerVar.getClass();
        this.b = l;
        this.c = jerVar;
        this.d = yslVar;
        this.e = null;
    }
}

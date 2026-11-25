package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class zdr {
    private final isy socialNetwork;

    public zdr(isy isyVar) {
        this.socialNetwork = isyVar;
    }

    public static /* synthetic */ zdr copy$default(zdr zdrVar, isy isyVar, int i, Object obj) {
        if ((i & 1) != 0) {
            isyVar = zdrVar.socialNetwork;
        }
        return zdrVar.copy(isyVar);
    }

    public final isy component1() {
        return this.socialNetwork;
    }

    public final zdr copy(isy isyVar) {
        return new zdr(isyVar);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof zdr) && Intrinsics.f(this.socialNetwork, ((zdr) obj).socialNetwork);
    }

    public final isy getSocialNetwork() {
        return this.socialNetwork;
    }

    public int hashCode() {
        isy isyVar = this.socialNetwork;
        if (isyVar == null) {
            return 0;
        }
        return isyVar.hashCode();
    }

    public String toString() {
        return "ProfilePolicy(socialNetwork=" + this.socialNetwork + ")";
    }
}

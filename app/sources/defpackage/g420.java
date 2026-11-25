package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class g420 {
    private final sh6 content;
    private final zdr profile;
    private final erw socialNetwork;

    public g420(zdr zdrVar, erw erwVar, sh6 sh6Var) {
        this.profile = zdrVar;
        this.socialNetwork = erwVar;
        this.content = sh6Var;
    }

    public static /* synthetic */ g420 copy$default(g420 g420Var, zdr zdrVar, erw erwVar, sh6 sh6Var, int i, Object obj) {
        if ((i & 1) != 0) {
            zdrVar = g420Var.profile;
        }
        if ((i & 2) != 0) {
            erwVar = g420Var.socialNetwork;
        }
        if ((i & 4) != 0) {
            sh6Var = g420Var.content;
        }
        return g420Var.copy(zdrVar, erwVar, sh6Var);
    }

    public final zdr component1() {
        return this.profile;
    }

    public final erw component2() {
        return this.socialNetwork;
    }

    public final sh6 component3() {
        return this.content;
    }

    public final g420 copy(zdr zdrVar, erw erwVar, sh6 sh6Var) {
        return new g420(zdrVar, erwVar, sh6Var);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g420)) {
            return false;
        }
        g420 g420Var = (g420) obj;
        return Intrinsics.f(this.profile, g420Var.profile) && Intrinsics.f(this.socialNetwork, g420Var.socialNetwork) && Intrinsics.f(this.content, g420Var.content);
    }

    public final sh6 getContent() {
        return this.content;
    }

    public final zdr getProfile() {
        return this.profile;
    }

    public final erw getSocialNetwork() {
        return this.socialNetwork;
    }

    public int hashCode() {
        zdr zdrVar = this.profile;
        int iHashCode = (zdrVar == null ? 0 : zdrVar.hashCode()) * 31;
        erw erwVar = this.socialNetwork;
        int iHashCode2 = (iHashCode + (erwVar == null ? 0 : erwVar.hashCode())) * 31;
        sh6 sh6Var = this.content;
        return iHashCode2 + (sh6Var != null ? sh6Var.hashCode() : 0);
    }

    public String toString() {
        return "UserPrivacyPolicy(profile=" + this.profile + ", socialNetwork=" + this.socialNetwork + ", content=" + this.content + ")";
    }
}

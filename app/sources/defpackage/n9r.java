package defpackage;

import com.alltrails.alltrails.community.service.privacy.PrivacyPreferenceType;
import com.alltrails.alltrails.community.service.privacy.a;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class n9r {
    public static final n9r i;
    public final boolean a;
    public final a b;
    public final a c;
    public final a d;
    public final a e;
    public final a f;
    public final a g;
    public final a h;

    static {
        a.d dVar = a.d.INSTANCE;
        i = new n9r(true, dVar, dVar, dVar, dVar, dVar, dVar, dVar);
    }

    public n9r(boolean z, a aVar, a aVar2, a aVar3, a aVar4, a aVar5, a aVar6, a aVar7) {
        aVar.getClass();
        aVar2.getClass();
        aVar3.getClass();
        aVar4.getClass();
        aVar5.getClass();
        aVar6.getClass();
        aVar7.getClass();
        this.a = z;
        this.b = aVar;
        this.c = aVar2;
        this.d = aVar3;
        this.e = aVar4;
        this.f = aVar5;
        this.g = aVar6;
        this.h = aVar7;
    }

    public static n9r a(n9r n9rVar, boolean z, a aVar, a aVar2, a aVar3, a aVar4, a aVar5, a aVar6, a aVar7, int i2) {
        if ((i2 & 1) != 0) {
            z = n9rVar.a;
        }
        boolean z2 = z;
        if ((i2 & 2) != 0) {
            aVar = n9rVar.b;
        }
        a aVar8 = aVar;
        if ((i2 & 4) != 0) {
            aVar2 = n9rVar.c;
        }
        a aVar9 = aVar2;
        if ((i2 & 8) != 0) {
            aVar3 = n9rVar.d;
        }
        a aVar10 = aVar3;
        if ((i2 & 16) != 0) {
            aVar4 = n9rVar.e;
        }
        a aVar11 = aVar4;
        if ((i2 & 32) != 0) {
            aVar5 = n9rVar.f;
        }
        a aVar12 = aVar5;
        a aVar13 = (i2 & 64) != 0 ? n9rVar.g : aVar6;
        a aVar14 = (i2 & 128) != 0 ? n9rVar.h : aVar7;
        aVar8.getClass();
        aVar9.getClass();
        aVar10.getClass();
        aVar11.getClass();
        aVar12.getClass();
        aVar13.getClass();
        aVar14.getClass();
        return new n9r(z2, aVar8, aVar9, aVar10, aVar11, aVar12, aVar13, aVar14);
    }

    public final a b(PrivacyPreferenceType privacyPreferenceType) {
        privacyPreferenceType.getClass();
        if (Intrinsics.f(privacyPreferenceType, PrivacyPreferenceType.CommunityFollowerRequests.INSTANCE)) {
            return this.b;
        }
        if (Intrinsics.f(privacyPreferenceType, PrivacyPreferenceType.YourCommunity.INSTANCE)) {
            return this.c;
        }
        if (Intrinsics.f(privacyPreferenceType, PrivacyPreferenceType.CompletedTrailsDefault.INSTANCE)) {
            return this.d;
        }
        if (Intrinsics.f(privacyPreferenceType, PrivacyPreferenceType.RecordingsDefault.INSTANCE)) {
            return this.e;
        }
        if (Intrinsics.f(privacyPreferenceType, PrivacyPreferenceType.MapsDefault.INSTANCE)) {
            return this.f;
        }
        if (Intrinsics.f(privacyPreferenceType, PrivacyPreferenceType.ListsDefault.INSTANCE)) {
            return this.g;
        }
        if (Intrinsics.f(privacyPreferenceType, PrivacyPreferenceType.WaypointsDefault.INSTANCE)) {
            return this.h;
        }
        lr6.i(privacyPreferenceType, "Unsupported type requested from view state: ");
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n9r)) {
            return false;
        }
        n9r n9rVar = (n9r) obj;
        return this.a == n9rVar.a && Intrinsics.f(this.b, n9rVar.b) && Intrinsics.f(this.c, n9rVar.c) && Intrinsics.f(this.d, n9rVar.d) && Intrinsics.f(this.e, n9rVar.e) && Intrinsics.f(this.f, n9rVar.f) && Intrinsics.f(this.g, n9rVar.g) && Intrinsics.f(this.h, n9rVar.h);
    }

    public final int hashCode() {
        return this.h.hashCode() + ((this.g.hashCode() + ((this.f.hashCode() + ((this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (Boolean.hashCode(this.a) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "PrivacySettingsViewState(isLoading=" + this.a + ", requireFollowerRequestsPrivacyLevel=" + this.b + ", yourCommunityPrivacyLevel=" + this.c + ", completedTrailsPrivacyLevel=" + this.d + ", activitiesPrivacyLevel=" + this.e + ", mapsPrivacyLevel=" + this.f + ", listsPrivacyLevel=" + this.g + ", waypointsPrivacyLevel=" + this.h + ")";
    }
}

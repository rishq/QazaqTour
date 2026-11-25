package defpackage;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class sh6 {
    private final isy activities;
    private final isy completedTrails;
    private final isy customMaps;
    private final isy lists;
    private final isy waypoints;

    public /* synthetic */ sh6(isy isyVar, isy isyVar2, isy isyVar3, isy isyVar4, isy isyVar5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(isyVar, isyVar2, isyVar3, isyVar4, (i & 16) != 0 ? null : isyVar5);
    }

    public static /* synthetic */ sh6 copy$default(sh6 sh6Var, isy isyVar, isy isyVar2, isy isyVar3, isy isyVar4, isy isyVar5, int i, Object obj) {
        if ((i & 1) != 0) {
            isyVar = sh6Var.completedTrails;
        }
        if ((i & 2) != 0) {
            isyVar2 = sh6Var.activities;
        }
        if ((i & 4) != 0) {
            isyVar3 = sh6Var.customMaps;
        }
        if ((i & 8) != 0) {
            isyVar4 = sh6Var.lists;
        }
        if ((i & 16) != 0) {
            isyVar5 = sh6Var.waypoints;
        }
        isy isyVar6 = isyVar5;
        isy isyVar7 = isyVar3;
        return sh6Var.copy(isyVar, isyVar2, isyVar7, isyVar4, isyVar6);
    }

    public final isy component1() {
        return this.completedTrails;
    }

    public final isy component2() {
        return this.activities;
    }

    public final isy component3() {
        return this.customMaps;
    }

    public final isy component4() {
        return this.lists;
    }

    public final isy component5() {
        return this.waypoints;
    }

    public final sh6 copy(isy isyVar, isy isyVar2, isy isyVar3, isy isyVar4, isy isyVar5) {
        return new sh6(isyVar, isyVar2, isyVar3, isyVar4, isyVar5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sh6)) {
            return false;
        }
        sh6 sh6Var = (sh6) obj;
        return Intrinsics.f(this.completedTrails, sh6Var.completedTrails) && Intrinsics.f(this.activities, sh6Var.activities) && Intrinsics.f(this.customMaps, sh6Var.customMaps) && Intrinsics.f(this.lists, sh6Var.lists) && Intrinsics.f(this.waypoints, sh6Var.waypoints);
    }

    public final isy getActivities() {
        return this.activities;
    }

    public final isy getCompletedTrails() {
        return this.completedTrails;
    }

    public final isy getCustomMaps() {
        return this.customMaps;
    }

    public final isy getLists() {
        return this.lists;
    }

    public final isy getWaypoints() {
        return this.waypoints;
    }

    public int hashCode() {
        isy isyVar = this.completedTrails;
        int iHashCode = (isyVar == null ? 0 : isyVar.hashCode()) * 31;
        isy isyVar2 = this.activities;
        int iHashCode2 = (iHashCode + (isyVar2 == null ? 0 : isyVar2.hashCode())) * 31;
        isy isyVar3 = this.customMaps;
        int iHashCode3 = (iHashCode2 + (isyVar3 == null ? 0 : isyVar3.hashCode())) * 31;
        isy isyVar4 = this.lists;
        int iHashCode4 = (iHashCode3 + (isyVar4 == null ? 0 : isyVar4.hashCode())) * 31;
        isy isyVar5 = this.waypoints;
        return iHashCode4 + (isyVar5 != null ? isyVar5.hashCode() : 0);
    }

    public String toString() {
        return "ContentPolicies(completedTrails=" + this.completedTrails + ", activities=" + this.activities + ", customMaps=" + this.customMaps + ", lists=" + this.lists + ", waypoints=" + this.waypoints + ")";
    }

    public sh6(isy isyVar, isy isyVar2, isy isyVar3, isy isyVar4, isy isyVar5) {
        this.completedTrails = isyVar;
        this.activities = isyVar2;
        this.customMaps = isyVar3;
        this.lists = isyVar4;
        this.waypoints = isyVar5;
    }
}

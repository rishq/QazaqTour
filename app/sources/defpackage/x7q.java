package defpackage;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\nJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\nJ8\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0017\u001a\u00020\u00022\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001b\u0010\nR\u001a\u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001c\u0010\nR\u001a\u0010\u0006\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001d\u0010\n¨\u0006\u001e"}, d2 = {"Lx7q;", "", "", "sights", "months", "latest", "tour", "<init>", "(ZZZZ)V", "component1", "()Z", "component2", "component3", "component4", "copy", "(ZZZZ)Lx7q;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "getSights", "getMonths", "getLatest", "getTour", "AllTrails.infra:infra-network-model"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class x7q {

    @SerializedName("latest")
    private final boolean latest;

    @SerializedName("months")
    private final boolean months;

    @SerializedName("sights")
    private final boolean sights;

    @SerializedName("tour")
    private final boolean tour;

    public /* synthetic */ x7q(boolean z, boolean z2, boolean z3, boolean z4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? false : z2, (i & 4) != 0 ? false : z3, (i & 8) != 0 ? false : z4);
    }

    public static /* synthetic */ x7q copy$default(x7q x7qVar, boolean z, boolean z2, boolean z3, boolean z4, int i, Object obj) {
        if ((i & 1) != 0) {
            z = x7qVar.sights;
        }
        if ((i & 2) != 0) {
            z2 = x7qVar.months;
        }
        if ((i & 4) != 0) {
            z3 = x7qVar.latest;
        }
        if ((i & 8) != 0) {
            z4 = x7qVar.tour;
        }
        return x7qVar.copy(z, z2, z3, z4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getSights() {
        return this.sights;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getMonths() {
        return this.months;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getLatest() {
        return this.latest;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getTour() {
        return this.tour;
    }

    public final x7q copy(boolean sights, boolean months, boolean latest, boolean tour) {
        return new x7q(sights, months, latest, tour);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof x7q)) {
            return false;
        }
        x7q x7qVar = (x7q) other;
        return this.sights == x7qVar.sights && this.months == x7qVar.months && this.latest == x7qVar.latest && this.tour == x7qVar.tour;
    }

    public final boolean getLatest() {
        return this.latest;
    }

    public final boolean getMonths() {
        return this.months;
    }

    public final boolean getSights() {
        return this.sights;
    }

    public final boolean getTour() {
        return this.tour;
    }

    public int hashCode() {
        return Boolean.hashCode(this.tour) + jg3.b(jg3.b(Boolean.hashCode(this.sights) * 31, 31, this.months), 31, this.latest);
    }

    public String toString() {
        boolean z = this.sights;
        boolean z2 = this.months;
        return rr4.m(", tour=", ")", phd.e("PhotoGallerySectionPresence(sights=", z, ", months=", z2, ", latest="), this.latest, this.tour);
    }

    public x7q(boolean z, boolean z2, boolean z3, boolean z4) {
        this.sights = z;
        this.months = z2;
        this.latest = z3;
        this.tour = z4;
    }

    public x7q() {
        this(false, false, false, false, 15, null);
    }
}

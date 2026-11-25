package defpackage;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ykz {
    private int completedCount;
    private int photoCount;
    private int reviewCount;
    private int trackCount;

    public /* synthetic */ ykz(int i, int i2, int i3, int i4, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this((i5 & 1) != 0 ? 0 : i, (i5 & 2) != 0 ? 0 : i2, (i5 & 4) != 0 ? 0 : i3, (i5 & 8) != 0 ? 0 : i4);
    }

    public static /* synthetic */ ykz copy$default(ykz ykzVar, int i, int i2, int i3, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i = ykzVar.reviewCount;
        }
        if ((i5 & 2) != 0) {
            i2 = ykzVar.photoCount;
        }
        if ((i5 & 4) != 0) {
            i3 = ykzVar.trackCount;
        }
        if ((i5 & 8) != 0) {
            i4 = ykzVar.completedCount;
        }
        return ykzVar.copy(i, i2, i3, i4);
    }

    public final int component1() {
        return this.reviewCount;
    }

    public final int component2() {
        return this.photoCount;
    }

    public final int component3() {
        return this.trackCount;
    }

    public final int component4() {
        return this.completedCount;
    }

    public final ykz copy(int i, int i2, int i3, int i4) {
        return new ykz(i, i2, i3, i4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ykz)) {
            return false;
        }
        ykz ykzVar = (ykz) obj;
        return this.reviewCount == ykzVar.reviewCount && this.photoCount == ykzVar.photoCount && this.trackCount == ykzVar.trackCount && this.completedCount == ykzVar.completedCount;
    }

    public final int getCompletedCount() {
        return this.completedCount;
    }

    public final int getPhotoCount() {
        return this.photoCount;
    }

    public final int getReviewCount() {
        return this.reviewCount;
    }

    public final int getTrackCount() {
        return this.trackCount;
    }

    public int hashCode() {
        return Integer.hashCode(this.completedCount) + d6e.a(this.trackCount, d6e.a(this.photoCount, Integer.hashCode(this.reviewCount) * 31, 31), 31);
    }

    public final void setCompletedCount(int i) {
        this.completedCount = i;
    }

    public final void setPhotoCount(int i) {
        this.photoCount = i;
    }

    public final void setReviewCount(int i) {
        this.reviewCount = i;
    }

    public final void setTrackCount(int i) {
        this.trackCount = i;
    }

    public String toString() {
        return rr4.g(this.trackCount, this.completedCount, ", completedCount=", ")", d6e.s(this.reviewCount, this.photoCount, "TrailCounts(reviewCount=", ", photoCount=", ", trackCount="));
    }

    public ykz(int i, int i2, int i3, int i4) {
        this.reviewCount = i;
        this.photoCount = i2;
        this.trackCount = i3;
        this.completedCount = i4;
    }

    public ykz() {
        this(0, 0, 0, 0, 15, null);
    }
}

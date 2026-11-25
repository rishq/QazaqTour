package defpackage;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0004\u0010\u0006¨\u0006\b"}, d2 = {"Lest;", "", "", "Lh30;", "a", "Ljava/util/List;", "()Ljava/util/List;", "activities", "reviews-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class est {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @SerializedName(ggz.ACTIVITY)
    private final List<h30> activities;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final List getActivities() {
        return this.activities;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof est) && Intrinsics.f(this.activities, ((est) obj).activities);
    }

    public final int hashCode() {
        return this.activities.hashCode();
    }

    public final String toString() {
        return yjx.j("ReviewsFacets(activities=", ")", this.activities);
    }
}

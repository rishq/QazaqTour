package defpackage;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0004\u001a\u0004\b\u0003\u0010\u0006¨\u0006\t"}, d2 = {"Ludz;", "", "Lvie;", "a", "Lvie;", "b", "()Lvie;", "start", "last", "AllTrails.base:base-trackrecorder"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class udz {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @SerializedName("start")
    private final vie start;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("last")
    private final vie last;

    public udz(vie vieVar, vie vieVar2) {
        this.start = vieVar;
        this.last = vieVar2;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final vie getLast() {
        return this.last;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final vie getStart() {
        return this.start;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof udz)) {
            return false;
        }
        udz udzVar = (udz) obj;
        return Intrinsics.f(this.start, udzVar.start) && Intrinsics.f(this.last, udzVar.last);
    }

    public final int hashCode() {
        return ((this.start == null ? 0 : this.start.hashCode()) * 31) + (this.last != null ? this.last.hashCode() : 0);
    }

    public final String toString() {
        return "TrackRecorderLocation(start=" + this.start + ", last=" + this.last + ")";
    }
}

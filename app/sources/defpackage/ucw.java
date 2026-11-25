package defpackage;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.google.gson.annotations.SerializedName;
import io.ktor.http.LinkHeader;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\n\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006R\u001a\u0010\f\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\u0003\u0010\u0006R\u001a\u0010\r\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001a\u0010\u000e\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0004\u001a\u0004\b\u000b\u0010\u0006¨\u0006\u000f"}, d2 = {"Lucw;", "", "", "a", "Ljava/lang/String;", "e", "()Ljava/lang/String;", "trailRemoteId", "b", DateTokenConverter.CONVERTER_KEY, LinkHeader.Parameters.Title, "c", "distance", "elevationGain", "profilePhotoUrl", "AllTrails.base:base-trackrecorder"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class ucw {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @SerializedName("trailRemoteId")
    private final String trailRemoteId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName(LinkHeader.Parameters.Title)
    private final String title;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @SerializedName("distance")
    private final String distance;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @SerializedName("elevationGain")
    private final String elevationGain;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @SerializedName("profilePhotoUrl")
    private final String profilePhotoUrl;

    public ucw(String str, String str2, String str3, String str4, String str5) {
        d6e.z(str, str3, str4, str5);
        this.trailRemoteId = str;
        this.title = str2;
        this.distance = str3;
        this.elevationGain = str4;
        this.profilePhotoUrl = str5;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getDistance() {
        return this.distance;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getElevationGain() {
        return this.elevationGain;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getProfilePhotoUrl() {
        return this.profilePhotoUrl;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getTrailRemoteId() {
        return this.trailRemoteId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ucw)) {
            return false;
        }
        ucw ucwVar = (ucw) obj;
        return Intrinsics.f(this.trailRemoteId, ucwVar.trailRemoteId) && Intrinsics.f(this.title, ucwVar.title) && Intrinsics.f(this.distance, ucwVar.distance) && Intrinsics.f(this.elevationGain, ucwVar.elevationGain) && Intrinsics.f(this.profilePhotoUrl, ucwVar.profilePhotoUrl);
    }

    public final int hashCode() {
        return this.profilePhotoUrl.hashCode() + fbu.a(fbu.a(fbu.a(this.trailRemoteId.hashCode() * 31, 31, this.title), 31, this.distance), 31, this.elevationGain);
    }

    public final String toString() {
        String str = this.trailRemoteId;
        String str2 = this.title;
        String str3 = this.distance;
        String str4 = this.elevationGain;
        String str5 = this.profilePhotoUrl;
        StringBuilder sbW = rr4.w("SimpleTrail(trailRemoteId=", str, ", title=", str2, ", distance=");
        rr4.B(sbW, str3, ", elevationGain=", str4, ", profilePhotoUrl=");
        return u.p(sbW, str5, ")");
    }
}

package com.qazaqtour.model.rpc.response;

import com.google.gson.annotations.SerializedName;
import defpackage.rr4;
import defpackage.u;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0003HÖ\u0081\u0004R'\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u0092\u0002\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u0002¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR'\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u0092\u0002\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\tR'\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u0092\u0002\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\t¨\u0006\u0018"}, d2 = {"Lcom/qazaqtour/model/rpc/response/ReviewTrailCondition;", "", "description", "", "name", "uid", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDescription", "()Ljava/lang/String;", "Lcom/google/gson/annotations/SerializedName;", "value", "getName", "getUid", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "base"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class ReviewTrailCondition {

    @SerializedName("description")
    private final String description;

    @SerializedName("name")
    private final String name;

    @SerializedName("uid")
    private final String uid;

    public ReviewTrailCondition(String str, String str2, String str3) {
        this.description = str;
        this.name = str2;
        this.uid = str3;
    }

    public static /* synthetic */ ReviewTrailCondition copy$default(ReviewTrailCondition reviewTrailCondition, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = reviewTrailCondition.description;
        }
        if ((i & 2) != 0) {
            str2 = reviewTrailCondition.name;
        }
        if ((i & 4) != 0) {
            str3 = reviewTrailCondition.uid;
        }
        return reviewTrailCondition.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getUid() {
        return this.uid;
    }

    public final ReviewTrailCondition copy(String description, String name, String uid) {
        return new ReviewTrailCondition(description, name, uid);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReviewTrailCondition)) {
            return false;
        }
        ReviewTrailCondition reviewTrailCondition = (ReviewTrailCondition) other;
        return Intrinsics.f(this.description, reviewTrailCondition.description) && Intrinsics.f(this.name, reviewTrailCondition.name) && Intrinsics.f(this.uid, reviewTrailCondition.uid);
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getName() {
        return this.name;
    }

    public final String getUid() {
        return this.uid;
    }

    public int hashCode() {
        return ((((this.description == null ? 0 : this.description.hashCode()) * 31) + (this.name == null ? 0 : this.name.hashCode())) * 31) + (this.uid != null ? this.uid.hashCode() : 0);
    }

    public String toString() {
        String str = this.description;
        String str2 = this.name;
        return u.p(rr4.w("ReviewTrailCondition(description=", str, ", name=", str2, ", uid="), this.uid, ")");
    }
}

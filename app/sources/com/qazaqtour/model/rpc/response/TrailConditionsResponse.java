package com.qazaqtour.model.rpc.response;

import com.google.gson.annotations.SerializedName;
import defpackage.yjx;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0012B\u0019\u0012\u0010\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0013\u0010\t\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003HÆ\u0003J\u001d\u0010\n\u001a\u00020\u00002\u0012\b\u0002\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u001b\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/qazaqtour/model/rpc/response/TrailConditionsResponse;", "", "trailConditions", "", "Lcom/qazaqtour/model/rpc/response/TrailConditionsResponse$TrailCondition;", "<init>", "(Ljava/util/List;)V", "getTrailConditions", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "TrailCondition", "base"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class TrailConditionsResponse {
    private final List<TrailCondition> trailConditions;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tR'\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u0092\u0002\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u0002¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR'\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u0092\u0002\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR)\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004\u0092\u0002\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u0005¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R'\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u0092\u0002\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000b¨\u0006\u0013"}, d2 = {"Lcom/qazaqtour/model/rpc/response/TrailConditionsResponse$TrailCondition;", "", "uid", "", "name", "count", "", "lastMentionedAt", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V", "getUid", "()Ljava/lang/String;", "Lcom/google/gson/annotations/SerializedName;", "value", "getName", "getCount", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getLastMentionedAt", "base"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class TrailCondition {

        @SerializedName("count")
        private final Integer count;

        @SerializedName("lastMentionedAt")
        private final String lastMentionedAt;

        @SerializedName("name")
        private final String name;

        @SerializedName("uid")
        private final String uid;

        public TrailCondition(String str, String str2, Integer num, String str3) {
            this.uid = str;
            this.name = str2;
            this.count = num;
            this.lastMentionedAt = str3;
        }

        public final Integer getCount() {
            return this.count;
        }

        public final String getLastMentionedAt() {
            return this.lastMentionedAt;
        }

        public final String getName() {
            return this.name;
        }

        public final String getUid() {
            return this.uid;
        }
    }

    public TrailConditionsResponse(List<TrailCondition> list) {
        this.trailConditions = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TrailConditionsResponse copy$default(TrailConditionsResponse trailConditionsResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = trailConditionsResponse.trailConditions;
        }
        return trailConditionsResponse.copy(list);
    }

    public final List<TrailCondition> component1() {
        return this.trailConditions;
    }

    public final TrailConditionsResponse copy(List<TrailCondition> trailConditions) {
        return new TrailConditionsResponse(trailConditions);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof TrailConditionsResponse) && Intrinsics.f(this.trailConditions, ((TrailConditionsResponse) other).trailConditions);
    }

    public final List<TrailCondition> getTrailConditions() {
        return this.trailConditions;
    }

    public int hashCode() {
        List<TrailCondition> list = this.trailConditions;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public String toString() {
        return yjx.j("TrailConditionsResponse(trailConditions=", ")", this.trailConditions);
    }
}

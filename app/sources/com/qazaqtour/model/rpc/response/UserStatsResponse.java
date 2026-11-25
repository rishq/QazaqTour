package com.qazaqtour.model.rpc.response;

import com.qazaqtour.model.rpc.Meta;
import com.google.gson.annotations.SerializedName;
import defpackage.e720;
import defpackage.p720;
import defpackage.v39;
import defpackage.x620;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0006R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R0\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00118\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/qazaqtour/model/rpc/response/UserStatsResponse;", "Lcom/qazaqtour/model/rpc/response/BaseResponse;", "<init>", "()V", "Lcom/qazaqtour/model/rpc/Meta;", "meta", "(Lcom/qazaqtour/model/rpc/Meta;)V", "Lx620;", "totals", "Lx620;", "getTotals", "()Lx620;", "Le720;", "bests", "Le720;", "getBests", "()Le720;", "", "", "Lp720;", "mapStatsByYear", "Ljava/util/Map;", "getMapStatsByYear", "()Ljava/util/Map;", "setMapStatsByYear", "(Ljava/util/Map;)V", "base"}, k = 1, mv = {2, 4, 0}, xi = 48)
@v39
public final class UserStatsResponse extends BaseResponse {
    private final e720 bests;

    @SerializedName("by_year")
    private Map<Integer, p720> mapStatsByYear;
    private final x620 totals;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserStatsResponse(Meta meta) {
        super(meta);
        meta.getClass();
    }

    public final e720 getBests() {
        return this.bests;
    }

    public final Map<Integer, p720> getMapStatsByYear() {
        return this.mapStatsByYear;
    }

    public final x620 getTotals() {
        return this.totals;
    }

    public final void setMapStatsByYear(Map<Integer, p720> map) {
        this.mapStatsByYear = map;
    }

    public UserStatsResponse() {
        super(null, 1, null);
    }
}

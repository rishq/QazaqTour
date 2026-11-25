package com.qazaqtour.model.filter;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\u0011\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J,\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0011J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/qazaqtour/model/filter/PrecisionAndRadiusConfig;", "", "aroundRadius", "", "aroundPrecision", "", "Lcom/qazaqtour/model/filter/RangePrecision;", "<init>", "(Ljava/lang/Integer;Ljava/util/List;)V", "getAroundRadius", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getAroundPrecision", "()Ljava/util/List;", "component1", "component2", "copy", "(Ljava/lang/Integer;Ljava/util/List;)Lcom/qazaqtour/model/filter/PrecisionAndRadiusConfig;", "equals", "", "other", "hashCode", "toString", "", "base"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class PrecisionAndRadiusConfig {
    private final List<RangePrecision> aroundPrecision;
    private final Integer aroundRadius;

    public PrecisionAndRadiusConfig(Integer num, List<RangePrecision> list) {
        this.aroundRadius = num;
        this.aroundPrecision = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PrecisionAndRadiusConfig copy$default(PrecisionAndRadiusConfig precisionAndRadiusConfig, Integer num, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            num = precisionAndRadiusConfig.aroundRadius;
        }
        if ((i & 2) != 0) {
            list = precisionAndRadiusConfig.aroundPrecision;
        }
        return precisionAndRadiusConfig.copy(num, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getAroundRadius() {
        return this.aroundRadius;
    }

    public final List<RangePrecision> component2() {
        return this.aroundPrecision;
    }

    public final PrecisionAndRadiusConfig copy(Integer aroundRadius, List<RangePrecision> aroundPrecision) {
        return new PrecisionAndRadiusConfig(aroundRadius, aroundPrecision);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PrecisionAndRadiusConfig)) {
            return false;
        }
        PrecisionAndRadiusConfig precisionAndRadiusConfig = (PrecisionAndRadiusConfig) other;
        return Intrinsics.f(this.aroundRadius, precisionAndRadiusConfig.aroundRadius) && Intrinsics.f(this.aroundPrecision, precisionAndRadiusConfig.aroundPrecision);
    }

    public final List<RangePrecision> getAroundPrecision() {
        return this.aroundPrecision;
    }

    public final Integer getAroundRadius() {
        return this.aroundRadius;
    }

    public int hashCode() {
        Integer num = this.aroundRadius;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        List<RangePrecision> list = this.aroundPrecision;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "PrecisionAndRadiusConfig(aroundRadius=" + this.aroundRadius + ", aroundPrecision=" + this.aroundPrecision + ")";
    }
}

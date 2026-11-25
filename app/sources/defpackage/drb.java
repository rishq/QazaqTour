package defpackage;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.google.gson.annotations.SerializedName;
import io.ktor.http.LinkHeader;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0007\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\r\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0010\u001a\u0004\b\u0015\u0010\u0012R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0010\u001a\u0004\b\u0018\u0010\u0012R\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u0010\u001a\u0004\b\u001b\u0010\u0012R\u001a\u0010\"\u001a\u00020\u001d8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!¨\u0006#"}, d2 = {"Ldrb;", "Ljrb;", "", "a", "Ljava/lang/Long;", "getId", "()Ljava/lang/Long;", "id", "Lgrb$a;", "b", "Lgrb$a;", "getType", "()Lgrb$a;", LinkHeader.Parameters.Type, "Lfnb;", "c", "Lfnb;", "getTopRight", "()Lfnb;", "topRight", DateTokenConverter.CONVERTER_KEY, "getBottomLeft", "bottomLeft", "e", "getTopLeft", "topLeft", "f", "getBottomRight", "bottomRight", "", "g", "F", "getMapRotation", "()F", "mapRotation", "QazaqTour:explore-search-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class drb implements jrb {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @SerializedName("id")
    private final Long id;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("placeType")
    private final grb.a type;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @SerializedName("topRight")
    private final fnb topRight;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @SerializedName("bottomLeft")
    private final fnb bottomLeft;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @SerializedName("topLeft")
    private final fnb topLeft;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @SerializedName("bottomRight")
    private final fnb bottomRight;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @SerializedName("mapRotation")
    private final float mapRotation;

    public drb(Long l, grb.a aVar, fnb fnbVar, fnb fnbVar2, fnb fnbVar3, fnb fnbVar4, float f) {
        this.id = l;
        this.type = aVar;
        this.topRight = fnbVar;
        this.bottomLeft = fnbVar2;
        this.topLeft = fnbVar3;
        this.bottomRight = fnbVar4;
        this.mapRotation = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof drb)) {
            return false;
        }
        drb drbVar = (drb) obj;
        return Intrinsics.f(this.id, drbVar.id) && this.type == drbVar.type && Intrinsics.f(this.topRight, drbVar.topRight) && Intrinsics.f(this.bottomLeft, drbVar.bottomLeft) && Intrinsics.f(this.topLeft, drbVar.topLeft) && Intrinsics.f(this.bottomRight, drbVar.bottomRight) && Float.compare(this.mapRotation, drbVar.mapRotation) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.mapRotation) + ((((((((((((this.id == null ? 0 : this.id.hashCode()) * 31) + (this.type == null ? 0 : this.type.hashCode())) * 31) + (this.topRight == null ? 0 : this.topRight.hashCode())) * 31) + (this.bottomLeft == null ? 0 : this.bottomLeft.hashCode())) * 31) + (this.topLeft == null ? 0 : this.topLeft.hashCode())) * 31) + (this.bottomRight != null ? this.bottomRight.hashCode() : 0)) * 31);
    }

    public final String toString() {
        Long l = this.id;
        grb.a aVar = this.type;
        fnb fnbVar = this.topRight;
        fnb fnbVar2 = this.bottomLeft;
        fnb fnbVar3 = this.topLeft;
        fnb fnbVar4 = this.bottomRight;
        float f = this.mapRotation;
        StringBuilder sb = new StringBuilder("BoundedPlace(id=");
        sb.append(l);
        sb.append(", type=");
        sb.append(aVar);
        sb.append(", topRight=");
        sb.append(fnbVar);
        sb.append(", bottomLeft=");
        sb.append(fnbVar2);
        sb.append(", topLeft=");
        sb.append(fnbVar3);
        sb.append(", bottomRight=");
        sb.append(fnbVar4);
        sb.append(", mapRotation=");
        return cy3.g(f, ")", sb);
    }
}

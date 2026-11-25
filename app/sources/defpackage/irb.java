package defpackage;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u0007\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001R(\u0010\b\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\u001c\u0010\r\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\n\u001a\u0004\b\u000f\u0010\fR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\n\u001a\u0004\b\u0012\u0010\fR\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\n\u001a\u0004\b\u0015\u0010\fR\u001a\u0010\u001c\u001a\u00020\u00178\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lirb;", "Ljrb;", "", "Lfnb;", "a", "Ljava/util/List;", "getPolygons", "()Ljava/util/List;", "polygons", "b", "Lfnb;", "getTopRight", "()Lfnb;", "topRight", "c", "getBottomLeft", "bottomLeft", DateTokenConverter.CONVERTER_KEY, "getTopLeft", "topLeft", "e", "getBottomRight", "bottomRight", "", "f", "F", "getMapRotation", "()F", "mapRotation", "AllTrails:explore-search-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class irb implements jrb {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @SerializedName("polygons")
    private final List<List<fnb>> polygons;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("topRight")
    private final fnb topRight;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @SerializedName("bottomLeft")
    private final fnb bottomLeft;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @SerializedName("topLeft")
    private final fnb topLeft;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @SerializedName("bottomRight")
    private final fnb bottomRight;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @SerializedName("mapRotation")
    private final float mapRotation;

    public irb(ArrayList arrayList, fnb fnbVar, fnb fnbVar2, fnb fnbVar3, fnb fnbVar4, float f) {
        this.polygons = arrayList;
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
        if (!(obj instanceof irb)) {
            return false;
        }
        irb irbVar = (irb) obj;
        return Intrinsics.f(this.polygons, irbVar.polygons) && Intrinsics.f(this.topRight, irbVar.topRight) && Intrinsics.f(this.bottomLeft, irbVar.bottomLeft) && Intrinsics.f(this.topLeft, irbVar.topLeft) && Intrinsics.f(this.bottomRight, irbVar.bottomRight) && Float.compare(this.mapRotation, irbVar.mapRotation) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.mapRotation) + ((((((((((this.polygons == null ? 0 : this.polygons.hashCode()) * 31) + (this.topRight == null ? 0 : this.topRight.hashCode())) * 31) + (this.bottomLeft == null ? 0 : this.bottomLeft.hashCode())) * 31) + (this.topLeft == null ? 0 : this.topLeft.hashCode())) * 31) + (this.bottomRight != null ? this.bottomRight.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "PolygonsWithBoundingBox(polygons=" + this.polygons + ", topRight=" + this.topRight + ", bottomLeft=" + this.bottomLeft + ", topLeft=" + this.topLeft + ", bottomRight=" + this.bottomRight + ", mapRotation=" + this.mapRotation + ")";
    }
}

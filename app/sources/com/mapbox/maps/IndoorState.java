package com.mapbox.maps;

import ch.qos.logback.core.CoreConstants;
import defpackage.k530;
import defpackage.u;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0017B\u001d\b\u0002\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0096\u0002J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u0015H\u0007J\b\u0010\u0016\u001a\u00020\u0006H\u0016R\"\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/mapbox/maps/IndoorState;", "Ljava/io/Serializable;", "floors", "", "Lcom/mapbox/maps/IndoorFloor;", "selectedFloorId", "", "(Ljava/util/List;Ljava/lang/String;)V", "getFloors$annotations", "()V", "getFloors", "()Ljava/util/List;", "getSelectedFloorId", "()Ljava/lang/String;", "equals", "", "other", "", "hashCode", "", "toBuilder", "Lcom/mapbox/maps/IndoorState$Builder;", "toString", "Builder", "sdk_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class IndoorState implements Serializable {
    private final List<IndoorFloor> floors;
    private final String selectedFloorId;

    private IndoorState(List<IndoorFloor> list, String str) {
        this.floors = list;
        this.selectedFloorId = str;
    }

    public boolean equals(Object other) {
        if (!(other instanceof IndoorState)) {
            return false;
        }
        IndoorState indoorState = (IndoorState) other;
        return Intrinsics.f(this.floors, indoorState.floors) && Intrinsics.f(this.selectedFloorId, indoorState.selectedFloorId);
    }

    public final List<IndoorFloor> getFloors() {
        return this.floors;
    }

    public final String getSelectedFloorId() {
        return this.selectedFloorId;
    }

    public int hashCode() {
        return Objects.hash(this.floors, this.selectedFloorId);
    }

    public final Builder toBuilder() {
        return new Builder(this.floors, this.selectedFloorId).setFloors(this.floors).setSelectedFloorId(this.selectedFloorId);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("IndoorState(floors=");
        sb.append(this.floors);
        sb.append(", selectedFloorId=");
        return u.o(sb, this.selectedFloorId, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\b\u0010\u0013\u001a\u00020\u0014H\u0007J\u0016\u0010\r\u001a\u00020\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0007J\u000e\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0006R8\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006@FX\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR$\u0010\u0005\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0015"}, d2 = {"Lcom/mapbox/maps/IndoorState$Builder;", "", "floors", "", "Lcom/mapbox/maps/IndoorFloor;", "selectedFloorId", "", "(Ljava/util/List;Ljava/lang/String;)V", "<set-?>", "getFloors$annotations", "()V", "getFloors", "()Ljava/util/List;", "setFloors", "(Ljava/util/List;)V", "getSelectedFloorId", "()Ljava/lang/String;", "setSelectedFloorId", "(Ljava/lang/String;)V", "build", "Lcom/mapbox/maps/IndoorState;", "sdk_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Builder {
        private List<IndoorFloor> floors;
        private String selectedFloorId;

        public Builder(List<IndoorFloor> list, String str) {
            list.getClass();
            str.getClass();
            this.floors = list;
            this.selectedFloorId = str;
        }

        public final IndoorState build() {
            List<IndoorFloor> list = this.floors;
            DefaultConstructorMarker defaultConstructorMarker = null;
            if (list == null) {
                k530.l("Could not build an instance of IndoorState through IndoorState.Builder because floors was null.");
                return null;
            }
            if (this.selectedFloorId == null) {
                k530.l("Could not build an instance of IndoorState through IndoorState.Builder because selectedFloorId was null.");
                return null;
            }
            list.getClass();
            String str = this.selectedFloorId;
            str.getClass();
            return new IndoorState(list, str, defaultConstructorMarker);
        }

        public final List<IndoorFloor> getFloors() {
            return this.floors;
        }

        public final String getSelectedFloorId() {
            return this.selectedFloorId;
        }

        /* JADX INFO: renamed from: setFloors, reason: collision with other method in class */
        public final /* synthetic */ void m343setFloors(List list) {
            list.getClass();
            this.floors = list;
        }

        /* JADX INFO: renamed from: setSelectedFloorId, reason: collision with other method in class */
        public final /* synthetic */ void m344setSelectedFloorId(String str) {
            str.getClass();
            this.selectedFloorId = str;
        }

        public final Builder setFloors(List<IndoorFloor> floors) {
            floors.getClass();
            this.floors = floors;
            return this;
        }

        public final Builder setSelectedFloorId(String selectedFloorId) {
            selectedFloorId.getClass();
            this.selectedFloorId = selectedFloorId;
            return this;
        }

        public static /* synthetic */ void getFloors$annotations() {
        }
    }

    public /* synthetic */ IndoorState(List list, String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, str);
    }

    public static /* synthetic */ void getFloors$annotations() {
    }
}

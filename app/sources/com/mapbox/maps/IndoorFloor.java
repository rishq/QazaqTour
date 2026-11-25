package com.mapbox.maps;

import ch.qos.logback.core.CoreConstants;
import defpackage.k530;
import defpackage.u;
import java.io.Serializable;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0012B\u0017\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0096\u0002J\b\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u0010H\u0007J\b\u0010\u0011\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/mapbox/maps/IndoorFloor;", "Ljava/io/Serializable;", "id", "", "name", "(Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getName", "equals", "", "other", "", "hashCode", "", "toBuilder", "Lcom/mapbox/maps/IndoorFloor$Builder;", "toString", "Builder", "sdk_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class IndoorFloor implements Serializable {
    private final String id;
    private final String name;

    private IndoorFloor(String str, String str2) {
        this.id = str;
        this.name = str2;
    }

    public boolean equals(Object other) {
        if (!(other instanceof IndoorFloor)) {
            return false;
        }
        IndoorFloor indoorFloor = (IndoorFloor) other;
        return Intrinsics.f(this.id, indoorFloor.id) && Intrinsics.f(this.name, indoorFloor.name);
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        return Objects.hash(this.id, this.name);
    }

    public final Builder toBuilder() {
        return new Builder(this.id, this.name).setId(this.id).setName(this.name);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("IndoorFloor(id=");
        sb.append(this.id);
        sb.append(", name=");
        return u.o(sb, this.name, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\b\u0010\r\u001a\u00020\u000eH\u0007J\u000e\u0010\t\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0003J\u000e\u0010\f\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003R$\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0003@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR$\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0003@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\n¨\u0006\u000f"}, d2 = {"Lcom/mapbox/maps/IndoorFloor$Builder;", "", "id", "", "name", "(Ljava/lang/String;Ljava/lang/String;)V", "<set-?>", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "getName", "setName", "build", "Lcom/mapbox/maps/IndoorFloor;", "sdk_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Builder {
        private String id;
        private String name;

        public Builder(String str, String str2) {
            str.getClass();
            str2.getClass();
            this.id = str;
            this.name = str2;
        }

        public final IndoorFloor build() {
            String str = this.id;
            DefaultConstructorMarker defaultConstructorMarker = null;
            if (str == null) {
                k530.l("Could not build an instance of IndoorFloor through IndoorFloor.Builder because id was null.");
                return null;
            }
            if (this.name == null) {
                k530.l("Could not build an instance of IndoorFloor through IndoorFloor.Builder because name was null.");
                return null;
            }
            str.getClass();
            String str2 = this.name;
            str2.getClass();
            return new IndoorFloor(str, str2, defaultConstructorMarker);
        }

        public final String getId() {
            return this.id;
        }

        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: setId, reason: collision with other method in class */
        public final /* synthetic */ void m341setId(String str) {
            str.getClass();
            this.id = str;
        }

        /* JADX INFO: renamed from: setName, reason: collision with other method in class */
        public final /* synthetic */ void m342setName(String str) {
            str.getClass();
            this.name = str;
        }

        public final Builder setId(String id) {
            id.getClass();
            this.id = id;
            return this;
        }

        public final Builder setName(String name) {
            name.getClass();
            this.name = name;
            return this;
        }
    }

    public /* synthetic */ IndoorFloor(String str, String str2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2);
    }
}

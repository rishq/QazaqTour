package com.mapbox.common;

import com.mapbox.bindgen.RecordUtils;
import com.mapbox.bindgen.Value;
import defpackage.sh5;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class TileStoreGenericEvent implements Serializable {
    private final Value data;
    private final String name;
    private final String text;

    static {
        BaseMapboxInitializer.init(MapboxSDKCommonInitializerImpl.class);
    }

    public TileStoreGenericEvent(String str, String str2, Value value) {
        this.name = str;
        this.text = str2;
        this.data = value;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || TileStoreGenericEvent.class != obj.getClass()) {
            return false;
        }
        TileStoreGenericEvent tileStoreGenericEvent = (TileStoreGenericEvent) obj;
        return Objects.equals(this.name, tileStoreGenericEvent.name) && Objects.equals(this.text, tileStoreGenericEvent.text) && Objects.equals(this.data, tileStoreGenericEvent.data);
    }

    public Value getData() {
        return this.data;
    }

    public String getName() {
        return this.name;
    }

    public String getText() {
        return this.text;
    }

    public int hashCode() {
        return Objects.hash(this.name, this.text, this.data);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("[name: ");
        sh5.y(sb, this.name, ", text: ");
        sh5.y(sb, this.text, ", data: ");
        sb.append(RecordUtils.fieldToString(this.data));
        sb.append("]");
        return sb.toString();
    }
}

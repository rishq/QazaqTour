package com.mapbox.common;

import com.mapbox.bindgen.RecordUtils;
import defpackage.cy3;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public class TileStoreImportError implements Serializable {
    private final String message;
    private final TileStoreImportErrorType type;

    static {
        BaseMapboxInitializer.init(MapboxSDKCommonInitializerImpl.class);
    }

    public TileStoreImportError(TileStoreImportErrorType tileStoreImportErrorType, String str) {
        this.type = tileStoreImportErrorType;
        this.message = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        TileStoreImportError tileStoreImportError = (TileStoreImportError) obj;
        return Objects.equals(this.type, tileStoreImportError.type) && Objects.equals(this.message, tileStoreImportError.message);
    }

    public String getMessage() {
        return this.message;
    }

    public TileStoreImportErrorType getType() {
        return this.type;
    }

    public int hashCode() {
        return Objects.hash(this.type, this.message);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("[type: ");
        sb.append(RecordUtils.fieldToString(this.type));
        sb.append(", message: ");
        return cy3.o(sb, this.message, "]");
    }
}

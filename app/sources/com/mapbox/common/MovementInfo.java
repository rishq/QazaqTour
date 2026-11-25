package com.mapbox.common;

import com.mapbox.bindgen.RecordUtils;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class MovementInfo implements Serializable {
    private final HashMap<MovementMode, Integer> movementMode;
    private final MovementModeProvider movementProvider;

    static {
        BaseMapboxInitializer.init(MapboxSDKCommonInitializerImpl.class);
    }

    public MovementInfo(HashMap<MovementMode, Integer> map, MovementModeProvider movementModeProvider) {
        this.movementMode = map;
        this.movementProvider = movementModeProvider;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        MovementInfo movementInfo = (MovementInfo) obj;
        return Objects.equals(this.movementMode, movementInfo.movementMode) && Objects.equals(this.movementProvider, movementInfo.movementProvider);
    }

    public HashMap<MovementMode, Integer> getMovementMode() {
        return this.movementMode;
    }

    public MovementModeProvider getMovementProvider() {
        return this.movementProvider;
    }

    public int hashCode() {
        return Objects.hash(this.movementMode, this.movementProvider);
    }

    public String toString() {
        return "[movementMode: " + RecordUtils.fieldToString(this.movementMode) + ", movementProvider: " + RecordUtils.fieldToString(this.movementProvider) + "]";
    }
}

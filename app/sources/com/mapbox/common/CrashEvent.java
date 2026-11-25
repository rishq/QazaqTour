package com.mapbox.common;

import com.mapbox.bindgen.RecordUtils;
import defpackage.sh5;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class CrashEvent implements Serializable {
    private final String appStartDate;
    private final HashMap<String, String> customData;
    private final boolean isSilent;
    private final String threadDetails;

    static {
        BaseMapboxInitializer.init(MapboxSDKCommonInitializerImpl.class);
    }

    public CrashEvent(boolean z, String str, String str2, HashMap<String, String> map) {
        this.isSilent = z;
        this.threadDetails = str;
        this.appStartDate = str2;
        this.customData = map;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        CrashEvent crashEvent = (CrashEvent) obj;
        return this.isSilent == crashEvent.isSilent && Objects.equals(this.threadDetails, crashEvent.threadDetails) && Objects.equals(this.appStartDate, crashEvent.appStartDate) && Objects.equals(this.customData, crashEvent.customData);
    }

    public String getAppStartDate() {
        return this.appStartDate;
    }

    public HashMap<String, String> getCustomData() {
        return this.customData;
    }

    public boolean getIsSilent() {
        return this.isSilent;
    }

    public String getThreadDetails() {
        return this.threadDetails;
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(this.isSilent), this.threadDetails, this.appStartDate, this.customData);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("[isSilent: ");
        sb.append(RecordUtils.fieldToString(Boolean.valueOf(this.isSilent)));
        sb.append(", threadDetails: ");
        sh5.y(sb, this.threadDetails, ", appStartDate: ");
        sh5.y(sb, this.appStartDate, ", customData: ");
        sb.append(RecordUtils.fieldToString(this.customData));
        sb.append("]");
        return sb.toString();
    }
}

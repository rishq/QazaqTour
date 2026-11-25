package com.mapbox.common;

import com.mapbox.bindgen.RecordUtils;
import defpackage.h18;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class TaskOptions implements Serializable {
    private final long delay;
    private final TaskPriority priority;

    static {
        BaseMapboxInitializer.init(MapboxSDKCommonInitializerImpl.class);
    }

    public TaskOptions(long j) {
        this.delay = j;
        this.priority = TaskPriority.DEFAULT;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        TaskOptions taskOptions = (TaskOptions) obj;
        return this.delay == taskOptions.delay && Objects.equals(this.priority, taskOptions.priority);
    }

    public long getDelay() {
        return this.delay;
    }

    public TaskPriority getPriority() {
        return this.priority;
    }

    public int hashCode() {
        return Objects.hash(Long.valueOf(this.delay), this.priority);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("[delay: ");
        h18.t(sb, ", priority: ", this.delay);
        sb.append(RecordUtils.fieldToString(this.priority));
        sb.append("]");
        return sb.toString();
    }

    public TaskOptions(long j, TaskPriority taskPriority) {
        this.delay = j;
        this.priority = taskPriority;
    }
}

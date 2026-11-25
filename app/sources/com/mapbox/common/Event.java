package com.mapbox.common;

import com.mapbox.bindgen.RecordUtils;
import com.mapbox.bindgen.Value;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class Event implements Serializable {
    private final Value attributes;
    private final DeferredDeliveryRequestOptions deferredOptions;
    private EventPriority priority;

    static {
        BaseMapboxInitializer.init(MapboxSDKCommonInitializerImpl.class);
    }

    public Event(Value value, DeferredDeliveryRequestOptions deferredDeliveryRequestOptions) {
        this.attributes = value;
        this.deferredOptions = deferredDeliveryRequestOptions;
        this.priority = EventPriority.QUEUED;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Event event = (Event) obj;
        return Objects.equals(this.priority, event.priority) && Objects.equals(this.attributes, event.attributes) && Objects.equals(this.deferredOptions, event.deferredOptions);
    }

    public Value getAttributes() {
        return this.attributes;
    }

    public DeferredDeliveryRequestOptions getDeferredOptions() {
        return this.deferredOptions;
    }

    public EventPriority getPriority() {
        return this.priority;
    }

    public int hashCode() {
        return Objects.hash(this.priority, this.attributes, this.deferredOptions);
    }

    public void setPriority(EventPriority eventPriority) {
        this.priority = eventPriority;
    }

    public String toString() {
        return "[priority: " + RecordUtils.fieldToString(this.priority) + ", attributes: " + RecordUtils.fieldToString(this.attributes) + ", deferredOptions: " + RecordUtils.fieldToString(this.deferredOptions) + "]";
    }

    public Event(EventPriority eventPriority, Value value, DeferredDeliveryRequestOptions deferredDeliveryRequestOptions) {
        this.priority = eventPriority;
        this.attributes = value;
        this.deferredOptions = deferredDeliveryRequestOptions;
    }
}

package defpackage;

import ch.qos.logback.core.CoreConstants;
import com.mapbox.bindgen.Value;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ry2 {
    public static final ry2 b;
    public final Value a;

    static {
        Value valueValueOf = Value.valueOf("BackgroundPointOfInterestLabelsValue.INITIAL");
        valueValueOf.getClass();
        b = new ry2(valueValueOf);
        Value valueNullValue = Value.nullValue();
        valueNullValue.getClass();
        new ry2(valueNullValue);
        new ry2("circle");
        new ry2("none");
    }

    public ry2(String str) {
        this.a = new Value(str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ry2) && Intrinsics.f(this.a, ((ry2) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return jg3.g(new StringBuilder("BackgroundPointOfInterestLabelsValue(value="), this.a, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }

    public ry2(Value value) {
        value.getClass();
        this.a = value;
    }
}

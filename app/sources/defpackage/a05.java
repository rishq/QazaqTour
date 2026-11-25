package defpackage;

import ch.qos.logback.core.CoreConstants;
import com.mapbox.bindgen.Value;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class a05 {
    public static final a05 b;
    public final Value a;

    static {
        Value valueValueOf = Value.valueOf("ColorModePointOfInterestLabelsValue.INITIAL");
        valueValueOf.getClass();
        b = new a05(valueValueOf);
        Value valueNullValue = Value.nullValue();
        valueNullValue.getClass();
        new a05(valueNullValue);
        new a05("default");
        new a05("single");
    }

    public a05(String str) {
        this.a = new Value(str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a05) && Intrinsics.f(this.a, ((a05) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return jg3.g(new StringBuilder("ColorModePointOfInterestLabelsValue(value="), this.a, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }

    public a05(Value value) {
        value.getClass();
        this.a = value;
    }
}

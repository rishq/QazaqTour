package defpackage;

import ch.qos.logback.core.CoreConstants;
import com.mapbox.bindgen.Value;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class h9i {
    public static final h9i b;
    public final Value a;

    static {
        Value valueValueOf = Value.valueOf("LightPresetValue.INITIAL");
        valueValueOf.getClass();
        b = new h9i(valueValueOf);
        Value valueNullValue = Value.nullValue();
        valueNullValue.getClass();
        new h9i(valueNullValue);
        new h9i("day");
        new h9i("night");
        new h9i("dusk");
        new h9i("dawn");
    }

    public h9i(String str) {
        this.a = new Value(str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof h9i) && Intrinsics.f(this.a, ((h9i) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return jg3.g(new StringBuilder("LightPresetValue(value="), this.a, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }

    public h9i(Value value) {
        value.getClass();
        this.a = value;
    }
}

package defpackage;

import ch.qos.logback.core.CoreConstants;
import com.mapbox.bindgen.Value;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class xpy {
    public static final xpy b;
    public static final xpy c;
    public final Value a;

    static {
        Value valueValueOf = Value.valueOf("ThemeValue.INITIAL");
        valueValueOf.getClass();
        b = new xpy(valueValueOf);
        c = new xpy("default");
        new xpy("faded");
        new xpy("monochrome");
    }

    public xpy(String str) {
        this.a = new Value(str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof xpy) && Intrinsics.f(this.a, ((xpy) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return jg3.g(new StringBuilder("ThemeValue(value="), this.a, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }

    public xpy(Value value) {
        value.getClass();
        this.a = value;
    }
}

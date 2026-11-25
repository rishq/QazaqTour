package defpackage;

import ch.qos.logback.core.CoreConstants;
import com.mapbox.bindgen.Value;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class gyx implements mwf {
    public static final gyx b;
    public final Value a;

    static {
        Value valueValueOf = Value.valueOf("SymbolZOrderValue.INITIAL");
        valueValueOf.getClass();
        b = new gyx(valueValueOf);
        Value valueNullValue = Value.nullValue();
        valueNullValue.getClass();
        new gyx(valueNullValue);
        new gyx(new Value("auto"));
        new gyx(new Value("viewport-y"));
        new gyx(new Value("source"));
    }

    public gyx(Value value) {
        value.getClass();
        this.a = value;
    }

    @Override // defpackage.mwf
    public final boolean a() {
        return this != b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof gyx) && Intrinsics.f(this.a, ((gyx) obj).a);
    }

    @Override // defpackage.mwf
    public final Value getValue() {
        return this.a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return jg3.g(new StringBuilder("SymbolZOrderValue(value="), this.a, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}

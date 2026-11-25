package defpackage;

import ch.qos.logback.core.CoreConstants;
import com.mapbox.bindgen.Value;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class t9i implements mwf {
    public static final t9i b;
    public static final t9i c;
    public static final t9i d;
    public final Value a;

    static {
        Value valueValueOf = Value.valueOf("LineCapValue.INITIAL");
        valueValueOf.getClass();
        b = new t9i(valueValueOf);
        Value valueNullValue = Value.nullValue();
        valueNullValue.getClass();
        new t9i(valueNullValue);
        new t9i(new Value("butt"));
        c = new t9i(new Value("round"));
        d = new t9i(new Value("square"));
    }

    public t9i(Value value) {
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
        return (obj instanceof t9i) && Intrinsics.f(this.a, ((t9i) obj).a);
    }

    @Override // defpackage.mwf
    public final Value getValue() {
        return this.a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return jg3.g(new StringBuilder("LineCapValue(value="), this.a, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}

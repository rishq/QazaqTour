package defpackage;

import ch.qos.logback.core.CoreConstants;
import com.mapbox.bindgen.Value;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class jdx implements mwf {
    public static final jdx b = new jdx(new Value("StringValue.INITIAL"));
    public final Value a;

    static {
        Value valueNullValue = Value.nullValue();
        valueNullValue.getClass();
        new jdx(valueNullValue);
    }

    public jdx(String str) {
        this.a = u84.R(str);
    }

    @Override // defpackage.mwf
    public final boolean a() {
        return this != b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof jdx) && Intrinsics.f(this.a, ((jdx) obj).a);
    }

    @Override // defpackage.mwf
    public final Value getValue() {
        return this.a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return jg3.g(new StringBuilder("StringValue(value="), this.a, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }

    public jdx(Value value) {
        value.getClass();
        this.a = value;
    }
}

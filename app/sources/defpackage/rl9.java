package defpackage;

import ch.qos.logback.core.CoreConstants;
import com.mapbox.bindgen.Value;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class rl9 implements mwf {
    public static final rl9 b = new rl9(new Value("DoubleValue.INITIAL"));
    public final Value a;

    static {
        Value valueNullValue = Value.nullValue();
        valueNullValue.getClass();
        new rl9(valueNullValue);
    }

    public rl9(double d) {
        this.a = u84.R(Double.valueOf(d));
    }

    @Override // defpackage.mwf
    public final boolean a() {
        return this != b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof rl9) && Intrinsics.f(this.a, ((rl9) obj).a);
    }

    @Override // defpackage.mwf
    public final Value getValue() {
        return this.a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return jg3.g(new StringBuilder("DoubleValue(value="), this.a, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }

    public rl9(Value value) {
        value.getClass();
        this.a = value;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public rl9(b5c b5cVar) {
        this((Value) b5cVar);
        b5cVar.getClass();
    }
}

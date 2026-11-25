package defpackage;

import ch.qos.logback.core.CoreConstants;
import com.mapbox.bindgen.Value;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class op00 implements mwf {
    public static final op00 b;
    public final Value a;

    static {
        Value valueValueOf = Value.valueOf("Transition.INITIAL");
        valueValueOf.getClass();
        b = new op00(valueValueOf);
        Value valueNullValue = Value.nullValue();
        valueNullValue.getClass();
        new op00(valueNullValue);
    }

    public op00() {
        this.a = new Value((HashMap<String, Value>) sjk.d(new Pair("delay", new Value(0L)), new Pair("duration", new Value(1500L))));
    }

    @Override // defpackage.mwf
    public final boolean a() {
        return this != b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof op00) && Intrinsics.f(this.a, ((op00) obj).a);
    }

    @Override // defpackage.mwf
    public final Value getValue() {
        return this.a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return jg3.g(new StringBuilder("Transition(value="), this.a, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }

    public op00(Value value) {
        value.getClass();
        this.a = value;
    }
}

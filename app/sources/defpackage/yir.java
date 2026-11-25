package defpackage;

import ch.qos.logback.core.CoreConstants;
import com.mapbox.bindgen.Value;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class yir {
    public static final yir b;
    public static final yir c;
    public final Value a;

    static {
        Value valueValueOf = Value.valueOf("Projection.INITIAL");
        valueValueOf.getClass();
        b = new yir(valueValueOf);
        Value valueNullValue = Value.nullValue();
        valueNullValue.getClass();
        new yir(valueNullValue);
        new yir(bjr.b);
        c = new yir(bjr.c);
    }

    public yir(bjr bjrVar) {
        Value valueValueOf = Value.valueOf((HashMap<String, Value>) sjk.d(new Pair("name", new Value(bjrVar.a))));
        valueValueOf.getClass();
        this.a = valueValueOf;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof yir) && Intrinsics.f(this.a, ((yir) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return jg3.g(new StringBuilder("Projection(value="), this.a, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }

    public yir(Value value) {
        value.getClass();
        this.a = value;
    }
}

package defpackage;

import ch.qos.logback.core.CoreConstants;
import com.mapbox.bindgen.Value;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class tr4 implements mwf {
    public static final tr4 b = new tr4(new Value("ClusterProperties.INITIAL"));
    public final Value a;

    static {
        Value valueNullValue = Value.nullValue();
        valueNullValue.getClass();
        new tr4(valueNullValue);
    }

    public tr4(HashMap map) {
        this.a = u84.R(map);
    }

    @Override // defpackage.mwf
    public final boolean a() {
        return this != b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof tr4) && Intrinsics.f(this.a, ((tr4) obj).a);
    }

    @Override // defpackage.mwf
    public final Value getValue() {
        return this.a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return jg3.g(new StringBuilder("ClusterProperties(value="), this.a, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }

    public tr4(Value value) {
        value.getClass();
        this.a = value;
    }
}

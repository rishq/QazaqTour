package defpackage;

import ch.qos.logback.core.CoreConstants;
import com.mapbox.bindgen.Value;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class yhy implements mwf {
    public static final yhy b;
    public static final yhy c;
    public static final yhy d;
    public static final yhy e;
    public static final yhy f;
    public static final yhy g;
    public static final yhy h;
    public static final yhy i;
    public static final yhy j;
    public static final yhy k;
    public static final yhy l;
    public final Value a;

    static {
        Value valueValueOf = Value.valueOf("TextAnchorValue.INITIAL");
        valueValueOf.getClass();
        b = new yhy(valueValueOf);
        Value valueNullValue = Value.nullValue();
        valueNullValue.getClass();
        c = new yhy(valueNullValue);
        d = new yhy(new Value("center"));
        e = new yhy(new Value("left"));
        f = new yhy(new Value("right"));
        g = new yhy(new Value("top"));
        h = new yhy(new Value("bottom"));
        i = new yhy(new Value("top-left"));
        j = new yhy(new Value("top-right"));
        k = new yhy(new Value("bottom-left"));
        l = new yhy(new Value("bottom-right"));
    }

    public yhy(Value value) {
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
        return (obj instanceof yhy) && Intrinsics.f(this.a, ((yhy) obj).a);
    }

    @Override // defpackage.mwf
    public final Value getValue() {
        return this.a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return jg3.g(new StringBuilder("TextAnchorValue(value="), this.a, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}

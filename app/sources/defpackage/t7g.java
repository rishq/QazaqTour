package defpackage;

import ch.qos.logback.core.CoreConstants;
import com.mapbox.bindgen.Value;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class t7g implements mwf {
    public static final t7g b;
    public static final t7g c;
    public static final t7g d;
    public static final t7g e;
    public static final t7g f;
    public static final t7g g;
    public static final t7g h;
    public static final t7g i;
    public static final t7g j;
    public static final t7g k;
    public static final t7g l;
    public final Value a;

    static {
        Value valueValueOf = Value.valueOf("IconAnchorValue.INITIAL");
        valueValueOf.getClass();
        b = new t7g(valueValueOf);
        Value valueNullValue = Value.nullValue();
        valueNullValue.getClass();
        c = new t7g(valueNullValue);
        d = new t7g(new Value("center"));
        e = new t7g(new Value("left"));
        f = new t7g(new Value("right"));
        g = new t7g(new Value("top"));
        h = new t7g(new Value("bottom"));
        i = new t7g(new Value("top-left"));
        j = new t7g(new Value("top-right"));
        k = new t7g(new Value("bottom-left"));
        l = new t7g(new Value("bottom-right"));
    }

    public t7g(Value value) {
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
        return (obj instanceof t7g) && Intrinsics.f(this.a, ((t7g) obj).a);
    }

    @Override // defpackage.mwf
    public final Value getValue() {
        return this.a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return jg3.g(new StringBuilder("IconAnchorValue(value="), this.a, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}

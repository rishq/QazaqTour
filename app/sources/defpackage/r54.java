package defpackage;

import com.mapbox.maps.EdgeInsets;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class r54 extends e14 {
    public final g14 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r54(f14 f14Var, Function1 function1) {
        super(lwa.b, f14Var);
        EdgeInsets edgeInsets = mwa.a;
        this.o = g14.ZOOM;
        if (function1 != null) {
            function1.invoke(this);
        }
    }

    @Override // defpackage.e14
    public final g14 k() {
        return this.o;
    }

    public r54(i14 i14Var, f14 f14Var, Function1 function1) {
        super(i14Var, f14Var);
        this.o = g14.ZOOM;
        if (function1 != null) {
            function1.invoke(this);
        }
    }
}

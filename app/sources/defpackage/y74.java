package defpackage;

import android.util.Range;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class y74 {
    public static final er2 i = new er2("camerax.core.captureConfig.rotation", Integer.TYPE, null);
    public static final er2 j = new er2("camerax.core.captureConfig.jpegQuality", Integer.class, null);
    public static final er2 k = new er2("camerax.core.captureConfig.resolvedFrameRate", Range.class, null);
    public final ArrayList a;
    public final ebo b;
    public final int c;
    public final boolean d;
    public final List e;
    public final boolean f;
    public final f6y g;
    public final b24 h;

    public y74(ArrayList arrayList, ebo eboVar, int i2, boolean z, ArrayList arrayList2, boolean z2, f6y f6yVar, b24 b24Var) {
        this.a = arrayList;
        this.b = eboVar;
        this.c = i2;
        this.e = Collections.unmodifiableList(arrayList2);
        this.f = z2;
        this.g = f6yVar;
        this.h = b24Var;
        this.d = z;
    }

    public final Range a() {
        Range range = (Range) this.b.b(k, ev2.h);
        Objects.requireNonNull(range);
        return range;
    }

    public final int b() {
        Object obj = this.g.a.get("CAPTURE_CONFIG_ID_KEY");
        if (obj == null) {
            return -1;
        }
        return ((Integer) obj).intValue();
    }

    public final int c() {
        Integer num = (Integer) this.b.b(mq10.h1, 0);
        Objects.requireNonNull(num);
        return num.intValue();
    }

    public final int d() {
        Integer num = (Integer) this.b.b(mq10.j1, 0);
        Objects.requireNonNull(num);
        return num.intValue();
    }
}

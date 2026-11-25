package defpackage;

import android.hardware.camera2.params.DynamicRangeProfiles;
import java.util.Collections;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ix9 implements gx9 {
    public static final hx9 a = new hx9((gx9) new ix9());
    public static final Set b = Collections.singleton(cx9.d);

    @Override // defpackage.gx9
    public final Set a() {
        return b;
    }

    @Override // defpackage.gx9
    public final DynamicRangeProfiles b() {
        return null;
    }

    @Override // defpackage.gx9
    public final Set c(cx9 cx9Var) {
        oo3.w("DynamicRange is not supported: " + cx9Var, cx9.d.equals(cx9Var));
        return b;
    }
}

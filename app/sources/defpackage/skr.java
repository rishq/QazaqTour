package defpackage;

import com.mapbox.bindgen.Value;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class skr {
    public final String a;
    public final Object b;
    public final Value c;

    public skr(String str, Object obj) {
        str.getClass();
        this.a = str;
        this.b = obj;
        try {
            obj.getClass();
            this.c = uny.e(obj);
        } catch (IllegalArgumentException e) {
            bwm.q("Incorrect property value for " + this.a + ": " + e.getMessage(), e.getCause());
            throw null;
        }
    }

    public final String toString() {
        return String.format("%s: %s", Arrays.copyOf(new Object[]{this.a, this.b}, 2));
    }
}

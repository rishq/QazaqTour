package defpackage;

import ch.qos.logback.core.joran.action.Action;
import com.google.android.gms.common.Feature;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class in30 {
    public final ti1 a;
    public final Feature b;

    public /* synthetic */ in30(ti1 ti1Var, Feature feature) {
        this.a = ti1Var;
        this.b = feature;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof in30)) {
            return false;
        }
        in30 in30Var = (in30) obj;
        return al6.o0(this.a, in30Var.a) && al6.o0(this.b, in30Var.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    public final String toString() {
        unm unmVar = new unm(this);
        unmVar.b(this.a, Action.KEY_ATTRIBUTE);
        unmVar.b(this.b, ggz.FEATURE);
        return unmVar.toString();
    }
}

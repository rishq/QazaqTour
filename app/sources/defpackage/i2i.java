package defpackage;

import androidx.compose.runtime.b;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class i2i implements e430 {
    public Function0 a;
    public uhl b;
    public final uhl c = b.d(Boolean.FALSE, vlf.t);

    public static void d(int i) {
        ((nqw) f430.a).setValue(new btq(i));
    }

    public final long b() {
        h49 h49Var;
        uhl uhlVarD = this.b;
        if (uhlVarD == null) {
            Function0 function0 = this.a;
            if (function0 == null || (h49Var = (h49) function0.invoke()) == null) {
                h49Var = h49.c;
            }
            uhlVarD = b.d(h49Var, vlf.t);
            this.b = uhlVarD;
            this.a = null;
        }
        return ((h49) ((nqw) uhlVarD).getValue()).a;
    }

    public final boolean c() {
        return ((Boolean) ((nqw) this.c).getValue()).booleanValue();
    }
}

package defpackage;

import androidx.compose.runtime.b;
import ch.qos.logback.core.CoreConstants;
import io.netty.handler.codec.http.HttpConstants;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class khy {
    public static final fzq d = new fzq(giv.o, vxr.o, 19);
    public static final khy e = new khy(true);
    public static final khy f = new khy(false);
    public final mhy a;
    public final uhl b;
    public final uhl c;

    public khy(mhy mhyVar, rl9 rl9Var, op00 op00Var) {
        this.a = mhyVar;
        vlf vlfVar = vlf.t;
        this.b = b.d(rl9Var, vlfVar);
        this.c = b.d(op00Var, vlfVar);
    }

    public final void a(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-432899633);
        if ((((wceVar.h(this) ? 4 : 2) | i) & 11) == 2 && wceVar.W()) {
            wceVar.w0();
        } else {
            lxr lxrVar = this.a.a;
            wceVar.G0(78091205);
            if (lxrVar != null) {
                lxrVar.a(wceVar, 0);
                Unit unit = Unit.a;
            }
            wceVar.w(false);
            mtw mtwVar = new mtw(2, this.a, mhy.class, "setProperty", "setProperty$extension_compose_release(Ljava/lang/String;Lcom/mapbox/bindgen/Value;)V", 0, (byte) 3);
            s7j.a(mtwVar, this.b, "exaggeration", wceVar, 384);
            s7j.a(mtwVar, this.c, "exaggeration-transition", wceVar, 384);
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new a2(this, i, HttpConstants.CR);
    }

    public final rl9 b() {
        return (rl9) ((nqw) this.b).getValue();
    }

    public final op00 c() {
        return (op00) ((nqw) this.c).getValue();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!khy.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        khy khyVar = (khy) obj;
        return Intrinsics.f(this.a, khyVar.a) && Intrinsics.f(b(), khyVar.b()) && Intrinsics.f(c(), khyVar.c());
    }

    public final int hashCode() {
        return Objects.hash(this.a, b(), c());
    }

    public final String toString() {
        return "TerrainState(applier=" + this.a + ", exaggeration=" + b() + ", exaggerationTransition=" + c() + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public khy(boolean z) {
        aaa aaaVar = aaa.b;
        aaaVar.getClass();
        this(new mhy(null, aaaVar, z), rl9.b, op00.b);
    }
}

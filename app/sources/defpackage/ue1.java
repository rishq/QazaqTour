package defpackage;

import androidx.compose.runtime.b;
import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ue1 implements w5x {
    public final o210 b;
    public final uhl c;
    public af1 d;
    public long e;
    public long f;
    public boolean g;

    public ue1(o210 o210Var, Object obj, af1 af1Var, long j, long j2, boolean z) {
        af1 af1VarN;
        this.b = o210Var;
        this.c = b.d(obj, vlf.t);
        if (af1Var != null) {
            af1VarN = o41.n(af1Var);
        } else {
            af1VarN = (af1) o210Var.a.invoke(obj);
            af1VarN.d();
        }
        this.d = af1VarN;
        this.e = j;
        this.f = j2;
        this.g = z;
    }

    public final Object c() {
        return this.b.b.invoke(this.d);
    }

    @Override // defpackage.w5x
    public final Object getValue() {
        return ((nqw) this.c).getValue();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AnimationState(value=");
        sb.append(((nqw) this.c).getValue());
        sb.append(", velocity=");
        sb.append(c());
        sb.append(", isRunning=");
        sb.append(this.g);
        sb.append(", lastFrameTimeNanos=");
        sb.append(this.e);
        sb.append(", finishedTimeNanos=");
        return u.n(sb, this.f, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }

    public /* synthetic */ ue1(o210 o210Var, Object obj, af1 af1Var, int i) {
        this(o210Var, obj, (i & 4) != 0 ? null : af1Var, Long.MIN_VALUE, Long.MIN_VALUE, false);
    }
}

package defpackage;

import java.time.Clock;
import java.time.Instant;
import java.time.temporal.TemporalAmount;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class aq8 {
    public final String a;
    public final df1 b;
    public final g0r c;
    public final Clock d;
    public final ywp e;

    public aq8(String str, df1 df1Var, g0r g0rVar) {
        Clock clockSystemDefaultZone = Clock.systemDefaultZone();
        clockSystemDefaultZone.getClass();
        hw5 hw5Var = new hw5();
        str.getClass();
        df1Var.getClass();
        g0rVar.getClass();
        this.a = str;
        this.b = df1Var;
        this.c = g0rVar;
        this.d = clockSystemDefaultZone;
        this.e = hw5Var;
    }

    public final boolean a() {
        df1 df1Var = this.b;
        boolean z = df1Var instanceof wl6;
        String str = this.a;
        g0r g0rVar = this.c;
        if (z) {
            g0rVar.getClass();
            str.getClass();
            return g0rVar.a.getLong("LAST_PERMISSION_PROMPT_".concat(str), 0L) != 0;
        }
        Instant instant = this.d.instant();
        g0rVar.getClass();
        str.getClass();
        return instant.isBefore(Instant.ofEpochMilli(g0rVar.a.getLong("LAST_PERMISSION_PROMPT_".concat(str), 0L)).plus((TemporalAmount) df1Var.c));
    }

    public final Object b(long j, yk6 yk6Var) {
        g0r g0rVar = this.c;
        g0rVar.getClass();
        String str = this.a;
        str.getClass();
        g0rVar.j(j, "LAST_PERMISSION_PROMPT_".concat(str));
        Unit unitN = this.e.n();
        return unitN == vo6.COROUTINE_SUSPENDED ? unitN : Unit.a;
    }
}

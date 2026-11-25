package defpackage;

import androidx.compose.runtime.b;
import io.netty.handler.codec.http.HttpConstants;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class s6w {
    public final to6 a;
    public final Function0 b;
    public final e21 c;
    public final qv3 d;
    public final Function1 e;
    public Map f;
    public final k49 g;
    public final fqw h;
    public final fqw i;
    public final fqw j;
    public final fqw k;
    public final fqw l;
    public final k49 m;
    public final k49 n;

    public s6w(to6 to6Var, Function0 function0, e21 e21Var, qv3 qv3Var, Function1 function1) {
        to6Var.getClass();
        function0.getClass();
        e21Var.getClass();
        function1.getClass();
        this.a = to6Var;
        this.b = function0;
        this.c = e21Var;
        this.d = qv3Var;
        this.e = function1;
        this.f = rjk.b(new Pair(f7w.Hidden, h7w.h));
        this.g = pqw.b(new fc4(this, (byte) 12));
        this.h = b.a(0.0f);
        this.i = b.a(0.0f);
        this.j = b.a(0.0f);
        this.k = b.a(0.0f);
        this.l = b.a(0.0f);
        this.m = pqw.b(new fc4(this, HttpConstants.CR));
        this.n = pqw.b(new fc4(this, (byte) 14));
    }

    public final void a(f7w f7wVar) {
        f7wVar.getClass();
        boolean zC = this.c.d().c(f7wVar);
        Function1 function1 = this.e;
        if (!zC) {
            function1.invoke(f7wVar);
            return;
        }
        f7wVar.getClass();
        b(new r6w(this, f7wVar, null, (byte) 0));
        Unit unit = Unit.a;
        function1.invoke(null);
    }

    public final void b(Function1 function1) {
        ln1.f0(this.a, null, null, new mtv((Object) function1, (Object) this, (Continuation) null, (byte) 4), 3);
    }

    public final float c() {
        return ((Number) this.g.getValue()).floatValue();
    }

    public final float d() {
        return ((Number) this.m.getValue()).floatValue();
    }

    public final float e() {
        return this.l.g();
    }

    public final f7w f() {
        return (f7w) ((nqw) this.c.h).getValue();
    }

    public final r5w g() {
        return (r5w) this.n.getValue();
    }
}

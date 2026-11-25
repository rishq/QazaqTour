package defpackage;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class w670 {
    public final br30 a;
    public final we50 b;
    public final fr30 c;
    public final ArrayDeque d;
    public final r670 e;
    public long f;
    public final chg g;
    public final Executor h;
    public wp60 i;

    public w670(br30 br30Var, we50 we50Var) {
        this.a = br30Var;
        br30Var.i = we50Var;
        this.b = we50Var;
        this.c = new fr30(new m370(this), br30Var);
        this.d = new ArrayDeque();
        this.e = new r670(new r570());
        this.f = -9223372036854775807L;
        this.g = chg.A;
        this.h = new pg9((byte) 8);
        this.i = new wp60();
    }

    public final void a(long j, long j2, long j3) {
        if (j != this.f) {
            fr30 fr30Var = this.c;
            long j4 = fr30Var.f;
            fr30Var.d.l(j4 == -9223372036854775807L ? 0L : j4 + 1, Long.valueOf(j));
            this.f = j;
        }
    }
}

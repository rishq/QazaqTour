package defpackage;

import androidx.media3.common.a;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class pir implements jbz {
    public final qgu a;
    public final qgu b;
    public final eh9 c = new eh9();
    public final AtomicBoolean d = new AtomicBoolean(false);

    public pir(qgu qguVar) {
        this.a = qguVar;
        this.b = qguVar;
    }

    @Override // defpackage.jbz
    public final void a(long j, int i, int i2, int i3, ibz ibzVar) {
        h().a(j, i, i2, i3, ibzVar);
    }

    @Override // defpackage.jbz
    public final void b(lop lopVar, int i, int i2) {
        h().b(lopVar, i, i2);
    }

    @Override // defpackage.jbz
    public final int c(s88 s88Var, int i, boolean z) {
        return h().c(s88Var, i, z);
    }

    @Override // defpackage.jbz
    public final void d(a aVar) {
        this.a.d(aVar);
    }

    @Override // defpackage.jbz
    public final int e(s88 s88Var, int i, boolean z) {
        return h().e(s88Var, i, z);
    }

    @Override // defpackage.jbz
    public final void g(int i, lop lopVar) {
        h().g(i, lopVar);
    }

    public final jbz h() {
        return this.d.get() ? this.c : this.b;
    }

    @Override // defpackage.jbz
    public final void f(long j) {
    }
}

package defpackage;

import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class cvd extends evy {
    public evy e;

    public cvd(evy evyVar) {
        evyVar.getClass();
        this.e = evyVar;
    }

    @Override // defpackage.evy
    public final evy a() {
        return this.e.a();
    }

    @Override // defpackage.evy
    public final evy b() {
        return this.e.b();
    }

    @Override // defpackage.evy
    public final long c() {
        return this.e.c();
    }

    @Override // defpackage.evy
    public final evy d(long j) {
        return this.e.d(j);
    }

    @Override // defpackage.evy
    public final boolean e() {
        return this.e.e();
    }

    @Override // defpackage.evy
    public final void f() throws InterruptedIOException {
        this.e.f();
    }

    @Override // defpackage.evy
    public final evy g(long j, TimeUnit timeUnit) {
        timeUnit.getClass();
        return this.e.g(j, timeUnit);
    }

    @Override // defpackage.evy
    public final long h() {
        return this.e.h();
    }
}

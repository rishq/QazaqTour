package com.google.protobuf;

import defpackage.c6c;
import defpackage.fbu;
import defpackage.jwo;
import defpackage.jwu;
import defpackage.lhe;
import defpackage.os4;
import defpackage.q1l;
import defpackage.s0f;
import defpackage.u42;
import defpackage.whe;
import defpackage.xr3;
import defpackage.y5c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class g implements jwu {
    public final q1l a;
    public final i b;
    public final c6c c;

    public g(i iVar, c6c c6cVar, q1l q1lVar) {
        this.b = iVar;
        c6cVar.getClass();
        this.c = c6cVar;
        this.a = q1lVar;
    }

    public static g k(i iVar, c6c c6cVar, q1l q1lVar) {
        return new g(iVar, c6cVar, q1lVar);
    }

    @Override // defpackage.jwu
    public final void a(Object obj, Object obj2) {
        h.k(this.b, obj, obj2);
    }

    @Override // defpackage.jwu
    public final void b(Object obj) {
        ((k) this.b).getClass();
        j jVar = ((d) obj).unknownFields;
        if (jVar.e) {
            jVar.e = false;
        }
        this.c.getClass();
        fbu.u(obj);
        throw null;
    }

    @Override // defpackage.jwu
    public final boolean c(Object obj) {
        this.c.getClass();
        fbu.u(obj);
        throw null;
    }

    @Override // defpackage.jwu
    public final d d() {
        q1l q1lVar = this.a;
        return q1lVar instanceof d ? ((d) q1lVar).r() : ((lhe) ((d) q1lVar).k(whe.NEW_BUILDER)).j();
    }

    @Override // defpackage.jwu
    public final void e(Object obj, s0f s0fVar) {
        this.c.getClass();
        fbu.u(obj);
        throw null;
    }

    @Override // defpackage.jwu
    public final void f(Object obj, c cVar, y5c y5cVar) {
        this.b.a(obj);
        this.c.getClass();
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // defpackage.jwu
    public final int g(d dVar) {
        ((k) this.b).getClass();
        return dVar.unknownFields.hashCode();
    }

    @Override // defpackage.jwu
    public final int h(d dVar) {
        ((k) this.b).getClass();
        j jVar = dVar.unknownFields;
        int i = jVar.d;
        if (i != -1) {
            return i;
        }
        int iD = 0;
        for (int i2 = 0; i2 < jVar.a; i2++) {
            int i3 = jVar.b[i2] >>> 3;
            xr3 xr3Var = (xr3) jVar.c[i2];
            int iD2 = os4.d(i3) + os4.c(2) + (os4.c(1) * 2);
            int iC = os4.c(3);
            int size = xr3Var.size();
            iD += os4.d(size) + size + iC + iD2;
        }
        jVar.d = iD;
        return iD;
    }

    @Override // defpackage.jwu
    public final boolean i(d dVar, d dVar2) {
        k kVar = (k) this.b;
        kVar.getClass();
        j jVar = dVar.unknownFields;
        kVar.getClass();
        return jVar.equals(dVar2.unknownFields);
    }

    @Override // defpackage.jwu
    public final void j(Object obj, byte[] bArr, int i, int i2, u42 u42Var) {
        d dVar = (d) obj;
        if (dVar.unknownFields == j.f) {
            dVar.unknownFields = j.c();
        }
        throw jwo.i(obj);
    }
}

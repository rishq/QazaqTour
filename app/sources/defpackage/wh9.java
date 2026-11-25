package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class wh9 extends mxc {
    public final mxc c;

    public wh9(mxc mxcVar) {
        mxcVar.getClass();
        this.c = mxcVar;
    }

    @Override // defpackage.mxc
    public final ygw a(oqp oqpVar) {
        return this.c.a(oqpVar);
    }

    @Override // defpackage.mxc
    public final void b(oqp oqpVar, oqp oqpVar2) throws IOException {
        oqpVar2.getClass();
        this.c.b(oqpVar, oqpVar2);
    }

    @Override // defpackage.mxc, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.c.close();
    }

    @Override // defpackage.mxc
    public final void e(oqp oqpVar) throws IOException {
        oqpVar.getClass();
        this.c.e(oqpVar);
    }

    @Override // defpackage.mxc
    public final void f(oqp oqpVar) {
        oqpVar.getClass();
        this.c.f(oqpVar);
    }

    @Override // defpackage.mxc
    public final List i(oqp oqpVar) throws IOException {
        oqpVar.getClass();
        List<oqp> listI = this.c.i(oqpVar);
        ArrayList arrayList = new ArrayList();
        for (oqp oqpVar2 : listI) {
            oqpVar2.getClass();
            arrayList.add(oqpVar2);
        }
        nz4.t(arrayList);
        return arrayList;
    }

    @Override // defpackage.mxc
    public final c78 m(oqp oqpVar) {
        oqpVar.getClass();
        c78 c78VarM = this.c.m(oqpVar);
        if (c78VarM == null) {
            return null;
        }
        oqp oqpVar2 = (oqp) c78VarM.d;
        if (oqpVar2 == null) {
            return c78VarM;
        }
        boolean z = c78VarM.b;
        boolean z2 = c78VarM.c;
        Long l = (Long) c78VarM.e;
        Long l2 = (Long) c78VarM.f;
        Long l3 = (Long) c78VarM.g;
        Long l4 = (Long) c78VarM.h;
        Map map = (Map) c78VarM.i;
        map.getClass();
        return new c78(z, z2, oqpVar2, l, l2, l3, l4, map);
    }

    @Override // defpackage.mxc
    public final bch o(oqp oqpVar) {
        return this.c.o(oqpVar);
    }

    @Override // defpackage.mxc
    public final bch q(oqp oqpVar) {
        oqpVar.getClass();
        return this.c.q(oqpVar);
    }

    @Override // defpackage.mxc
    public final ygw r(oqp oqpVar) throws IOException {
        oqp oqpVarB = oqpVar.b();
        if (oqpVarB != null) {
            c(oqpVarB);
        }
        return this.c.r(oqpVar);
    }

    public final String toString() {
        return tos.a.b(wh9.class).A() + CoreConstants.LEFT_PARENTHESIS_CHAR + this.c + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }

    @Override // defpackage.mxc
    public final tsw w(oqp oqpVar) {
        oqpVar.getClass();
        return this.c.w(oqpVar);
    }
}

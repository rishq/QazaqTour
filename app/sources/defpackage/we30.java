package defpackage;

import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import java.io.IOException;
import java.util.GregorianCalendar;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.zip.Inflater;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class we30 extends mxc {
    public static final oqp f;
    public final oqp c;
    public final mxc d;
    public final LinkedHashMap e;

    static {
        String str = oqp.c;
        f = pk5.E("/", false);
    }

    public we30(oqp oqpVar, mxc mxcVar, LinkedHashMap linkedHashMap) {
        this.c = oqpVar;
        this.d = mxcVar;
        this.e = linkedHashMap;
    }

    @Override // defpackage.mxc
    public final ygw a(oqp oqpVar) throws IOException {
        throw new IOException("zip file systems are read-only");
    }

    @Override // defpackage.mxc
    public final void b(oqp oqpVar, oqp oqpVar2) throws IOException {
        oqpVar2.getClass();
        throw new IOException("zip file systems are read-only");
    }

    @Override // defpackage.mxc
    public final void e(oqp oqpVar) throws IOException {
        oqpVar.getClass();
        throw new IOException("zip file systems are read-only");
    }

    @Override // defpackage.mxc
    public final void f(oqp oqpVar) throws IOException {
        oqpVar.getClass();
        throw new IOException("zip file systems are read-only");
    }

    @Override // defpackage.mxc
    public final List i(oqp oqpVar) throws IOException {
        oqpVar.getClass();
        oqp oqpVar2 = f;
        oqpVar2.getClass();
        ve30 ve30Var = (ve30) this.e.get(e.a(oqpVar2, oqpVar, true));
        if (ve30Var == null) {
            k530.e(oqpVar, "not a directory: ");
            return null;
        }
        List listM0 = CollectionsKt.M0(ve30Var.q);
        listM0.getClass();
        return listM0;
    }

    /* JADX WARN: Code duplicated, block: B:59:0x00cf  */
    @Override // defpackage.mxc
    public final c78 m(oqp oqpVar) throws Throwable {
        Long lValueOf;
        Long lValueOf2;
        Long l;
        Long lValueOf3;
        Throwable th;
        Throwable th2;
        oqpVar.getClass();
        oqp oqpVar2 = f;
        oqpVar2.getClass();
        ve30 ve30VarJ = (ve30) this.e.get(e.a(oqpVar2, oqpVar, true));
        if (ve30VarJ == null) {
            return null;
        }
        long j = ve30VarJ.h;
        if (j != -1) {
            bch bchVarO = this.d.o(this.c);
            try {
                j1s j1sVar = new j1s(bchVarO.b(j));
                try {
                    ve30VarJ = aij.J(j1sVar, ve30VarJ);
                    ve30VarJ.getClass();
                    try {
                        j1sVar.close();
                        th2 = null;
                    } catch (Throwable th3) {
                        th2 = th3;
                    }
                } catch (Throwable th4) {
                    try {
                        j1sVar.close();
                    } catch (Throwable th5) {
                        lza.a(th4, th5);
                    }
                    th2 = th4;
                    ve30VarJ = null;
                }
                if (th2 != null) {
                    throw th2;
                }
                try {
                    bchVarO.close();
                    th = null;
                } catch (Throwable th6) {
                    th = th6;
                }
            } catch (Throwable th7) {
                if (bchVarO != null) {
                    try {
                        bchVarO.close();
                    } catch (Throwable th8) {
                        lza.a(th7, th8);
                    }
                }
                th = th7;
                ve30VarJ = null;
            }
            if (th != null) {
                throw th;
            }
        }
        boolean z = ve30VarJ.b;
        boolean z2 = !z;
        Long lValueOf4 = z ? null : Long.valueOf(ve30VarJ.f);
        Long l2 = ve30VarJ.m;
        if (l2 != null) {
            lValueOf = Long.valueOf((l2.longValue() / 10000) - 11644473600000L);
        } else {
            Integer num = ve30VarJ.p;
            lValueOf = num != null ? Long.valueOf(((long) num.intValue()) * 1000) : null;
        }
        Long l3 = ve30VarJ.k;
        if (l3 != null) {
            lValueOf2 = Long.valueOf((l3.longValue() / 10000) - 11644473600000L);
        } else {
            Integer num2 = ve30VarJ.n;
            if (num2 != null) {
                lValueOf2 = Long.valueOf(((long) num2.intValue()) * 1000);
            } else {
                int i = ve30VarJ.j;
                if (i != -1) {
                    int i2 = ve30VarJ.i;
                    if (i == -1) {
                        lValueOf2 = null;
                    } else {
                        int i3 = (i >> 11) & 31;
                        int i4 = (i >> 5) & 63;
                        int i5 = (i & 31) << 1;
                        GregorianCalendar gregorianCalendar = new GregorianCalendar();
                        gregorianCalendar.set(14, 0);
                        gregorianCalendar.set(((i2 >> 9) & ModuleDescriptor.MODULE_VERSION) + 1980, ((i2 >> 5) & 15) - 1, i2 & 31, i3, i4, i5);
                        lValueOf2 = Long.valueOf(gregorianCalendar.getTime().getTime());
                    }
                } else {
                    lValueOf2 = null;
                }
            }
        }
        Long l4 = ve30VarJ.l;
        if (l4 == null) {
            Integer num3 = ve30VarJ.o;
            if (num3 != null) {
                lValueOf3 = Long.valueOf(((long) num3.intValue()) * 1000);
            } else {
                l = null;
            }
            return new c78(z2, z, null, lValueOf4, lValueOf, lValueOf2, l);
        }
        lValueOf3 = Long.valueOf((l4.longValue() / 10000) - 11644473600000L);
        l = lValueOf3;
        return new c78(z2, z, null, lValueOf4, lValueOf, lValueOf2, l);
    }

    @Override // defpackage.mxc
    public final bch o(oqp oqpVar) {
        throw new UnsupportedOperationException("not implemented yet!");
    }

    @Override // defpackage.mxc
    public final bch q(oqp oqpVar) throws IOException {
        oqpVar.getClass();
        throw new IOException("zip entries are not writable");
    }

    @Override // defpackage.mxc
    public final ygw r(oqp oqpVar) throws IOException {
        oqpVar.getClass();
        throw new IOException("zip file systems are read-only");
    }

    @Override // defpackage.mxc
    public final tsw w(oqp oqpVar) throws Throwable {
        Throwable th;
        j1s j1sVar;
        oqpVar.getClass();
        oqp oqpVar2 = f;
        oqpVar2.getClass();
        ve30 ve30Var = (ve30) this.e.get(e.a(oqpVar2, oqpVar, true));
        if (ve30Var == null) {
            rbc.m(oqpVar, "no such file: ");
            return null;
        }
        long j = ve30Var.f;
        bch bchVarO = this.d.o(this.c);
        try {
            j1sVar = new j1s(bchVarO.b(ve30Var.h));
            try {
                bchVarO.close();
                th = null;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            if (bchVarO != null) {
                try {
                    bchVarO.close();
                } catch (Throwable th4) {
                    lza.a(th3, th4);
                }
            }
            th = th3;
            j1sVar = null;
        }
        if (th != null) {
            throw th;
        }
        j1sVar.getClass();
        aij.J(j1sVar, null);
        if (ve30Var.g == 0) {
            return new k5d(j1sVar, j, true);
        }
        return new k5d(new ikg(new j1s(new k5d(j1sVar, ve30Var.e, true)), new Inflater(true)), j, false);
    }
}

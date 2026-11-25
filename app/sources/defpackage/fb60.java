package defpackage;

import com.google.android.gms.internal.ads.zzgmm;
import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class fb60 {
    public static final fb60 b;
    public final AtomicReference a = new AtomicReference(new yb60(new gi40((byte) 25)));

    static {
        try {
            fb60 fb60Var = new fb60();
            fb60Var.f(new qa60(ua60.class, new r760((byte) 4)));
            b = fb60Var;
        } catch (Exception e) {
            throw new zzgmm(e);
        }
    }

    public final ze50 a(sb60 sb60Var) {
        yb60 yb60Var = (yb60) this.a.get();
        yb60Var.getClass();
        wb60 wb60Var = new wb60(sb60.class, (qg60) sb60Var.d);
        HashMap map = yb60Var.b;
        if (map.containsKey(wb60Var)) {
            return ((oa60) map.get(wb60Var)).b.j(sb60Var);
        }
        throw new GeneralSecurityException(d6e.B("No Key Parser for requested key type ", wb60Var.toString(), " available"));
    }

    public final d760 b(tb60 tb60Var) throws GeneralSecurityException {
        yb60 yb60Var = (yb60) this.a.get();
        yb60Var.getClass();
        wb60 wb60Var = new wb60(tb60.class, (qg60) tb60Var.c);
        HashMap map = yb60Var.d;
        if (map.containsKey(wb60Var)) {
            return ((hb60) map.get(wb60Var)).b.i(tb60Var);
        }
        throw new GeneralSecurityException(d6e.B("No Parameters Parser for requested key type ", wb60Var.toString(), " available"));
    }

    public final vb60 c(ze50 ze50Var) throws GeneralSecurityException {
        yb60 yb60Var = (yb60) this.a.get();
        yb60Var.getClass();
        xb60 xb60Var = new xb60(ze50Var.getClass(), sb60.class);
        HashMap map = yb60Var.a;
        if (map.containsKey(xb60Var)) {
            return ((qa60) map.get(xb60Var)).b.f(ze50Var);
        }
        throw new GeneralSecurityException(d6e.B("No Key serializer for ", xb60Var.toString(), " available"));
    }

    public final vb60 d(d760 d760Var) throws GeneralSecurityException {
        yb60 yb60Var = (yb60) this.a.get();
        yb60Var.getClass();
        xb60 xb60Var = new xb60(d760Var.getClass(), tb60.class);
        HashMap map = yb60Var.c;
        if (map.containsKey(xb60Var)) {
            return ((jb60) map.get(xb60Var)).b.k(d760Var);
        }
        throw new GeneralSecurityException(d6e.B("No Key Format serializer for ", xb60Var.toString(), " available"));
    }

    public final synchronized void e(oa60 oa60Var) {
        gi40 gi40Var = new gi40((yb60) this.a.get());
        gi40Var.p(oa60Var);
        this.a.set(new yb60(gi40Var));
    }

    public final synchronized void f(qa60 qa60Var) {
        gi40 gi40Var = new gi40((yb60) this.a.get());
        gi40Var.u(qa60Var);
        this.a.set(new yb60(gi40Var));
    }

    public final synchronized void g(hb60 hb60Var) {
        gi40 gi40Var = new gi40((yb60) this.a.get());
        gi40Var.A(hb60Var);
        this.a.set(new yb60(gi40Var));
    }

    public final synchronized void h(jb60 jb60Var) {
        gi40 gi40Var = new gi40((yb60) this.a.get());
        gi40Var.D(jb60Var);
        this.a.set(new yb60(gi40Var));
    }
}

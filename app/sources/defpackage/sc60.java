package defpackage;

import com.google.android.gms.internal.ads.zzgmm;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class sc60 {
    public static final lc60 a;
    public static final lc60 b;
    public static final cc60 c;

    static {
        jc60 jc60Var = jc60.f;
        jc60 jc60Var2 = jc60.d;
        kc60 kc60Var = kc60.b;
        try {
            gi40 gi40Var = new gi40((byte) 26);
            gi40Var.t(32);
            gi40Var.x(16);
            gi40Var.f = kc60Var;
            gi40Var.e = jc60Var2;
            a = gi40Var.K();
            try {
                gi40 gi40Var2 = new gi40((byte) 26);
                gi40Var2.t(32);
                gi40Var2.x(32);
                gi40Var2.f = kc60Var;
                gi40Var2.e = jc60Var2;
                gi40Var2.K();
                try {
                    gi40 gi40Var3 = new gi40((byte) 26);
                    gi40Var3.t(64);
                    gi40Var3.x(32);
                    gi40Var3.f = kc60Var;
                    gi40Var3.e = jc60Var;
                    gi40Var3.K();
                    try {
                        gi40 gi40Var4 = new gi40((byte) 26);
                        gi40Var4.t(64);
                        gi40Var4.x(64);
                        gi40Var4.f = kc60Var;
                        gi40Var4.e = jc60Var;
                        b = gi40Var4.K();
                        try {
                            xd50 xd50Var = new xd50();
                            xd50Var.b(32);
                            xd50Var.g(16);
                            xd50Var.e = i860.f;
                            c = xd50Var.n();
                        } catch (Exception e) {
                            throw new zzgmm(e);
                        }
                    } catch (Exception e2) {
                        throw new zzgmm(e2);
                    }
                } catch (Exception e3) {
                    throw new zzgmm(e3);
                }
            } catch (Exception e4) {
                throw new zzgmm(e4);
            }
        } catch (Exception e5) {
            throw new zzgmm(e5);
        }
    }
}

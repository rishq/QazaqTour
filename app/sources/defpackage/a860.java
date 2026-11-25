package defpackage;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class a860 {
    public final /* synthetic */ byte a;

    public /* synthetic */ a860(byte b) {
        this.a = b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ze50 a(d760 d760Var, Integer num) throws GeneralSecurityException {
        boolean z = false;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        switch (this.a) {
            case 0:
                f860 f860Var = (f860) d760Var;
                lb60 lb60Var = b860.a;
                int i = f860Var.a;
                if (i != 16 && i != 32) {
                    vf30.h("AES key size must be 16 or 32 bytes");
                    return null;
                }
                gi40 gi40Var = new gi40((byte) 22);
                gi40Var.c = f860Var;
                gi40Var.f = num;
                gi40Var.d = sk40.p(i);
                gi40Var.e = sk40.p(f860Var.b);
                return gi40Var.H();
            case 1:
                j860 j860Var = (j860) d760Var;
                lb60 lb60Var2 = h860.a;
                int i2 = j860Var.a;
                if (i2 == 24) {
                    vf30.h("192 bit AES GCM Parameters are not valid");
                    return null;
                }
                gv50 gv50Var = new gv50(objArr == true ? 1 : 0);
                gv50Var.b = j860Var;
                gv50Var.d = num;
                gv50Var.c = sk40.p(i2);
                return gv50Var.b();
            case 2:
                n860 n860Var = (n860) d760Var;
                lb60 lb60Var3 = l860.a;
                int i3 = n860Var.a;
                if (i3 == 24) {
                    vf30.h("192 bit AES GCM Parameters are not valid");
                    return null;
                }
                xq50 xq50Var = new xq50((byte) 2);
                xq50Var.c = n860Var;
                xq50Var.e = num;
                xq50Var.d = sk40.p(i3);
                return xq50Var.d();
            case 3:
                u860 u860Var = (u860) d760Var;
                lb60 lb60Var4 = s860.a;
                xd50 xd50Var = new xd50((byte) 5);
                xd50Var.c = u860Var;
                xd50Var.e = num;
                xd50Var.d = sk40.p(u860Var.a);
                return xd50Var.m();
            case 4:
                lb60 lb60Var5 = w860.a;
                return v860.f(((y860) d760Var).a, sk40.p(32), num);
            case 5:
                lb60 lb60Var6 = z860.a;
                return c960.f((d960) d760Var, num);
            case 6:
                sa60 sa60Var = b960.a;
                return h960.f((j960) d760Var, num);
            case 7:
                return m960.f((p960) d760Var, sk40.p(32), num);
            case 8:
                lb60 lb60Var7 = r960.a;
                return q960.f(((s960) d760Var).a, sk40.p(32), num);
            case 9:
                ya60 ya60Var = ya60.b;
                we60 we60Var = (we60) ((va60) d760Var).a.d;
                na60 na60Var = na60.d;
                sa60 sa60VarC = na60Var.c(we60Var.E());
                if (!((Boolean) na60Var.b.get(we60Var.E())).booleanValue()) {
                    vf30.h("Creating new keys is not allowed.");
                    return null;
                }
                bh60 bh60VarD = we60Var.D();
                sa60VarC.getClass();
                ve60 ve60VarZ = we60.z();
                ve60VarZ.g(sa60VarC.a);
                ve60VarZ.h(bh60VarD);
                ve60VarZ.f(qf60.RAW);
                we60 we60Var2 = (we60) ve60VarZ.c();
                tb60 tb60Var = new tb60((Object) we60Var2, (Object) zb60.a(we60Var2.E()), (byte) (objArr2 == true ? 1 : 0));
                fb60 fb60Var = fb60.b;
                sb60 sb60Var = (sb60) fb60Var.c(ya60.b.b(fb60Var.b(tb60Var), null));
                se60 se60VarZ = ue60.z();
                String str = (String) sb60Var.c;
                se60VarZ.d();
                ue60.F((ue60) se60VarZ.c, str);
                bh60 bh60Var = (bh60) sb60Var.e;
                se60VarZ.d();
                ue60.G((ue60) se60VarZ.c, bh60Var);
                te60 te60Var = (te60) sb60Var.f;
                se60VarZ.d();
                ((ue60) se60VarZ.c).zze = te60Var.zza();
                ue60 ue60Var = (ue60) se60VarZ.c();
                return new ua60(sb60.D(ue60Var.D(), ue60Var.C(), ue60Var.A(), we60Var.C(), num));
            case 10:
                cc60 cc60Var = (cc60) d760Var;
                int i4 = cc60Var.a;
                if (i4 != 32) {
                    vf30.h("AesCmacKey size wrong, must be 32 bytes");
                    return null;
                }
                xq50 xq50Var2 = new xq50((byte) 3);
                xq50Var2.c = cc60Var;
                xq50Var2.d = sk40.p(i4);
                xq50Var2.e = num;
                return xq50Var2.e();
            default:
                lc60 lc60Var = (lc60) d760Var;
                lb60 lb60Var8 = ic60.a;
                gv50 gv50Var2 = new gv50(z);
                gv50Var2.b = lc60Var;
                gv50Var2.c = sk40.p(lc60Var.a);
                gv50Var2.d = num;
                return gv50Var2.c();
        }
    }
}

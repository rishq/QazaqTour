package defpackage;

import com.google.android.gms.internal.play_billing.zzfq;
import com.google.android.gms.internal.play_billing.zzhg;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class hn60 extends ot50 {
    private static final hn60 zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private ho60 zzh;
    private int zzi;

    static {
        hn60 hn60Var = new hn60();
        zzb = hn60Var;
        ot50.q(hn60.class, hn60Var);
    }

    public static /* synthetic */ void A(hn60 hn60Var, int i) {
        hn60Var.zzg = i - 1;
        hn60Var.zzd |= 1;
    }

    public static cn60 B() {
        return (cn60) zzb.h();
    }

    public static hn60 t(byte[] bArr, in50 in50Var) throws zzfq {
        ot50 ot50Var = zzb;
        int length = bArr.length;
        if (length != 0) {
            ot50 ot50VarK = ot50Var.k();
            try {
                zg60 zg60VarB = jf60.c.b(ot50VarK.getClass());
                u42 u42Var = new u42();
                in50Var.getClass();
                zg60VarB.h(ot50VarK, bArr, 0, length, u42Var);
                zg60VarB.a(ot50VarK);
                ot50Var = ot50VarK;
            } catch (zzfq e) {
                throw e;
            } catch (zzhg e2) {
                vf30.f(e2.getMessage());
                return null;
            } catch (IOException e3) {
                if (e3.getCause() instanceof zzfq) {
                    throw ((zzfq) e3.getCause());
                }
                throw new zzfq(e3.getMessage(), e3);
            } catch (IndexOutOfBoundsException unused) {
                vf30.f("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                return null;
            }
        }
        if (ot50Var == null || ot50.d(ot50Var, true)) {
            return (hn60) ot50Var;
        }
        vf30.f(new zzhg().getMessage());
        return null;
    }

    public static /* synthetic */ void v(hn60 hn60Var, ro60 ro60Var) {
        hn60Var.zzi = ro60Var.zza();
        hn60Var.zzd |= 4;
    }

    public static /* synthetic */ void w(hn60 hn60Var, ho60 ho60Var) {
        hn60Var.zzh = ho60Var;
        hn60Var.zzd |= 2;
    }

    public static /* synthetic */ void x(hn60 hn60Var, cp60 cp60Var) {
        hn60Var.zzf = cp60Var;
        hn60Var.zze = 4;
    }

    public static /* synthetic */ void y(hn60 hn60Var, bq60 bq60Var) {
        hn60Var.zzf = bq60Var;
        hn60Var.zze = 7;
    }

    public static /* synthetic */ void z(hn60 hn60Var, ir60 ir60Var) {
        hn60Var.zzf = ir60Var;
        hn60Var.zze = 6;
    }

    @Override // defpackage.ot50
    public final Object e(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new kg60(zzb, "\u0004\u0006\u0001\u0001\u0001\u0007\u0006\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0004<\u0000\u0005᠌\u0002\u0006<\u0000\u0007<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", kn60.b, "zzh", cp60.class, "zzi", kn60.d, ir60.class, bq60.class});
        }
        if (i2 == 3) {
            return new hn60();
        }
        if (i2 == 4) {
            return new cn60(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }

    public final bq60 u() {
        return this.zze == 7 ? (bq60) this.zzf : bq60.u();
    }
}

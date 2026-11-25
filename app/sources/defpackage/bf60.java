package defpackage;

import com.google.android.gms.internal.ads.zzgwz;
import java.io.ByteArrayInputStream;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class bf60 extends rh60 {
    private static final bf60 zza;
    private static volatile qi60 zzb;
    private int zzc;
    private zh60 zzd = ti60.f;

    static {
        bf60 bf60Var = new bf60();
        zza = bf60Var;
        rh60.m(bf60.class, bf60Var);
    }

    public static ye60 B() {
        return (ye60) zza.f();
    }

    public static bf60 D(ByteArrayInputStream byteArrayInputStream, jh60 jh60Var) throws zzgwz {
        rh60 rh60VarS = rh60.s(zza, new eh60(byteArrayInputStream), jh60Var);
        rh60.w(rh60VarS);
        return (bf60) rh60VarS;
    }

    public static void F(bf60 bf60Var, af60 af60Var) {
        zh60 zh60VarG = bf60Var.zzd;
        if (!((sg60) zh60VarG).b) {
            int size = zh60VarG.size();
            zh60VarG = zh60VarG.g(size + size);
            bf60Var.zzd = zh60VarG;
        }
        zh60VarG.add(af60Var);
    }

    public final int A() {
        return this.zzc;
    }

    public final af60 C(int i) {
        return (af60) this.zzd.get(i);
    }

    public final zh60 E() {
        return this.zzd;
    }

    @Override // defpackage.rh60
    public final Object v(qh60 qh60Var, rh60 rh60Var) {
        qi60 ph60Var;
        int iOrdinal = qh60Var.ordinal();
        if (iOrdinal == 0) {
            return (byte) 1;
        }
        if (iOrdinal == 2) {
            return new ui60(zza, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u000b\u0002\u001b", new Object[]{"zzc", "zzd", af60.class});
        }
        if (iOrdinal == 3) {
            return new bf60();
        }
        if (iOrdinal == 4) {
            return new ye60(zza);
        }
        if (iOrdinal == 5) {
            return zza;
        }
        if (iOrdinal != 6) {
            throw null;
        }
        qi60 qi60Var = zzb;
        if (qi60Var != null) {
            return qi60Var;
        }
        synchronized (bf60.class) {
            try {
                ph60Var = zzb;
                if (ph60Var == null) {
                    ph60Var = new ph60();
                    zzb = ph60Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return ph60Var;
    }

    public final int z() {
        return this.zzd.size();
    }
}

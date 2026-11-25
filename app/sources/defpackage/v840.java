package defpackage;

import android.os.Build;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class v840 extends rh60 {
    public static final int zza = 1;
    public static final int zzb = 2;
    public static final int zzc = 3;
    public static final int zzd = 4;
    public static final int zze = 5;
    public static final int zzf = 6;
    public static final int zzg = 7;
    public static final int zzh = 8;
    private static final v840 zzi;
    private static volatile qi60 zzj;
    private int zzk;
    private int zzm;
    private int zzn;
    private long zzo;
    private long zzv;
    private int zzw;
    private zh60 zzl = ti60.f;
    private String zzp = "";
    private String zzu = "";

    static {
        v840 v840Var = new v840();
        zzi = v840Var;
        rh60.m(v840.class, v840Var);
    }

    public static t840 H() {
        return (t840) zzi.f();
    }

    public final void A(long j) {
        this.zzk |= 32;
        this.zzv = j;
    }

    public final void B(int i) {
        this.zzk |= 2;
        this.zzn = i;
    }

    public final void C(long j) {
        this.zzk |= 4;
        this.zzo = j;
    }

    public final void D(ArrayList arrayList) {
        zh60 zh60VarG = this.zzl;
        if (!((sg60) zh60VarG).b) {
            int size = zh60VarG.size();
            zh60VarG = zh60VarG.g(size + size);
            this.zzl = zh60VarG;
        }
        oh60.b(arrayList, zh60VarG);
    }

    public final void E(String str) {
        str.getClass();
        this.zzk |= 8;
        this.zzp = str;
    }

    public final void F(int i) {
        this.zzk |= 64;
        this.zzw = i;
    }

    public final void G() {
        String str = Build.MODEL;
        str.getClass();
        this.zzk |= 16;
        this.zzu = str;
    }

    @Override // defpackage.rh60
    public final Object v(qh60 qh60Var, rh60 rh60Var) {
        qi60 ph60Var;
        int iOrdinal = qh60Var.ordinal();
        if (iOrdinal == 0) {
            return (byte) 1;
        }
        if (iOrdinal == 2) {
            return new ui60(zzi, "\u0004\b\u0000\u0001\u0001\b\b\u0000\u0001\u0000\u0001\u001b\u0002င\u0000\u0003င\u0001\u0004ဂ\u0002\u0005ဈ\u0003\u0006ဈ\u0004\u0007ဂ\u0005\bင\u0006", new Object[]{"zzk", "zzl", s840.class, "zzm", "zzn", "zzo", "zzp", "zzu", "zzv", "zzw"});
        }
        if (iOrdinal == 3) {
            return new v840();
        }
        if (iOrdinal == 4) {
            return new t840(zzi);
        }
        if (iOrdinal == 5) {
            return zzi;
        }
        if (iOrdinal != 6) {
            throw null;
        }
        qi60 qi60Var = zzj;
        if (qi60Var != null) {
            return qi60Var;
        }
        synchronized (v840.class) {
            try {
                ph60Var = zzj;
                if (ph60Var == null) {
                    ph60Var = new ph60();
                    zzj = ph60Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return ph60Var;
    }

    public final void z(int i) {
        this.zzk |= 1;
        this.zzm = i;
    }
}

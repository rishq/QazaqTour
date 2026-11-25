package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ka40 extends rh60 {
    public static final int zza = 9;
    public static final int zzb = 10;
    public static final int zzc = 11;
    public static final int zzd = 12;
    public static final int zze = 13;
    public static final int zzf = 14;
    public static final int zzg = 15;
    public static final int zzh = 16;
    public static final int zzi = 17;
    public static final int zzj = 18;
    public static final int zzk = 19;
    public static final int zzl = 20;
    public static final int zzm = 21;
    private static final ka40 zzn;
    private static volatile qi60 zzo;
    private fa40 zzA;
    private ha40 zzB;
    private p840 zzC;
    private l840 zzD;
    private v840 zzE;
    private x940 zzF;
    private q940 zzG;
    private int zzp;
    private int zzu;
    private int zzw;
    private c940 zzy;
    private String zzv = "";
    private int zzx = 1000;
    private yh60 zzz = gi60.f;

    static {
        ka40 ka40Var = new ka40();
        zzn = ka40Var;
        rh60.m(ka40.class, ka40Var);
    }

    public static ja40 K() {
        return (ja40) zzn.f();
    }

    public final String A() {
        return this.zzv;
    }

    public final void B(String str) {
        str.getClass();
        this.zzp |= 2;
        this.zzv = str;
    }

    public final void C(v840 v840Var) {
        this.zzE = v840Var;
        this.zzp |= 512;
    }

    public final void D(x940 x940Var) {
        this.zzF = x940Var;
        this.zzp |= 1024;
    }

    public final void E() {
        this.zzz = gi60.f;
    }

    public final void F(l840 l840Var) {
        this.zzD = l840Var;
        this.zzp |= 256;
    }

    public final void G(q940 q940Var) {
        this.zzG = q940Var;
        this.zzp |= 2048;
    }

    public final void H(fa40 fa40Var) {
        this.zzA = fa40Var;
        this.zzp |= 32;
    }

    public final l840 I() {
        l840 l840Var = this.zzD;
        return l840Var == null ? l840.C() : l840Var;
    }

    public final fa40 J() {
        fa40 fa40Var = this.zzA;
        return fa40Var == null ? fa40.B() : fa40Var;
    }

    @Override // defpackage.rh60
    public final Object v(qh60 qh60Var, rh60 rh60Var) {
        qi60 ph60Var;
        int iOrdinal = qh60Var.ordinal();
        if (iOrdinal == 0) {
            return (byte) 1;
        }
        if (iOrdinal == 2) {
            return new ui60(zzn, "\u0004\r\u0000\u0001\t\u0015\r\u0000\u0001\u0000\tင\u0000\nဈ\u0001\u000bဋ\u0002\f᠌\u0003\rဉ\u0004\u000e\u0015\u000fဉ\u0005\u0010ဉ\u0006\u0011ဉ\u0007\u0012ဉ\b\u0013ဉ\t\u0014ဉ\n\u0015ဉ\u000b", new Object[]{"zzp", "zzu", "zzv", "zzw", "zzx", ia40.zze(), "zzy", "zzz", "zzA", "zzB", "zzC", "zzD", "zzE", "zzF", "zzG"});
        }
        if (iOrdinal == 3) {
            return new ka40();
        }
        if (iOrdinal == 4) {
            return new ja40(zzn);
        }
        if (iOrdinal == 5) {
            return zzn;
        }
        if (iOrdinal != 6) {
            throw null;
        }
        qi60 qi60Var = zzo;
        if (qi60Var != null) {
            return qi60Var;
        }
        synchronized (ka40.class) {
            try {
                ph60Var = zzo;
                if (ph60Var == null) {
                    ph60Var = new ph60();
                    zzo = ph60Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return ph60Var;
    }

    public final void z(ArrayList arrayList) {
        zh60 zh60Var = this.zzz;
        boolean z = ((sg60) zh60Var).b;
        zh60 zh60Var2 = zh60Var;
        if (!z) {
            int size = zh60Var.size();
            gi60 gi60VarL = ((gi60) zh60Var).g(size + size);
            this.zzz = gi60VarL;
            zh60Var2 = gi60VarL;
        }
        oh60.b(arrayList, zh60Var2);
    }
}

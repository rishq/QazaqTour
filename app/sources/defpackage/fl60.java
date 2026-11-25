package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class fl60 extends rh60 {
    private static final fl60 zza;
    private static volatile qi60 zzb;
    private zh60 zzA;
    private zh60 zzB;
    private cl60 zzC;
    private zh60 zzD;
    private ck60 zzE;
    private String zzF;
    private xj60 zzG;
    private zh60 zzH;
    private ok60 zzI;
    private int zzJ;
    private zh60 zzK;
    private zh60 zzL;
    private long zzM;
    private el60 zzN;
    private rk60 zzO;
    private String zzP;
    private int zzc;
    private int zzd;
    private int zze;
    private ak60 zzi;
    private zh60 zzj;
    private zh60 zzk;
    private String zzl;
    private uk60 zzm;
    private boolean zzn;
    private zh60 zzo;
    private String zzp;
    private boolean zzu;
    private boolean zzv;
    private bh60 zzw;
    private yk60 zzx;
    private boolean zzy;
    private String zzz;
    private byte zzQ = 2;
    private String zzf = "";
    private String zzg = "";
    private String zzh = "";

    static {
        fl60 fl60Var = new fl60();
        zza = fl60Var;
        rh60.m(fl60.class, fl60Var);
    }

    public fl60() {
        ti60 ti60Var = ti60.f;
        this.zzj = ti60Var;
        this.zzk = ti60Var;
        this.zzl = "";
        this.zzo = ti60Var;
        this.zzp = "";
        this.zzw = bh60.c;
        this.zzz = "";
        this.zzA = ti60Var;
        this.zzB = ti60Var;
        this.zzD = ti60Var;
        this.zzF = "";
        this.zzH = ti60Var;
        this.zzK = ti60Var;
        this.zzL = ti60Var;
        this.zzP = "";
    }

    public static void D(fl60 fl60Var, ArrayList arrayList) {
        zh60 zh60VarG = fl60Var.zzA;
        if (!((sg60) zh60VarG).b) {
            int size = zh60VarG.size();
            zh60VarG = zh60VarG.g(size + size);
            fl60Var.zzA = zh60VarG;
        }
        oh60.b(arrayList, zh60VarG);
    }

    public static void E(fl60 fl60Var, ArrayList arrayList) {
        zh60 zh60VarG = fl60Var.zzB;
        if (!((sg60) zh60VarG).b) {
            int size = zh60VarG.size();
            zh60VarG = zh60VarG.g(size + size);
            fl60Var.zzB = zh60VarG;
        }
        oh60.b(arrayList, zh60VarG);
    }

    public static void F(fl60 fl60Var, wk60 wk60Var) {
        zh60 zh60VarG = fl60Var.zzj;
        if (!((sg60) zh60VarG).b) {
            int size = zh60VarG.size();
            zh60VarG = zh60VarG.g(size + size);
            fl60Var.zzj = zh60VarG;
        }
        zh60VarG.add(wk60Var);
    }

    public static /* synthetic */ void G(fl60 fl60Var) {
        fl60Var.zzc &= -65;
        fl60Var.zzl = zza.zzl;
    }

    public static /* synthetic */ void H(fl60 fl60Var, String str) {
        fl60Var.zzc |= 64;
        fl60Var.zzl = str;
    }

    public static /* synthetic */ void I(fl60 fl60Var, yk60 yk60Var) {
        fl60Var.zzx = yk60Var;
        fl60Var.zzc |= 8192;
    }

    public static /* synthetic */ void J(fl60 fl60Var, ak60 ak60Var) {
        fl60Var.zzi = ak60Var;
        fl60Var.zzc |= 32;
    }

    public static /* synthetic */ void K(fl60 fl60Var, String str) {
        str.getClass();
        fl60Var.zzc |= 8;
        fl60Var.zzg = str;
    }

    public static /* synthetic */ void L(fl60 fl60Var, uk60 uk60Var) {
        fl60Var.zzm = uk60Var;
        fl60Var.zzc |= 128;
    }

    public static /* synthetic */ void M(fl60 fl60Var, String str) {
        str.getClass();
        fl60Var.zzc |= 4;
        fl60Var.zzf = str;
    }

    public static /* synthetic */ void N(fl60 fl60Var, int i) {
        fl60Var.zzd = i - 1;
        fl60Var.zzc |= 1;
    }

    public static yj60 z() {
        return (yj60) zza.f();
    }

    public final String A() {
        return this.zzl;
    }

    public final String B() {
        return this.zzf;
    }

    public final zh60 C() {
        return this.zzj;
    }

    @Override // defpackage.rh60
    public final Object v(qh60 qh60Var, rh60 rh60Var) {
        qi60 ph60Var;
        switch (qh60Var.ordinal()) {
            case 0:
                return Byte.valueOf(this.zzQ);
            case 1:
                this.zzQ = rh60Var == null ? (byte) 0 : (byte) 1;
                return null;
            case 2:
                return new ui60(zza, "\u0001#\u0000\u0001\u0001##\u0000\t\u0001\u0001ဈ\u0002\u0002ဈ\u0003\u0003ဈ\u0004\u0004Л\u0005ဇ\b\u0006\u001a\u0007ဈ\t\bဇ\n\tဇ\u000b\n᠌\u0000\u000b᠌\u0001\fဉ\u0005\rဈ\u0006\u000eဉ\u0007\u000fည\f\u0010\u001b\u0011ဉ\r\u0012ဇ\u000e\u0013ဈ\u000f\u0014\u001a\u0015\u001a\u0016ဉ\u0010\u0017\u001b\u0018ဉ\u0011\u0019ဈ\u0012\u001aဉ\u0013\u001b\u001b\u001cဉ\u0014\u001d᠌\u0015\u001e\u001b\u001f\u001b ဂ\u0016!ဉ\u0017\"ဉ\u0018#ဈ\u0019", new Object[]{"zzc", "zzf", "zzg", "zzh", "zzj", wk60.class, "zzn", "zzo", "zzp", "zzu", "zzv", "zzd", pk60.e, "zze", n140.B, "zzi", "zzl", "zzm", "zzw", "zzk", hl60.class, "zzx", "zzy", "zzz", "zzA", "zzB", "zzC", "zzD", jl60.class, "zzE", "zzF", "zzG", "zzH", dk60.class, "zzI", "zzJ", pk60.h, "zzK", qk60.class, "zzL", sk60.class, "zzM", "zzN", "zzO", "zzP"});
            case 3:
                return new fl60();
            case 4:
                return new yj60(zza);
            case 5:
                return zza;
            case 6:
                qi60 qi60Var = zzb;
                if (qi60Var != null) {
                    return qi60Var;
                }
                synchronized (fl60.class) {
                    try {
                        ph60Var = zzb;
                        if (ph60Var == null) {
                            ph60Var = new ph60();
                            zzb = ph60Var;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return ph60Var;
            default:
                throw null;
        }
    }
}

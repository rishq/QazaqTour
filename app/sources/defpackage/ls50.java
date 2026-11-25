package defpackage;

import android.os.Build;
import java.util.AbstractCollection;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ls50 extends rh60 {
    private static final ls50 zza;
    private static volatile qi60 zzb;
    private int zzA;
    private int zzE;
    private int zzF;
    private int zzG;
    private long zzH;
    private int zzI;
    private int zzP;
    private int zzQ;
    private int zzS;
    private long zzac;
    private int zzae;
    private int zzaf;
    private int zzag;
    private dt50 zzah;
    private int zzai;
    private zs50 zzaj;
    private ss50 zzak;
    private us50 zzal;
    private ts50 zzam;
    private at50 zzan;
    private xs50 zzao;
    private ws50 zzap;
    private int zzc;
    private int zzd;
    private int zze;
    private long zzg;
    private long zzh;
    private long zzi;
    private boolean zzk;
    private long zzl;
    private long zzm;
    private long zzn;
    private long zzo;
    private int zzp;
    private String zzf = "";
    private wh60 zzj = sh60.f;
    private String zzu = "";
    private String zzv = "";
    private String zzw = "";
    private String zzx = "";
    private String zzy = "";
    private String zzz = "";
    private String zzB = "";
    private String zzC = "";
    private yh60 zzD = gi60.f;
    private String zzJ = "";
    private String zzK = "";
    private String zzL = "";
    private String zzM = "";
    private String zzN = "";
    private String zzO = "";
    private String zzR = "";
    private String zzT = "";
    private String zzU = "";
    private String zzV = "";
    private String zzW = "";
    private String zzX = "";
    private String zzY = "";
    private String zzZ = "";
    private String zzaa = "";
    private String zzab = "";
    private String zzad = "";

    static {
        ls50 ls50Var = new ls50();
        zza = ls50Var;
        rh60.m(ls50.class, ls50Var);
    }

    public static void A(ls50 ls50Var, AbstractCollection abstractCollection) {
        zh60 zh60Var = ls50Var.zzD;
        boolean z = ((sg60) zh60Var).b;
        zh60 zh60Var2 = zh60Var;
        if (!z) {
            int size = zh60Var.size();
            gi60 gi60VarL = ((gi60) zh60Var).g(size + size);
            ls50Var.zzD = gi60VarL;
            zh60Var2 = gi60VarL;
        }
        oh60.b(abstractCollection, zh60Var2);
    }

    public static /* synthetic */ void C(ls50 ls50Var, String str) {
        str.getClass();
        ls50Var.zzJ = str;
    }

    public static /* synthetic */ void D(ls50 ls50Var, String str) {
        str.getClass();
        ls50Var.zzab = str;
    }

    public static /* synthetic */ void F(ls50 ls50Var, String str) {
        str.getClass();
        ls50Var.zzK = str;
    }

    public static /* synthetic */ void H(ls50 ls50Var, String str) {
        str.getClass();
        ls50Var.zzW = str;
    }

    public static /* synthetic */ void K(ls50 ls50Var) {
        String str = Build.VERSION.RELEASE;
        str.getClass();
        ls50Var.zzz = str;
    }

    public static /* synthetic */ void L(ls50 ls50Var, String str) {
        str.getClass();
        ls50Var.zzY = str;
    }

    public static /* synthetic */ void N(ls50 ls50Var, String str) {
        str.getClass();
        ls50Var.zzu = str;
    }

    public static /* synthetic */ void S(ls50 ls50Var, String str) {
        str.getClass();
        ls50Var.zzZ = str;
    }

    public static /* synthetic */ void T(ls50 ls50Var, int i) {
        if (i != 1) {
            ls50Var.zzI = i - 2;
        } else {
            k530.l("Can't get the number of an unknown enum value.");
        }
    }

    public static /* synthetic */ void V(ls50 ls50Var, int i) {
        if (i != 1) {
            ls50Var.zzE = i - 2;
        } else {
            k530.l("Can't get the number of an unknown enum value.");
        }
    }

    public static js50 z() {
        return (js50) zza.f();
    }

    @Override // defpackage.rh60
    public final Object v(qh60 qh60Var, rh60 rh60Var) {
        qi60 ph60Var;
        int iOrdinal = qh60Var.ordinal();
        if (iOrdinal == 0) {
            return (byte) 1;
        }
        if (iOrdinal == 2) {
            return new ui60(zza, "\u0004=\u0000\u0001\u0001==\u0000\u0002\u0000\u0001\f\u0002\u0007\u0003\u0002\u0004\f\u0005Ȉ\u0006Ȉ\u0007Ȉ\b\u0004\t\f\n\u0004\u000b\u0002\f\f\rȈ\u000eȈ\u000fȈ\u0010Ȉ\u0011Ȉ\u0012Ȉ\u0013Ȉ\u0014Ȉ\u0015Ȉ\u0016Ȉ\u0017Ȉ\u0018Ȉ\u0019%\u001aȈ\u001bȈ\u001cȈ\u001d\u0002\u001eȈ\u001f\u0002 \u0002!\u0002\"\u0002#\u0002$\u0002%,&\f'\f(\f)ဉ\u0001*ဉ\u0002+\u0004,Ȉ-Ȉ.Ȉ/\f0\u00041\u00042Ȉ3Ȉ4ဉ\u00035\f6ဉ\u00047Ȉ8\u00049ဉ\u0000:ဉ\u0005;ဉ\u0006<Ȉ=ဉ\u0007", new Object[]{"zzc", "zzd", "zzk", "zzl", "zzp", "zzu", "zzx", "zzz", "zzA", "zzE", "zzG", "zzH", "zzI", "zzJ", "zzK", "zzW", "zzX", "zzY", "zzZ", "zzaa", "zzab", "zzv", "zzw", "zzB", "zzC", "zzD", "zzL", "zzM", "zzU", "zzac", "zzf", "zzg", "zzh", "zzi", "zzm", "zzn", "zzo", "zzj", "zzaf", "zzag", "zze", "zzaj", "zzak", "zzP", "zzR", "zzO", "zzN", "zzai", "zzQ", "zzS", "zzT", "zzy", "zzal", "zzF", "zzam", "zzad", "zzae", "zzah", "zzan", "zzao", "zzV", "zzap"});
        }
        if (iOrdinal == 3) {
            return new ls50();
        }
        if (iOrdinal == 4) {
            return new js50(zza);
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
        synchronized (ls50.class) {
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
}

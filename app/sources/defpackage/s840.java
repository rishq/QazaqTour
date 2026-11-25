package defpackage;

import com.google.android.gms.internal.ads.zzgwz;
import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class s840 extends rh60 {
    public static final int zza = 1;
    public static final int zzb = 2;
    public static final int zzc = 3;
    public static final int zzd = 4;
    public static final int zze = 5;
    public static final int zzf = 6;
    public static final int zzg = 7;
    public static final int zzh = 8;
    public static final int zzi = 9;
    public static final int zzj = 10;
    public static final int zzk = 11;
    public static final int zzl = 12;
    public static final int zzm = 13;
    private static final xh60 zzn = new dbu(HttpConstants.CR);
    private static final s840 zzo;
    private static volatile qi60 zzp;
    private p840 zzA;
    private int zzB;
    private int zzC;
    private int zzD;
    private int zzE;
    private int zzF;
    private int zzG;
    private long zzH;
    private int zzu;
    private long zzv;
    private int zzw;
    private long zzx;
    private long zzy;
    private wh60 zzz = sh60.f;

    static {
        s840 s840Var = new s840();
        zzo = s840Var;
        rh60.m(s840.class, s840Var);
    }

    public static r840 O() {
        return (r840) zzo.f();
    }

    public static s840 P(byte[] bArr) throws zzgwz {
        s840 s840Var = zzo;
        int length = bArr.length;
        jh60 jh60Var = jh60.b;
        si60 si60Var = si60.c;
        rh60 rh60VarX = rh60.x(s840Var, bArr, length, jh60.c);
        rh60.w(rh60VarX);
        return (s840) rh60VarX;
    }

    public final void A(ia40 ia40Var) {
        this.zzC = ia40Var.zza();
        this.zzu |= 64;
    }

    public final void B(ia40 ia40Var) {
        this.zzD = ia40Var.zza();
        this.zzu |= 128;
    }

    public final void C(int i) {
        this.zzu |= 256;
        this.zzE = i;
    }

    public final void D(u840 u840Var) {
        this.zzG = u840Var.zza();
        this.zzu |= 1024;
    }

    public final void E(p840 p840Var) {
        this.zzA = p840Var;
        this.zzu |= 16;
    }

    public final void F(ia40 ia40Var) {
        this.zzF = ia40Var.zza();
        this.zzu |= 512;
    }

    public final void G(long j) {
        this.zzu |= 8;
        this.zzy = j;
    }

    public final void H(long j) {
        this.zzu |= 4;
        this.zzx = j;
    }

    public final void I(ia40 ia40Var) {
        this.zzw = ia40Var.zza();
        this.zzu |= 2;
    }

    public final void J(long j) {
        this.zzu |= 1;
        this.zzv = j;
    }

    public final void K(long j) {
        this.zzu |= 2048;
        this.zzH = j;
    }

    public final void L(ia40 ia40Var) {
        this.zzB = ia40Var.zza();
        this.zzu |= 32;
    }

    public final long M() {
        return this.zzv;
    }

    public final ia40 N() {
        ia40 ia40VarZzb = ia40.zzb(this.zzw);
        return ia40VarZzb == null ? ia40.ENUM_FALSE : ia40VarZzb;
    }

    @Override // defpackage.rh60
    public final Object v(qh60 qh60Var, rh60 rh60Var) {
        qi60 ph60Var;
        int iOrdinal = qh60Var.ordinal();
        if (iOrdinal == 0) {
            return (byte) 1;
        }
        if (iOrdinal == 2) {
            return new ui60(zzo, "\u0004\r\u0000\u0001\u0001\r\r\u0000\u0001\u0000\u0001ဂ\u0000\u0002᠌\u0001\u0003ဂ\u0002\u0004ဂ\u0003\u0005ࠞ\u0006ဉ\u0004\u0007᠌\u0005\b᠌\u0006\t᠌\u0007\nင\b\u000b᠌\t\f᠌\n\rဂ\u000b", new Object[]{"zzu", "zzv", "zzw", ia40.zze(), "zzx", "zzy", "zzz", y940.zze(), "zzA", "zzB", ia40.zze(), "zzC", ia40.zze(), "zzD", ia40.zze(), "zzE", "zzF", ia40.zze(), "zzG", u840.zze(), "zzH"});
        }
        if (iOrdinal == 3) {
            return new s840();
        }
        if (iOrdinal == 4) {
            return new r840(zzo);
        }
        if (iOrdinal == 5) {
            return zzo;
        }
        if (iOrdinal != 6) {
            throw null;
        }
        qi60 qi60Var = zzp;
        if (qi60Var != null) {
            return qi60Var;
        }
        synchronized (s840.class) {
            try {
                ph60Var = zzp;
                if (ph60Var == null) {
                    ph60Var = new ph60();
                    zzp = ph60Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return ph60Var;
    }

    public final void z(ArrayList arrayList) {
        zh60 zh60Var = this.zzz;
        if (!((sg60) zh60Var).b) {
            int size = zh60Var.size();
            this.zzz = ((sh60) zh60Var).g(size + size);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            y940 y940Var = (y940) it.next();
            ((sh60) this.zzz).n(y940Var.zza());
        }
    }
}

package defpackage;

import android.content.Context;
import android.os.Looper;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import android.os.SystemClock;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.internal.ads.zzaoy;
import com.google.android.gms.internal.ads.zzbjz;
import com.google.android.gms.internal.ads.zzbkb;
import com.google.android.gms.internal.ads.zzbub;
import java.io.DataInputStream;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class yna implements p0f, zv30, h040 {
    public final /* synthetic */ byte b;
    public volatile Object c;
    public Object d;

    public yna(int i) {
        this.b = (byte) 2;
        this.d = new Object[i];
    }

    public jh9 a() {
        if (((jh9) this.c) == null) {
            synchronized (this) {
                try {
                    if (((jh9) this.c) == null) {
                        File cacheDir = ((hn3) ((ykg) this.d).c).c.getCacheDir();
                        gw7 gw7Var = null;
                        File file = cacheDir == null ? null : new File(cacheDir, "image_manager_disk_cache");
                        if (file != null && (file.isDirectory() || file.mkdirs())) {
                            gw7Var = new gw7(file);
                        }
                        this.c = gw7Var;
                    }
                    if (((jh9) this.c) == null) {
                        this.c = new pw5();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return (jh9) this.c;
    }

    @Override // defpackage.zv30
    public Object b() {
        zv30 zv30Var = (zv30) this.c;
        w2l w2lVar = w2l.w;
        if (zv30Var != w2lVar) {
            synchronized (this) {
                try {
                    if (((zv30) this.c) != w2lVar) {
                        Object objB = ((zv30) this.c).b();
                        this.d = objB;
                        this.c = w2lVar;
                        return objB;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.d;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0127 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:33:0x0128  */
    /* JADX WARN: Code duplicated, block: B:35:0x012c  */
    /* JADX WARN: Code duplicated, block: B:38:0x0135  */
    /* JADX WARN: Code duplicated, block: B:41:0x013f A[LOOP:1: B:39:0x013a->B:41:0x013f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:44:0x015c  */
    /* JADX WARN: Code duplicated, block: B:61:0x014b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.h040
    public j040 e(k040 k040Var) throws zzaoy {
        SafeParcelable safeParcelable;
        zzbkb zzbkbVar;
        HashMap map;
        String[] strArr;
        Parcelable.Creator<zzbjz> creator = zzbjz.CREATOR;
        Map mapC = k040Var.c();
        int size = mapC.size();
        String[] strArr2 = new String[size];
        String[] strArr3 = new String[size];
        int i = 0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        int i2 = 0;
        for (Map.Entry entry : mapC.entrySet()) {
            strArr2[i2] = (String) entry.getKey();
            strArr3[i2] = (String) entry.getValue();
            i2++;
        }
        zzbjz zzbjzVar = new zzbjz(k040Var.d, strArr2, strArr3);
        g470 g470Var = g470.A;
        g470Var.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        try {
            sp40 sp40Var = new sp40();
            f000 f000Var = new f000(this, sp40Var, objArr2 == true ? 1 : 0, (byte) 11);
            kg40 kg40Var = new kg40(sp40Var);
            Context context = (Context) this.d;
            Looper looperQ = g470Var.r.q();
            int i3 = rm40.a;
            Context applicationContext = context.getApplicationContext();
            this.c = new z640(166, f000Var, kg40Var, applicationContext == null ? context : applicationContext, looperQ);
            ((z640) this.c).checkAvailabilityAndConnect();
            jg40 jg40Var = new jg40((Object) zzbjzVar, (byte) (objArr == true ? 1 : 0));
            pp40 pp40Var = qp40.a;
            lpi lpiVarI = ha50.i(ha50.h(sp40Var, jg40Var, pp40Var), ((Integer) qb40.d.c.a(xa40.q4)).intValue(), TimeUnit.MILLISECONDS, qp40.d);
            lpiVarI.k(new o340(this, (byte) 10), pp40Var);
            ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) lpiVarI.get();
            zvz.N("Http assets remote cache took " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + "ms");
            zzbub zzbubVar = new zzbub(parcelFileDescriptor);
            Parcelable.Creator<zzbkb> creator2 = zzbkb.CREATOR;
            if (parcelFileDescriptor == null) {
                zvz.T("File descriptor is empty, returning null.");
            } else {
                DataInputStream dataInputStream = new DataInputStream(new ParcelFileDescriptor.AutoCloseInputStream(zzbubVar.b));
                try {
                    try {
                        int i4 = dataInputStream.readInt();
                        byte[] bArr = new byte[i4];
                        dataInputStream.readFully(bArr, 0, i4);
                        kf60.w(dataInputStream);
                        Parcel parcelObtain = Parcel.obtain();
                        try {
                            parcelObtain.unmarshall(bArr, 0, i4);
                            parcelObtain.setDataPosition(0);
                            zzbubVar.c = creator2.createFromParcel(parcelObtain);
                            parcelObtain.recycle();
                            safeParcelable = (SafeParcelable) zzbubVar.c;
                            zzbkbVar = (zzbkb) safeParcelable;
                            if (zzbkbVar == null) {
                                return null;
                            }
                            if (zzbkbVar.b) {
                                throw new zzaoy(zzbkbVar.c);
                            }
                            if (zzbkbVar.f.length != zzbkbVar.g.length) {
                                return null;
                            }
                            map = new HashMap();
                            while (true) {
                                strArr = zzbkbVar.f;
                                if (i >= strArr.length) {
                                    return new j040(zzbkbVar.d, zzbkbVar.e, map, j040.a(map), zzbkbVar.h);
                                }
                                map.put(strArr[i], zzbkbVar.g[i]);
                                i++;
                            }
                        } catch (Throwable th) {
                            parcelObtain.recycle();
                            throw th;
                        }
                    } catch (IOException e) {
                        zvz.U("Could not read from parcel file descriptor", e);
                        kf60.w(dataInputStream);
                        safeParcelable = null;
                        zzbkbVar = (zzbkb) safeParcelable;
                        if (zzbkbVar == null) {
                            return null;
                        }
                        if (zzbkbVar.b) {
                            throw new zzaoy(zzbkbVar.c);
                        }
                        if (zzbkbVar.f.length != zzbkbVar.g.length) {
                            return null;
                        }
                        map = new HashMap();
                        while (true) {
                            strArr = zzbkbVar.f;
                            if (i >= strArr.length) {
                                return new j040(zzbkbVar.d, zzbkbVar.e, map, j040.a(map), zzbkbVar.h);
                            }
                            map.put(strArr[i], zzbkbVar.g[i]);
                            i++;
                        }
                    }
                } catch (Throwable th2) {
                    kf60.w(dataInputStream);
                    throw th2;
                }
            }
            safeParcelable = null;
            zzbkbVar = (zzbkb) safeParcelable;
            if (zzbkbVar == null) {
                return null;
            }
            if (zzbkbVar.b) {
                throw new zzaoy(zzbkbVar.c);
            }
            if (zzbkbVar.f.length != zzbkbVar.g.length) {
                return null;
            }
            map = new HashMap();
            while (true) {
                strArr = zzbkbVar.f;
                if (i >= strArr.length) {
                    return new j040(zzbkbVar.d, zzbkbVar.e, map, j040.a(map), zzbkbVar.h);
                }
                map.put(strArr[i], zzbkbVar.g[i]);
                i++;
            }
        } catch (InterruptedException | ExecutionException unused) {
            g470.A.getClass();
            zvz.N("Http assets remote cache took " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + "ms");
            return null;
        } catch (Throwable th3) {
            g470.A.getClass();
            zvz.N("Http assets remote cache took " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + "ms");
            throw th3;
        }
    }

    @Override // defpackage.p0f
    public Object get() {
        if (this.c == null) {
            synchronized (this) {
                try {
                    if (this.c == null) {
                        Object obj = ((p0f) this.d).get();
                        mcj.I(obj, "Argument must not be null");
                        this.c = obj;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.c;
    }

    public String toString() {
        switch (this.b) {
            case 3:
                Object objB = (zv30) this.c;
                if (objB == w2l.w) {
                    objB = d6e.B("<supplier that returned ", String.valueOf(this.d), ">");
                }
                return d6e.B("Suppliers.memoize(", String.valueOf(objB), ")");
            default:
                return super.toString();
        }
    }

    public /* synthetic */ yna(Object obj, byte b) {
        this.b = b;
        this.d = obj;
    }

    public /* synthetic */ yna() {
        this.b = (byte) 3;
    }
}

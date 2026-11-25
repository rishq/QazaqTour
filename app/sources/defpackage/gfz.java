package defpackage;

import android.content.ContentProviderClient;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import com.alltrails.alltrails.ui.map.TrackingSaveTrailSelectionListFragment;
import com.google.android.gms.ads.internal.client.zze;
import com.google.android.gms.internal.ads.zzanx;
import com.google.android.gms.internal.ads.zzaoc;
import com.google.android.gms.internal.ads.zzaok;
import com.google.android.gms.internal.ads.zzaom;
import com.google.android.gms.internal.ads.zzaow;
import com.google.android.gms.internal.ads.zzaox;
import com.google.android.gms.internal.ads.zzaoy;
import com.google.android.gms.internal.ads.zzbud;
import com.google.android.gms.internal.ads.zzbvb;
import com.google.android.gms.internal.ads.zzeez;
import com.google.android.gms.location.LocationAvailability;
import io.netty.handler.codec.http.HttpHeaders;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.SocketTimeoutException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.WeakHashMap;
import kotlin.jvm.functions.Function1;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public class gfz implements gc6, ket, l33, f560, h040, i340, up40, zsk, a350, c660, spi, wd50, uj50, c060 {
    public final /* synthetic */ byte b;
    public Object c;

    public gfz(xpu xpuVar) {
        this.b = (byte) 8;
        this.c = new t040((byte) 0);
    }

    @Override // defpackage.up40, defpackage.a350
    /* JADX INFO: renamed from: a */
    public void mo404a(Object obj) {
        switch (this.b) {
            case 10:
                zvz.N("Releasing engine reference.");
                ((uh40) this.c).d.H();
                break;
            case 15:
                ((e150) obj).l((zze) this.c);
                break;
            case 16:
                ((w250) obj).z0((q940) this.c);
                break;
            case 17:
                ((yf40) obj).T((zzbvb) this.c);
                break;
            default:
                qr50 qr50Var = (qr50) this.c;
                ((xr50) obj).g(qr50Var.c);
                break;
        }
    }

    @Override // defpackage.c060
    /* JADX INFO: renamed from: b */
    public Object mo550b() {
        Map map;
        switch (this.b) {
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                mg60 mg60Var = (mg60) this.c;
                ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient = mg60Var.b.acquireUnstableContentProviderClient(mg60Var.c);
                try {
                    if (contentProviderClientAcquireUnstableContentProviderClient == null) {
                        Log.w("ConfigurationContentLdr", "Unable to acquire ContentProviderClient, using default values");
                        return Collections.EMPTY_MAP;
                    }
                    try {
                        Cursor cursorQuery = contentProviderClientAcquireUnstableContentProviderClient.query(mg60Var.c, mg60.j, null, null, null);
                        try {
                            if (cursorQuery == null) {
                                Log.w("ConfigurationContentLdr", "ContentProvider query returned null cursor, using default values");
                                map = Collections.EMPTY_MAP;
                                if (cursorQuery != null) {
                                    cursorQuery.close();
                                }
                                contentProviderClientAcquireUnstableContentProviderClient.release();
                            } else {
                                int count = cursorQuery.getCount();
                                if (count == 0) {
                                    map = Collections.EMPTY_MAP;
                                    cursorQuery.close();
                                    contentProviderClientAcquireUnstableContentProviderClient.release();
                                } else {
                                    Map j52Var = count <= 256 ? new j52(count) : new HashMap(count, 1.0f);
                                    while (cursorQuery.moveToNext()) {
                                        j52Var.put(cursorQuery.getString(0), cursorQuery.getString(1));
                                    }
                                    if (cursorQuery.isAfterLast()) {
                                        cursorQuery.close();
                                        contentProviderClientAcquireUnstableContentProviderClient.release();
                                        return j52Var;
                                    }
                                    Log.w("ConfigurationContentLdr", "Cursor read incomplete (ContentProvider dead?), using default values");
                                    map = Collections.EMPTY_MAP;
                                    cursorQuery.close();
                                    contentProviderClientAcquireUnstableContentProviderClient.release();
                                }
                            }
                            return map;
                        } catch (Throwable th) {
                            if (cursorQuery == null) {
                                throw th;
                            }
                            try {
                                cursorQuery.close();
                                throw th;
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                                throw th;
                            }
                        }
                    } catch (RemoteException e) {
                        Log.w("ConfigurationContentLdr", "ContentProvider query failed, using default values", e);
                        Map map2 = Collections.EMPTY_MAP;
                        contentProviderClientAcquireUnstableContentProviderClient.release();
                        return map2;
                    }
                } catch (Throwable th3) {
                    contentProviderClientAcquireUnstableContentProviderClient.release();
                    throw th3;
                }
            default:
                return (ps40) this.c;
        }
    }

    @Override // defpackage.c660
    public void c(Object obj) {
        switch (this.b) {
            case 18:
                gt40 gt40Var = (gt40) obj;
                sp40 sp40Var = (sp40) this.c;
                if (gt40Var == null) {
                    sp40Var.b(new zzeez(1, "Missing webview from video view future."));
                } else {
                    gt40Var.c1("/video", new we40(new cy50(sp40Var, (byte) 9), (byte) 5));
                    gt40Var.k0();
                }
                break;
            default:
                try {
                    ((or50) this.c).a((SQLiteDatabase) obj);
                } catch (Exception e) {
                    zvz.T("Error executing function on offline buffered ping database: ".concat(String.valueOf(e.getMessage())));
                }
                break;
        }
    }

    @Override // defpackage.ket
    public void d(po poVar) {
        ((Function1) this.c).invoke(new bsz(poVar));
    }

    @Override // defpackage.h040
    public j040 e(k040 k040Var) throws Throwable {
        long j;
        j040 j040Var;
        Object obj;
        bq8 bq8VarK;
        ne20 ne20Var;
        Map map;
        byte[] bArr;
        byte[] bArrE;
        String str = k040Var.d;
        xm xmVar = k040Var.m;
        Comparator comparator = String.CASE_INSENSITIVE_ORDER;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        while (true) {
            j040 j040Var2 = null;
            try {
                a040 a040Var = k040Var.k;
                if (a040Var == null) {
                    map = Collections.EMPTY_MAP;
                } else {
                    HashMap map2 = new HashMap();
                    String str2 = a040Var.b;
                    if (str2 != null) {
                        map2.put(HttpHeaders.Names.IF_NONE_MATCH, str2);
                    }
                    long j2 = a040Var.d;
                    if (j2 > 0) {
                        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss 'GMT'", Locale.US);
                        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
                        map2.put("If-Modified-Since", simpleDateFormat.format(new Date(j2)));
                    }
                    map = map2;
                }
                bq8VarK = xpu.k(k040Var, map);
                try {
                    int i = bq8VarK.a;
                    List listUnmodifiableList = Collections.unmodifiableList((ArrayList) bq8VarK.c);
                    if (i == 304) {
                        try {
                            SystemClock.elapsedRealtime();
                            a040 a040Var2 = k040Var.k;
                            if (a040Var2 == null) {
                                return new j040(304, null, true, listUnmodifiableList);
                            }
                            TreeSet treeSet = new TreeSet(comparator);
                            if (!listUnmodifiableList.isEmpty()) {
                                Iterator it = listUnmodifiableList.iterator();
                                while (it.hasNext()) {
                                    treeSet.add(((g040) it.next()).a);
                                }
                            }
                            ArrayList arrayList = new ArrayList(listUnmodifiableList);
                            List list = a040Var2.h;
                            if (list != null) {
                                if (!list.isEmpty()) {
                                    for (g040 g040Var : a040Var2.h) {
                                        j040 j040Var3 = j040Var2;
                                        if (!treeSet.contains(g040Var.a)) {
                                            arrayList.add(g040Var);
                                        }
                                        j040Var2 = j040Var3;
                                    }
                                }
                                j040Var = j040Var2;
                            } else {
                                j040Var = null;
                                if (!a040Var2.g.isEmpty()) {
                                    for (Map.Entry entry : a040Var2.g.entrySet()) {
                                        if (!treeSet.contains(entry.getKey())) {
                                            arrayList.add(new g040((String) entry.getKey(), (String) entry.getValue()));
                                        }
                                    }
                                }
                            }
                            return new j040(304, a040Var2.a, true, arrayList);
                        } catch (IOException e) {
                            e = e;
                            j040Var = j040Var2;
                        }
                    } else {
                        try {
                            j040Var = null;
                            InputStream inputStream = (InputStream) bq8VarK.d;
                            if (inputStream == null) {
                                inputStream = null;
                            }
                            if (inputStream != null) {
                                int i2 = bq8VarK.b;
                                try {
                                    t040 t040Var = (t040) this.c;
                                    wcx wcxVar = new wcx(t040Var, i2);
                                    try {
                                        bArrE = t040Var.E(1024);
                                        j = jElapsedRealtime;
                                        while (true) {
                                            try {
                                                int i3 = inputStream.read(bArrE);
                                                if (i3 == -1) {
                                                    break;
                                                }
                                                wcxVar.write(bArrE, 0, i3);
                                            } catch (Throwable th) {
                                                th = th;
                                                try {
                                                    inputStream.close();
                                                } catch (IOException unused) {
                                                    s040.c("Error occurred when closing InputStream", new Object[0]);
                                                }
                                                t040Var.B(bArrE);
                                                wcxVar.close();
                                                throw th;
                                            }
                                        }
                                        byte[] byteArray = wcxVar.toByteArray();
                                        try {
                                            inputStream.close();
                                        } catch (IOException unused2) {
                                            s040.c("Error occurred when closing InputStream", new Object[0]);
                                        }
                                        try {
                                            t040Var.B(bArrE);
                                            wcxVar.close();
                                            bArr = byteArray;
                                        } catch (IOException e2) {
                                            e = e2;
                                            obj = j040Var;
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        j = jElapsedRealtime;
                                        bArrE = null;
                                    }
                                } catch (IOException e3) {
                                    e = e3;
                                    j = jElapsedRealtime;
                                }
                            } else {
                                j = jElapsedRealtime;
                                bArr = new byte[0];
                            }
                            try {
                                long jElapsedRealtime2 = SystemClock.elapsedRealtime() - j;
                                if (s040.a || jElapsedRealtime2 > 3000) {
                                    s040.a("HTTP response for request=<%s> [lifetime=%d], [size=%s], [rc=%d], [retryCount=%s]", k040Var, Long.valueOf(jElapsedRealtime2), bArr != null ? Integer.valueOf(bArr.length) : "null", Integer.valueOf(i), Integer.valueOf(xmVar.b));
                                }
                                if (i < 200 || i > 299) {
                                    throw new IOException();
                                }
                                SystemClock.elapsedRealtime();
                                return new j040(i, bArr, false, listUnmodifiableList);
                            } catch (IOException e4) {
                                e = e4;
                                obj = bArr;
                            }
                        } catch (IOException e5) {
                            e = e5;
                        }
                    }
                    e = e5;
                    j = jElapsedRealtime;
                } catch (IOException e6) {
                    e = e6;
                    j = jElapsedRealtime;
                    j040Var = null;
                }
                obj = j040Var;
            } catch (IOException e7) {
                e = e7;
                j = jElapsedRealtime;
                j040Var = null;
                obj = null;
                bq8VarK = null;
            }
            byte b = 7;
            if (e instanceof SocketTimeoutException) {
                ne20Var = new ne20("socket", new zzaox(), b);
            } else {
                if (e instanceof MalformedURLException) {
                    rbc.i("Bad URL ".concat(String.valueOf(str)), e);
                    return j040Var;
                }
                if (bq8VarK == null) {
                    throw new zzaom(e);
                }
                int i4 = bq8VarK.a;
                s040.b("Unexpected response code %d for %s", Integer.valueOf(i4), str);
                if (obj != null) {
                    List<g040> listUnmodifiableList2 = Collections.unmodifiableList((ArrayList) bq8VarK.c);
                    SystemClock.elapsedRealtime();
                    if (listUnmodifiableList2 != null) {
                        if (listUnmodifiableList2.isEmpty()) {
                            Map map3 = Collections.EMPTY_MAP;
                        } else {
                            TreeMap treeMap = new TreeMap(comparator);
                            for (g040 g040Var2 : listUnmodifiableList2) {
                                treeMap.put(g040Var2.a, g040Var2.b);
                            }
                        }
                    }
                    if (listUnmodifiableList2 != null) {
                        Collections.unmodifiableList(listUnmodifiableList2);
                    }
                    if (i4 != 401 && i4 != 403) {
                        if (i4 < 400 || i4 > 499) {
                            throw new zzaow();
                        }
                        throw new zzaoc();
                    }
                    ne20Var = new ne20("auth", new zzanx(), b);
                } else {
                    ne20Var = new ne20("network", new zzaok(), b);
                }
            }
            String str3 = (String) ne20Var.c;
            int i5 = xmVar.a;
            try {
                zzaoy zzaoyVar = (zzaoy) ne20Var.d;
                int i6 = xmVar.b + 1;
                xmVar.b = i6;
                xmVar.a = i5 + i5;
                if (i6 > 1) {
                    throw zzaoyVar;
                }
                k040Var.d(str3 + "-retry [timeout=" + i5 + "]");
                jElapsedRealtime = j;
            } catch (zzaoy e8) {
                k040Var.d(str3 + "-timeout-giveup [timeout=" + i5 + "]");
                throw e8;
            }
        }
    }

    @Override // defpackage.i340
    public void f(byte[] bArr, byte[] bArr2) {
        m340 m340Var = (m340) this.c;
        int i = m340Var.D;
        int i2 = m340Var.T;
        int i3 = ((~i2) & i) ^ m340Var.T1;
        int i4 = m340Var.b0;
        int i5 = m340Var.Z0;
        int i6 = (i4 | i2) ^ i5;
        int i7 = i2 ^ i;
        int i8 = i7 ^ i4;
        int i9 = ~i4;
        int i10 = i2 & i;
        int i11 = i4 | i10;
        int i12 = i5 ^ i11;
        int i13 = (~i10) & i;
        int i14 = (i4 | i13) ^ i5;
        int i15 = i10 & i9;
        int i16 = i2 ^ i15;
        int i17 = i ^ i15;
        int i18 = m340Var.E0;
        int i19 = m340Var.I;
        int i20 = ~i19;
        int i21 = m340Var.V0 ^ (i18 & i20);
        int i22 = m340Var.W0 ^ (i19 | m340Var.u0);
        int i23 = m340Var.Y;
        int i24 = (i21 ^ ((~i22) & i23)) ^ m340Var.h;
        int i25 = m340Var.A;
        int i26 = i25 & i19;
        int i27 = m340Var.c;
        int i28 = ((((i27 ^ i26) ^ m340Var.D1) ^ m340Var.v0) ^ m340Var.H0) ^ m340Var.z;
        m340Var.z = i28;
        int i29 = m340Var.r;
        int i30 = ~i28;
        int i31 = i29 & i30;
        int i32 = i28 | i29;
        int i33 = m340Var.H;
        int i34 = (~(i29 ^ i32)) & i33;
        int i35 = m340Var.j;
        int i36 = ~i35;
        int i37 = i28 | m340Var.c1;
        int i38 = ((m340Var.Z1 ^ (m340Var.n1 & i20)) ^ m340Var.C1) ^ m340Var.f0;
        int i39 = m340Var.P;
        int i40 = i38 & i39;
        m340Var.C1 = i40;
        int i41 = m340Var.R1 ^ i40;
        int i42 = m340Var.d;
        int i43 = i38 ^ (i41 | i42);
        m340Var.R1 = i43;
        int i44 = (i40 ^ (i33 & i40)) ^ m340Var.Y0;
        int i45 = (~i40) & i39;
        m340Var.n1 = i45;
        int i46 = (~i45) & i33;
        int i47 = (~i46) & i42;
        int i48 = i45 ^ i33;
        m340Var.E0 = i48;
        int i49 = ~i38;
        int i50 = i33 & i39 & i49;
        m340Var.W0 = i50;
        int i51 = (~i50) & i42;
        int i52 = i28 | i44;
        int i53 = i38 ^ m340Var.p1;
        int i54 = i28 | i53 | i42;
        int i55 = m340Var.X;
        int i56 = i55 | (i53 ^ i54);
        int i57 = i33 & i38;
        m340Var.p1 = i57;
        int i58 = ~i42;
        int i59 = i57 & i58;
        m340Var.e0 = i59;
        int i60 = m340Var.Y1 ^ (i38 & (~i39));
        m340Var.Y1 = i60;
        int i61 = i28 | (i42 & i60);
        int i62 = i38 | i39;
        m340Var.I1 = i62;
        int i63 = ((i62 ^ m340Var.o0) ^ i47) ^ i52;
        m340Var.Y0 = i63;
        int i64 = (i62 ^ i51) & i30;
        int i65 = i42 & i49;
        int i66 = i38 ^ i39;
        m340Var.o0 = i66;
        int i67 = i33 & i66;
        int i68 = i63 ^ ((i59 ^ ((i57 ^ ((~(i45 ^ i67)) & i42)) & i30)) | i55);
        m340Var.D0 = i68;
        int i69 = i68 ^ m340Var.b1;
        m340Var.b1 = i69;
        int i70 = (m340Var.N1 ^ i66) ^ i42;
        m340Var.N1 = i70;
        int i71 = (i48 ^ ((i66 ^ i46) & i58)) ^ i37;
        m340Var.c1 = i71;
        int i72 = (i48 ^ (i42 & i66)) ^ i64;
        m340Var.V0 = i72;
        int i73 = i60 ^ ((i40 ^ i67) | i42);
        m340Var.Z1 = i73;
        int i74 = m340Var.a ^ (i71 ^ ((i73 ^ i61) & (~i55)));
        m340Var.a = i74;
        int i75 = i70 ^ ((i50 ^ ((i62 ^ ((~i66) & i33)) | i42)) & i30);
        m340Var.u1 = i75;
        int i76 = i75 ^ i56;
        m340Var.w0 = i76;
        m340Var.o ^= i76;
        int i77 = i66 ^ m340Var.O1;
        m340Var.O1 = i77;
        int i78 = (((i43 ^ (i28 | (i77 ^ i65))) | i55) ^ i72) ^ m340Var.K;
        m340Var.K = i78;
        int i79 = m340Var.g;
        int i80 = i79 | i78;
        int i81 = i15 ^ i10;
        int i82 = i7 & i9;
        int i83 = (m340Var.s ^ (m340Var.A1 | m340Var.h0)) ^ m340Var.W;
        int i84 = m340Var.t1 ^ (m340Var.s0 & i83);
        int i85 = m340Var.s1 ^ (i83 & (~m340Var.U1));
        int i86 = m340Var.I0;
        int i87 = ~i86;
        int i88 = m340Var.X1 ^ (i83 & (~m340Var.B1));
        int i89 = (i84 ^ (i86 | (m340Var.k1 ^ (i83 & (~m340Var.P0))))) ^ m340Var.L;
        int i90 = i89 | i5;
        int i91 = i24 & (~(m340Var.b2 ^ i90));
        int i92 = i8 ^ i89;
        int i93 = m340Var.Q1;
        int i94 = ((~i93) & i89) ^ i81;
        int i95 = m340Var.j0;
        int i96 = (~(i94 ^ (i94 & i24))) & i95;
        int i97 = i24 & (i82 ^ (i11 | i89));
        int i98 = ~i89;
        int i99 = i24 & (~(m340Var.L0 ^ (i12 & i98)));
        int i100 = i93 ^ (i89 & (~i6));
        int i101 = ((((i4 ^ (m340Var.c2 & i98)) ^ i91) & i95) ^ (i92 ^ (i24 & (~(i10 ^ (i81 & i98)))))) ^ i27;
        m340Var.c = i101;
        int i102 = m340Var.F1;
        int i103 = i102 | i101;
        int i104 = ~i101;
        int i105 = i102 & i104;
        int i106 = i102 ^ i103;
        int i107 = i93 ^ (i89 | i14);
        int i108 = m340Var.v;
        int i109 = i108 & i98;
        int i110 = i16 ^ (i93 & i98);
        int i111 = m340Var.f;
        int i112 = i89 | i111;
        int i113 = i108 & i112;
        int i114 = i & (~((i112 & (~i111)) ^ i113));
        int i115 = i108 & i89;
        int i116 = i111 & i98;
        int i117 = (i116 ^ i113) ^ m340Var.X0;
        int i118 = m340Var.G0;
        int i119 = i118 & i117;
        int i120 = i111 ^ (i108 & i116);
        int i121 = i89 & i111;
        int i122 = i & (~(i121 ^ i115));
        int i123 = m340Var.q1 ^ (i & (~(i108 & i121)));
        int i124 = m340Var.r1;
        int i125 = i123 ^ i119;
        int i126 = i97 ^ i107;
        int i127 = i120 ^ i122;
        int i128 = i125 | i124;
        int i129 = i124 & i125;
        int i130 = ~i121;
        int i131 = i108 & i130;
        int i132 = i & (~i131);
        int i133 = i118 & (~((i89 ^ i131) ^ m340Var.S0));
        int i134 = i & (i121 ^ i109);
        int i135 = i118 & (~(i120 ^ i134));
        int i136 = i111 & i130;
        int i137 = i118 & (~((i136 ^ i109) ^ i134));
        int i138 = i89 ^ (i108 & (~i136));
        int i139 = (i138 ^ i114) ^ i133;
        int i140 = i139 | i124;
        int i141 = i137 ^ i127;
        int i142 = (i141 ^ i140) ^ i83;
        m340Var.T1 = i142;
        int i143 = ~i103;
        int i144 = (i141 ^ (i124 & i139)) ^ i19;
        m340Var.I = i144;
        int i145 = ~i144;
        int i146 = i106 & i145;
        int i147 = (i138 ^ i132) ^ i135;
        int i148 = (i147 ^ i129) ^ m340Var.a0;
        m340Var.a0 = i148;
        int i149 = (i147 ^ i128) ^ m340Var.k0;
        m340Var.k0 = i149;
        int i150 = ~i74;
        m340Var.X1 = i74 ^ (i149 & i150);
        m340Var.s1 = i149 & i74;
        int i151 = ((i110 ^ (i24 & (~(i17 ^ (i89 | i7))))) ^ i96) ^ m340Var.w;
        m340Var.w = i151;
        int i152 = (((~((i24 & (~(i82 ^ (i89 | m340Var.U0)))) ^ i13)) & i95) ^ i126) ^ m340Var.e;
        m340Var.e = i152;
        int i153 = m340Var.u;
        int i154 = i152 & i153;
        m340Var.U0 = i154;
        m340Var.i1 = (~i154) & i153;
        int i155 = ~i153;
        int i156 = i152 & i155;
        m340Var.a1 = i156;
        int i157 = ~i78;
        m340Var.z0 = i156 & i157;
        int i158 = ~i152;
        int i159 = i153 & i158;
        m340Var.s0 = i159;
        m340Var.K0 = i78 & i159;
        m340Var.Q1 = i152 ^ i153;
        int i160 = i153 | i152;
        m340Var.z1 = i160;
        m340Var.X0 = i160 & i155;
        int i161 = ((i100 ^ i99) ^ (((i3 ^ i90) ^ ((m340Var.j1 ^ (i89 | i10)) & i24)) & i95)) ^ m340Var.q;
        m340Var.q = i161;
        int i162 = i86 | (m340Var.n ^ (i83 & (~m340Var.d1)));
        int i163 = m340Var.p ^ ((m340Var.g1 ^ (i83 & m340Var.h1)) ^ (i85 & i87));
        int i164 = m340Var.N;
        int i165 = i163 ^ i164;
        int i166 = m340Var.F;
        int i167 = (m340Var.V1 ^ (i165 & i166)) ^ m340Var.t0;
        int i168 = (~i95) & i163;
        int i169 = i95 | i168;
        int i170 = ~i164;
        int i171 = (i168 ^ (i168 & i170)) & i166;
        int i172 = i166 & (i168 ^ i164);
        int i173 = i168 | i164;
        int i174 = i163 ^ i95;
        int i175 = i174 ^ m340Var.G1;
        int i176 = i163 & i170;
        int i177 = i176 ^ m340Var.q0;
        int i178 = m340Var.x;
        int i179 = ~i178;
        int i180 = i178 | ((i169 & i170) ^ ((i174 ^ i176) & i166));
        int i181 = i163 | i95;
        int i182 = m340Var.B0 ^ (i165 ^ (i166 & (~i181)));
        int i183 = i164 | i181;
        int i184 = i95 & (~i163);
        int i185 = m340Var.e2 ^ (i174 ^ (i166 & (((i95 & (~i184)) | i164) ^ i184)));
        int i186 = m340Var.G ^ (i182 ^ (i24 & (~(i171 ^ ((i184 ^ m340Var.y0) & i179)))));
        m340Var.G = i186;
        int i187 = (~i161) & i186;
        int i188 = ~i187;
        int i189 = i74 | i186;
        int i190 = i186 & i161;
        int i191 = i190 & i74;
        int i192 = ~i186;
        int i193 = i161 ^ i186;
        int i194 = (i185 ^ (i24 & (((i164 | i184) ^ i172) ^ m340Var.M1))) ^ i23;
        m340Var.Y = i194;
        int i195 = i163 & i95;
        int i196 = i163 ^ i183;
        int i197 = i177 & i179;
        int i198 = (i167 ^ (((m340Var.y1 ^ (i166 | (i195 ^ i173))) ^ m340Var.Q0) & i24)) ^ m340Var.C;
        m340Var.C = i198;
        int i199 = i198 | i79;
        int i200 = i78 & (~i199);
        int i201 = i198 | i78;
        int i202 = ~i198;
        int i203 = i79 & i202;
        int i204 = i203 & i157;
        int i205 = i195 & i170;
        int i206 = m340Var.c0 ^ (((i196 ^ (i166 & (~i205))) ^ i180) ^ (i24 & (~((i175 ^ (i205 & i166)) ^ i197))));
        m340Var.c0 = i206;
        m340Var.q0 = i206 & i150;
        int i207 = (((i83 & (~m340Var.l1)) ^ m340Var.R0) ^ i162) ^ m340Var.t;
        int i208 = ~i207;
        int i209 = i42 & i208;
        int i210 = m340Var.E1;
        int i211 = i210 ^ i209;
        int i212 = m340Var.l;
        int i213 = ~i212;
        int i214 = i207 | m340Var.g2;
        int i215 = m340Var.N0;
        int i216 = (i215 ^ i214) ^ i212;
        int i217 = m340Var.O0;
        int i218 = i217 & i208;
        int i219 = m340Var.m1;
        int i220 = i219 ^ i218;
        int i221 = i207 | i215;
        int i222 = (i42 ^ i221) ^ m340Var.e1;
        int i223 = m340Var.J;
        int i224 = (i217 ^ (i223 & i208)) & i212;
        int i225 = i207 | i223;
        int i226 = i212 | (i215 ^ i225);
        int i227 = i38 | (i225 ^ (i212 & (~(i219 ^ i207))));
        int i228 = i212 | i209;
        int i229 = i210 & i208;
        int i230 = i210 ^ i229;
        int i231 = i38 | (i230 ^ m340Var.w1);
        int i232 = i38 | (i230 ^ (i211 & i213));
        int i233 = m340Var.B;
        int i234 = i233 & (~(i207 ^ ((i230 ^ i224) & i49)));
        int i235 = i230 ^ m340Var.f2;
        int i236 = i233 & (~((i212 | i207) ^ i227));
        int i237 = i219 & i208;
        int i238 = i38 | (i223 ^ ((i223 ^ i237) & i212));
        int i239 = i161 & i192;
        int i240 = i161 | i186;
        int i241 = i186 & i188;
        int i242 = ((i217 ^ i229) ^ m340Var.x0) & i49;
        int i243 = m340Var.v1;
        int i244 = (i221 ^ ((i42 ^ (i243 & i208)) & i212)) ^ i231;
        int i245 = i215 ^ i237;
        int i246 = (((i220 ^ (i212 & (~i245))) ^ i238) ^ i236) ^ m340Var.Q;
        m340Var.Q = i246;
        int i247 = (((i245 ^ i228) ^ i232) ^ i234) ^ m340Var.M;
        m340Var.M = i247;
        int i248 = i243 ^ (i207 | m340Var.h2);
        int i249 = (i244 ^ (i233 & (~(i235 ^ ((i248 ^ i226) & i49))))) ^ m340Var.y;
        m340Var.y = i249;
        int i250 = i101 | i249;
        int i251 = i250 ^ i103;
        int i252 = i186 & (~(i251 ^ (i142 & i143)));
        int i253 = i186 ^ (i249 & (i239 | i186));
        int i254 = i101 ^ i249;
        int i255 = ~i102;
        int i256 = i254 & i255;
        int i257 = i101 ^ i256;
        int i258 = i74 | (i249 & i186);
        int i259 = i101 & (~i249);
        int i260 = ~i142;
        int i261 = i186 & (~(i259 ^ (i142 | (i102 | i250))));
        int i262 = i259 | i249;
        int i263 = i262 ^ i102;
        int i264 = i186 & (i251 ^ (i259 & i260));
        int i265 = i249 & i101;
        int i266 = i186 & (~(i257 ^ (i265 & i260)));
        int i267 = i265 ^ (i265 & i255);
        int i268 = i186 & (~(i267 ^ (i142 | i254)));
        int i269 = i142 | i265;
        int i270 = i193 ^ i249;
        int i271 = i190 ^ ((~i239) & i249);
        int i272 = i249 & i190;
        int i273 = i272 ^ (i74 | i193);
        int i274 = i249 ^ i103;
        int i275 = (~i274) & i142;
        int i276 = ((~i193) & i249) ^ i193;
        int i277 = ~i240;
        int i278 = i249 & i104;
        int i279 = (~i278) & i249;
        int i280 = i102 | i279;
        int i281 = i278 ^ (i278 & i255);
        int i282 = i186 & (~i281);
        int i283 = i102 | i278;
        int i284 = (~(i278 ^ i283)) & i142;
        int i285 = i186 & ((i279 ^ (i249 & i255)) ^ (i142 | i278));
        int i286 = ((i279 ^ i256) ^ (i142 | (i262 ^ i283))) ^ i186;
        int i287 = i74 | (i241 ^ (i249 & i188));
        int i288 = i187 ^ i287;
        int i289 = i249 & i192;
        int i290 = i74 | (i239 ^ i289);
        int i291 = i74 | (i193 ^ ((~i241) & i249));
        int i292 = i186 ^ i289;
        int i293 = i292 & i150;
        int i294 = i74 | i292;
        int i295 = i186 ^ (i249 & i187);
        int i296 = i74 | i295;
        int i297 = i74 | i289;
        int i298 = i74 & (i161 ^ i272);
        int i299 = i34 & i36;
        int i300 = ((i216 ^ i242) ^ ((i222 ^ (i38 | (i248 ^ m340Var.J0))) & i233)) ^ m340Var.S;
        m340Var.S = i300;
        int i301 = ~i79;
        int i302 = (~i300) & i79;
        int i303 = i302 & i202;
        int i304 = (i302 ^ i303) & i157;
        int i305 = i300 & i301;
        int i306 = (i305 ^ i303) & i157;
        int i307 = i300 ^ i79;
        int i308 = i300 & i79;
        m340Var.g2 = i308;
        int i309 = (~i308) & i79;
        int i310 = i309 ^ i201;
        int i311 = (i305 ^ (i198 | i309)) ^ i78;
        int i312 = i309 ^ i199;
        int i313 = i308 ^ i203;
        int i314 = i308 & i202 & i157;
        int i315 = i198 | i308;
        int i316 = i79 | i300;
        int i317 = i316 & i202;
        int i318 = i198 | i316;
        int i319 = (i308 ^ i317) & i157;
        int i320 = i316 & i301;
        m340Var.J0 = i320;
        int i321 = i320 ^ (i307 & i202);
        int i322 = i321 ^ i204;
        int i323 = i78 & (~i321);
        int i324 = i308 ^ (i198 | i320);
        m340Var.h1 = i324;
        int i325 = i78 | (i320 ^ i317);
        int i326 = (i88 ^ ((m340Var.r0 ^ (m340Var.A0 & i83)) | i86)) ^ m340Var.b;
        m340Var.b = i326;
        int i327 = i29 & i326;
        int i328 = (i28 | ((~i327) & i29)) & i33;
        int i329 = (~(i327 ^ i32)) & i33;
        int i330 = m340Var.l0;
        int i331 = i330 | (i329 ^ i299);
        int i332 = i327 ^ (i327 & i30);
        int i333 = i33 & i332;
        int i334 = (~i332) & i33;
        int i335 = i326 ^ i29;
        int i336 = i28 | i335;
        int i337 = i335 ^ i31;
        int i338 = i35 | (i337 ^ ((~(i335 ^ i336)) & i33));
        int i339 = i335 ^ (i335 & i30);
        m340Var.A0 = i330 | (i338 ^ (i339 ^ i328));
        int i340 = i33 & i337;
        int i341 = ~i33;
        int i342 = ~i29;
        int i343 = (i326 & i342) ^ i28;
        int i344 = i28 | i326;
        int i345 = i326 | i29;
        m340Var.Z0 = (i343 ^ (i33 & i345)) ^ (((i326 ^ i336) ^ (i33 & (~i344))) & i36);
        int i346 = i307 ^ i318;
        int i347 = i312 ^ i306;
        int i348 = i320 ^ i306;
        int i349 = i330 & ((i339 ^ i333) ^ (i35 | ((i345 & i342) ^ i340)));
        int i350 = (m340Var.T0 ^ (m340Var.n0 | i326)) ^ m340Var.i0;
        m340Var.i0 = i350;
        m340Var.n0 = i247 | i350;
        int i351 = ~i322;
        int i352 = (~i151) & i350;
        m340Var.e1 = i352;
        m340Var.x0 = i352 | i151;
        int i353 = ~i200;
        int i354 = (i348 ^ ((~i315) & i350)) | i148;
        m340Var.h2 = i151 | i350;
        int i355 = (((i304 ^ (i350 & i310)) | i148) ^ (i311 ^ (i350 & (i309 ^ i314)))) ^ i42;
        m340Var.d = i355;
        int i356 = (((i312 ^ i323) ^ ((~(i346 ^ i319)) & i350)) ^ i354) ^ i29;
        m340Var.l1 = i356;
        m340Var.h0 = i350 & i151;
        int i357 = (~i350) & i151;
        m340Var.w1 = i357;
        int i358 = ~i357;
        m340Var.t0 = i247 & i358;
        m340Var.O0 = i358 & i151;
        int i359 = (((((i316 ^ i318) ^ i78) ^ (i350 & ((i305 ^ i318) ^ i80))) | i148) ^ ((i324 ^ (i312 & i157)) ^ (i353 & i350))) ^ i178;
        m340Var.x = i359;
        int i360 = (((~i148) & ((i313 ^ i325) ^ (i350 & (i313 ^ i204)))) ^ (i347 ^ (i350 & i351))) ^ i111;
        m340Var.f = i360;
        m340Var.e2 = i151 ^ i350;
        int i361 = ((m340Var.x1 | i326) ^ m340Var.C0) ^ m340Var.k;
        m340Var.k = i361;
        int i362 = i326 & i30;
        int i363 = (i29 ^ i362) ^ i334;
        int i364 = i326 ^ i344;
        m340Var.C0 = i35 | (i336 ^ (i33 & (~i364)));
        int i365 = i239 ^ (i249 & i277);
        int i366 = i343 ^ (i337 & i341);
        int i367 = i295 ^ i294;
        int i368 = (i249 & i239) ^ i291;
        int i369 = (i254 ^ i284) ^ i282;
        int i370 = (i274 ^ ((i254 ^ i280) & i260)) ^ i252;
        int i371 = (i257 ^ i275) ^ i268;
        int i372 = ((i254 ^ i102) ^ i269) ^ i261;
        int i373 = ((i102 | i249) ^ (i267 & i260)) ^ i266;
        int i374 = (i263 ^ ((i259 & i255) & i260)) ^ i264;
        int i375 = (m340Var.W1 ^ (m340Var.H1 | i326)) ^ m340Var.i;
        m340Var.i = i375;
        int i376 = i149 & (i288 ^ (i375 & (i253 ^ i258)));
        int i377 = (i368 ^ (i375 & i273)) | i149;
        int i378 = i149 | (i191 ^ (i375 & i295));
        int i379 = ~i149;
        int i380 = (((i271 ^ i290) ^ (i375 & i367)) ^ i378) ^ i39;
        m340Var.P = i380;
        int i381 = (i270 ^ i296) ^ ((~(i249 ^ i293)) & i375);
        int i382 = (i377 ^ i381) ^ i233;
        m340Var.B = i382;
        int i383 = ~i382;
        int i384 = i360 & i383;
        m340Var.b2 = i360 ^ i384;
        m340Var.M1 = i382 | i360;
        m340Var.y0 = i360 ^ i382;
        m340Var.f2 = i384;
        int i385 = (i381 ^ i376) ^ i166;
        m340Var.F = i385;
        int i386 = (((i270 ^ i298) ^ (i375 & i189)) ^ (((i365 ^ i287) ^ (i375 & (i276 ^ i297))) & i379)) ^ i118;
        m340Var.G0 = i386;
        int i387 = i360 | i386;
        int i388 = ~i386;
        int i389 = i360 & i388;
        int i390 = (m340Var.P1 ^ (m340Var.m0 & (~i326))) ^ m340Var.g0;
        m340Var.g0 = i390;
        int i391 = i246 & i390;
        int i392 = i144 ^ i390;
        int i393 = i246 & i392;
        int i394 = ~i390;
        int i395 = i144 & i394;
        int i396 = i144 | i390;
        int i397 = i390 & i145;
        int i398 = ~i397;
        int i399 = i194 & i398;
        int i400 = ((i366 ^ (i35 | (i362 & i341))) ^ i331) ^ m340Var.O;
        m340Var.O = i400;
        int i401 = (i369 ^ ((~(i281 ^ i285)) & i400)) ^ i163;
        m340Var.p = i401;
        m340Var.K1 = i401 & (~i359);
        m340Var.D1 = i401 & i359;
        int i402 = (i370 ^ ((~i374) & i400)) ^ i326;
        m340Var.L0 = i402;
        m340Var.c2 = i402 & i356;
        int i403 = (((~i371) & i400) ^ i286) ^ i89;
        m340Var.L = i403;
        int i404 = ~i360;
        int i405 = i360 | i403;
        int i406 = (i372 ^ (i400 & i373)) ^ i207;
        m340Var.t = i406;
        int i407 = i390 & i398;
        m340Var.P0 = i406 & i383;
        m340Var.d2 = i382 | i406;
        int i408 = i363 ^ (i35 | (i364 ^ (i33 & i362)));
        m340Var.m1 = i408;
        int i409 = (i408 ^ i349) ^ i25;
        m340Var.A = i409;
        int i410 = i246 & (~i396) & i409;
        int i411 = i246 | (i409 & i394);
        int i412 = i396 ^ i409;
        int i413 = i246 & (i390 ^ (i409 & i144));
        int i414 = i398 & i409;
        int i415 = i395 ^ i414;
        int i416 = (i390 | i395) & i409;
        int i417 = i101 | i102 | i409;
        int i418 = i409 & i145;
        int i419 = i392 ^ i418;
        int i420 = ~i246;
        int i421 = i390 ^ ((~i407) & i409);
        int i422 = i409 & i102;
        m340Var.Q0 = i422;
        int i423 = i106 ^ (i422 & i145);
        int i424 = ~i69;
        int i425 = i422 & i104;
        int i426 = i69 | (i422 ^ ((i422 ^ i101) | i144));
        int i427 = (i415 ^ ((i397 ^ i414) & i420)) ^ i399;
        int i428 = i102 ^ i409;
        m340Var.T0 = i428;
        int i429 = i428 ^ i417;
        int i430 = i69 | (i144 & i429);
        int i431 = i144 & (~i429);
        int i432 = i101 | i428;
        int i433 = i361 & (((i409 ^ i417) ^ (i432 | i144)) ^ i426);
        int i434 = i432 & i145;
        int i435 = i409 & i255;
        m340Var.S0 = (i435 ^ i146) & i424;
        int i436 = i435 ^ i101;
        m340Var.W1 = i436;
        int i437 = i144 & (~(i422 ^ (i101 | ((~i435) & i409))));
        int i438 = i246 & (~(i397 ^ (i409 & i397)));
        int i439 = i390 ^ i418;
        int i440 = i194 & (~(i439 ^ (i419 & i420)));
        int i441 = i194 & (i421 ^ (i246 & (~i439)));
        int i442 = ((~i392) & i409) ^ i392;
        int i443 = i152 | ((i407 ^ (i246 & i415)) ^ (i194 & (~(i442 ^ i393))));
        int i444 = i246 & (~i442);
        int i445 = (((i439 ^ (i246 | (((~i395) & i409) ^ i392))) ^ i441) ^ i443) ^ i24;
        m340Var.h = i445;
        int i446 = (i412 ^ i438) ^ (i194 & ((i144 ^ i416) ^ i391));
        m340Var.G1 = i445 & (i385 | i401);
        int i447 = i407 ^ i418;
        int i448 = i246 & (~i447);
        int i449 = i392 ^ (i409 & i390);
        int i450 = (((i449 ^ i411) ^ i440) ^ (i152 | (i413 ^ (i194 & (i144 ^ (i246 & i449)))))) ^ i108;
        m340Var.v = i450;
        int i451 = (~i450) & i403;
        int i452 = (~i451) & i403;
        m340Var.d1 = i450 ^ ((i451 ^ i405) & i388);
        int i453 = i360 | i451;
        int i454 = i386 | (i403 ^ i453);
        int i455 = i451 & i404;
        int i456 = (~i403) & i450;
        int i457 = i360 | i456;
        int i458 = i403 | i456;
        m340Var.H0 = (i450 ^ (i458 & i404)) ^ (i386 | (i458 ^ i457));
        m340Var.g1 = (i451 ^ (i456 & i404)) ^ i389;
        int i459 = (i403 | i450) ^ (i403 & i404);
        m340Var.j1 = (i386 & (~i459)) ^ i450;
        m340Var.v0 = i459 ^ i454;
        int i460 = (i450 ^ i360) | i386;
        m340Var.P1 = i455 ^ i460;
        m340Var.R0 = i460 ^ (i452 ^ i457);
        m340Var.q1 = ((i450 ^ i403) ^ i453) ^ i387;
        int i461 = ((((i194 & (i416 ^ i444)) ^ (i410 ^ i412)) & i158) ^ i427) ^ i38;
        m340Var.f0 = i461;
        int i462 = (~i380) & i461;
        m340Var.u0 = i462;
        m340Var.B0 = i462;
        int i463 = i461 & i380;
        m340Var.B1 = i463;
        m340Var.U1 = i463;
        m340Var.n = i461 & i355;
        m340Var.x1 = i355 & (i461 ^ i380);
        m340Var.y1 = i463;
        m340Var.V = (i446 ^ (((i194 & (~((i395 ^ i416) ^ (i246 & i419)))) ^ (i447 ^ i448)) & i158)) ^ m340Var.V;
        int i464 = (~i409) & i102;
        m340Var.k1 = i464;
        int i465 = (i409 | i464) & i104;
        int i466 = i102 ^ i465;
        m340Var.J1 = i466;
        int i467 = (((i466 ^ i434) ^ i430) ^ i433) ^ i28;
        m340Var.E1 = i467;
        int i468 = i428 ^ i437;
        int i469 = i356 | i467;
        m340Var.H1 = i469;
        int i470 = (~i356) & i467;
        m340Var.I0 = i470;
        m340Var.i2 = i469;
        m340Var.V1 = i470;
        m340Var.r0 = i466 ^ i431;
        m340Var.m0 = i361 & (~(i425 ^ (i465 & i145)));
        int i471 = i101 | i464;
        int i472 = i102 ^ i471;
        m340Var.L1 = (i69 | (i101 ^ ((i464 ^ i105) | i144))) ^ (i428 ^ (i472 & i145));
        int i473 = ((i361 & (~((i106 ^ (i144 & (i464 ^ (i464 & i104)))) ^ (i423 & i424)))) ^ (i468 ^ ((i436 ^ (i144 & i472)) & i424))) ^ i164;
        m340Var.N = i473;
        int i474 = (~i385) & i473;
        m340Var.t1 = i474;
        m340Var.N0 = i385 ^ i473;
        m340Var.v1 = i474;
        int i475 = i473 & i385;
        m340Var.o1 = i475;
        m340Var.W = i475;
        m340Var.p0 = i428 ^ i471;
    }

    @Override // defpackage.ket
    public void g() {
        ((Function1) this.c).invoke(csz.a);
    }

    @Override // defpackage.spi
    public /* synthetic */ void h(Object obj) {
        ((v8j) obj).onLocationAvailability((LocationAvailability) this.c);
    }

    @Override // defpackage.gc6
    public prj i(zz9 zz9Var) {
        zz9Var.getClass();
        return gsv.m;
    }

    @Override // defpackage.gc6
    public ygz j() {
        return (TrackingSaveTrailSelectionListFragment) this.c;
    }

    @Override // defpackage.uj50
    public void k(cz40 cz40Var) {
        switch (this.b) {
            case 23:
                w450 w450Var = (w450) cz40Var;
                synchronized (((rj50) this.c)) {
                    ((rj50) this.c).k = w450Var;
                    w450Var.a();
                    break;
                }
                return;
            default:
                b950 b950Var = (b950) cz40Var;
                synchronized (((cp50) this.c)) {
                    try {
                        ((cp50) this.c).k = b950Var;
                        if (((Boolean) qb40.d.c.a(xa40.x3)).booleanValue()) {
                            b950Var.s.a = ((cp50) this.c).f;
                        }
                        ((cp50) this.c).k.a();
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return;
        }
    }

    @Override // defpackage.wd50
    public lpi l(zzbud zzbudVar) {
        return ((ce50) ((pl60) ((xd50) this.c).e).g()).e4(zzbudVar.i);
    }

    @Override // defpackage.ket
    public void m(po poVar) {
        ((Function1) this.c).invoke(new dsz(poVar));
    }

    public void n() {
        ((hn30) this.c).n.o.post(new vd(this, (byte) 26));
    }

    @Override // defpackage.c660
    public void s(Throwable th) {
        switch (this.b) {
            case 18:
                zvz.T("Failed to load media data due to video view load failure.");
                ((sp40) this.c).b(th);
                break;
            default:
                zvz.T("Failed to get offline buffered ping database: ".concat(String.valueOf(th.getMessage())));
                break;
        }
    }

    @Override // defpackage.zsk
    public void t(uc50 uc50Var) {
        try {
            ((uj40) this.c).l(uc50Var.o());
        } catch (RemoteException e) {
            zvz.U("", e);
        }
    }

    public /* synthetic */ gfz(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    public gfz() {
        this.b = (byte) 12;
        this.c = new WeakHashMap();
    }

    public /* synthetic */ gfz(byte b) {
        this.b = b;
    }

    public gfz(ic50 ic50Var, LocationAvailability locationAvailability) {
        this.b = (byte) 19;
        this.c = locationAvailability;
    }

    public gfz(InputStream inputStream) {
        this.b = (byte) 2;
        this.c = new yi4(inputStream, Charsets.UTF_8);
    }

    @Override // defpackage.spi
    public void q() {
    }

    @Override // defpackage.f560, defpackage.c060
    /* JADX INFO: renamed from: b */
    public lpi mo550b() {
        r340 r340Var = (r340) this.c;
        return (lpi) r340Var.b4(r340Var.d, null, jo.BANNER.name(), null, null, 0, null, new Bundle(), null).b.g();
    }

    @Override // defpackage.uj50
    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public void mo424b() {
        switch (this.b) {
            case 23:
                synchronized (((rj50) this.c)) {
                    ((rj50) this.c).k = null;
                    break;
                }
                return;
            default:
                synchronized (((cp50) this.c)) {
                    ((cp50) this.c).k = null;
                    break;
                }
                return;
        }
    }
}

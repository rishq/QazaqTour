package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.database.sqlite.SQLiteDatabase;
import android.provider.Settings;
import android.util.SparseArray;
import com.google.android.gms.internal.ads.zzgwz;
import java.io.BufferedInputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class lp3 implements tu3, dio, or50, u350 {
    public static final s5d g = new s5d();
    public static final Object h = new Object();
    public boolean b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public lp3(Context context, int i, zv50 zv50Var, boolean z) {
        this.b = false;
        this.c = context;
        this.e = Integer.toString(i - 1);
        this.d = context.getSharedPreferences("pcvmspf", 0);
        this.f = zv50Var;
        this.b = z;
    }

    public static lp3 B(au50 au50Var, du50 du50Var, eu50 eu50Var, eu50 eu50Var2, boolean z) {
        if (au50Var == null) {
            k530.l("CreativeType is null");
            return null;
        }
        if (du50Var == null) {
            k530.l("ImpressionType is null");
            return null;
        }
        if (eu50Var == null) {
            k530.l("Impression owner is null");
            return null;
        }
        if (eu50Var == eu50.NONE) {
            k530.l("Impression owner is none");
            return null;
        }
        if (au50Var == au50.DEFINED_BY_JAVASCRIPT && eu50Var == eu50.NATIVE) {
            k530.l("ImpressionType/CreativeType can only be defined as DEFINED_BY_JAVASCRIPT if Impression Owner is JavaScript");
            return null;
        }
        if (du50Var == du50.DEFINED_BY_JAVASCRIPT && eu50Var == eu50.NATIVE) {
            k530.l("ImpressionType/CreativeType can only be defined as DEFINED_BY_JAVASCRIPT if Impression Owner is JavaScript");
            return null;
        }
        lp3 lp3Var = new lp3();
        lp3Var.e = au50Var;
        lp3Var.f = du50Var;
        lp3Var.c = eu50Var;
        if (eu50Var2 == null) {
            lp3Var.d = eu50.NONE;
        } else {
            lp3Var.d = eu50Var2;
        }
        lp3Var.b = z;
        return lp3Var;
    }

    public static String I(e540 e540Var) {
        f540 f540VarC = k540.C();
        String strH = e540Var.A().H();
        f540VarC.d();
        k540.M((k540) f540VarC.c, strH);
        String strG = e540Var.A().G();
        f540VarC.d();
        k540.I((k540) f540VarC.c, strG);
        long jZ = e540Var.A().z();
        f540VarC.d();
        k540.J((k540) f540VarC.c, jZ);
        long jB = e540Var.A().B();
        f540VarC.d();
        k540.L((k540) f540VarC.c, jB);
        long jA = e540Var.A().A();
        f540VarC.d();
        k540.K((k540) f540VarC.c, jA);
        return eo1.j(((k540) f540VarC.c()).c());
    }

    public static int m(su3 su3Var, int i) {
        int iHashCode = su3Var.b.hashCode() + (su3Var.a * 31);
        xl8 xl8Var = su3Var.e;
        if (i < 2) {
            long jA = wg6.a(xl8Var);
            return (iHashCode * 31) + ((int) (jA ^ (jA >>> 32)));
        }
        return xl8Var.hashCode() + (iHashCode * 31);
    }

    public static su3 q(int i, DataInputStream dataInputStream) throws IOException {
        xl8 xl8VarC;
        int i2 = dataInputStream.readInt();
        String utf = dataInputStream.readUTF();
        if (i < 2) {
            long j = dataInputStream.readLong();
            zk60 zk60Var = new zk60((byte) 17);
            zk60Var.d(Long.valueOf(j), "exo_len");
            xl8VarC = xl8.c.b(zk60Var);
        } else {
            xl8VarC = k3l.C(dataInputStream);
        }
        return new su3(i2, utf, xl8VarC);
    }

    public void A(int i, int i2) {
        if (i < 0.0f) {
            jmg.a("Index should be non-negative");
        }
        ((hqw) this.c).h(i);
        ((ozh) this.f).c(i);
        ((hqw) this.d).h(i2);
    }

    public boolean C(e540 e540Var) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (h) {
            try {
                if (!jw50.p(new File(G(e540Var.A().H()), "pcbc"), e540Var.B().d())) {
                    L(4020, jCurrentTimeMillis);
                    return false;
                }
                String strI = I(e540Var);
                SharedPreferences.Editor editorEdit = ((SharedPreferences) this.d).edit();
                editorEdit.putString("LATMTD".concat(String.valueOf((String) this.e)), strI);
                boolean zCommit = editorEdit.commit();
                if (zCommit) {
                    L(5015, jCurrentTimeMillis);
                } else {
                    L(4021, jCurrentTimeMillis);
                }
                return zCommit;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public int D() {
        return ((cn40) this.d).b;
    }

    public boolean E(e540 e540Var, ypu ypuVar) {
        boolean zA1;
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (h) {
            try {
                k540 k540VarN = N(1);
                String strH = e540Var.A().H();
                if (k540VarN != null && k540VarN.H().equals(strH)) {
                    L(4014, jCurrentTimeMillis);
                    return false;
                }
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                File fileG = G(strH);
                if (fileG.exists()) {
                    ((zv50) this.f).g(4023, jCurrentTimeMillis2, "d:" + (true != fileG.isDirectory() ? "0" : "1") + ",f:" + (true != fileG.isFile() ? "0" : "1"));
                    L(4015, jCurrentTimeMillis2);
                } else if (!fileG.mkdirs()) {
                    ((zv50) this.f).g(4024, jCurrentTimeMillis2, "cw:".concat(true != fileG.canWrite() ? "0" : "1"));
                    L(4015, jCurrentTimeMillis2);
                    return false;
                }
                File fileG2 = G(strH);
                File file = new File(fileG2, "pcam.jar");
                File file2 = new File(fileG2, "pcbc");
                if (!jw50.p(file, e540Var.C().d())) {
                    L(4016, jCurrentTimeMillis);
                    return false;
                }
                if (!jw50.p(file2, e540Var.B().d())) {
                    L(4017, jCurrentTimeMillis);
                    return false;
                }
                try {
                    zA1 = gjk.a1(file);
                } catch (GeneralSecurityException unused) {
                    zA1 = false;
                }
                if (zA1) {
                    String strI = I(e540Var);
                    long jCurrentTimeMillis3 = System.currentTimeMillis();
                    String string = ((SharedPreferences) this.d).getString("LATMTD".concat(String.valueOf((String) this.e)), null);
                    SharedPreferences.Editor editorEdit = ((SharedPreferences) this.d).edit();
                    editorEdit.putString("LATMTD".concat(String.valueOf((String) this.e)), strI);
                    if (string != null) {
                        editorEdit.putString("FBAMTD".concat(String.valueOf((String) this.e)), string);
                    }
                    if (editorEdit.commit()) {
                        HashSet hashSet = new HashSet();
                        k540 k540VarN2 = N(1);
                        if (k540VarN2 != null) {
                            hashSet.add(k540VarN2.H());
                        }
                        k540 k540VarN3 = N(2);
                        if (k540VarN3 != null) {
                            hashSet.add(k540VarN3.H());
                        }
                        for (File file3 : new File(((Context) this.c).getDir("pccache", 0), (String) this.e).listFiles()) {
                            if (!hashSet.contains(file3.getName())) {
                                jw50.o(file3);
                            }
                        }
                        L(5014, jCurrentTimeMillis);
                        return true;
                    }
                    L(4019, jCurrentTimeMillis3);
                } else {
                    L(4018, jCurrentTimeMillis);
                    jw50.o(fileG2);
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public db3 F() {
        ccr ccrVar;
        if (((tl40) this.e).isEmpty()) {
            return cw40.i;
        }
        ab3 ab3Var = (ab3) ((tl40) this.e).get(0);
        for (int i = 1; i < ((tl40) this.e).size(); i++) {
            ab3 ab3Var2 = (ab3) ((tl40) this.e).get(i);
            if (!ab3Var2.a.d.equals(ab3Var.a.d) && !ab3Var2.a.d.equals("play_pass_subs")) {
                return cw40.a(5, "All products should have same ProductType.");
            }
        }
        gcr gcrVar = ab3Var.a;
        String strD = gcrVar.d();
        HashMap map = new HashMap();
        HashSet<String> hashSet = new HashSet();
        tl40 tl40Var = (tl40) this.e;
        int size = tl40Var.size();
        for (int i2 = 0; i2 < size; i2++) {
            ab3 ab3Var3 = (ab3) tl40Var.get(i2);
            gcr gcrVar2 = ab3Var3.a;
            String str = gcrVar2.c;
            if (gcrVar2.j != null && ab3Var3.b == null) {
                return cw40.a(5, "offerToken is required for constructing ProductDetailsParams for subscriptions. Missing value for product id: " + str);
            }
            boolean zContainsKey = map.containsKey(str);
            String str2 = gcrVar2.c;
            if (zContainsKey) {
                return cw40.a(5, "ProductId can not be duplicated. Invalid product id: " + str2 + ".");
            }
            map.put(str2, ab3Var3);
            if (!gcrVar.d.equals("play_pass_subs") && !gcrVar2.d.equals("play_pass_subs") && !strD.equals(gcrVar2.d())) {
                return cw40.a(5, "All products must have the same package name.");
            }
        }
        for (String str3 : hashSet) {
            if (map.containsKey(str3)) {
                return cw40.a(5, "OldProductId must not be one of the products to be purchased. Invalid old product id: " + str3 + ".");
            }
        }
        ArrayList arrayList = gcrVar.k;
        String str4 = ab3Var.b;
        if (str4 != null && arrayList != null) {
            Iterator it = arrayList.iterator();
            do {
                if (!it.hasNext()) {
                    ccrVar = null;
                    break;
                }
                ccrVar = (ccr) it.next();
            } while (!str4.equals(ccrVar.a));
            if (ccrVar != null && ccrVar.d != null) {
                return cw40.a(5, "Both autoPayDetails and autoPayBalanceThreshold is required for constructing ProductDetailsParams for autopay.");
            }
        }
        return cw40.i;
    }

    public File G(String str) {
        return new File(new File(((Context) this.c).getDir("pccache", 0), (String) this.e), str);
    }

    public String H() {
        return (String) this.c;
    }

    public String J() {
        return (String) ((cn40) this.d).c;
    }

    public String K() {
        ((cn40) this.d).getClass();
        return null;
    }

    public void L(int i, long j) {
        ((zv50) this.f).e(i, j);
    }

    public ArrayList M() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll((ArrayList) this.f);
        return arrayList;
    }

    public k540 N(int i) {
        jh60 jh60VarB;
        SharedPreferences sharedPreferences = (SharedPreferences) this.d;
        String str = (String) this.e;
        String string = i == 1 ? sharedPreferences.getString("LATMTD".concat(String.valueOf(str)), null) : sharedPreferences.getString("FBAMTD".concat(String.valueOf(str)), null);
        if (string != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            try {
                byte[] bArrI = eo1.I(string);
                xg60 xg60VarA = bh60.A(bArrI, 0, bArrI.length);
                if (this.b) {
                    jh60 jh60Var = jh60.b;
                    si60 si60Var = si60.c;
                    jh60VarB = jh60.c;
                } else {
                    jh60VarB = jh60.b();
                }
                return k540.F(xg60VarA, jh60VarB);
            } catch (zzgwz unused) {
            } catch (NullPointerException unused2) {
                L(2029, jCurrentTimeMillis);
            } catch (RuntimeException unused3) {
                L(2032, jCurrentTimeMillis);
            }
        }
        return null;
    }

    public tl40 O() {
        return (tl40) this.e;
    }

    public boolean P() {
        if (((String) this.c) != null) {
            return true;
        }
        cn40 cn40Var = (cn40) this.d;
        cn40Var.getClass();
        if (cn40Var.b != 0 || this.b) {
            return true;
        }
        tl40 tl40Var = (tl40) this.e;
        if (tl40Var != null) {
            int size = tl40Var.size();
            for (int i = 0; i < size; i++) {
            }
        }
        return false;
    }

    @Override // defpackage.dio
    public List R3() {
        return CollectionsKt.M0((Iterable) ((e6x) this.d).getValue());
    }

    @Override // defpackage.or50
    public Object a(Object obj) {
        long j;
        long j2;
        int i;
        gj gjVar = (gj) this.c;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        if (((mp60) ((ve50) gjVar.c).a).k()) {
            return null;
        }
        u840 u840Var = (u840) this.f;
        p840 p840Var = (p840) this.e;
        ArrayList arrayList = (ArrayList) this.d;
        boolean z = this.b;
        ve50 ve50Var = (ve50) gjVar.c;
        SparseArray sparseArray = ve50.h;
        r840 r840VarO = s840.O();
        r840VarO.d();
        ((s840) r840VarO.c).z(arrayList);
        ia40 ia40Var = Settings.Global.getInt(ve50Var.c.getContentResolver(), "airplane_mode_on", 0) != 0 ? ia40.ENUM_TRUE : ia40.ENUM_FALSE;
        r840VarO.d();
        ((s840) r840VarO.c).A(ia40Var);
        o570 o570Var = g470.A.e;
        ia40 ia40Var2 = (m170.b(ve50Var.c, "android.permission.ACCESS_NETWORK_STATE") && ve50Var.e.isDataEnabled()) ? ia40.ENUM_TRUE : ia40.ENUM_FALSE;
        r840VarO.d();
        ((s840) r840VarO.c).B(ia40Var2);
        te50 te50Var = ve50Var.f;
        synchronized (te50Var.h) {
            j = te50Var.c;
        }
        r840VarO.d();
        ((s840) r840VarO.c).H(j);
        te50 te50Var2 = ve50Var.f;
        synchronized (te50Var2) {
            try {
                synchronized (te50Var2.j) {
                    try {
                        j2 = te50Var2.e;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        r840VarO.d();
        ((s840) r840VarO.c).G(j2);
        te50 te50Var3 = ve50Var.f;
        synchronized (te50Var3.g) {
            i = te50Var3.b;
        }
        r840VarO.d();
        ((s840) r840VarO.c).C(i);
        r840VarO.d();
        ((s840) r840VarO.c).D(u840Var);
        r840VarO.d();
        ((s840) r840VarO.c).E(p840Var);
        ia40 ia40Var3 = ve50Var.g;
        r840VarO.d();
        ((s840) r840VarO.c).F(ia40Var3);
        ia40 ia40Var4 = z ? ia40.ENUM_TRUE : ia40.ENUM_FALSE;
        r840VarO.d();
        ((s840) r840VarO.c).I(ia40Var4);
        long jB = ve50Var.f.b();
        r840VarO.d();
        ((s840) r840VarO.c).K(jB);
        long jCurrentTimeMillis = System.currentTimeMillis();
        r840VarO.d();
        ((s840) r840VarO.c).J(jCurrentTimeMillis);
        ia40 ia40Var5 = Settings.Global.getInt(ve50Var.c.getContentResolver(), "wifi_on", 0) != 0 ? ia40.ENUM_TRUE : ia40.ENUM_FALSE;
        r840VarO.d();
        ((s840) r840VarO.c).L(ia40Var5);
        byte[] bArrC = ((s840) r840VarO.c()).c();
        sQLiteDatabase.execSQL("UPDATE offline_signal_statistics SET value = value+1 WHERE statistic_name = 'completed_requests'");
        if (!z) {
            sQLiteDatabase.execSQL("UPDATE offline_signal_statistics SET value = value+1 WHERE statistic_name = 'failed_requests'");
        }
        ze50.b(sQLiteDatabase, ((ve50) gjVar.c).f.b(), bArrC);
        return null;
    }

    @Override // defpackage.tu3
    public void b(su3 su3Var) {
        this.b = true;
    }

    @Override // defpackage.tu3
    public boolean c() {
        tb60 tb60Var = (tb60) this.e;
        return ((File) tb60Var.c).exists() || ((File) tb60Var.d).exists();
    }

    @Override // defpackage.tu3
    public void d(HashMap map) throws Throwable {
        if (this.b) {
            f(map);
        }
    }

    @Override // defpackage.tu3
    public void delete() {
        tb60 tb60Var = (tb60) this.e;
        ((File) tb60Var.c).delete();
        ((File) tb60Var.d).delete();
    }

    @Override // defpackage.tu3
    public void f(HashMap map) throws Throwable {
        tb60 tb60Var = (tb60) this.e;
        DataOutputStream dataOutputStream = null;
        try {
            y82 y82VarM = tb60Var.M();
            pdt pdtVar = (pdt) this.f;
            if (pdtVar == null) {
                this.f = new pdt(y82VarM);
            } else {
                pdtVar.a(y82VarM);
            }
            DataOutputStream dataOutputStream2 = new DataOutputStream((pdt) this.f);
            try {
                dataOutputStream2.writeInt(2);
                dataOutputStream2.writeInt(0);
                dataOutputStream2.writeInt(map.size());
                int iM = 0;
                for (su3 su3Var : map.values()) {
                    dataOutputStream2.writeInt(su3Var.a);
                    dataOutputStream2.writeUTF(su3Var.b);
                    k3l.O(su3Var.e, dataOutputStream2);
                    iM += m(su3Var, 2);
                }
                dataOutputStream2.writeInt(iM);
                dataOutputStream2.close();
                ((File) tb60Var.d).delete();
                String str = va20.a;
                this.b = false;
            } catch (Throwable th) {
                th = th;
                dataOutputStream = dataOutputStream2;
                va20.h(dataOutputStream);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Override // defpackage.tu3
    public void g(su3 su3Var, boolean z) {
        this.b = true;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0058  */
    @Override // defpackage.tu3
    public void h(HashMap map, SparseArray sparseArray) throws Throwable {
        DataInputStream dataInputStream;
        ln1.F(!this.b);
        Cipher cipher = (Cipher) this.c;
        tb60 tb60Var = (tb60) this.e;
        File file = (File) tb60Var.c;
        File file2 = (File) tb60Var.c;
        File file3 = (File) tb60Var.d;
        if (file.exists() || file3.exists()) {
            DataInputStream dataInputStream2 = null;
            try {
                if (file3.exists()) {
                    file2.delete();
                    file3.renameTo(file2);
                }
                BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file2));
                DataInputStream dataInputStream3 = new DataInputStream(bufferedInputStream);
                try {
                    int i = dataInputStream3.readInt();
                    if (i < 0 || i > 2) {
                        va20.h(dataInputStream3);
                    } else {
                        if ((dataInputStream3.readInt() & 1) == 0) {
                            dataInputStream = dataInputStream3;
                        } else if (cipher == null) {
                            va20.h(dataInputStream3);
                        } else {
                            byte[] bArr = new byte[16];
                            dataInputStream3.readFully(bArr);
                            IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr);
                            try {
                                SecretKeySpec secretKeySpec = (SecretKeySpec) this.d;
                                String str = va20.a;
                                cipher.init(2, secretKeySpec, ivParameterSpec);
                                dataInputStream = new DataInputStream(new CipherInputStream(bufferedInputStream, cipher));
                            } catch (InvalidAlgorithmParameterException e) {
                                e = e;
                                throw new IllegalStateException(e);
                            } catch (InvalidKeyException e2) {
                                e = e2;
                                throw new IllegalStateException(e);
                            }
                        }
                        try {
                            int i2 = dataInputStream.readInt();
                            int iM = 0;
                            for (int i3 = 0; i3 < i2; i3++) {
                                su3 su3VarQ = q(i, dataInputStream);
                                String str2 = su3VarQ.b;
                                map.put(str2, su3VarQ);
                                sparseArray.put(su3VarQ.a, str2);
                                iM += m(su3VarQ, i);
                            }
                            int i4 = dataInputStream.readInt();
                            boolean z = dataInputStream.read() == -1;
                            if (i4 == iM && z) {
                                va20.h(dataInputStream);
                                return;
                            }
                            va20.h(dataInputStream);
                        } catch (IOException unused) {
                            dataInputStream2 = dataInputStream;
                            if (dataInputStream2 != null) {
                                va20.h(dataInputStream2);
                            }
                        } catch (Throwable th) {
                            dataInputStream2 = dataInputStream;
                            th = th;
                            if (dataInputStream2 != null) {
                                va20.h(dataInputStream2);
                            }
                            throw th;
                        }
                    }
                } catch (IOException unused2) {
                    dataInputStream2 = dataInputStream3;
                } catch (Throwable th2) {
                    th = th2;
                    dataInputStream2 = dataInputStream3;
                }
            } catch (IOException unused3) {
            } catch (Throwable th3) {
                th = th3;
            }
            map.clear();
            sparseArray.clear();
            file2.delete();
            file3.delete();
        }
    }

    public void i(Activity activity) {
        activity.getClass();
        if (z(activity)) {
            d910 d910Var = (d910) this.c;
            int iHashCode = activity.hashCode();
            String localClassName = activity.getLocalClassName();
            localClassName.getClass();
            long jD = ((cr4) this.e).d();
            d910Var.d(e910.COLD, iHashCode, localClassName, jD, activity.getClass().isAnnotationPresent(f57.class));
            d910Var.c(iHashCode, jD, x8i.CREATE);
        }
    }

    public void j(Activity activity) {
        activity.getClass();
        if (z(activity)) {
            ((d910) this.c).a(activity.hashCode(), ((cr4) this.e).d(), x8i.CREATE);
        }
    }

    public int k() {
        return ((hqw) this.c).g();
    }

    public int l() {
        return ((hqw) this.d).g();
    }

    public void n(mr4 mr4Var) {
        s0o s0oVar = (s0o) this.c;
        this.b = s0oVar.isConnected();
        p();
        uq50.O(new ced(s0oVar.b(0L), new bio((Object) this, (Continuation) null, (byte) 1), (byte) 2), mr4Var);
    }

    public void o(Activity activity) {
        activity.getClass();
        if (z(activity)) {
            int iHashCode = activity.hashCode();
            ((ConcurrentHashMap) this.f).remove(Integer.valueOf(iHashCode));
            ((d910) this.c).b(iHashCode, ((cr4) this.e).d(), gta.e);
            vr9 vr9Var = (vr9) this.d;
            if (vr9Var != null) {
                vr9Var.b(activity);
            }
        }
    }

    public void p() {
        e6x e6xVar = (e6x) this.d;
        boolean z = this.b;
        Set setF = (Set) this.f;
        if (!z) {
            qlo.Companion.getClass();
            setF = nuv.f(setF, qlo.g);
        }
        e6xVar.l(setF);
    }

    public void r(Activity activity) {
        activity.getClass();
        if (z(activity)) {
            d910 d910Var = (d910) this.c;
            int iHashCode = activity.hashCode();
            long jD = ((cr4) this.e).d();
            if (d910Var.d) {
                d910Var.c(iHashCode, jD, x8i.RESUME);
            } else if (d910Var.e(iHashCode) == a910.RESUME) {
                d910Var.b(iHashCode, jD, null);
            } else if (d910Var.e(iHashCode) == a910.MANUAL) {
                d910Var.c(iHashCode, jD, x8i.READY);
            }
        }
    }

    public lp3 s(boolean z) {
        return this.b == z ? this : new lp3((et5) this.c, (String) this.d, z, (y1e) this.e, (ClassLoader) this.f);
    }

    public lp3 t(y1e y1eVar) {
        return ((y1e) this.e) == y1eVar ? this : new lp3((et5) this.c, (String) this.d, this.b, y1eVar, (ClassLoader) this.f);
    }

    public lp3 u(String str) {
        String str2 = (String) this.d;
        return (str2 != str && (str2 == null || str == null || !str2.equals(str))) ? new lp3((et5) this.c, str, this.b, (y1e) this.e, (ClassLoader) this.f) : this;
    }

    public void v(List list) {
        Iterable iterableY;
        list.getClass();
        if (this.b) {
            iterableY = jaa.b;
        } else {
            Set set = (Set) this.f;
            qlo.Companion.getClass();
            iterableY = CollectionsKt.Y(set, qlo.g);
        }
        this.f = nuv.h(CollectionsKt.Q0(list), iterableY);
        p();
    }

    public lp3 w(et5 et5Var) {
        return ((et5) this.c) == et5Var ? this : new lp3(et5Var, (String) this.d, this.b, (y1e) this.e, (ClassLoader) this.f);
    }

    public void x(Activity activity) {
        activity.getClass();
        if (z(activity)) {
            final int iHashCode = activity.hashCode();
            vr9 vr9Var = (vr9) this.d;
            if (vr9Var != null) {
                final byte b = 0;
                final byte b2 = 1;
                vr9Var.a(activity, new Function0(this, iHashCode, b) { // from class: e8i
                    public final /* synthetic */ byte b;
                    public final /* synthetic */ lp3 c;

                    {
                        this.b = b;
                        this.c = this;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        byte b3 = this.b;
                        lp3 lp3Var = this.c;
                        switch (b3) {
                            case 0:
                                Object obj = lp3Var.c;
                                ((cr4) lp3Var.e).d();
                                break;
                            default:
                                Object obj2 = lp3Var.c;
                                ((cr4) lp3Var.e).d();
                                break;
                        }
                        return Unit.a;
                    }
                }, new Function0(this, iHashCode, b2) { // from class: e8i
                    public final /* synthetic */ byte b;
                    public final /* synthetic */ lp3 c;

                    {
                        this.b = b2;
                        this.c = this;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        byte b3 = this.b;
                        lp3 lp3Var = this.c;
                        switch (b3) {
                            case 0:
                                Object obj = lp3Var.c;
                                ((cr4) lp3Var.e).d();
                                break;
                            default:
                                Object obj2 = lp3Var.c;
                                ((cr4) lp3Var.e).d();
                                break;
                        }
                        return Unit.a;
                    }
                });
            }
            ((ConcurrentHashMap) this.f).put(Integer.valueOf(iHashCode), Long.valueOf(((cr4) this.e).d()));
        }
    }

    public void y(Activity activity) {
        cr4 cr4Var = (cr4) this.e;
        d910 d910Var = (d910) this.c;
        activity.getClass();
        if (z(activity)) {
            int iHashCode = activity.hashCode();
            String localClassName = activity.getLocalClassName();
            localClassName.getClass();
            Long l = (Long) ((ConcurrentHashMap) this.f).remove(Integer.valueOf(iHashCode));
            long jLongValue = l != null ? l.longValue() : cr4Var.d();
            d910Var.d(e910.HOT, iHashCode, localClassName, jLongValue, activity.getClass().isAnnotationPresent(f57.class));
            x8i x8iVar = x8i.START;
            d910Var.c(iHashCode, jLongValue, x8iVar);
            d910Var.a(iHashCode, cr4Var.d(), x8iVar);
        }
    }

    public boolean z(Activity activity) {
        return (this.b && !activity.getClass().isAnnotationPresent(z6n.class)) || activity.getClass().isAnnotationPresent(f57.class) || activity.getClass().isAnnotationPresent(g1j.class);
    }

    public /* synthetic */ lp3(Object obj, Object obj2, Object obj3, Object obj4, boolean z) {
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = z;
    }

    public lp3(s0o s0oVar) {
        s0oVar.getClass();
        this.c = s0oVar;
        jaa jaaVar = jaa.b;
        e6x e6xVarO = al6.O(jaaVar);
        this.d = e6xVarO;
        this.e = oo3.s(e6xVarO);
        this.f = jaaVar;
        this.b = true;
    }

    @Override // defpackage.tu3
    public void e(long j) {
    }

    public lp3(et5 et5Var, String str, boolean z, y1e y1eVar, ClassLoader classLoader) {
        this.c = et5Var;
        this.d = str;
        this.b = z;
        this.e = y1eVar;
        this.f = classLoader;
    }

    @Override // defpackage.u350
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void mo566a(Object obj) {
        ((n370) obj).c(0, (z270) ((m370) this.c).a, (r270) this.d, (w270) this.e, (IOException) this.f, this.b);
    }
}

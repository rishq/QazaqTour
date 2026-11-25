package defpackage;

import android.content.ContentProviderClient;
import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import android.os.RemoteException;
import com.google.android.gms.internal.ads.zzgwz;
import com.google.android.gms.internal.measurement.zzgt;
import com.google.android.gms.measurement.AppMeasurementReceiver;
import java.security.GeneralSecurityException;
import java.security.KeyPairGenerator;
import java.security.Provider;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class y060 implements b260, mb60, ra60, ib60, jg60, g750, u350 {
    public final /* synthetic */ byte b;

    public y060(AppMeasurementReceiver appMeasurementReceiver) {
        this.b = (byte) 7;
    }

    public static String d(ContentResolver contentResolver, String str) {
        Uri uri = w960.a;
        ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient = contentResolver.acquireUnstableContentProviderClient(uri);
        try {
            if (contentProviderClientAcquireUnstableContentProviderClient == null) {
                throw new zzgt("Unable to acquire ContentProviderClient");
            }
            try {
                Cursor cursorQuery = contentProviderClientAcquireUnstableContentProviderClient.query(uri, null, null, new String[]{str}, null);
                try {
                    if (cursorQuery == null) {
                        throw new zzgt("ContentProvider query returned null cursor");
                    }
                    if (!cursorQuery.moveToFirst()) {
                        cursorQuery.close();
                        contentProviderClientAcquireUnstableContentProviderClient.release();
                        return null;
                    }
                    String string = cursorQuery.getString(1);
                    cursorQuery.close();
                    contentProviderClientAcquireUnstableContentProviderClient.release();
                    return string;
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
                throw new zzgt("ContentProvider query failed", e);
            }
        } catch (Throwable th3) {
            contentProviderClientAcquireUnstableContentProviderClient.release();
            throw th3;
        }
    }

    public static HashMap e(ContentResolver contentResolver, String[] strArr, s760 s760Var) throws zzgt {
        Uri uri = w960.b;
        ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient = contentResolver.acquireUnstableContentProviderClient(uri);
        if (contentProviderClientAcquireUnstableContentProviderClient == null) {
            throw new zzgt("Unable to acquire ContentProviderClient");
        }
        try {
            try {
                Cursor cursorQuery = contentProviderClientAcquireUnstableContentProviderClient.query(uri, null, null, strArr, null);
                try {
                    if (cursorQuery == null) {
                        throw new zzgt("ContentProvider query returned null cursor");
                    }
                    HashMap map = new HashMap(cursorQuery.getCount(), 1.0f);
                    while (cursorQuery.moveToNext()) {
                        map.put(cursorQuery.getString(0), cursorQuery.getString(1));
                    }
                    if (!cursorQuery.isAfterLast()) {
                        throw new zzgt("Cursor read incomplete (ContentProvider dead?)");
                    }
                    cursorQuery.close();
                    contentProviderClientAcquireUnstableContentProviderClient.release();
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
            } catch (Throwable th3) {
                contentProviderClientAcquireUnstableContentProviderClient.release();
                throw th3;
            }
        } catch (RemoteException e) {
            throw new zzgt("ContentProvider query failed", e);
        }
    }

    @Override // defpackage.g750
    /* JADX INFO: renamed from: a */
    public void mo635a(Object obj) {
        switch (this.b) {
            case 9:
                break;
            case 10:
            default:
                ((ExecutorService) obj).shutdown();
                break;
            case 11:
                break;
        }
    }

    @Override // defpackage.b260
    public Object b() {
        dz60.c.get();
        Boolean bool = (Boolean) fz60.a.a();
        bool.getClass();
        return bool;
    }

    @Override // defpackage.jg60
    public /* bridge */ /* synthetic */ Object c(String str, Provider provider) {
        return provider == null ? KeyPairGenerator.getInstance(str) : KeyPairGenerator.getInstance(str, provider);
    }

    @Override // defpackage.mb60
    public sb60 f(ze50 ze50Var) throws GeneralSecurityException {
        qf60 qf60Var;
        qf60 qf60Var2;
        switch (this.b) {
            case 2:
                h960 h960Var = (h960) ze50Var;
                mf60 mf60VarA = nf60.A();
                pf60 pf60VarB = k960.b(h960Var.a);
                mf60VarA.d();
                nf60.E((nf60) mf60VarA.c, pf60VarB);
                xg60 xg60VarB = ((nf60) mf60VarA.c()).b();
                te60 te60Var = te60.REMOTE;
                y660 y660Var = h960Var.a.a;
                if (y660.g == y660Var) {
                    qf60Var = qf60.TINK;
                } else {
                    if (y660.h != y660Var) {
                        throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(y660Var)));
                    }
                    qf60Var = qf60.RAW;
                }
                return sb60.D("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey", xg60VarB, te60Var, qf60Var, h960Var.b);
            default:
                m960 m960Var = (m960) ze50Var;
                sf60 sf60VarA = tf60.A();
                byte[] bArrB = ((qg60) m960Var.b.b).b();
                xg60 xg60VarA = bh60.A(bArrB, 0, bArrB.length);
                sf60VarA.d();
                ((tf60) sf60VarA.c).zzf = xg60VarA;
                wf60 wf60VarA = xf60.A();
                p960 p960Var = m960Var.a;
                int i = p960Var.b;
                wf60VarA.d();
                ((xf60) wf60VarA.c).zzc = i;
                xf60 xf60Var = (xf60) wf60VarA.c();
                sf60VarA.d();
                tf60.F((tf60) sf60VarA.c, xf60Var);
                xg60 xg60VarB2 = ((tf60) sf60VarA.c()).b();
                te60 te60Var2 = te60.SYMMETRIC;
                c860 c860Var = p960Var.a;
                if (c860Var == c860.i) {
                    qf60Var2 = qf60.TINK;
                } else {
                    if (c860Var != c860.j) {
                        throw new GeneralSecurityException("Unable to serialize variant: ".concat(c860Var.c));
                    }
                    qf60Var2 = qf60.RAW;
                }
                return sb60.D("type.googleapis.com/google.crypto.tink.XAesGcmKey", xg60VarB2, te60Var2, qf60Var2, m960Var.d);
        }
    }

    @Override // defpackage.ib60
    public d760 i(tb60 tb60Var) throws GeneralSecurityException {
        we60 we60Var = (we60) tb60Var.d;
        if (!we60Var.E().equals("type.googleapis.com/google.crypto.tink.AesGcmKey")) {
            k530.l("Wrong type URL in call to AesGcmProtoSerialization.parseParameters: ".concat(String.valueOf(we60Var.E())));
            return null;
        }
        try {
            bh60 bh60VarD = we60Var.D();
            jh60 jh60Var = jh60.b;
            si60 si60Var = si60.c;
            ae60 ae60VarC = ae60.C(bh60VarD, jh60.c);
            if (ae60VarC.A() != 0) {
                vf30.h("Only version 0 parameters are accepted");
                return null;
            }
            gi40 gi40Var = new gi40((byte) 24);
            gi40Var.t(ae60VarC.z());
            gi40Var.l();
            gi40Var.w();
            gi40Var.f = x960.a(we60Var.C());
            return gi40Var.J();
        } catch (zzgwz e) {
            throw new GeneralSecurityException("Parsing AesGcmParameters failed: ", e);
        }
    }

    public /* synthetic */ y060(byte b) {
        this.b = b;
    }

    @Override // defpackage.mb60
    public Object f(ze50 ze50Var) {
        return fg60.a((g860) ze50Var);
    }
}

package defpackage;

import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Pair;
import com.google.android.gms.measurement.internal.zzo;
import java.io.IOException;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class ts60 implements Runnable {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ ts60(ws60 ws60Var, Pair pair, r270 r270Var, w270 w270Var, IOException iOException, boolean z) {
        this.d = ws60Var;
        this.e = pair;
        this.f = r270Var;
        this.g = w270Var;
        this.h = iOException;
        this.c = z;
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:46:0x010a -> B:52:0x0111). Please report as a decompilation issue!!! */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.b) {
            case 0:
                Pair pair = (Pair) this.e;
                ((ow60) ((ws60) this.d).b.i).c(((Integer) pair.first).intValue(), (z270) pair.second, (r270) this.f, (w270) this.g, (IOException) this.h, this.c);
                return;
            case 1:
                zzo zzoVar = (zzo) this.f;
                String str = (String) this.e;
                String str2 = (String) this.d;
                q950 q950Var = (q950) this.g;
                ou60 ou60Var = (ou60) this.h;
                Bundle bundle = new Bundle();
                try {
                    try {
                        j660 j660Var = ou60Var.f;
                        if (j660Var == null) {
                            ou60Var.j().h.c("Failed to get user properties; not connected to service", str2, str);
                            ou60Var.Q1().t2(q950Var, bundle);
                        } else {
                            bundle = qy60.f2(j660Var.u3(str2, str, this.c, zzoVar));
                            ou60Var.m2();
                            ou60Var.Q1().t2(q950Var, bundle);
                        }
                    } catch (Throwable th) {
                        ou60Var.Q1().t2(q950Var, bundle);
                        throw th;
                    }
                } catch (RemoteException e) {
                    ou60Var.j().h.c("Failed to get user properties; remote exception", str2, e);
                    ou60Var.Q1().t2(q950Var, bundle);
                }
                return;
            default:
                synchronized (((AtomicReference) this.d)) {
                    try {
                        try {
                            ou60 ou60Var2 = (ou60) this.h;
                            j660 j660Var2 = ou60Var2.f;
                            if (j660Var2 == null) {
                                ou60Var2.j().h.d("(legacy) Failed to get user properties; not connected to service", null, (String) this.e, (String) this.f);
                                ((AtomicReference) this.d).set(Collections.EMPTY_LIST);
                                ((AtomicReference) this.d).notify();
                                return;
                            } else {
                                if (TextUtils.isEmpty(null)) {
                                    ((AtomicReference) this.d).set(j660Var2.u3((String) this.e, (String) this.f, this.c, (zzo) this.g));
                                } else {
                                    ((AtomicReference) this.d).set(j660Var2.D0(null, (String) this.e, (String) this.f, this.c));
                                }
                                ((ou60) this.h).m2();
                                ((AtomicReference) this.d).notify();
                                return;
                            }
                        } catch (RemoteException e2) {
                            ((ou60) this.h).j().h.d("(legacy) Failed to get user properties; remote exception", null, (String) this.e, e2);
                            ((AtomicReference) this.d).set(Collections.EMPTY_LIST);
                            ((AtomicReference) this.d).notify();
                        }
                    } catch (Throwable th2) {
                        ((AtomicReference) this.d).notify();
                        throw th2;
                    }
                }
                break;
        }
    }

    public ts60(ou60 ou60Var, String str, String str2, zzo zzoVar, boolean z, q950 q950Var) {
        this.d = str;
        this.e = str2;
        this.f = zzoVar;
        this.c = z;
        this.g = q950Var;
        this.h = ou60Var;
    }

    public ts60(ou60 ou60Var, AtomicReference atomicReference, String str, String str2, zzo zzoVar, boolean z) {
        this.d = atomicReference;
        this.e = str;
        this.f = str2;
        this.g = zzoVar;
        this.c = z;
        this.h = ou60Var;
    }
}

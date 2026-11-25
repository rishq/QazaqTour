package defpackage;

import android.text.TextUtils;
import com.google.firebase.installations.FirebaseInstallationsException;
import java.io.IOException;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k3d implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ m3d c;

    public /* synthetic */ k3d(m3d m3dVar, byte b) {
        this.b = b;
        this.c = m3dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ju2 ju2VarX;
        ju2 ju2VarF;
        byte b = this.b;
        m3d m3dVar = this.c;
        switch (b) {
            case 0:
                m3dVar.a();
                return;
            case 1:
                m3dVar.a();
                return;
            default:
                Object obj = m3d.l;
                synchronized (obj) {
                    try {
                        a3d a3dVar = m3dVar.a;
                        a3dVar.a();
                        z930 z930VarF = z930.f(a3dVar.a);
                        try {
                            ju2VarX = m3dVar.c.x();
                            if (z930VarF != null) {
                                z930VarF.u();
                            }
                        } catch (Throwable th) {
                            if (z930VarF != null) {
                                z930VarF.u();
                            }
                            throw th;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                try {
                    k2q k2qVar = ju2VarX.b;
                    k2q k2qVar2 = k2q.REGISTER_ERROR;
                    if (k2qVar == k2qVar2) {
                        ju2VarF = m3dVar.f(ju2VarX);
                    } else {
                        if (k2qVar == k2q.UNREGISTERED) {
                            ju2VarF = m3dVar.f(ju2VarX);
                        } else if (!m3dVar.d.a(ju2VarX)) {
                            return;
                        } else {
                            ju2VarF = m3dVar.b(ju2VarX);
                        }
                    }
                    synchronized (obj) {
                        try {
                            a3d a3dVar2 = m3dVar.a;
                            a3dVar2.a();
                            z930 z930VarF2 = z930.f(a3dVar2.a);
                            try {
                                m3dVar.c.p(ju2VarF);
                                if (z930VarF2 != null) {
                                    z930VarF2.u();
                                }
                            } catch (Throwable th3) {
                                if (z930VarF2 != null) {
                                    z930VarF2.u();
                                }
                                throw th3;
                            }
                        } catch (Throwable th4) {
                            throw th4;
                        }
                    }
                    synchronized (m3dVar) {
                        if (m3dVar.j.size() != 0 && !TextUtils.equals(ju2VarX.a, ju2VarF.a)) {
                            Iterator it = m3dVar.j.iterator();
                            if (it.hasNext()) {
                                fbu.u(it.next());
                                throw null;
                            }
                        }
                    }
                    if (ju2VarF.b == k2q.REGISTERED) {
                        String str = ju2VarF.a;
                        synchronized (m3dVar) {
                            m3dVar.i = str;
                        }
                    }
                    k2q k2qVar3 = ju2VarF.b;
                    if (k2qVar3 == k2qVar2) {
                        m3dVar.g(new FirebaseInstallationsException());
                        return;
                    } else if (k2qVar3 == k2q.NOT_GENERATED || k2qVar3 == k2q.ATTEMPT_MIGRATION) {
                        m3dVar.g(new IOException("Installation ID could not be validated with the Firebase servers (maybe it was deleted). Firebase Installations will need to create a new Installation ID and auth token. Please retry your last request."));
                        return;
                    } else {
                        m3dVar.h(ju2VarF);
                        return;
                    }
                } catch (FirebaseInstallationsException e) {
                    m3dVar.g(e);
                    return;
                }
        }
    }
}

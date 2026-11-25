package defpackage;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.UserManager;
import android.view.View;
import com.qazaqtour.qazaqtour.R;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.LinkedHashSet;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class jiz {
    public static final void a(o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(738125347);
        int i2 = (wceVar.h(o7lVar) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.N());
            q2q q2qVarP = wceVar.P();
            o7l o7lVarF = e78.F(wceVar, o7lVar);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.U()) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            bx9 bx9Var = biw.a;
            jy9 jy9Var = jy9.G;
            l7l l7lVar = l7l.b;
            o7l o7lVarN = jq6.n(1.5f, phw.e(l7lVar, 1.0f), false);
            zfx.b.getClass();
            jy9Var.F(o7lVarN, y29.m, false, wceVar, 0, 4);
            float f = y29.E;
            o7l o7lVarR = phw.r(phw.g(ut3.J0(l7lVar, 0.0f, f, 0.0f, 0.0f, 13), f), 169.0f);
            float f2 = y29.k;
            jy9Var.F(o7lVarR, f2, false, wceVar, 0, 4);
            float f3 = y29.C;
            jy9Var.F(phw.r(phw.g(ut3.J0(l7lVar, 0.0f, f3, 0.0f, 0.0f, 13), f), 144.0f), f2, false, wceVar, 0, 4);
            jy9Var.F(phw.r(phw.g(ut3.J0(l7lVar, 0.0f, f3, 0.0f, 0.0f, 13), f), 198.0f), f2, false, wceVar, 0, 4);
            wceVar.z();
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ivb(o7lVar, i, (byte) 3);
        }
    }

    public static final LinkedHashSet b(byte[] bArr) throws IOException {
        bArr.getClass();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (bArr.length == 0) {
            return linkedHashSet;
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        try {
            try {
                ObjectInputStream objectInputStream = new ObjectInputStream(byteArrayInputStream);
                try {
                    int i = objectInputStream.readInt();
                    for (int i2 = 0; i2 < i; i2++) {
                        Uri uri = Uri.parse(objectInputStream.readUTF());
                        boolean z = objectInputStream.readBoolean();
                        uri.getClass();
                        linkedHashSet.add(new y86(z, uri));
                    }
                    Unit unit = Unit.a;
                    objectInputStream.close();
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        vbh.o(objectInputStream, th);
                        throw th2;
                    }
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
            Unit unit2 = Unit.a;
            byteArrayInputStream.close();
            return linkedHashSet;
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                vbh.o(byteArrayInputStream, th3);
                throw th4;
            }
        }
    }

    public static final l8i c(View view) {
        view.getClass();
        while (view != null) {
            Object tag = view.getTag(R.id.view_tree_lifecycle_owner);
            l8i l8iVar = tag instanceof l8i ? (l8i) tag : null;
            if (l8iVar != null) {
                return l8iVar;
            }
            Object objC0 = gfj.c0(view);
            view = objC0 instanceof View ? (View) objC0 : null;
        }
        return null;
    }

    public static final yy2 d(int i) {
        if (i == 0) {
            return yy2.EXPONENTIAL;
        }
        if (i == 1) {
            return yy2.LINEAR;
        }
        k530.l(d6e.h(i, "Could not convert ", " to BackoffPolicy"));
        return null;
    }

    public static final l0n e(int i) {
        if (i == 0) {
            return l0n.NOT_REQUIRED;
        }
        if (i == 1) {
            return l0n.CONNECTED;
        }
        if (i == 2) {
            return l0n.UNMETERED;
        }
        if (i == 3) {
            return l0n.NOT_ROAMING;
        }
        if (i == 4) {
            return l0n.METERED;
        }
        if (Build.VERSION.SDK_INT >= 30 && i == 5) {
            return l0n.TEMPORARILY_UNMETERED;
        }
        k530.l(d6e.h(i, "Could not convert ", " to NetworkType"));
        return null;
    }

    public static final vco f(int i) {
        if (i == 0) {
            return vco.RUN_AS_NON_EXPEDITED_WORK_REQUEST;
        }
        if (i == 1) {
            return vco.DROP_WORK_REQUEST;
        }
        k530.l(d6e.h(i, "Could not convert ", " to OutOfQuotaPolicy"));
        return null;
    }

    public static final t830 g(int i) {
        if (i == 0) {
            return t830.ENQUEUED;
        }
        if (i == 1) {
            return t830.RUNNING;
        }
        if (i == 2) {
            return t830.SUCCEEDED;
        }
        if (i == 3) {
            return t830.FAILED;
        }
        if (i == 4) {
            return t830.BLOCKED;
        }
        if (i == 5) {
            return t830.CANCELLED;
        }
        k530.l(d6e.h(i, "Could not convert ", " to State"));
        return null;
    }

    public static boolean h(Context context) {
        return ((UserManager) context.getSystemService(UserManager.class)).isUserUnlocked();
    }
}

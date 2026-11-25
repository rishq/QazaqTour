package defpackage;

import android.graphics.drawable.Drawable;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class q550 extends l540 implements fd40 {
    public final b650 b;
    public h7g c;

    public q550(b650 b650Var) {
        super("com.google.android.gms.ads.internal.formats.client.IMediaContent");
        this.b = b650Var;
    }

    public static float b4(h7g h7gVar) {
        Drawable drawable;
        if (h7gVar == null || (drawable = (Drawable) ngn.E3(h7gVar)) == null || drawable.getIntrinsicWidth() == -1 || drawable.getIntrinsicHeight() == -1) {
            return 0.0f;
        }
        return drawable.getIntrinsicWidth() / drawable.getIntrinsicHeight();
    }

    @Override // defpackage.l540
    public final boolean a4(int i, Parcel parcel, Parcel parcel2) {
        float f;
        int i2;
        fe40 fe40Var;
        gt40 gt40Var;
        float fC = 0.0f;
        switch (i) {
            case 2:
                b650 b650Var = this.b;
                synchronized (b650Var) {
                    f = b650Var.x;
                }
                if (f != 0.0f) {
                    synchronized (b650Var) {
                        fC = b650Var.x;
                    }
                } else if (b650Var.i() != null) {
                    try {
                        fC = b650Var.i().c();
                    } catch (RemoteException e) {
                        zvz.U("Remote exception getting video controller aspect ratio.", e);
                    }
                    break;
                } else {
                    h7g h7gVar = this.c;
                    if (h7gVar != null) {
                        fC = b4(h7gVar);
                    } else {
                        hd40 hd40VarK = b650Var.k();
                        if (hd40VarK != null) {
                            float fK = (hd40VarK.k() == -1 || hd40VarK.i() == -1) ? 0.0f : hd40VarK.k() / hd40VarK.i();
                            fC = fK == 0.0f ? b4(hd40VarK.d()) : fK;
                        }
                    }
                }
                parcel2.writeNoException();
                parcel2.writeFloat(fC);
                return true;
            case 3:
                h7g h7gVarN3 = ngn.n3(parcel.readStrongBinder());
                m540.b(parcel);
                this.c = h7gVarN3;
                parcel2.writeNoException();
                return true;
            case 4:
                h7g h7gVarE = e();
                parcel2.writeNoException();
                m540.e(parcel2, h7gVarE);
                return true;
            case 5:
                b650 b650Var2 = this.b;
                fC = b650Var2.i() != null ? b650Var2.i().f() : 0.0f;
                parcel2.writeNoException();
                parcel2.writeFloat(fC);
                return true;
            case 6:
                b650 b650Var3 = this.b;
                fC = b650Var3.i() != null ? b650Var3.i().d() : 0.0f;
                parcel2.writeNoException();
                parcel2.writeFloat(fC);
                return true;
            case 7:
                zf50 zf50VarI = this.b.i();
                parcel2.writeNoException();
                m540.e(parcel2, zf50VarI);
                return true;
            case 8:
                i2 = this.b.i() != null ? 1 : 0;
                parcel2.writeNoException();
                ClassLoader classLoader = m540.a;
                parcel2.writeInt(i2);
                return true;
            case 9:
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder == null) {
                    fe40Var = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.IOnMediaContentChangedListener");
                    fe40Var = iInterfaceQueryLocalInterface instanceof fe40 ? (fe40) iInterfaceQueryLocalInterface : new fe40(strongBinder, "com.google.android.gms.ads.internal.formats.client.IOnMediaContentChangedListener", (byte) 3);
                }
                m540.b(parcel);
                if (this.b.i() instanceof ut40) {
                    ut40 ut40Var = (ut40) this.b.i();
                    synchronized (ut40Var.c) {
                        ut40Var.o = fe40Var;
                        break;
                    }
                }
                parcel2.writeNoException();
                return true;
            case 10:
                b650 b650Var4 = this.b;
                synchronized (b650Var4) {
                    gt40Var = b650Var4.j;
                }
                i2 = gt40Var != null ? 1 : 0;
                parcel2.writeNoException();
                ClassLoader classLoader2 = m540.a;
                parcel2.writeInt(i2);
                return true;
            default:
                return false;
        }
    }

    @Override // defpackage.fd40
    public final h7g e() {
        h7g h7gVar = this.c;
        if (h7gVar != null) {
            return h7gVar;
        }
        hd40 hd40VarK = this.b.k();
        if (hd40VarK == null) {
            return null;
        }
        return hd40VarK.d();
    }
}

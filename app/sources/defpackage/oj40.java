package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class oj40 extends l540 implements ej40 {
    public final rq30 b;

    public oj40(rq30 rq30Var) {
        super("com.google.android.gms.ads.internal.mediation.client.IUnifiedNativeAdMapper");
        this.b = rq30Var;
    }

    @Override // defpackage.ej40
    public final String A() {
        return this.b.a;
    }

    @Override // defpackage.ej40
    public final String E() {
        return this.b.e;
    }

    @Override // defpackage.ej40
    public final boolean H() {
        return this.b.m;
    }

    @Override // defpackage.ej40
    public final List I() {
        ArrayList<id40> arrayList = this.b.b;
        ArrayList arrayList2 = new ArrayList();
        if (arrayList != null) {
            for (id40 id40Var : arrayList) {
                arrayList2.add(new yc40(id40Var.b, id40Var.c, id40Var.d, id40Var.e, id40Var.f));
            }
        }
        return arrayList2;
    }

    @Override // defpackage.ej40
    public final String J() {
        return this.b.i;
    }

    @Override // defpackage.ej40
    public final void M3(h7g h7gVar) {
        this.b.getClass();
    }

    @Override // defpackage.ej40
    public final void Z2(h7g h7gVar) {
        this.b.getClass();
    }

    @Override // defpackage.ej40
    public final dd40 a() {
        return null;
    }

    @Override // defpackage.l540
    public final boolean a4(int i, Parcel parcel, Parcel parcel2) {
        switch (i) {
            case 2:
                String strA = A();
                parcel2.writeNoException();
                parcel2.writeString(strA);
                return true;
            case 3:
                List listI = I();
                parcel2.writeNoException();
                parcel2.writeList(listI);
                return true;
            case 4:
                String strQ = q();
                parcel2.writeNoException();
                parcel2.writeString(strQ);
                return true;
            case 5:
                hd40 hd40VarM = m();
                parcel2.writeNoException();
                m540.e(parcel2, hd40VarM);
                return true;
            case 6:
                String strE = E();
                parcel2.writeNoException();
                parcel2.writeString(strE);
                return true;
            case 7:
                String strS = s();
                parcel2.writeNoException();
                parcel2.writeString(strS);
                return true;
            case 8:
                double dC = c();
                parcel2.writeNoException();
                parcel2.writeDouble(dC);
                return true;
            case 9:
                String strF0 = f0();
                parcel2.writeNoException();
                parcel2.writeString(strF0);
                return true;
            case 10:
                String strJ = J();
                parcel2.writeNoException();
                parcel2.writeString(strJ);
                return true;
            case 11:
                zf50 zf50VarJ = j();
                parcel2.writeNoException();
                m540.e(parcel2, zf50VarJ);
                return true;
            case 12:
                parcel2.writeNoException();
                ClassLoader classLoader = m540.a;
                parcel2.writeStrongBinder(null);
                return true;
            case 13:
                h7g h7gVarO = o();
                parcel2.writeNoException();
                m540.e(parcel2, h7gVarO);
                return true;
            case 14:
                h7g h7gVarR = r();
                parcel2.writeNoException();
                m540.e(parcel2, h7gVarR);
                return true;
            case 15:
                h7g h7gVarU = u();
                parcel2.writeNoException();
                m540.e(parcel2, h7gVarU);
                return true;
            case 16:
                Bundle bundleE = e();
                parcel2.writeNoException();
                m540.d(parcel2, bundleE);
                return true;
            case 17:
                boolean zH = H();
                parcel2.writeNoException();
                ClassLoader classLoader2 = m540.a;
                parcel2.writeInt(zH ? 1 : 0);
                return true;
            case 18:
                boolean zO0 = o0();
                parcel2.writeNoException();
                ClassLoader classLoader3 = m540.a;
                parcel2.writeInt(zO0 ? 1 : 0);
                return true;
            case 19:
                x();
                parcel2.writeNoException();
                return true;
            case 20:
                h7g h7gVarN3 = ngn.n3(parcel.readStrongBinder());
                m540.b(parcel);
                M3(h7gVarN3);
                parcel2.writeNoException();
                return true;
            case 21:
                h7g h7gVarN4 = ngn.n3(parcel.readStrongBinder());
                h7g h7gVarN5 = ngn.n3(parcel.readStrongBinder());
                h7g h7gVarN6 = ngn.n3(parcel.readStrongBinder());
                m540.b(parcel);
                i2(h7gVarN4, h7gVarN5, h7gVarN6);
                parcel2.writeNoException();
                return true;
            case 22:
                h7g h7gVarN7 = ngn.n3(parcel.readStrongBinder());
                m540.b(parcel);
                Z2(h7gVarN7);
                parcel2.writeNoException();
                return true;
            case 23:
                float fD = d();
                parcel2.writeNoException();
                parcel2.writeFloat(fD);
                return true;
            case 24:
                float fH = h();
                parcel2.writeNoException();
                parcel2.writeFloat(fH);
                return true;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                float f = f();
                parcel2.writeNoException();
                parcel2.writeFloat(f);
                return true;
            default:
                return false;
        }
    }

    @Override // defpackage.ej40
    public final double c() {
        Double d = this.b.g;
        if (d != null) {
            return d.doubleValue();
        }
        return -1.0d;
    }

    @Override // defpackage.ej40
    public final float d() {
        this.b.getClass();
        return 0.0f;
    }

    @Override // defpackage.ej40
    public final Bundle e() {
        return this.b.l;
    }

    @Override // defpackage.ej40
    public final float f() {
        this.b.getClass();
        return 0.0f;
    }

    @Override // defpackage.ej40
    public final String f0() {
        return this.b.h;
    }

    @Override // defpackage.ej40
    public final float h() {
        this.b.getClass();
        return 0.0f;
    }

    @Override // defpackage.ej40
    public final void i2(h7g h7gVar, h7g h7gVar2, h7g h7gVar3) {
        View view = (View) ngn.E3(h7gVar);
        this.b.getClass();
        if (rf50.a.get(view) == null) {
            return;
        }
        rbc.f();
    }

    @Override // defpackage.ej40
    public final zf50 j() {
        zf50 zf50Var;
        xg20 xg20Var = this.b.j;
        if (xg20Var == null) {
            return null;
        }
        synchronized (xg20Var.a) {
            zf50Var = xg20Var.b;
        }
        return zf50Var;
    }

    @Override // defpackage.ej40
    public final hd40 m() {
        id40 id40Var = this.b.d;
        if (id40Var != null) {
            return new yc40(id40Var.b, id40Var.c, id40Var.d, id40Var.e, id40Var.f);
        }
        return null;
    }

    @Override // defpackage.ej40
    public final h7g o() {
        this.b.getClass();
        return null;
    }

    @Override // defpackage.ej40
    public final boolean o0() {
        return this.b.n;
    }

    @Override // defpackage.ej40
    public final String q() {
        return this.b.c;
    }

    @Override // defpackage.ej40
    public final h7g r() {
        this.b.getClass();
        return null;
    }

    @Override // defpackage.ej40
    public final String s() {
        return this.b.f;
    }

    @Override // defpackage.ej40
    public final h7g u() {
        Object obj = this.b.k;
        if (obj == null) {
            return null;
        }
        return new ngn(obj);
    }

    @Override // defpackage.ej40
    public final void x() {
        this.b.getClass();
    }
}

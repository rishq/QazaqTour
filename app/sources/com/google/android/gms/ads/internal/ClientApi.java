package com.google.android.gms.ads.internal;

import android.app.Activity;
import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.view.View;
import android.widget.FrameLayout;
import com.google.android.gms.ads.internal.client.zzr;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import defpackage.ac50;
import defpackage.ao50;
import defpackage.av40;
import defpackage.av50;
import defpackage.bn50;
import defpackage.c0f;
import defpackage.cb50;
import defpackage.cg50;
import defpackage.cp50;
import defpackage.da50;
import defpackage.dp50;
import defpackage.eu30;
import defpackage.g620;
import defpackage.gl40;
import defpackage.gv40;
import defpackage.h7g;
import defpackage.hj50;
import defpackage.j650;
import defpackage.jj50;
import defpackage.jn40;
import defpackage.jr30;
import defpackage.k370;
import defpackage.k650;
import defpackage.l540;
import defpackage.m540;
import defpackage.mj50;
import defpackage.mo40;
import defpackage.mo50;
import defpackage.my40;
import defpackage.ngn;
import defpackage.nt50;
import defpackage.oc50;
import defpackage.oi40;
import defpackage.p510;
import defpackage.pa50;
import defpackage.qd40;
import defpackage.qv40;
import defpackage.r340;
import defpackage.rj50;
import defpackage.rl60;
import defpackage.su40;
import defpackage.tl60;
import defpackage.ui40;
import defpackage.ul40;
import defpackage.vk40;
import defpackage.w030;
import defpackage.ya50;
import defpackage.zf40;
import defpackage.zn50;
import defpackage.zo40;
import defpackage.zw40;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public class ClientApi extends l540 implements my40 {
    public ClientApi() {
        super("com.google.android.gms.ads.internal.client.IClientApi");
    }

    @Override // defpackage.my40
    public final zo40 A0(h7g h7gVar, ui40 ui40Var, int i) {
        return (r340) av40.b((Context) ngn.E3(h7gVar), ui40Var, i).K.g();
    }

    @Override // defpackage.my40
    public final mo40 F3(h7g h7gVar, zzr zzrVar, String str, ui40 ui40Var, int i) {
        Context context = (Context) ngn.E3(h7gVar);
        av40 av40Var = av40.b(context, ui40Var, i).b;
        context.getClass();
        zzrVar.getClass();
        str.getClass();
        tl60 tl60VarA = tl60.a(context);
        tl60 tl60VarA2 = tl60.a(zzrVar);
        rl60 rl60Var = av40Var.x;
        rl60 rl60VarB = rl60.b(new ya50(rl60Var, (byte) 15));
        ao50 ao50Var = (ao50) rl60.b(new da50(tl60VarA, av40Var.c, tl60VarA2, av40Var.A, rl60VarB, rl60.b(p510.i), rl60.b(c0f.i))).g();
        mj50 mj50Var = (mj50) rl60VarB.g();
        VersionInfoParcel versionInfoParcel = av40Var.a.a;
        av50.b(versionInfoParcel);
        return new jj50(context, zzrVar, str, ao50Var, mj50Var, versionInfoParcel, (pa50) rl60Var.g());
    }

    @Override // defpackage.my40
    public final qd40 J1(h7g h7gVar, h7g h7gVar2) {
        return new k650((FrameLayout) ngn.E3(h7gVar), (FrameLayout) ngn.E3(h7gVar2));
    }

    @Override // defpackage.my40
    public final gl40 N(h7g h7gVar) {
        Activity activity = (Activity) ngn.E3(h7gVar);
        AdOverlayInfoParcel adOverlayInfoParcelZ = AdOverlayInfoParcel.Z(activity.getIntent());
        if (adOverlayInfoParcelZ == null) {
            return new eu30(activity, (byte) 4);
        }
        int i = adOverlayInfoParcelZ.l;
        if (i == 1) {
            return new eu30(activity, (byte) 3);
        }
        if (i == 2) {
            return new eu30(activity, (byte) 1);
        }
        if (i == 3) {
            return new eu30(activity, (byte) 2);
        }
        if (i != 4) {
            return i != 5 ? new eu30(activity, (byte) 4) : new eu30(activity, (byte) 0);
        }
        return new jr30(activity, adOverlayInfoParcelZ);
    }

    @Override // defpackage.my40
    public final ac50 O3(h7g h7gVar, ui40 ui40Var, int i) {
        return (oc50) av40.b((Context) ngn.E3(h7gVar), ui40Var, i).t.g();
    }

    @Override // defpackage.my40
    public final ul40 S2(h7g h7gVar, String str, ui40 ui40Var, int i) {
        Context context = (Context) ngn.E3(h7gVar);
        return new hj50(av40.b(context, ui40Var, i), context, str);
    }

    @Override // defpackage.my40
    public final jn40 V1(h7g h7gVar, String str, ui40 ui40Var, int i) {
        Context context = (Context) ngn.E3(h7gVar);
        av40 av40Var = av40.b(context, ui40Var, i).b;
        context.getClass();
        return (cp50) ((rl60) new g620(av40Var, context, str).d).g();
    }

    @Override // defpackage.my40
    public final mo40 X0(h7g h7gVar, zzr zzrVar, String str, int i) {
        return new k370((Context) ngn.E3(h7gVar), zzrVar, str, new VersionInfoParcel(250505300, i, 0, true, false));
    }

    @Override // defpackage.my40
    public final mo40 Y3(h7g h7gVar, zzr zzrVar, String str, ui40 ui40Var, int i) {
        Context context = (Context) ngn.E3(h7gVar);
        av40 av40Var = av40.b(context, ui40Var, i).b;
        str.getClass();
        context.getClass();
        tl60 tl60VarA = tl60.a(context);
        tl60 tl60VarA2 = tl60.a(str);
        rl60 rl60Var = av40Var.E0;
        mo50 mo50Var = new mo50(tl60VarA, rl60Var, av40Var.F0, (byte) 0);
        rl60 rl60VarB = rl60.b(new bn50(rl60Var, (byte) 1));
        rl60 rl60Var2 = av40Var.c;
        tl60 tl60Var = av40Var.A;
        su40 su40Var = av40Var.j;
        return (zn50) rl60.b(new da50(tl60Var, tl60VarA, tl60VarA2, rl60.b(new zw40(tl60VarA, rl60Var2, tl60Var, mo50Var, rl60VarB, su40Var)), rl60VarB, su40Var, av40Var.x)).g();
    }

    @Override // defpackage.l540
    public final boolean a4(int i, Parcel parcel, Parcel parcel2) {
        zf40 zf40Var = null;
        switch (i) {
            case 1:
                h7g h7gVarN3 = ngn.n3(parcel.readStrongBinder());
                zzr zzrVar = (zzr) m540.a(parcel, zzr.CREATOR);
                String string = parcel.readString();
                ui40 ui40VarB4 = oi40.b4(parcel.readStrongBinder());
                int i2 = parcel.readInt();
                m540.b(parcel);
                mo40 mo40VarF3 = F3(h7gVarN3, zzrVar, string, ui40VarB4, i2);
                parcel2.writeNoException();
                m540.e(parcel2, mo40VarF3);
                return true;
            case 2:
                h7g h7gVarN4 = ngn.n3(parcel.readStrongBinder());
                zzr zzrVar2 = (zzr) m540.a(parcel, zzr.CREATOR);
                String string2 = parcel.readString();
                ui40 ui40VarB5 = oi40.b4(parcel.readStrongBinder());
                int i3 = parcel.readInt();
                m540.b(parcel);
                mo40 mo40VarQ3 = q3(h7gVarN4, zzrVar2, string2, ui40VarB5, i3);
                parcel2.writeNoException();
                m540.e(parcel2, mo40VarQ3);
                return true;
            case 3:
                h7g h7gVarN5 = ngn.n3(parcel.readStrongBinder());
                String string3 = parcel.readString();
                ui40 ui40VarB6 = oi40.b4(parcel.readStrongBinder());
                int i4 = parcel.readInt();
                m540.b(parcel);
                ul40 ul40VarS2 = S2(h7gVarN5, string3, ui40VarB6, i4);
                parcel2.writeNoException();
                m540.e(parcel2, ul40VarS2);
                return true;
            case 4:
                ngn.n3(parcel.readStrongBinder());
                m540.b(parcel);
                parcel2.writeNoException();
                parcel2.writeStrongBinder(null);
                return true;
            case 5:
                h7g h7gVarN6 = ngn.n3(parcel.readStrongBinder());
                h7g h7gVarN7 = ngn.n3(parcel.readStrongBinder());
                m540.b(parcel);
                qd40 qd40VarJ1 = J1(h7gVarN6, h7gVarN7);
                parcel2.writeNoException();
                m540.e(parcel2, qd40VarJ1);
                return true;
            case 6:
                h7g h7gVarN8 = ngn.n3(parcel.readStrongBinder());
                ui40 ui40VarB7 = oi40.b4(parcel.readStrongBinder());
                int i5 = parcel.readInt();
                m540.b(parcel);
                Context context = (Context) ngn.E3(h7gVarN8);
                av40 av40Var = av40.b(context, ui40VarB7, i5).b;
                context.getClass();
                dp50 dp50Var = (dp50) ((rl60) new g620(av40Var, context, (String) null).c).g();
                parcel2.writeNoException();
                m540.e(parcel2, dp50Var);
                return true;
            case 7:
                ngn.n3(parcel.readStrongBinder());
                m540.b(parcel);
                parcel2.writeNoException();
                parcel2.writeStrongBinder(null);
                return true;
            case 8:
                h7g h7gVarN9 = ngn.n3(parcel.readStrongBinder());
                m540.b(parcel);
                gl40 gl40VarN = N(h7gVarN9);
                parcel2.writeNoException();
                m540.e(parcel2, gl40VarN);
                return true;
            case 9:
                h7g h7gVarN10 = ngn.n3(parcel.readStrongBinder());
                int i6 = parcel.readInt();
                m540.b(parcel);
                qv40 qv40Var = (qv40) av40.b((Context) ngn.E3(h7gVarN10), null, i6).y.g();
                parcel2.writeNoException();
                m540.e(parcel2, qv40Var);
                return true;
            case 10:
                h7g h7gVarN11 = ngn.n3(parcel.readStrongBinder());
                zzr zzrVar3 = (zzr) m540.a(parcel, zzr.CREATOR);
                String string4 = parcel.readString();
                int i7 = parcel.readInt();
                m540.b(parcel);
                mo40 mo40VarX0 = X0(h7gVarN11, zzrVar3, string4, i7);
                parcel2.writeNoException();
                m540.e(parcel2, mo40VarX0);
                return true;
            case 11:
                h7g h7gVarN12 = ngn.n3(parcel.readStrongBinder());
                h7g h7gVarN13 = ngn.n3(parcel.readStrongBinder());
                h7g h7gVarN14 = ngn.n3(parcel.readStrongBinder());
                m540.b(parcel);
                j650 j650Var = new j650((View) ngn.E3(h7gVarN12), (HashMap) ngn.E3(h7gVarN13), (HashMap) ngn.E3(h7gVarN14));
                parcel2.writeNoException();
                m540.e(parcel2, j650Var);
                return true;
            case 12:
                h7g h7gVarN15 = ngn.n3(parcel.readStrongBinder());
                String string5 = parcel.readString();
                ui40 ui40VarB8 = oi40.b4(parcel.readStrongBinder());
                int i8 = parcel.readInt();
                m540.b(parcel);
                jn40 jn40VarV1 = V1(h7gVarN15, string5, ui40VarB8, i8);
                parcel2.writeNoException();
                m540.e(parcel2, jn40VarV1);
                return true;
            case 13:
                h7g h7gVarN16 = ngn.n3(parcel.readStrongBinder());
                zzr zzrVar4 = (zzr) m540.a(parcel, zzr.CREATOR);
                String string6 = parcel.readString();
                ui40 ui40VarB9 = oi40.b4(parcel.readStrongBinder());
                int i9 = parcel.readInt();
                m540.b(parcel);
                mo40 mo40VarY3 = Y3(h7gVarN16, zzrVar4, string6, ui40VarB9, i9);
                parcel2.writeNoException();
                m540.e(parcel2, mo40VarY3);
                return true;
            case 14:
                h7g h7gVarN17 = ngn.n3(parcel.readStrongBinder());
                ui40 ui40VarB10 = oi40.b4(parcel.readStrongBinder());
                int i10 = parcel.readInt();
                m540.b(parcel);
                zo40 zo40VarA0 = A0(h7gVarN17, ui40VarB10, i10);
                parcel2.writeNoException();
                m540.e(parcel2, zo40VarA0);
                return true;
            case 15:
                h7g h7gVarN18 = ngn.n3(parcel.readStrongBinder());
                ui40 ui40VarB11 = oi40.b4(parcel.readStrongBinder());
                int i11 = parcel.readInt();
                m540.b(parcel);
                vk40 vk40VarJ1 = j1(h7gVarN18, ui40VarB11, i11);
                parcel2.writeNoException();
                m540.e(parcel2, vk40VarJ1);
                return true;
            case 16:
                h7g h7gVarN19 = ngn.n3(parcel.readStrongBinder());
                ui40 ui40VarB12 = oi40.b4(parcel.readStrongBinder());
                int i12 = parcel.readInt();
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.h5.client.IH5AdsEventListener");
                    zf40Var = iInterfaceQueryLocalInterface instanceof zf40 ? (zf40) iInterfaceQueryLocalInterface : new zf40(strongBinder, "com.google.android.gms.ads.internal.h5.client.IH5AdsEventListener", (byte) 3);
                }
                m540.b(parcel);
                Context context2 = (Context) ngn.E3(h7gVarN19);
                av40 av40Var2 = av40.b(context2, ui40VarB12, i12).b;
                context2.getClass();
                zf40Var.getClass();
                cb50 cb50Var = (cb50) new gv40(av40Var2, context2, zf40Var).e.g();
                parcel2.writeNoException();
                m540.e(parcel2, cb50Var);
                return true;
            case 17:
                h7g h7gVarN20 = ngn.n3(parcel.readStrongBinder());
                ui40 ui40VarB13 = oi40.b4(parcel.readStrongBinder());
                int i13 = parcel.readInt();
                m540.b(parcel);
                ac50 ac50VarO3 = O3(h7gVarN20, ui40VarB13, i13);
                parcel2.writeNoException();
                m540.e(parcel2, ac50VarO3);
                return true;
            case 18:
                h7g h7gVarN21 = ngn.n3(parcel.readStrongBinder());
                ui40 ui40VarB14 = oi40.b4(parcel.readStrongBinder());
                int i14 = parcel.readInt();
                m540.b(parcel);
                nt50 nt50Var = (nt50) av40.b((Context) ngn.E3(h7gVarN21), ui40VarB14, i14).z.g();
                parcel2.writeNoException();
                m540.e(parcel2, nt50Var);
                return true;
            default:
                return false;
        }
    }

    @Override // defpackage.my40
    public final vk40 j1(h7g h7gVar, ui40 ui40Var, int i) {
        return (cg50) av40.b((Context) ngn.E3(h7gVar), ui40Var, i).H.g();
    }

    @Override // defpackage.my40
    public final mo40 q3(h7g h7gVar, zzr zzrVar, String str, ui40 ui40Var, int i) {
        Context context = (Context) ngn.E3(h7gVar);
        av40 av40Var = av40.b(context, ui40Var, i).b;
        context.getClass();
        zzrVar.getClass();
        str.getClass();
        return (rj50) ((rl60) new w030(av40Var, context, str, zzrVar).c).g();
    }
}

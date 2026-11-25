package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.text.TextUtils;
import com.google.android.gms.ads.internal.client.zzv;
import java.util.List;
import org.json.JSONException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class r050 extends l540 implements vd50 {
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final List f;
    public final long g;
    public final String h;
    public final rg50 i;
    public final Bundle j;

    /* JADX WARN: Code duplicated, block: B:28:0x0085  */
    public r050(fp50 fp50Var, String str, rg50 rg50Var, hp50 hp50Var, String str2) {
        String str3;
        super("com.google.android.gms.ads.internal.client.IResponseInfo");
        String string = null;
        this.c = fp50Var == null ? null : fp50Var.b0;
        this.d = str2;
        this.e = hp50Var == null ? null : hp50Var.b;
        if (("com.google.android.gms.ads.mediation.customevent.CustomEventAdapter".equals(str) || "com.google.ads.mediation.customevent.CustomEventAdapter".equals(str)) && fp50Var != null) {
            try {
                string = fp50Var.v.getString("class_name");
            } catch (JSONException unused) {
            }
        }
        this.b = string != null ? string : str;
        this.f = rg50Var.a;
        this.i = rg50Var;
        g470.A.getClass();
        this.g = System.currentTimeMillis() / 1000;
        qa40 qa40Var = xa40.t6;
        qb40 qb40Var = qb40.d;
        if (!((Boolean) qb40Var.c.a(qa40Var)).booleanValue() || hp50Var == null) {
            this.j = new Bundle();
        } else {
            this.j = hp50Var.k;
        }
        if (((Boolean) qb40Var.c.a(xa40.T8)).booleanValue() && hp50Var != null) {
            str3 = hp50Var.i;
            str3 = TextUtils.isEmpty(str3) ? "" : str3;
        }
        this.h = str3;
    }

    public static vd50 b4(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IResponseInfo");
        return iInterfaceQueryLocalInterface instanceof vd50 ? (vd50) iInterfaceQueryLocalInterface : new zc50(iBinder);
    }

    @Override // defpackage.l540
    public final boolean a4(int i, Parcel parcel, Parcel parcel2) {
        switch (i) {
            case 1:
                parcel2.writeNoException();
                parcel2.writeString(this.b);
                return true;
            case 2:
                parcel2.writeNoException();
                parcel2.writeString(this.c);
                return true;
            case 3:
                parcel2.writeNoException();
                parcel2.writeTypedList(this.f);
                return true;
            case 4:
                zzv zzvVarD = d();
                parcel2.writeNoException();
                m540.d(parcel2, zzvVarD);
                return true;
            case 5:
                parcel2.writeNoException();
                m540.d(parcel2, this.j);
                return true;
            case 6:
                parcel2.writeNoException();
                parcel2.writeString(this.d);
                return true;
            default:
                return false;
        }
    }

    @Override // defpackage.vd50
    public final Bundle c() {
        return this.j;
    }

    @Override // defpackage.vd50
    public final zzv d() {
        rg50 rg50Var = this.i;
        if (rg50Var != null) {
            return rg50Var.f;
        }
        return null;
    }

    @Override // defpackage.vd50
    public final String e() {
        return this.c;
    }

    @Override // defpackage.vd50
    public final String f() {
        return this.b;
    }

    @Override // defpackage.vd50
    public final String h() {
        return this.d;
    }

    @Override // defpackage.vd50
    public final List j() {
        return this.f;
    }
}

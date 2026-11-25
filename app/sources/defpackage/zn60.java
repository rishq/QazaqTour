package defpackage;

import android.content.Context;
import android.os.Binder;
import android.os.Bundle;
import android.os.Parcel;
import android.text.TextUtils;
import com.google.android.gms.measurement.internal.zzae;
import com.google.android.gms.measurement.internal.zzaj;
import com.google.android.gms.measurement.internal.zzbf;
import com.google.android.gms.measurement.internal.zzo;
import com.google.android.gms.measurement.internal.zzon;
import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class zn60 extends no40 implements j660 {
    public final ax60 b;
    public Boolean c;
    public String d;

    public zn60(ax60 ax60Var) {
        super("com.google.android.gms.measurement.internal.IMeasurementService");
        cn1.x(ax60Var);
        this.b = ax60Var;
        this.d = null;
    }

    public final void C2(Runnable runnable) {
        ax60 ax60Var = this.b;
        if (ax60Var.m().f2()) {
            runnable.run();
        } else {
            ax60Var.m().d2(runnable);
        }
    }

    @Override // defpackage.j660
    public final List D0(String str, String str2, String str3, boolean z) {
        E1(str, true);
        ax60 ax60Var = this.b;
        try {
            List<ky60> list = (List) ax60Var.m().Z1(new uo60(this, str, str2, str3, (byte) 0)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (ky60 ky60Var : list) {
                if (z || !qy60.a3(ky60Var.c)) {
                    arrayList.add(new zzon(ky60Var));
                }
            }
            return arrayList;
        } catch (InterruptedException e) {
            e = e;
            ax60Var.j().h.c("Failed to get user properties as. appId", qc60.a2(str), e);
            return Collections.EMPTY_LIST;
        } catch (ExecutionException e2) {
            e = e2;
            ax60Var.j().h.c("Failed to get user properties as. appId", qc60.a2(str), e);
            return Collections.EMPTY_LIST;
        }
    }

    @Override // defpackage.j660
    public final void D3(zzo zzoVar) {
        cn1.u(zzoVar.b);
        cn1.x(zzoVar.w);
        ko60 ko60Var = new ko60();
        ko60Var.d = this;
        ko60Var.c = zzoVar;
        i1(ko60Var);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003f  */
    public final void E1(String str, boolean z) {
        boolean z2;
        boolean zIsEmpty = TextUtils.isEmpty(str);
        ax60 ax60Var = this.b;
        if (zIsEmpty) {
            ax60Var.j().h.b("Measurement Service called without app package");
            throw new SecurityException("Measurement Service called without app package");
        }
        if (z) {
            try {
                Boolean boolValueOf = this.c;
                if (boolValueOf == null) {
                    if ("com.google.android.gms".equals(this.d)) {
                        z2 = true;
                    } else {
                        if (mcj.W(Binder.getCallingUid(), ax60Var.m.b) || a2f.a(ax60Var.m.b).b(Binder.getCallingUid())) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    }
                    boolValueOf = Boolean.valueOf(z2);
                    this.c = boolValueOf;
                }
                if (boolValueOf.booleanValue()) {
                    return;
                }
            } catch (SecurityException e) {
                ax60Var.j().h.a(qc60.a2(str), "Measurement Service called with invalid calling package. appId");
                throw e;
            }
        }
        if (this.d == null) {
            Context context = ax60Var.m.b;
            int callingUid = Binder.getCallingUid();
            AtomicBoolean atomicBoolean = p1f.a;
            if (mcj.i0(context, callingUid, str)) {
                this.d = str;
            }
        }
        if (str.equals(this.d)) {
            return;
        }
        throw new SecurityException("Unknown calling package name '" + str + "'.");
    }

    @Override // defpackage.j660
    public final zzaj F1(zzo zzoVar) {
        d2(zzoVar);
        String str = zzoVar.b;
        cn1.u(str);
        ax60 ax60Var = this.b;
        try {
            return (zzaj) ax60Var.m().c2(new os30(this, zzoVar)).get(10000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e) {
            ax60Var.j().h.c("Failed to get consent. appId", qc60.a2(str), e);
            return new zzaj(null);
        }
    }

    @Override // defpackage.j660
    public final byte[] H3(zzbf zzbfVar, String str) {
        cn1.u(str);
        cn1.x(zzbfVar);
        E1(str, true);
        ax60 ax60Var = this.b;
        vd60 vd60Var = ax60Var.j().o;
        ln60 ln60Var = ax60Var.m;
        o960 o960Var = ln60Var.n;
        String str2 = zzbfVar.b;
        vd60Var.a(o960Var.c(str2), "Log and bundle. event");
        ax60Var.g().getClass();
        long jNanoTime = System.nanoTime() / 1000000;
        try {
            byte[] bArr = (byte[]) ax60Var.m().c2(new im50(this, zzbfVar, str)).get();
            if (bArr == null) {
                ax60Var.j().h.a(qc60.a2(str), "Log and bundle returned null. appId");
                bArr = new byte[0];
            }
            ax60Var.g().getClass();
            ax60Var.j().o.d("Log and bundle processed. event, size, time_ms", ln60Var.n.c(str2), Integer.valueOf(bArr.length), Long.valueOf((System.nanoTime() / 1000000) - jNanoTime));
            return bArr;
        } catch (InterruptedException e) {
            e = e;
            ax60Var.j().h.d("Failed to log and bundle. appId, event, error", qc60.a2(str), ln60Var.n.c(str2), e);
            return null;
        } catch (ExecutionException e2) {
            e = e2;
            ax60Var.j().h.d("Failed to log and bundle. appId, event, error", qc60.a2(str), ln60Var.n.c(str2), e);
            return null;
        }
    }

    @Override // defpackage.j660
    public final void I0(zzon zzonVar, zzo zzoVar) {
        cn1.x(zzonVar);
        d2(zzoVar);
        C2(new c86(this, zzonVar, zzoVar, false, (byte) 23));
    }

    @Override // defpackage.j660
    public final String K2(zzo zzoVar) {
        d2(zzoVar);
        ax60 ax60Var = this.b;
        try {
            return (String) ax60Var.m().Z1(new y240(ax60Var, zzoVar, false, (byte) 17)).get(30000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e) {
            ax60Var.j().h.c("Failed to get app instance id. appId", qc60.a2(zzoVar.b), e);
            return null;
        }
    }

    @Override // defpackage.j660
    public final void O2(zzae zzaeVar, zzo zzoVar) {
        cn1.x(zzaeVar);
        cn1.x(zzaeVar.d);
        d2(zzoVar);
        zzae zzaeVar2 = new zzae(zzaeVar);
        zzaeVar2.b = zzoVar.b;
        C2(new c86(this, zzaeVar2, zzoVar, false, (byte) 21));
    }

    @Override // defpackage.j660
    public final void Q3(zzo zzoVar) {
        d2(zzoVar);
        C2(new go60(this, zzoVar));
    }

    @Override // defpackage.j660
    public final void T2(zzo zzoVar) {
        d2(zzoVar);
        C2(new ko60(this, zzoVar, (byte) 1));
    }

    public final void U2(zzbf zzbfVar, zzo zzoVar) {
        ax60 ax60Var = this.b;
        ax60Var.e0();
        ax60Var.o(zzbfVar, zzoVar);
    }

    @Override // defpackage.j660
    public final void U3(zzbf zzbfVar, zzo zzoVar) {
        cn1.x(zzbfVar);
        d2(zzoVar);
        C2(new c86(this, zzbfVar, zzoVar, false, (byte) 22));
    }

    @Override // defpackage.j660
    public final List Z(Bundle bundle, zzo zzoVar) {
        d2(zzoVar);
        String str = zzoVar.b;
        cn1.x(str);
        ax60 ax60Var = this.b;
        try {
            return (List) ax60Var.m().Z1(new yq30(this, zzoVar, bundle)).get();
        } catch (InterruptedException | ExecutionException e) {
            ax60Var.j().h.c("Failed to get trigger URIs. appId", qc60.a2(str), e);
            return Collections.EMPTY_LIST;
        }
    }

    public final void d2(zzo zzoVar) {
        cn1.x(zzoVar);
        String str = zzoVar.b;
        cn1.u(str);
        E1(str, false);
        this.b.d0().G2(zzoVar.c, zzoVar.r);
    }

    @Override // defpackage.j660
    public final void d3(zzo zzoVar) {
        cn1.u(zzoVar.b);
        cn1.x(zzoVar.w);
        go60 go60Var = new go60();
        go60Var.d = this;
        go60Var.c = zzoVar;
        i1(go60Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.no40
    public final boolean g0(int i, Parcel parcel, Parcel parcel2) {
        ArrayList arrayList = null;
        ax60 ax60Var = this.b;
        boolean z = false;
        switch (i) {
            case 1:
                zzbf zzbfVar = (zzbf) yn40.a(parcel, zzbf.CREATOR);
                zzo zzoVar = (zzo) yn40.a(parcel, zzo.CREATOR);
                yn40.d(parcel);
                U3(zzbfVar, zzoVar);
                parcel2.writeNoException();
                return true;
            case 2:
                zzon zzonVar = (zzon) yn40.a(parcel, zzon.CREATOR);
                zzo zzoVar2 = (zzo) yn40.a(parcel, zzo.CREATOR);
                yn40.d(parcel);
                I0(zzonVar, zzoVar2);
                parcel2.writeNoException();
                return true;
            case 3:
            case 8:
            case 22:
            case 23:
            default:
                return false;
            case 4:
                zzo zzoVar3 = (zzo) yn40.a(parcel, zzo.CREATOR);
                yn40.d(parcel);
                k2(zzoVar3);
                parcel2.writeNoException();
                return true;
            case 5:
                zzbf zzbfVar2 = (zzbf) yn40.a(parcel, zzbf.CREATOR);
                String string = parcel.readString();
                parcel.readString();
                yn40.d(parcel);
                cn1.x(zzbfVar2);
                cn1.u(string);
                E1(string, true);
                C2(new p4x(this, zzbfVar2, string));
                parcel2.writeNoException();
                return true;
            case 6:
                zzo zzoVar4 = (zzo) yn40.a(parcel, zzo.CREATOR);
                yn40.d(parcel);
                Q3(zzoVar4);
                parcel2.writeNoException();
                return true;
            case 7:
                zzo zzoVar5 = (zzo) yn40.a(parcel, zzo.CREATOR);
                Object[] objArr = parcel.readInt() != 0;
                yn40.d(parcel);
                d2(zzoVar5);
                String str = zzoVar5.b;
                cn1.x(str);
                try {
                    List<ky60> list = (List) ax60Var.m().Z1(new y240(this, str, z, (byte) 14)).get();
                    ArrayList arrayList2 = new ArrayList(list.size());
                    for (ky60 ky60Var : list) {
                        if (objArr != false || !qy60.a3(ky60Var.c)) {
                            arrayList2.add(new zzon(ky60Var));
                        }
                        break;
                    }
                    arrayList = arrayList2;
                } catch (InterruptedException e) {
                    e = e;
                    ax60Var.j().h.c("Failed to get user properties. appId", qc60.a2(str), e);
                } catch (ExecutionException e2) {
                    e = e2;
                    ax60Var.j().h.c("Failed to get user properties. appId", qc60.a2(str), e);
                }
                parcel2.writeNoException();
                parcel2.writeTypedList(arrayList);
                return true;
            case 9:
                zzbf zzbfVar3 = (zzbf) yn40.a(parcel, zzbf.CREATOR);
                String string2 = parcel.readString();
                yn40.d(parcel);
                byte[] bArrH3 = H3(zzbfVar3, string2);
                parcel2.writeNoException();
                parcel2.writeByteArray(bArrH3);
                return true;
            case 10:
                long j = parcel.readLong();
                String string3 = parcel.readString();
                String string4 = parcel.readString();
                String string5 = parcel.readString();
                yn40.d(parcel);
                l1(j, string3, string4, string5);
                parcel2.writeNoException();
                return true;
            case 11:
                zzo zzoVar6 = (zzo) yn40.a(parcel, zzo.CREATOR);
                yn40.d(parcel);
                String strK2 = K2(zzoVar6);
                parcel2.writeNoException();
                parcel2.writeString(strK2);
                return true;
            case 12:
                zzae zzaeVar = (zzae) yn40.a(parcel, zzae.CREATOR);
                zzo zzoVar7 = (zzo) yn40.a(parcel, zzo.CREATOR);
                yn40.d(parcel);
                O2(zzaeVar, zzoVar7);
                parcel2.writeNoException();
                return true;
            case 13:
                zzae zzaeVar2 = (zzae) yn40.a(parcel, zzae.CREATOR);
                yn40.d(parcel);
                cn1.x(zzaeVar2);
                cn1.x(zzaeVar2.d);
                cn1.u(zzaeVar2.b);
                E1(zzaeVar2.b, true);
                C2(new m650(this, new zzae(zzaeVar2), z, HttpConstants.CR));
                parcel2.writeNoException();
                return true;
            case 14:
                String string6 = parcel.readString();
                String string7 = parcel.readString();
                ClassLoader classLoader = yn40.a;
                z = parcel.readInt() != 0;
                zzo zzoVar8 = (zzo) yn40.a(parcel, zzo.CREATOR);
                yn40.d(parcel);
                List listU3 = u3(string6, string7, z, zzoVar8);
                parcel2.writeNoException();
                parcel2.writeTypedList(listU3);
                return true;
            case 15:
                String string8 = parcel.readString();
                String string9 = parcel.readString();
                String string10 = parcel.readString();
                ClassLoader classLoader2 = yn40.a;
                boolean z2 = parcel.readInt() != 0;
                yn40.d(parcel);
                List listD0 = D0(string8, string9, string10, z2);
                parcel2.writeNoException();
                parcel2.writeTypedList(listD0);
                return true;
            case 16:
                String string11 = parcel.readString();
                String string12 = parcel.readString();
                zzo zzoVar9 = (zzo) yn40.a(parcel, zzo.CREATOR);
                yn40.d(parcel);
                List listR0 = r0(string11, string12, zzoVar9);
                parcel2.writeNoException();
                parcel2.writeTypedList(listR0);
                return true;
            case 17:
                String string13 = parcel.readString();
                String string14 = parcel.readString();
                String string15 = parcel.readString();
                yn40.d(parcel);
                List listN1 = n1(string13, string14, string15);
                parcel2.writeNoException();
                parcel2.writeTypedList(listN1);
                return true;
            case 18:
                zzo zzoVar10 = (zzo) yn40.a(parcel, zzo.CREATOR);
                yn40.d(parcel);
                x2(zzoVar10);
                parcel2.writeNoException();
                return true;
            case 19:
                Bundle bundle = (Bundle) yn40.a(parcel, Bundle.CREATOR);
                zzo zzoVar11 = (zzo) yn40.a(parcel, zzo.CREATOR);
                yn40.d(parcel);
                mo549Z(bundle, zzoVar11);
                parcel2.writeNoException();
                return true;
            case 20:
                zzo zzoVar12 = (zzo) yn40.a(parcel, zzo.CREATOR);
                yn40.d(parcel);
                y2(zzoVar12);
                parcel2.writeNoException();
                return true;
            case 21:
                zzo zzoVar13 = (zzo) yn40.a(parcel, zzo.CREATOR);
                yn40.d(parcel);
                zzaj zzajVarF1 = F1(zzoVar13);
                parcel2.writeNoException();
                if (zzajVarF1 == null) {
                    parcel2.writeInt(0);
                    return true;
                }
                parcel2.writeInt(1);
                zzajVarF1.writeToParcel(parcel2, 1);
                return true;
            case 24:
                zzo zzoVar14 = (zzo) yn40.a(parcel, zzo.CREATOR);
                Bundle bundle2 = (Bundle) yn40.a(parcel, Bundle.CREATOR);
                yn40.d(parcel);
                List listZ = Z(bundle2, zzoVar14);
                parcel2.writeNoException();
                parcel2.writeTypedList(listZ);
                return true;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                zzo zzoVar15 = (zzo) yn40.a(parcel, zzo.CREATOR);
                yn40.d(parcel);
                d3(zzoVar15);
                parcel2.writeNoException();
                return true;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                zzo zzoVar16 = (zzo) yn40.a(parcel, zzo.CREATOR);
                yn40.d(parcel);
                D3(zzoVar16);
                parcel2.writeNoException();
                return true;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                zzo zzoVar17 = (zzo) yn40.a(parcel, zzo.CREATOR);
                yn40.d(parcel);
                T2(zzoVar17);
                parcel2.writeNoException();
                return true;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                Bundle bundle3 = (Bundle) yn40.a(parcel, Bundle.CREATOR);
                zzo zzoVar18 = (zzo) yn40.a(parcel, zzo.CREATOR);
                yn40.d(parcel);
                pw60.c.get();
                if (ax60Var.T().e2(null, se40.f1)) {
                    d2(zzoVar18);
                    String str2 = zzoVar18.b;
                    cn1.x(str2);
                    eo60 eo60Var = new eo60(z ? (byte) 1 : (byte) 0);
                    eo60Var.c = this;
                    eo60Var.d = bundle3;
                    eo60Var.e = str2;
                    C2(eo60Var);
                }
                parcel2.writeNoException();
                return true;
        }
    }

    public final void i1(Runnable runnable) {
        ax60 ax60Var = this.b;
        if (ax60Var.m().f2()) {
            runnable.run();
        } else {
            ax60Var.m().e2(runnable);
        }
    }

    @Override // defpackage.j660
    public final void k2(zzo zzoVar) {
        d2(zzoVar);
        C2(new no60(this, zzoVar, (byte) 0));
    }

    @Override // defpackage.j660
    public final void l1(long j, String str, String str2, String str3) {
        C2(new g7z(this, str2, str3, str, j, (byte) 1));
    }

    @Override // defpackage.j660
    public final List n1(String str, String str2, String str3) {
        E1(str, true);
        ax60 ax60Var = this.b;
        try {
            return (List) ax60Var.m().Z1(new uo60(this, str, str2, str3, (byte) 2)).get();
        } catch (InterruptedException | ExecutionException e) {
            ax60Var.j().h.a(e, "Failed to get conditional user properties as");
            return Collections.EMPTY_LIST;
        }
    }

    @Override // defpackage.j660
    public final List r0(String str, String str2, zzo zzoVar) {
        d2(zzoVar);
        String str3 = zzoVar.b;
        cn1.x(str3);
        ax60 ax60Var = this.b;
        try {
            return (List) ax60Var.m().Z1(new uo60(this, str3, str, str2, (byte) 3)).get();
        } catch (InterruptedException | ExecutionException e) {
            ax60Var.j().h.a(e, "Failed to get conditional user properties");
            return Collections.EMPTY_LIST;
        }
    }

    @Override // defpackage.j660
    public final List u3(String str, String str2, boolean z, zzo zzoVar) {
        d2(zzoVar);
        String str3 = zzoVar.b;
        cn1.x(str3);
        ax60 ax60Var = this.b;
        try {
            List<ky60> list = (List) ax60Var.m().Z1(new uo60(this, str3, str, str2, (byte) 1)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (ky60 ky60Var : list) {
                if (z || !qy60.a3(ky60Var.c)) {
                    arrayList.add(new zzon(ky60Var));
                }
            }
            return arrayList;
        } catch (InterruptedException e) {
            e = e;
            ax60Var.j().h.c("Failed to query user properties. appId", qc60.a2(str3), e);
            return Collections.EMPTY_LIST;
        } catch (ExecutionException e2) {
            e = e2;
            ax60Var.j().h.c("Failed to query user properties. appId", qc60.a2(str3), e);
            return Collections.EMPTY_LIST;
        }
    }

    @Override // defpackage.j660
    public final void x2(zzo zzoVar) {
        cn1.u(zzoVar.b);
        E1(zzoVar.b, false);
        C2(new no60(this, zzoVar, (byte) 1));
    }

    @Override // defpackage.j660
    public final void y2(zzo zzoVar) {
        cn1.u(zzoVar.b);
        cn1.x(zzoVar.w);
        i1(new ko60(this, zzoVar, (byte) 2));
    }

    @Override // defpackage.j660
    /* JADX INFO: renamed from: Z */
    public final void mo549Z(Bundle bundle, zzo zzoVar) {
        d2(zzoVar);
        String str = zzoVar.b;
        cn1.x(str);
        eo60 eo60Var = new eo60((byte) 1);
        eo60Var.c = this;
        eo60Var.d = bundle;
        eo60Var.e = str;
        C2(eo60Var);
    }
}

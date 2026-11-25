package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.wearable.internal.zzas;
import com.google.android.gms.wearable.internal.zzbj;
import com.google.android.gms.wearable.internal.zzgp;
import com.google.android.gms.wearable.internal.zzhf;
import com.google.android.gms.wearable.internal.zzhg;
import com.google.android.gms.wearable.internal.zzk;
import com.google.android.gms.wearable.internal.zzn;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class wy50 extends dn30 implements ez50 {
    public wy50() {
        super("com.google.android.gms.wearable.internal.IWearableListener", (byte) 4);
    }

    @Override // defpackage.dn30
    public final boolean C2(int i, Parcel parcel, Parcel parcel2) {
        gw50 gw50Var;
        switch (i) {
            case 1:
                DataHolder dataHolder = (DataHolder) vq40.a(parcel, DataHolder.CREATOR);
                vq40.b(parcel);
                M1(dataHolder);
                return true;
            case 2:
                zzgp zzgpVar = (zzgp) vq40.a(parcel, zzgp.CREATOR);
                vq40.b(parcel);
                G3(zzgpVar);
                return true;
            case 3:
                zzhg zzhgVar = (zzhg) vq40.a(parcel, zzhg.CREATOR);
                vq40.b(parcel);
                Y1(zzhgVar);
                return true;
            case 4:
                zzhg zzhgVar2 = (zzhg) vq40.a(parcel, zzhg.CREATOR);
                vq40.b(parcel);
                O1(zzhgVar2);
                return true;
            case 5:
                ArrayList arrayListCreateTypedArrayList = parcel.createTypedArrayList(zzhg.CREATOR);
                vq40.b(parcel);
                m1(arrayListCreateTypedArrayList);
                return true;
            case 6:
                zzn zznVar = (zzn) vq40.a(parcel, zzn.CREATOR);
                vq40.b(parcel);
                C0(zznVar);
                return true;
            case 7:
                zzbj zzbjVar = (zzbj) vq40.a(parcel, zzbj.CREATOR);
                vq40.b(parcel);
                L2(zzbjVar);
                return true;
            case 8:
                zzas zzasVar = (zzas) vq40.a(parcel, zzas.CREATOR);
                vq40.b(parcel);
                x3(zzasVar);
                return true;
            case 9:
                zzk zzkVar = (zzk) vq40.a(parcel, zzk.CREATOR);
                vq40.b(parcel);
                N2(zzkVar);
                return true;
            case 10:
            case 11:
            case 12:
            default:
                return false;
            case 13:
                zzgp zzgpVar2 = (zzgp) vq40.a(parcel, zzgp.CREATOR);
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder == null) {
                    gw50Var = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.wearable.internal.IRpcResponseCallback");
                    gw50Var = iInterfaceQueryLocalInterface instanceof gw50 ? (gw50) iInterfaceQueryLocalInterface : new gw50(strongBinder, "com.google.android.gms.wearable.internal.IRpcResponseCallback", (byte) 2);
                }
                vq40.b(parcel);
                o3(zzgpVar2, gw50Var);
                return true;
            case 14:
                vq40.b(parcel);
                return true;
            case 15:
                vq40.b(parcel);
                return true;
            case 16:
                zzhf zzhfVar = (zzhf) vq40.a(parcel, zzhf.CREATOR);
                vq40.b(parcel);
                L1(zzhfVar);
                return true;
            case 17:
                vq40.b(parcel);
                return true;
        }
    }
}

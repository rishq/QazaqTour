package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.jj60;
import defpackage.vi50;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Objects;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class zzs implements Comparator<zzr>, Parcelable {
    public static final Parcelable.Creator<zzs> CREATOR = new a();
    public final zzr[] b;
    public int c;
    public final String d;
    public final int e;

    public zzs(Parcel parcel) {
        this.d = parcel.readString();
        zzr[] zzrVarArr = (zzr[]) parcel.createTypedArray(zzr.CREATOR);
        int i = vi50.a;
        this.b = zzrVarArr;
        this.e = zzrVarArr.length;
    }

    public final zzs a(String str) {
        int i = vi50.a;
        return Objects.equals(this.d, str) ? this : new zzs(str, false, this.b);
    }

    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(zzr zzrVar, zzr zzrVar2) {
        zzr zzrVar3 = zzrVar;
        zzr zzrVar4 = zzrVar2;
        UUID uuid = jj60.a;
        if (uuid.equals(zzrVar3.c)) {
            return !uuid.equals(zzrVar4.c) ? 1 : 0;
        }
        return zzrVar3.c.compareTo(zzrVar4.c);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzs.class == obj.getClass()) {
            zzs zzsVar = (zzs) obj;
            String str = zzsVar.d;
            int i = vi50.a;
            if (Objects.equals(this.d, str) && Arrays.equals(this.b, zzsVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.c;
        if (i != 0) {
            return i;
        }
        String str = this.d;
        int iHashCode = ((str == null ? 0 : str.hashCode()) * 31) + Arrays.hashCode(this.b);
        this.c = iHashCode;
        return iHashCode;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.d);
        parcel.writeTypedArray(this.b, 0);
    }

    public zzs(String str, boolean z, zzr... zzrVarArr) {
        this.d = str;
        zzrVarArr = z ? (zzr[]) zzrVarArr.clone() : zzrVarArr;
        this.b = zzrVarArr;
        this.e = zzrVarArr.length;
        Arrays.sort(zzrVarArr, this);
    }
}

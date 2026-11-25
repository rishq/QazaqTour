package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.fbu;
import defpackage.vi50;
import defpackage.x540;
import java.util.Arrays;
import java.util.Objects;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class zzr implements Parcelable {
    public static final Parcelable.Creator<zzr> CREATOR = new b();
    public int b;
    public final UUID c;
    public final String d;
    public final String e;
    public final byte[] f;

    public zzr(Parcel parcel) {
        this.c = new UUID(parcel.readLong(), parcel.readLong());
        this.d = parcel.readString();
        String string = parcel.readString();
        int i = vi50.a;
        this.e = string;
        this.f = parcel.createByteArray();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzr)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        zzr zzrVar = (zzr) obj;
        String str = zzrVar.d;
        int i = vi50.a;
        return Objects.equals(this.d, str) && Objects.equals(this.e, zzrVar.e) && Objects.equals(this.c, zzrVar.c) && Arrays.equals(this.f, zzrVar.f);
    }

    public final int hashCode() {
        int i = this.b;
        if (i != 0) {
            return i;
        }
        int iHashCode = this.c.hashCode() * 31;
        String str = this.d;
        int iHashCode2 = Arrays.hashCode(this.f) + fbu.a((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.e);
        this.b = iHashCode2;
        return iHashCode2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        UUID uuid = this.c;
        parcel.writeLong(uuid.getMostSignificantBits());
        parcel.writeLong(uuid.getLeastSignificantBits());
        parcel.writeString(this.d);
        parcel.writeString(this.e);
        parcel.writeByteArray(this.f);
    }

    public zzr(UUID uuid, String str, byte[] bArr) {
        uuid.getClass();
        this.c = uuid;
        this.d = null;
        this.e = x540.e(str);
        this.f = bArr;
    }
}

package com.google.android.material.badge;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class BadgeState$State implements Parcelable {
    public static final Parcelable.Creator<BadgeState$State> CREATOR = new a();
    public int b;
    public Integer c;
    public Integer d;
    public Locale h;
    public CharSequence i;
    public int j;
    public int k;
    public Integer l;
    public Integer n;
    public Integer o;
    public Integer p;
    public Integer q;
    public Integer r;
    public Integer s;
    public int e = 255;
    public int f = -2;
    public int g = -2;
    public Boolean m = Boolean.TRUE;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public class a implements Parcelable.Creator<BadgeState$State> {
        @Override // android.os.Parcelable.Creator
        public final BadgeState$State createFromParcel(Parcel parcel) {
            BadgeState$State badgeState$State = new BadgeState$State();
            badgeState$State.e = 255;
            badgeState$State.f = -2;
            badgeState$State.g = -2;
            badgeState$State.m = Boolean.TRUE;
            badgeState$State.b = parcel.readInt();
            badgeState$State.c = (Integer) parcel.readSerializable();
            badgeState$State.d = (Integer) parcel.readSerializable();
            badgeState$State.e = parcel.readInt();
            badgeState$State.f = parcel.readInt();
            badgeState$State.g = parcel.readInt();
            badgeState$State.i = parcel.readString();
            badgeState$State.j = parcel.readInt();
            badgeState$State.l = (Integer) parcel.readSerializable();
            badgeState$State.n = (Integer) parcel.readSerializable();
            badgeState$State.o = (Integer) parcel.readSerializable();
            badgeState$State.p = (Integer) parcel.readSerializable();
            badgeState$State.q = (Integer) parcel.readSerializable();
            badgeState$State.r = (Integer) parcel.readSerializable();
            badgeState$State.s = (Integer) parcel.readSerializable();
            badgeState$State.m = (Boolean) parcel.readSerializable();
            badgeState$State.h = (Locale) parcel.readSerializable();
            return badgeState$State;
        }

        @Override // android.os.Parcelable.Creator
        public final BadgeState$State[] newArray(int i) {
            return new BadgeState$State[i];
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.b);
        parcel.writeSerializable(this.c);
        parcel.writeSerializable(this.d);
        parcel.writeInt(this.e);
        parcel.writeInt(this.f);
        parcel.writeInt(this.g);
        CharSequence charSequence = this.i;
        parcel.writeString(charSequence == null ? null : charSequence.toString());
        parcel.writeInt(this.j);
        parcel.writeSerializable(this.l);
        parcel.writeSerializable(this.n);
        parcel.writeSerializable(this.o);
        parcel.writeSerializable(this.p);
        parcel.writeSerializable(this.q);
        parcel.writeSerializable(this.r);
        parcel.writeSerializable(this.s);
        parcel.writeSerializable(this.m);
        parcel.writeSerializable(this.h);
    }
}

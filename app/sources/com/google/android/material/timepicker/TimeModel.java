package com.google.android.material.timepicker;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.omk;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
class TimeModel implements Parcelable {
    public static final Parcelable.Creator<TimeModel> CREATOR = new a();
    public final omk b;
    public final omk c;
    public final int d;
    public int e;
    public int f;
    public int g;
    public int h;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public class a implements Parcelable.Creator<TimeModel> {
        @Override // android.os.Parcelable.Creator
        public final TimeModel createFromParcel(Parcel parcel) {
            return new TimeModel(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        public final TimeModel[] newArray(int i) {
            return new TimeModel[i];
        }
    }

    public TimeModel(int i, int i2, int i3, int i4) {
        this.e = i;
        this.f = i2;
        this.g = i3;
        this.d = i4;
        this.h = i >= 12 ? 1 : 0;
        this.b = new omk(59);
        this.c = new omk(i4 == 1 ? 24 : 12);
    }

    public final int a() {
        int i = this.e;
        if (this.d == 1) {
            return i % 24;
        }
        if (i % 12 == 0) {
            return 12;
        }
        return this.h == 1 ? i - 12 : i;
    }

    public final void b(int i) {
        if (this.d == 1) {
            this.e = i;
        } else {
            this.e = (i % 12) + (this.h != 1 ? 0 : 12);
        }
    }

    public final void c(int i) {
        this.f = i % 60;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final void e(int i) {
        if (i != this.h) {
            this.h = i;
            int i2 = this.e;
            if (i2 < 12 && i == 1) {
                this.e = i2 + 12;
            } else {
                if (i2 < 12 || i != 0) {
                    return;
                }
                this.e = i2 - 12;
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TimeModel)) {
            return false;
        }
        TimeModel timeModel = (TimeModel) obj;
        return this.e == timeModel.e && this.f == timeModel.f && this.d == timeModel.d && this.g == timeModel.g;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.d), Integer.valueOf(this.e), Integer.valueOf(this.f), Integer.valueOf(this.g)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.e);
        parcel.writeInt(this.f);
        parcel.writeInt(this.g);
        parcel.writeInt(this.d);
    }

    public TimeModel(int i) {
        this(0, 0, 10, i);
    }
}

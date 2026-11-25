package com.google.android.material.datepicker;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.format.DateUtils;
import defpackage.da20;
import defpackage.k530;
import java.util.Arrays;
import java.util.Calendar;
import java.util.GregorianCalendar;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
final class Month implements Comparable<Month>, Parcelable {
    public static final Parcelable.Creator<Month> CREATOR = new a();
    public final Calendar b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final long g;
    public String h;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public class a implements Parcelable.Creator<Month> {
        @Override // android.os.Parcelable.Creator
        public final Month createFromParcel(Parcel parcel) {
            return Month.b(parcel.readInt(), parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        public final Month[] newArray(int i) {
            return new Month[i];
        }
    }

    public Month(Calendar calendar) {
        calendar.set(5, 1);
        Calendar calendarB = da20.b(calendar);
        this.b = calendarB;
        this.c = calendarB.get(2);
        this.d = calendarB.get(1);
        this.e = calendarB.getMaximum(7);
        this.f = calendarB.getActualMaximum(5);
        this.g = calendarB.getTimeInMillis();
    }

    public static Month b(int i, int i2) {
        Calendar calendarD = da20.d(null);
        calendarD.set(1, i);
        calendarD.set(2, i2);
        return new Month(calendarD);
    }

    public static Month c(long j) {
        Calendar calendarD = da20.d(null);
        calendarD.setTimeInMillis(j);
        return new Month(calendarD);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int compareTo(Month month) {
        return this.b.compareTo(month.b);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final int e() {
        Calendar calendar = this.b;
        int firstDayOfWeek = calendar.get(7) - calendar.getFirstDayOfWeek();
        return firstDayOfWeek < 0 ? firstDayOfWeek + this.e : firstDayOfWeek;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Month)) {
            return false;
        }
        Month month = (Month) obj;
        return this.c == month.c && this.d == month.d;
    }

    public final long g(int i) {
        Calendar calendarB = da20.b(this.b);
        calendarB.set(5, i);
        return calendarB.getTimeInMillis();
    }

    public final String h() {
        String str = this.h;
        if (str != null) {
            return str;
        }
        String dateTime = DateUtils.formatDateTime(null, this.b.getTimeInMillis(), 8228);
        this.h = dateTime;
        return dateTime;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.c), Integer.valueOf(this.d)});
    }

    public final int i(Month month) {
        if (this.b instanceof GregorianCalendar) {
            return (month.c - this.c) + ((month.d - this.d) * 12);
        }
        k530.l("Only Gregorian calendars are supported.");
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.d);
        parcel.writeInt(this.c);
    }
}

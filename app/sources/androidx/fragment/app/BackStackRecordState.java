package androidx.fragment.app;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import defpackage.k530;
import defpackage.k7i;
import defpackage.mzd;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
final class BackStackRecordState implements Parcelable {
    public static final Parcelable.Creator<BackStackRecordState> CREATOR = new a();
    public final int[] b;
    public final ArrayList c;
    public final int[] d;
    public final int[] e;
    public final int f;
    public final String g;
    public final int h;
    public final int i;
    public final CharSequence j;
    public final int k;
    public final CharSequence l;
    public final ArrayList m;
    public final ArrayList n;
    public final boolean o;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public class a implements Parcelable.Creator<BackStackRecordState> {
        @Override // android.os.Parcelable.Creator
        public final BackStackRecordState createFromParcel(Parcel parcel) {
            return new BackStackRecordState(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final BackStackRecordState[] newArray(int i) {
            return new BackStackRecordState[i];
        }
    }

    public BackStackRecordState(androidx.fragment.app.a aVar) {
        int size = aVar.a.size();
        this.b = new int[size * 6];
        if (!aVar.g) {
            k530.f("Not on back stack");
            throw null;
        }
        this.c = new ArrayList(size);
        this.d = new int[size];
        this.e = new int[size];
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            mzd mzdVar = (mzd) aVar.a.get(i2);
            int i3 = i + 1;
            this.b[i] = mzdVar.a;
            ArrayList arrayList = this.c;
            Fragment fragment = mzdVar.b;
            arrayList.add(fragment != null ? fragment.mWho : null);
            int[] iArr = this.b;
            iArr[i3] = mzdVar.c ? 1 : 0;
            iArr[i + 2] = mzdVar.d;
            iArr[i + 3] = mzdVar.e;
            int i4 = i + 5;
            iArr[i + 4] = mzdVar.f;
            i += 6;
            iArr[i4] = mzdVar.g;
            this.d[i2] = mzdVar.h.ordinal();
            this.e[i2] = mzdVar.i.ordinal();
        }
        this.f = aVar.f;
        this.g = aVar.i;
        this.h = aVar.t;
        this.i = aVar.j;
        this.j = aVar.k;
        this.k = aVar.l;
        this.l = aVar.m;
        this.m = aVar.n;
        this.n = aVar.o;
        this.o = aVar.p;
    }

    public final void a(androidx.fragment.app.a aVar) {
        int i = 0;
        int i2 = 0;
        while (true) {
            int[] iArr = this.b;
            boolean z = true;
            if (i >= iArr.length) {
                aVar.f = this.f;
                aVar.i = this.g;
                aVar.g = true;
                aVar.j = this.i;
                aVar.k = this.j;
                aVar.l = this.k;
                aVar.m = this.l;
                aVar.n = this.m;
                aVar.o = this.n;
                aVar.p = this.o;
                return;
            }
            mzd mzdVar = new mzd();
            int i3 = i + 1;
            mzdVar.a = iArr[i];
            if (y.P(2)) {
                Log.v("FragmentManager", "Instantiate " + aVar + " op #" + i2 + " base fragment #" + iArr[i3]);
            }
            mzdVar.h = k7i.values()[this.d[i2]];
            mzdVar.i = k7i.values()[this.e[i2]];
            int i4 = i + 2;
            if (iArr[i3] == 0) {
                z = false;
            }
            mzdVar.c = z;
            int i5 = iArr[i4];
            mzdVar.d = i5;
            int i6 = iArr[i + 3];
            mzdVar.e = i6;
            int i7 = i + 5;
            int i8 = iArr[i + 4];
            mzdVar.f = i8;
            i += 6;
            int i9 = iArr[i7];
            mzdVar.g = i9;
            aVar.b = i5;
            aVar.c = i6;
            aVar.d = i8;
            aVar.e = i9;
            aVar.c(mzdVar);
            i2++;
        }
    }

    public final androidx.fragment.app.a b(y yVar) {
        androidx.fragment.app.a aVar = new androidx.fragment.app.a(yVar);
        a(aVar);
        aVar.t = this.h;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.c;
            if (i >= arrayList.size()) {
                aVar.e(1);
                return aVar;
            }
            String str = (String) arrayList.get(i);
            if (str != null) {
                ((mzd) aVar.a.get(i)).b = yVar.c.b(str);
            }
            i++;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeIntArray(this.b);
        parcel.writeStringList(this.c);
        parcel.writeIntArray(this.d);
        parcel.writeIntArray(this.e);
        parcel.writeInt(this.f);
        parcel.writeString(this.g);
        parcel.writeInt(this.h);
        parcel.writeInt(this.i);
        TextUtils.writeToParcel(this.j, parcel, 0);
        parcel.writeInt(this.k);
        TextUtils.writeToParcel(this.l, parcel, 0);
        parcel.writeStringList(this.m);
        parcel.writeStringList(this.n);
        parcel.writeInt(this.o ? 1 : 0);
    }

    public BackStackRecordState(Parcel parcel) {
        this.b = parcel.createIntArray();
        this.c = parcel.createStringArrayList();
        this.d = parcel.createIntArray();
        this.e = parcel.createIntArray();
        this.f = parcel.readInt();
        this.g = parcel.readString();
        this.h = parcel.readInt();
        this.i = parcel.readInt();
        Parcelable.Creator creator = TextUtils.CHAR_SEQUENCE_CREATOR;
        this.j = (CharSequence) creator.createFromParcel(parcel);
        this.k = parcel.readInt();
        this.l = (CharSequence) creator.createFromParcel(parcel);
        this.m = parcel.createStringArrayList();
        this.n = parcel.createStringArrayList();
        this.o = parcel.readInt() != 0;
    }
}

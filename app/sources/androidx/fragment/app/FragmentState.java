package androidx.fragment.app;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.cy3;
import defpackage.k7i;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
final class FragmentState implements Parcelable {
    public static final Parcelable.Creator<FragmentState> CREATOR = new a();
    public final String b;
    public final String c;
    public final boolean d;
    public final boolean e;
    public final int f;
    public final int g;
    public final String h;
    public final boolean i;
    public final boolean j;
    public final boolean k;
    public final boolean l;
    public final int m;
    public final String n;
    public final int o;
    public final boolean p;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public class a implements Parcelable.Creator<FragmentState> {
        @Override // android.os.Parcelable.Creator
        public final FragmentState createFromParcel(Parcel parcel) {
            return new FragmentState(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final FragmentState[] newArray(int i) {
            return new FragmentState[i];
        }
    }

    public FragmentState(Parcel parcel) {
        this.b = parcel.readString();
        this.c = parcel.readString();
        this.d = parcel.readInt() != 0;
        this.e = parcel.readInt() != 0;
        this.f = parcel.readInt();
        this.g = parcel.readInt();
        this.h = parcel.readString();
        this.i = parcel.readInt() != 0;
        this.j = parcel.readInt() != 0;
        this.k = parcel.readInt() != 0;
        this.l = parcel.readInt() != 0;
        this.m = parcel.readInt();
        this.n = parcel.readString();
        this.o = parcel.readInt();
        this.p = parcel.readInt() != 0;
    }

    public final Fragment a(r rVar, ClassLoader classLoader) {
        Fragment fragmentA = rVar.a(this.b);
        fragmentA.mWho = this.c;
        fragmentA.mFromLayout = this.d;
        fragmentA.mInDynamicContainer = this.e;
        fragmentA.mRestored = true;
        fragmentA.mFragmentId = this.f;
        fragmentA.mContainerId = this.g;
        fragmentA.mTag = this.h;
        fragmentA.mRetainInstance = this.i;
        fragmentA.mRemoving = this.j;
        fragmentA.mDetached = this.k;
        fragmentA.mHidden = this.l;
        fragmentA.mMaxState = k7i.values()[this.m];
        fragmentA.mTargetWho = this.n;
        fragmentA.mTargetRequestCode = this.o;
        fragmentA.mUserVisibleHint = this.p;
        return fragmentA;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sbR = defpackage.u.r(128, "FragmentState{");
        sbR.append(this.b);
        sbR.append(" (");
        sbR.append(this.c);
        sbR.append(")}:");
        if (this.d) {
            sbR.append(" fromLayout");
        }
        if (this.e) {
            sbR.append(" dynamicContainer");
        }
        int i = this.g;
        if (i != 0) {
            sbR.append(" id=0x");
            sbR.append(Integer.toHexString(i));
        }
        String str = this.h;
        if (str != null && !str.isEmpty()) {
            sbR.append(" tag=");
            sbR.append(str);
        }
        if (this.i) {
            sbR.append(" retainInstance");
        }
        if (this.j) {
            sbR.append(" removing");
        }
        if (this.k) {
            sbR.append(" detached");
        }
        if (this.l) {
            sbR.append(" hidden");
        }
        String str2 = this.n;
        if (str2 != null) {
            cy3.s(sbR, " targetWho=", str2, " targetRequestCode=");
            sbR.append(this.o);
        }
        if (this.p) {
            sbR.append(" userVisibleHint");
        }
        return sbR.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.b);
        parcel.writeString(this.c);
        parcel.writeInt(this.d ? 1 : 0);
        parcel.writeInt(this.e ? 1 : 0);
        parcel.writeInt(this.f);
        parcel.writeInt(this.g);
        parcel.writeString(this.h);
        parcel.writeInt(this.i ? 1 : 0);
        parcel.writeInt(this.j ? 1 : 0);
        parcel.writeInt(this.k ? 1 : 0);
        parcel.writeInt(this.l ? 1 : 0);
        parcel.writeInt(this.m);
        parcel.writeString(this.n);
        parcel.writeInt(this.o);
        parcel.writeInt(this.p ? 1 : 0);
    }

    public FragmentState(Fragment fragment) {
        this.b = fragment.getClass().getName();
        this.c = fragment.mWho;
        this.d = fragment.mFromLayout;
        this.e = fragment.mInDynamicContainer;
        this.f = fragment.mFragmentId;
        this.g = fragment.mContainerId;
        this.h = fragment.mTag;
        this.i = fragment.mRetainInstance;
        this.j = fragment.mRemoving;
        this.k = fragment.mDetached;
        this.l = fragment.mHidden;
        this.m = fragment.mMaxState.ordinal();
        this.n = fragment.mTargetWho;
        this.o = fragment.mTargetRequestCode;
        this.p = fragment.mUserVisibleHint;
    }
}

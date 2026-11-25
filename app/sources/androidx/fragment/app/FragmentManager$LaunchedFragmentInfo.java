package androidx.fragment.app;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
class FragmentManager$LaunchedFragmentInfo implements Parcelable {
    public static final Parcelable.Creator<FragmentManager$LaunchedFragmentInfo> CREATOR = new a();
    public String b;
    public int c;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public class a implements Parcelable.Creator<FragmentManager$LaunchedFragmentInfo> {
        @Override // android.os.Parcelable.Creator
        public final FragmentManager$LaunchedFragmentInfo createFromParcel(Parcel parcel) {
            FragmentManager$LaunchedFragmentInfo fragmentManager$LaunchedFragmentInfo = new FragmentManager$LaunchedFragmentInfo();
            fragmentManager$LaunchedFragmentInfo.b = parcel.readString();
            fragmentManager$LaunchedFragmentInfo.c = parcel.readInt();
            return fragmentManager$LaunchedFragmentInfo;
        }

        @Override // android.os.Parcelable.Creator
        public final FragmentManager$LaunchedFragmentInfo[] newArray(int i) {
            return new FragmentManager$LaunchedFragmentInfo[i];
        }
    }

    public FragmentManager$LaunchedFragmentInfo(String str, int i) {
        this.b = str;
        this.c = i;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.b);
        parcel.writeInt(this.c);
    }
}

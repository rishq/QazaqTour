package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.qazaqtour.qazaqtour.ui.util.behavior.TopSheetBehavior;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
class q3p<T> implements Parcelable.ClassLoaderCreator<T> {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        return new TopSheetBehavior.SavedState(parcel, null);
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        return new TopSheetBehavior.SavedState[i];
    }

    @Override // android.os.Parcelable.ClassLoaderCreator
    public final Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        return new TopSheetBehavior.SavedState(parcel, classLoader);
    }
}

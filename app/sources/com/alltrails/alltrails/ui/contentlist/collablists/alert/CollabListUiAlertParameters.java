package com.alltrails.alltrails.ui.contentlist.collablists.alert;

import android.os.Parcel;
import android.os.Parcelable;
import com.alltrails.ui.alerts.domain.UiAlert$Parameters;
import defpackage.ay;
import defpackage.cvt;
import defpackage.k530;
import defpackage.kii;
import defpackage.lii;
import defpackage.mii;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/alltrails/alltrails/ui/contentlist/collablists/alert/CollabListUiAlertParameters;", "Lcom/alltrails/ui/alerts/domain/UiAlert$Parameters;", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class CollabListUiAlertParameters implements UiAlert$Parameters {
    public static final Parcelable.Creator<CollabListUiAlertParameters> CREATOR = new a();
    public final mii b;
    public final ay c;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
    public static final class a implements Parcelable.Creator<CollabListUiAlertParameters> {
        @Override // android.os.Parcelable.Creator
        public final CollabListUiAlertParameters createFromParcel(Parcel parcel) {
            mii liiVar;
            parcel.getClass();
            Parcelable.Creator<CollabListUiAlertParameters> creator = CollabListUiAlertParameters.CREATOR;
            boolean zC = cvt.C(parcel);
            if (zC) {
                liiVar = new kii(parcel.readLong());
            } else {
                if (zC) {
                    k530.a();
                    return null;
                }
                String string = parcel.readString();
                if (string == null) {
                    string = "UNKNOWN";
                }
                liiVar = new lii(string);
            }
            return new CollabListUiAlertParameters(liiVar, (ay) ay.getEntries().get(parcel.readInt()));
        }

        @Override // android.os.Parcelable.Creator
        public final CollabListUiAlertParameters[] newArray(int i) {
            return new CollabListUiAlertParameters[i];
        }
    }

    public CollabListUiAlertParameters(mii miiVar, ay ayVar) {
        ayVar.getClass();
        this.b = miiVar;
        this.c = ayVar;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CollabListUiAlertParameters)) {
            return false;
        }
        CollabListUiAlertParameters collabListUiAlertParameters = (CollabListUiAlertParameters) obj;
        return this.b.equals(collabListUiAlertParameters.b) && this.c == collabListUiAlertParameters.c;
    }

    public final int hashCode() {
        return this.c.hashCode() + (this.b.hashCode() * 31);
    }

    public final String toString() {
        return "CollabListUiAlertParameters(listIdOrSlug=" + this.b + ", type=" + this.c + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        mii miiVar = this.b;
        if (miiVar instanceof kii) {
            parcel.writeByte((byte) 1);
            parcel.writeLong(((kii) miiVar).a);
        } else if (!(miiVar instanceof lii)) {
            k530.a();
            return;
        } else {
            parcel.writeByte((byte) 0);
            parcel.writeString(((lii) miiVar).a);
        }
        parcel.writeInt(this.c.ordinal());
    }
}
